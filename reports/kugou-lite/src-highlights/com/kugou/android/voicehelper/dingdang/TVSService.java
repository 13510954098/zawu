package com.kugou.android.voicehelper.dingdang;

import com.kugou.android.voicehelper.dingdang.model.TVSRequest;
import com.kugou.android.voicehelper.dingdang.model.TtsResult;
import com.kugou.android.voicehelper.dingdang.model.VoiceResult;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import rx.Observable;

/* JADX INFO: loaded from: classes10.dex */
public interface TVSService {
    @Headers({"Content-Type:application/json; charset=UTF-8", "Connection: keep-alive"})
    @POST("asr")
    Observable<VoiceResult> asr(@Header("Authorization") String str, @Body TVSRequest tVSRequest);

    @Headers({"Content-Type:application/json; charset=UTF-8"})
    @POST("v1/richanswer")
    Observable<Object> richanswer(@Header("Authorization") String str, @Body TVSRequest tVSRequest);

    @Headers({"Content-Type:application/json; charset=UTF-8"})
    @POST("v1/richanswerV2")
    Observable<Object> richanswerV2(@Header("Authorization") String str, @Body TVSRequest tVSRequest);

    @Headers({"Content-Type:application/json; charset=UTF-8"})
    @POST("tts")
    Observable<TtsResult> tts(@Header("Authorization") String str, @Body TVSRequest tVSRequest);
}
