package com.unity3d.ads.network.mapper;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.network.model.HttpBody;
import com.unity3d.ads.network.model.HttpRequest;
import defpackage.abc;
import defpackage.cg6;
import defpackage.l2c;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.tu8;
import defpackage.xz8;
import defpackage.zh4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/unity3d/ads/network/model/HttpBody;", TtmlNode.TAG_BODY, "Ltu8;", "generateOkHttpBody", "(Lcom/unity3d/ads/network/model/HttpBody;)Ltu8;", "Lcom/unity3d/ads/network/model/HttpRequest;", "Lzh4;", "generateOkHttpHeaders", "(Lcom/unity3d/ads/network/model/HttpRequest;)Lzh4;", "Lou8;", "toOkHttpRequest", "(Lcom/unity3d/ads/network/model/HttpRequest;)Lou8;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestToOkHttpRequestKt {
    private static final tu8 generateOkHttpBody(HttpBody httpBody) {
        cg6 cg6VarE = null;
        if (httpBody instanceof HttpBody.StringBody) {
            Pattern pattern = cg6.e;
            try {
                cg6VarE = xz8.E("text/plain;charset=utf-8");
            } catch (IllegalArgumentException unused) {
            }
            return tu8.create(cg6VarE, ((HttpBody.StringBody) httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.ByteArrayBody) {
            Pattern pattern2 = cg6.e;
            try {
                cg6VarE = xz8.E("text/plain;charset=utf-8");
            } catch (IllegalArgumentException unused2) {
            }
            return tu8.create(cg6VarE, ((HttpBody.ByteArrayBody) httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.EmptyBody) {
            return null;
        }
        l2c.g();
        return null;
    }

    private static final zh4 generateOkHttpHeaders(HttpRequest httpRequest) {
        ArrayList arrayList = new ArrayList(20);
        for (Map.Entry<String, List<String>> entry : httpRequest.getHeaders().entrySet()) {
            String key = entry.getKey();
            String strU = CollectionsKt.U(entry.getValue(), ",", null, null, null, 62);
            key.getClass();
            abc.p(key);
            abc.s(strU, key);
            arrayList.add(key);
            arrayList.add(StringsKt.x0(strU).toString());
        }
        return new zh4((String[]) arrayList.toArray(new String[0]));
    }

    @NotNull
    public static final ou8 toOkHttpRequest(@NotNull HttpRequest httpRequest) {
        httpRequest.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h(StringsKt.b0(StringsKt.y0(httpRequest.getBaseURL(), '/') + '/' + StringsKt.y0(httpRequest.getPath(), '/'), "/"));
        mu8Var.f(generateOkHttpBody(httpRequest.getBody()), httpRequest.getMethod().toString());
        zh4 zh4VarGenerateOkHttpHeaders = generateOkHttpHeaders(httpRequest);
        zh4VarGenerateOkHttpHeaders.getClass();
        mu8Var.c = zh4VarGenerateOkHttpHeaders.i();
        return mu8Var.b();
    }
}
