package com.bytedance.android.live.network.impl.interceptor;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.config.LIVE_SAAS_FULL_FUSE_REQUEST_ENABLE;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.heytap.mcssdk.constant.b;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes17.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002&'B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0014\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\"H\u0002J\u000e\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00160\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/live/network/impl/interceptor/FuseRequestAdaptorInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "()V", "FORBIDDEN_REPLACEMENT_OPENAPI_V2", "Lcom/bytedance/android/live/core/setting/SettingKey;", "", "", "FORBIDDEN_REPLACEMENT_OPENAPI_V2_DEFAULT", "PATH_PREFIX_REPLACE_RULE", "Lkotlin/Triple;", "Lcom/bytedance/android/live/network/impl/interceptor/FuseRequestAdaptorInterceptor$MatchRule;", "PATH_PREFIX_REPLACE_RULE_LIST", "Lcom/bytedance/android/live/network/impl/interceptor/FuseRequestAdaptorInterceptor$PathPrefixReplaceRule;", "REQUEST_HOST_REPLACE_RULE_LIST", "REQUEST_HOST_REPLACE_RULE_LIST_DEFAULT", "REQUEST_HOST_REPLACE_RULE_SKIP_LIST", "TAG", "WEBCAST_OPENAPI_PATH", "WEBCAST_OPENAPI_V2_PATH", "WEBCAST_PATH", "requestPathToOpenapiWhiteList", "requestRemovePbHeader", "Lkotlin/Pair;", "aggressiveMappingPath", "path", "aggressiveMappingPathRemovePbHeader", "", "canRewriteUrlHost", "uriPath", "intercept", "Lcom/bytedance/retrofit2/SsResponse;", "chain", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "removePbHeader", "Lcom/bytedance/retrofit2/client/Request;", "request", "rewriteUrlHost", "url", "MatchRule", "PathPrefixReplaceRule", "infrastructure_saasRelease"}, k = 1, mv = {1, 4, 3})
public final class FuseRequestAdaptorInterceptor implements Interceptor {
    private static final SettingKey<List<String>> FORBIDDEN_REPLACEMENT_OPENAPI_V2;
    private static final List<String> FORBIDDEN_REPLACEMENT_OPENAPI_V2_DEFAULT;

    @NotNull
    public static final FuseRequestAdaptorInterceptor INSTANCE = new FuseRequestAdaptorInterceptor();
    private static final List<Triple<String, String, MatchRule>> PATH_PREFIX_REPLACE_RULE;
    private static final SettingKey<List<PathPrefixReplaceRule>> PATH_PREFIX_REPLACE_RULE_LIST;
    private static final SettingKey<List<String>> REQUEST_HOST_REPLACE_RULE_LIST;
    private static final List<String> REQUEST_HOST_REPLACE_RULE_LIST_DEFAULT;
    private static final SettingKey<List<String>> REQUEST_HOST_REPLACE_RULE_SKIP_LIST;

    @NotNull
    public static final String TAG = "aggressive_fuse";
    private static final String WEBCAST_OPENAPI_PATH = "/webcast/openapi/";
    private static final String WEBCAST_OPENAPI_V2_PATH = "/webcast/openapi/v2/";
    private static final String WEBCAST_PATH = "/webcast/";
    private static final List<String> requestPathToOpenapiWhiteList;
    private static final List<Pair<String, MatchRule>> requestRemovePbHeader;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/network/impl/interceptor/FuseRequestAdaptorInterceptor$MatchRule;", "", "(Ljava/lang/String;I)V", "PREFIX", "FULL", "infrastructure_saasRelease"}, k = 1, mv = {1, 4, 3})
    private enum MatchRule {
        PREFIX,
        FULL
    }

