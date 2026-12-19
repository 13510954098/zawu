package com.tencent.cloud.huiyansdkface.wehttp2;

import com.tencent.cloud.huiyansdkface.okhttp3.HttpUrl;
import com.tencent.cloud.huiyansdkface.okhttp3.Interceptor;
import com.tencent.cloud.huiyansdkface.okhttp3.MediaType;
import com.tencent.cloud.huiyansdkface.okhttp3.Protocol;
import com.tencent.cloud.huiyansdkface.okhttp3.Request;
import com.tencent.cloud.huiyansdkface.okhttp3.Response;
import com.tencent.cloud.huiyansdkface.okhttp3.ResponseBody;
import com.tencent.cloud.huiyansdkface.wejson.WeJson;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MockInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Mock> f136692a = new ArrayList();

    public static abstract class JsonMock<T> implements Mock {
        public boolean isMock(HttpUrl httpUrl, Request request) {
            return false;
        }

        public boolean isPathMock(String str) {
            return false;
        }

        @Override // com.tencent.cloud.huiyansdkface.wehttp2.MockInterceptor.Mock
        public Response mock(Interceptor.Chain chain) {
            String strMockPath;
            Request request = chain.request();
            HttpUrl httpUrlUrl = request.url();
            boolean zIsMock = isMock(httpUrlUrl, request);
            if (!zIsMock) {
                zIsMock = isPathMock(request.url().encodedPath());
            }
            if (!zIsMock && (strMockPath = mockPath()) != null && !strMockPath.equals("") && httpUrlUrl.encodedPath().endsWith(strMockPath)) {
                zIsMock = true;
            }
            if (!zIsMock) {
                return null;
            }
            Response responseResp = resp(request);
            if (responseResp != null) {
                return responseResp;
            }
            Response.Builder builderRequest = new Response.Builder().protocol(Protocol.HTTP_1_1).code(200).message("ok").request(request);
            ResponseBody responseBodyRespBody = respBody(request);
            if (responseBodyRespBody == null) {
                WeJson weJson = new WeJson();
                T tRespObj = respObj(request);
                responseBodyRespBody = ResponseBody.create(MediaType.f135842g, !(tRespObj instanceof String) ? weJson.toJson(tRespObj) : (String) tRespObj);
            }
            return builderRequest.body(responseBodyRespBody).build();
        }

        public abstract String mockPath();

        public Response resp(Request request) {
            return null;
        }

        public ResponseBody respBody(Request request) {
            return null;
        }

        public abstract T respObj(Request request);
    }

    public interface Mock {
        Response mock(Interceptor.Chain chain);
    }

    public MockInterceptor addMock(Mock mock) {
        if (mock != null && !this.f136692a.contains(mock)) {
            this.f136692a.add(mock);
        }
        return this;
    }

    public MockInterceptor clear() {
        this.f136692a.clear();
        return this;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        if (this.f136692a.size() != 0) {
            for (int size = this.f136692a.size() - 1; size >= 0; size--) {
                Response responseMock = this.f136692a.get(size).mock(chain);
                if (responseMock != null) {
                    return responseMock;
                }
            }
        }
        return chain.proceed(chain.request());
    }

    public MockInterceptor removeMock(Mock mock) {
        if (mock != null && this.f136692a.contains(mock)) {
            this.f136692a.remove(mock);
        }
        return this;
    }
}
