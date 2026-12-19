package com.kugou.fanxing.core.common.http.interceptor;

import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.setting.CommonSettingPrefs;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.fanxing.allinone.base.net.service.interceptor.IInterceptor;
import com.tencent.ams.adcore.mma.util.SharedPreferencedUtil;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.m0;
import kotlin.collections.w0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.o;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/kugou/fanxing/core/common/http/interceptor/LiveAndroidIdEncryptInterceptor;", "Lcom/kugou/fanxing/allinone/base/net/service/interceptor/a;", "<init>", "()V", "Lcom/kugou/fanxing/allinone/base/net/service/interceptor/IInterceptor$INextInterceptor;", "nextInterceptor", "Lcom/kugou/fanxing/allinone/base/net/service/b;", "session", "Lkotlin/i;", "b", "(Lcom/kugou/fanxing/allinone/base/net/service/interceptor/IInterceptor$INextInterceptor;Lcom/kugou/fanxing/allinone/base/net/service/b;)V", "a", "Companion", "youngCommon_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveAndroidIdEncryptInterceptor extends com.kugou.fanxing.allinone.base.net.service.interceptor.a {

    @NotNull
    private static final Lazy<Set<String>> allKeySets$delegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final String f111454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final String f111455e;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Set<String> f111452b = w0.h("kfd", "device", "deviceid", "deviceId", TPDownloadProxyEnum.USER_DEVICE_ID, "deviceNo", "dno", SharedPreferencedUtil.SP_KEY_ANDROID_ID, "muuid", "mid", "std_imei", "std_dev", "std_anid", "uuid", "anid", SharedPreferencedUtil.SP_KEY_IMEI);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final Set<String> f111453c = w0.h("std_anid", "std_dev", "deviceId", "deviceNo", "kfd", "uuid", "device", "dno", SharedPreferencedUtil.SP_KEY_ANDROID_ID, TPDownloadProxyEnum.USER_DEVICE_ID, "anid");

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ+\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000fJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\t\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0016\u0010\u0017R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0014\u0010%\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001f¨\u0006&"}, d2 = {"Lcom/kugou/fanxing/core/common/http/interceptor/LiveAndroidIdEncryptInterceptor$Companion;", "", "<init>", "()V", "Lcom/kugou/fanxing/allinone/base/net/core/b;", "request", "Lkotlin/i;", "encryptAndroidId", "(Lcom/kugou/fanxing/allinone/base/net/core/b;)V", "resolveFromOtherInterceptor", "", "url", "", "Ljava/lang/Object;", "params", "(Ljava/lang/String;Ljava/util/Map;)V", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "", "checkUrlWasHit", "(Ljava/lang/String;)Z", "value", "checkFinalAndroidId", "(Ljava/lang/Object;)Ljava/lang/String;", "", "allKeySets$delegate", "Lkotlin/Lazy;", "getAllKeySets", "()Ljava/util/Set;", "allKeySets", "TAG", "Ljava/lang/String;", "", "fxKeySets", "Ljava/util/Set;", "ysKeySets", SharedPreferencedUtil.SP_KEY_ANDROID_ID, "android_id2", "youngCommon_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLiveAndroidIdEncryptInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveAndroidIdEncryptInterceptor.kt\ncom/kugou/fanxing/core/common/http/interceptor/LiveAndroidIdEncryptInterceptor$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n1869#2,2:152\n1869#2,2:154\n1869#2,2:156\n*S KotlinDebug\n*F\n+ 1 LiveAndroidIdEncryptInterceptor.kt\ncom/kugou/fanxing/core/common/http/interceptor/LiveAndroidIdEncryptInterceptor$Companion\n*L\n74#1:152,2\n88#1:154,2\n105#1:156,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void encryptAndroidId(com.kugou.fanxing.allinone.base.net.core.b request) {
            Map<String, Object> map;
            int i11;
            if (request == null || (map = request.f110762e) == null || map.isEmpty()) {
                return;
            }
            Map<String, Object> mapY = m0.y(map);
            if (a2.O()) {
                a2.i("LiveAndroidIdEncryptInterceptor", "encryptAndroidId oldParams = " + map);
                a2.i("LiveAndroidIdEncryptInterceptor", "encryptAndroidId keySets = " + getAllKeySets());
            }
            Iterator<T> it = getAllKeySets().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                if (mapY.containsKey(str)) {
                    Object obj = mapY.get(str);
                    if (obj instanceof String) {
                        CharSequence charSequence = (CharSequence) obj;
                        if (o.contains$default(charSequence, (CharSequence) LiveAndroidIdEncryptInterceptor.f111454d, false, 2, (Object) null) || o.contains$default(charSequence, (CharSequence) LiveAndroidIdEncryptInterceptor.f111455e, false, 2, (Object) null)) {
                            mapY.put(str, SystemUtils.K2());
                        }
                    }
                }
            }
            if (a2.O()) {
                a2.i("LiveAndroidIdEncryptInterceptor", "encryptAndroidId newParams = " + mapY);
            }
            request.f110762e = mapY;
            Header[] headerArr = request.f110761d;
            if (headerArr != null) {
                int length = headerArr.length;
                for (i11 = 0; i11 < length; i11++) {
                    Header header = headerArr[i11];
                    if (getAllKeySets().contains(header.getName())) {
                        headerArr[i11] = new BasicHeader(header.getName(), SystemUtils.K2());
                    }
                }
            }
        }

        private final Set<String> getAllKeySets() {
            return (Set) LiveAndroidIdEncryptInterceptor.allKeySets$delegate.getValue();
        }

        @Nullable
        public final String checkFinalAndroidId(@Nullable Object value) {
            if (value == null) {
                return (String) value;
            }
            return (o.contains$default((CharSequence) value.toString(), (CharSequence) LiveAndroidIdEncryptInterceptor.f111454d, false, 2, (Object) null) || o.contains$default((CharSequence) value.toString(), (CharSequence) LiveAndroidIdEncryptInterceptor.f111455e, false, 2, (Object) null)) ? SystemUtils.K2() : value.toString();
        }

        public final boolean checkUrlWasHit(@Nullable String url) {
            if (url == null || url.length() == 0) {
                return false;
            }
            if (a2.O()) {
                a2.i("LiveAndroidIdEncryptInterceptor", "checkUrlWasHit url = " + url);
            }
            return kl.c.b(url) || kl.c.d(url, false);
        }

        public final void resolveFromOtherInterceptor(@Nullable com.kugou.fanxing.allinone.base.net.core.b request) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (a2.O()) {
                a2.i("LiveAndroidIdEncryptInterceptor", "resolveFromInterceptorOutside");
            }
            if (checkUrlWasHit(request != null ? request.f110758a : null)) {
                encryptAndroidId(request);
            }
            if (a2.O()) {
                a2.i("LiveAndroidIdEncryptInterceptor", "resolveFromInterceptorOutside cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }

        private Companion() {
        }

        public final void resolveFromOtherInterceptor(@NotNull String url, @Nullable Map<String, Object> params) {
            kotlin.jvm.internal.k.g(url, "url");
            if (params == null || params.isEmpty() || !checkUrlWasHit(url)) {
                return;
            }
            for (String str : getAllKeySets()) {
                if (params.containsKey(str)) {
                    Object obj = params.get(str);
                    if (o.contains$default((CharSequence) String.valueOf(obj), (CharSequence) LiveAndroidIdEncryptInterceptor.f111454d, false, 2, (Object) null) || o.contains$default((CharSequence) String.valueOf(obj), (CharSequence) LiveAndroidIdEncryptInterceptor.f111455e, false, 2, (Object) null)) {
                        String strK2 = SystemUtils.K2();
                        kotlin.jvm.internal.k.e(strK2, "null cannot be cast to non-null type java.lang.Object");
                        params.put(str, strK2);
                    }
                }
            }
        }

        public final void resolveFromOtherInterceptor(@NotNull String url, @Nullable JSONObject params) throws JSONException {
            kotlin.jvm.internal.k.g(url, "url");
            if (params == null || !checkUrlWasHit(url)) {
                return;
            }
            for (String str : getAllKeySets()) {
                Object objOpt = params.opt(str);
                if (objOpt != null && (objOpt instanceof String)) {
                    CharSequence charSequence = (CharSequence) objOpt;
                    if (o.contains$default(charSequence, (CharSequence) LiveAndroidIdEncryptInterceptor.f111454d, false, 2, (Object) null) || o.contains$default(charSequence, (CharSequence) LiveAndroidIdEncryptInterceptor.f111455e, false, 2, (Object) null)) {
                        params.put(str, SystemUtils.K2());
                    }
                }
            }
        }
    }

    static {
        String strX = CommonSettingPrefs.Q0().X(KGCommonApplication.getContext());
        if (strX == null) {
            strX = "";
        }
        f111454d = strX;
        String strA2 = CommonSettingPrefs.Q0().a2();
        f111455e = strA2 != null ? strA2 : "";
        allKeySets$delegate = LazyKt.lazy(new Function0() { // from class: com.kugou.fanxing.core.common.http.interceptor.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LiveAndroidIdEncryptInterceptor.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set d() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(f111452b);
        linkedHashSet.addAll(f111453c);
        return linkedHashSet;
    }

    @Override // com.kugou.fanxing.allinone.base.net.service.interceptor.a, com.kugou.fanxing.allinone.base.net.service.interceptor.IInterceptor
    public void b(@NotNull IInterceptor.INextInterceptor nextInterceptor, @NotNull com.kugou.fanxing.allinone.base.net.service.b<?> session) {
        kotlin.jvm.internal.k.g(nextInterceptor, "nextInterceptor");
        kotlin.jvm.internal.k.g(session, "session");
        com.kugou.fanxing.allinone.base.net.core.b bVarD = session.d();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Companion companion = INSTANCE;
        boolean zCheckUrlWasHit = companion.checkUrlWasHit(bVarD != null ? bVarD.f110758a : null);
        if (zCheckUrlWasHit) {
            companion.encryptAndroidId(bVarD);
        }
        if (a2.O()) {
            a2.i("LiveAndroidIdEncryptInterceptor", "cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis) + " and wasHit = " + zCheckUrlWasHit);
        }
        super.b(nextInterceptor, session);
    }
}