    static {
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("/linkmic/battle/end_punish/");
        FORBIDDEN_REPLACEMENT_OPENAPI_V2_DEFAULT = listListOf;
        FORBIDDEN_REPLACEMENT_OPENAPI_V2 = new SettingKey<>("live_radical_request_block_list", "", listListOf, listListOf);
        PATH_PREFIX_REPLACE_RULE_LIST = new SettingKey<>("live_path_prefix_replace_rule_list", new TypeToken<List<? extends PathPrefixReplaceRule>>() { // from class: com.bytedance.android.live.network.impl.interceptor.FuseRequestAdaptorInterceptor$PATH_PREFIX_REPLACE_RULE_LIST$1
        }.getType(), (Object) null);
        List<String> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/webcast/ranklist/audience/", "/webcast/content_open/feed/"});
        REQUEST_HOST_REPLACE_RULE_LIST_DEFAULT = listListOf2;
        REQUEST_HOST_REPLACE_RULE_LIST = new SettingKey<>("live_request_host_replace_rule_list", "直播完全同构 saas 域名强制映射", listListOf2, listListOf2);
        REQUEST_HOST_REPLACE_RULE_SKIP_LIST = new SettingKey<>("live_request_host_replace_rule_skip_list", new TypeToken<List<? extends String>>() { // from class: com.bytedance.android.live.network.impl.interceptor.FuseRequestAdaptorInterceptor$REQUEST_HOST_REPLACE_RULE_SKIP_LIST$1
        }.getType(), (Object) null);
        MatchRule matchRule = MatchRule.FULL;
        MatchRule matchRule2 = MatchRule.PREFIX;
        PATH_PREFIX_REPLACE_RULE = CollectionsKt__CollectionsKt.listOf((Object[]) new Triple[]{new Triple("/webcast/openapi/feed/", "/webcast/content_open/feed/", matchRule), new Triple("/webcast/openapi/room/enter/", "/webcast/room/enter/", matchRule), new Triple("/webcast/openapi/user/", "/webcast/user/", matchRule), new Triple("/webcast/openapi/room/in_room_banner/", "/webcast/room/in_room_banner/", matchRule), new Triple("/webcast/openapi/room/short_touch/", "/webcast/room/short_touch/", matchRule), new Triple("/webcast/openapi/coin/touch_entrance/", "/webcast/content_open/coin/touch_entrance/", matchRule), new Triple("/webcast/openapi/lottery/melon/", "/webcast/lottery/melon/", matchRule2), new Triple("/webcast/openapi/show/", "/webcast/show/", matchRule2), new Triple("/webcast/openapi/wallet/info/", "/webcast/wallet/info/", matchRule), new Triple("/webcast/openapi/v2/wallet/info/", "/webcast/wallet/info/", matchRule), new Triple("/webcast/openapi/diamond/", "/webcast/diamond/", matchRule), new Triple("/webcast/openapi/v2/extra/", "/webcast/diamond/extra/", matchRule), new Triple("/webcast/openapi/v2/first_charge/", "/webcast/diamond/first_charge/", matchRule), new Triple("/webcast/openapi/v2/wallet/", "/webcast/wallet_api/", matchRule2), new Triple("/webcast/wallet_api/withdrawal_qualification/", "/webcast/openapi/wallet/withdrawal_qualification/", matchRule)});
        requestRemovePbHeader = CollectionsKt__CollectionsKt.emptyList();
        requestPathToOpenapiWhiteList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/webcast/room/latest_bg/", "/webcast/review/get_latest_ban_record/"});
    }

    private FuseRequestAdaptorInterceptor() {
    }

