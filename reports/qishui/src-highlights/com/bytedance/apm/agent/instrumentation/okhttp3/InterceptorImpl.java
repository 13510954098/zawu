package com.bytedance.apm.agent.instrumentation.okhttp3;

import android.text.TextUtils;
import com.bytedance.android.livesdk.player.LivePlayerStreamTracer;
import com.bytedance.apm.agent.instrumentation.transaction.TxState;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes12.dex */
public class InterceptorImpl implements Interceptor {
    private static final String TAG = "InterceptorImpl";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String strHeader = request.header("User-Agent");
        if (strHeader != null && strHeader.contains(LivePlayerStreamTracer.PLAYER_TYPE_TT)) {
            return chain.proceed(request);
        }
        TxState txState = new TxState();
        MonitorRecorder.recordRequest(request, txState);
        try {
            Response responseProceed = chain.proceed(request);
            MonitorRecorder.recordResponse(responseProceed, txState);
            if (txState.getReceivedBytes() < 0 && !TextUtils.isEmpty(responseProceed.header("Transfer-Encoding"))) {
                txState.addAssistData("Transfer-Encoding", responseProceed.header("Transfer-Encoding"));
                return responseProceed.newBuilder().body(new ResponseBodyWrapper(responseProceed, txState)).build();
            }
            MonitorRecorder.reportMonitorData(txState, responseProceed);
            return responseProceed;
        } catch (IOException e11) {
            MonitorRecorder.reportExceptionMonitor(txState, e11);
            throw e11;
        }
    }

    private class ResponseBodyWrapper extends ResponseBody {
        private BufferedSource bufferedSource;
        private final Response response;
        private final ResponseBody responseBody;
        private long totalBytesRead = 0;
        private final TxState transactionState;

        public ResponseBodyWrapper(Response response, TxState txState) {
            this.response = response;
            this.responseBody = response.body();
            this.transactionState = txState;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.responseBody.contentType();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.responseBody.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            if (this.bufferedSource == null) {
                this.bufferedSource = Okio.buffer(source(this.responseBody.source()));
            }
            return this.bufferedSource;
        }

        private Source source(Source source) {
            return new ForwardingSource(source) { // from class: com.bytedance.apm.agent.instrumentation.okhttp3.InterceptorImpl.ResponseBodyWrapper.1
                @Override // okio.ForwardingSource, okio.Source
                public long read(Buffer buffer, long j11) throws IOException {
                    long j12 = super.read(buffer, j11);
                    if (j12 >= 0) {
                        ResponseBodyWrapper.this.totalBytesRead += j12;
                    }
                    return j12;
                }

                @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    super.close();
                    ResponseBodyWrapper.this.end();
                }
            };
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.responseBody.close();
            end();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void end() {
            if (this.transactionState.isComplete()) {
                return;
            }
            this.transactionState.setBytesReceived(this.totalBytesRead);
            MonitorRecorder.reportMonitorData(this.transactionState, this.response);
        }
    }
}