    @Keep
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/network/impl/interceptor/FuseRequestAdaptorInterceptor$PathPrefixReplaceRule;", "", "fromPath", "", "toPath", "matchRule", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getFromPath", "()Ljava/lang/String;", "getMatchRule", "()I", "getToPath", "component1", "component2", "component3", "copy", "equals", "", "other", TTDownloadField.TT_HASHCODE, "toString", "infrastructure_saasRelease"}, k = 1, mv = {1, 4, 3})
    public static final /* data */ class PathPrefixReplaceRule {

        @SerializedName("from")
        @NotNull
        private final String fromPath;

        @SerializedName(b.f99680p)
        private final int matchRule;

        @SerializedName("to")
        @NotNull
        private final String toPath;

        public static /* synthetic */ PathPrefixReplaceRule copy$default(PathPrefixReplaceRule pathPrefixReplaceRule, String str, String str2, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = pathPrefixReplaceRule.fromPath;
            }
            if ((i12 & 2) != 0) {
                str2 = pathPrefixReplaceRule.toPath;
            }
            if ((i12 & 4) != 0) {
                i11 = pathPrefixReplaceRule.matchRule;
            }
            return pathPrefixReplaceRule.copy(str, str2, i11);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFromPath() {
            return this.fromPath;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getToPath() {
            return this.toPath;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMatchRule() {
            return this.matchRule;
        }

        @NotNull
        public final PathPrefixReplaceRule copy(@NotNull String fromPath, @NotNull String toPath, int matchRule) {
            return new PathPrefixReplaceRule(fromPath, toPath, matchRule);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathPrefixReplaceRule)) {
                return false;
            }
            PathPrefixReplaceRule pathPrefixReplaceRule = (PathPrefixReplaceRule) other;
            return Intrinsics.areEqual(this.fromPath, pathPrefixReplaceRule.fromPath) && Intrinsics.areEqual(this.toPath, pathPrefixReplaceRule.toPath) && this.matchRule == pathPrefixReplaceRule.matchRule;
        }

        public int hashCode() {
            String str = this.fromPath;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.toPath;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.matchRule;
        }

        @NotNull
        public String toString() {
            return "PathPrefixReplaceRule(fromPath=" + this.fromPath + ", toPath=" + this.toPath + ", matchRule=" + this.matchRule + ")";
        }

        public PathPrefixReplaceRule(@NotNull String str, @NotNull String str2, int i11) {
            this.fromPath = str;
            this.toPath = str2;
            this.matchRule = i11;
        }

        @NotNull
        public final String getFromPath() {
            return this.fromPath;
        }

        @NotNull
        public final String getToPath() {
            return this.toPath;
        }

        public final int getMatchRule() {
            return this.matchRule;
        }
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @NotNull
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) {
        boolean z11;
        String url;
        Request request = chain.request();
        String path = request.getPath();
        String strAggressiveMappingPath = aggressiveMappingPath(path);
        List<String> list = requestPathToOpenapiWhiteList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) it.next(), false, 2, (Object) null)) {
                    z11 = true;
                    break;
                }
            }
        } else {
            z11 = false;
            break;
        }
        if (z11) {
            url = StringsKt__StringsJVMKt.replace(request.getUrl(), WEBCAST_PATH, WEBCAST_OPENAPI_PATH, false);
        } else if (!Intrinsics.areEqual(strAggressiveMappingPath, path)) {
            url = StringsKt__StringsJVMKt.replace$default(request.getUrl(), path, strAggressiveMappingPath, false, 4, (Object) null);
        } else {
            url = request.getUrl();
        }
        String strRewriteUrlHost = rewriteUrlHost(url);
        Request requestBuild = Intrinsics.areEqual(strRewriteUrlHost, request.getUrl()) ^ true ? request.newBuilder().url(strRewriteUrlHost).build() : request;
        if (!Intrinsics.areEqual(strRewriteUrlHost, request.getUrl())) {
            ALogger.d(TAG, "intercept: " + requestBuild.getPath() + ", <- " + request.getPath());
        }
        if (aggressiveMappingPathRemovePbHeader(path)) {
            Request requestRemovePbHeader2 = removePbHeader(requestBuild);
            ALogger.d(TAG, "intercept removePbFinalRequest: " + path);
            return chain.proceed(requestRemovePbHeader2);
        }
        return chain.proceed(requestBuild);
    }

    private final Request removePbHeader(Request request) {
        LinkedList linkedList = new LinkedList(request.getHeaders());
        CollectionsKt__MutableCollectionsKt.removeAll((List) linkedList, (Function1) new Function1<Header, Boolean>() { // from class: com.bytedance.android.live.network.impl.interceptor.FuseRequestAdaptorInterceptor.removePbHeader.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Header header) {
                return Boolean.valueOf(invoke2(header));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@NotNull Header header) {
                return Intrinsics.areEqual(header.getName(), "response-format") && Intrinsics.areEqual(header.getValue(), "protobuf");
            }
        });
        return request.newBuilder().headers(linkedList).build();
    }

    private final boolean aggressiveMappingPathRemovePbHeader(String path) {
        Iterator<T> it = requestRemovePbHeader.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            MatchRule matchRule = (MatchRule) pair.component2();
            if (matchRule == MatchRule.PREFIX && StringsKt__StringsJVMKt.startsWith$default(path, str, false, 2, null)) {
                return true;
            }
            if (matchRule == MatchRule.FULL && Intrinsics.areEqual(path, str)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String rewriteUrlHost(@NotNull String url) {
        if (!LIVE_SAAS_FULL_FUSE_REQUEST_ENABLE.INSTANCE.getValue().booleanValue()) {
            return url;
        }
        if (url.length() == 0) {
            return url;
        }
        URI uri = new URI(url);
        String host = uri.getHost();
        IMiddlewareHostNetwork iMiddlewareHostNetwork = (IMiddlewareHostNetwork) ServiceManager.getService(IMiddlewareHostNetwork.class);
        if (TextUtils.equals(host, iMiddlewareHostNetwork != null ? iMiddlewareHostNetwork.getHostDomain() : null) || !canRewriteUrlHost(uri.getPath()) || iMiddlewareHostNetwork == null) {
            return url;
        }
        String hostDomain = iMiddlewareHostNetwork.getHostDomain();
        if (TextUtils.isEmpty(hostDomain) || TextUtils.equals(host, hostDomain)) {
            return url;
        }
        String string = new URI(uri.getScheme(), uri.getUserInfo(), hostDomain, uri.getPort(), uri.getPath(), uri.getQuery(), uri.getFragment()).toString();
        ALogger.d(TAG, "replace host " + host + " -> " + hostDomain);
        return string;
    }

    private final boolean canRewriteUrlHost(String uriPath) {
        List<String> value = REQUEST_HOST_REPLACE_RULE_SKIP_LIST.getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith$default(uriPath, (String) it.next(), false, 2, null)) {
                    return false;
                }
            }
        }
        List<String> value2 = REQUEST_HOST_REPLACE_RULE_LIST.getValue();
        if (value2 != null) {
            Iterator<T> it2 = value2.iterator();
            while (it2.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith$default(uriPath, (String) it2.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public final String aggressiveMappingPath(@NotNull String path) {
        List<PathPrefixReplaceRule> value;
        Iterator<T> it = PATH_PREFIX_REPLACE_RULE.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            String str = (String) triple.component1();
            String str2 = (String) triple.component2();
            MatchRule matchRule = (MatchRule) triple.component3();
            if (matchRule == MatchRule.PREFIX && StringsKt__StringsJVMKt.startsWith$default(path, str, false, 2, null)) {
                return StringsKt__StringsJVMKt.replaceFirst$default(path, str, str2, false, 4, (Object) null);
            }
            if (matchRule == MatchRule.FULL && Intrinsics.areEqual(path, str)) {
                return str2;
            }
        }
        if (LIVE_SAAS_FULL_FUSE_REQUEST_ENABLE.INSTANCE.getValue().booleanValue() && (value = PATH_PREFIX_REPLACE_RULE_LIST.getValue()) != null) {
            for (PathPrefixReplaceRule pathPrefixReplaceRule : value) {
                String fromPath = pathPrefixReplaceRule.getFromPath();
                String toPath = pathPrefixReplaceRule.getToPath();
                int matchRule2 = pathPrefixReplaceRule.getMatchRule();
                if (matchRule2 == MatchRule.PREFIX.ordinal() && StringsKt__StringsJVMKt.startsWith$default(path, fromPath, false, 2, null)) {
                    return StringsKt__StringsJVMKt.replaceFirst$default(path, fromPath, toPath, false, 4, (Object) null);
                }
                if (matchRule2 == MatchRule.FULL.ordinal() && Intrinsics.areEqual(path, fromPath)) {
                    return toPath;
                }
            }
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) path, WEBCAST_OPENAPI_V2_PATH, 0, false, 6, (Object) null);
        boolean z11 = true;
        boolean z12 = iIndexOf$default >= 0 && 2 >= iIndexOf$default;
        List<String> value2 = FORBIDDEN_REPLACEMENT_OPENAPI_V2.getValue();
        if (!(value2 instanceof Collection) || !value2.isEmpty()) {
            Iterator<T> it2 = value2.iterator();
            do {
                if (!it2.hasNext()) {
                    z11 = false;
                    break;
                }
            } while (!StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) it2.next(), false, 2, (Object) null));
        } else {
            z11 = false;
            break;
        }
        if (z12 && z11) {
            ALogger.d(TAG, "intercept: " + path + " will not be mapped, by setting");
        }
        return (!z12 || z11) ? path : StringsKt__StringsJVMKt.replace(path, WEBCAST_OPENAPI_V2_PATH, WEBCAST_PATH, false);
    }
}
