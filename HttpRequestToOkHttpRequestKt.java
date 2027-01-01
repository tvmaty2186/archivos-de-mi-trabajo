package com.unity3d.services.core.network.mapper;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.core.network.model.HttpRequest;
import defpackage.abc;
import defpackage.cg6;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\t¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\r*\u00020\t¢\u0006\u0004\b\u0010\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", TtmlNode.TAG_BODY, "Ltu8;", "generateOkHttpBody", "(Ljava/lang/Object;)Ltu8;", "", "mediaType", "generateOkHttpProtobufBody", "(Ljava/lang/Object;Ljava/lang/String;)Ltu8;", "Lcom/unity3d/services/core/network/model/HttpRequest;", "Lzh4;", "generateOkHttpHeaders", "(Lcom/unity3d/services/core/network/model/HttpRequest;)Lzh4;", "Lou8;", "toOkHttpRequest", "(Lcom/unity3d/services/core/network/model/HttpRequest;)Lou8;", "toOkHttpProtoRequest", "PROTOBUF_MEDIA_TYPE", "Ljava/lang/String;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestToOkHttpRequestKt {

    @NotNull
    private static final String PROTOBUF_MEDIA_TYPE = "application/x-protobuf";

    private static final tu8 generateOkHttpBody(Object obj) {
        cg6 cg6VarE = null;
        if (obj instanceof byte[]) {
            Pattern pattern = cg6.e;
            try {
                cg6VarE = xz8.E("text/plain;charset=utf-8");
            } catch (IllegalArgumentException unused) {
            }
            tu8 tu8VarCreate = tu8.create(cg6VarE, (byte[]) obj);
            tu8VarCreate.getClass();
            return tu8VarCreate;
        }
        if (obj instanceof String) {
            Pattern pattern2 = cg6.e;
            try {
                cg6VarE = xz8.E("text/plain;charset=utf-8");
            } catch (IllegalArgumentException unused2) {
            }
            tu8 tu8VarCreate2 = tu8.create(cg6VarE, (String) obj);
            tu8VarCreate2.getClass();
            return tu8VarCreate2;
        }
        Pattern pattern3 = cg6.e;
        try {
            cg6VarE = xz8.E("text/plain;charset=utf-8");
        } catch (IllegalArgumentException unused3) {
        }
        tu8 tu8VarCreate3 = tu8.create(cg6VarE, "");
        tu8VarCreate3.getClass();
        return tu8VarCreate3;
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

    private static final tu8 generateOkHttpProtobufBody(Object obj, String str) {
        if (obj instanceof byte[]) {
            Pattern pattern = cg6.e;
            tu8 tu8VarCreate = tu8.create(xz8.I(str), (byte[]) obj);
            tu8VarCreate.getClass();
            return tu8VarCreate;
        }
        if (obj instanceof String) {
            Pattern pattern2 = cg6.e;
            tu8 tu8VarCreate2 = tu8.create(xz8.I(str), (String) obj);
            tu8VarCreate2.getClass();
            return tu8VarCreate2;
        }
        Pattern pattern3 = cg6.e;
        tu8 tu8VarCreate3 = tu8.create(xz8.I(str), "");
        tu8VarCreate3.getClass();
        return tu8VarCreate3;
    }

    public static /* synthetic */ tu8 generateOkHttpProtobufBody$default(Object obj, String str, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            str = "application/x-protobuf";
        }
        return generateOkHttpProtobufBody(obj, str);
    }

    @NotNull
    public static final ou8 toOkHttpProtoRequest(@NotNull HttpRequest httpRequest) {
        tu8 tu8VarGenerateOkHttpProtobufBody;
        httpRequest.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h(StringsKt.b0(StringsKt.y0(httpRequest.getBaseURL(), '/') + '/' + StringsKt.y0(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        if (body != null) {
            String contentType = httpRequest.getContentType();
            if (contentType == null) {
                contentType = "application/x-protobuf";
            }
            tu8VarGenerateOkHttpProtobufBody = generateOkHttpProtobufBody(body, contentType);
        } else {
            tu8VarGenerateOkHttpProtobufBody = null;
        }
        mu8Var.f(tu8VarGenerateOkHttpProtobufBody, string);
        zh4 zh4VarGenerateOkHttpHeaders = generateOkHttpHeaders(httpRequest);
        zh4VarGenerateOkHttpHeaders.getClass();
        mu8Var.c = zh4VarGenerateOkHttpHeaders.i();
        return mu8Var.b();
    }

    @NotNull
    public static final ou8 toOkHttpRequest(@NotNull HttpRequest httpRequest) {
        httpRequest.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h(StringsKt.b0(StringsKt.y0(httpRequest.getBaseURL(), '/') + '/' + StringsKt.y0(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        mu8Var.f(body != null ? generateOkHttpBody(body) : null, string);
        zh4 zh4VarGenerateOkHttpHeaders = generateOkHttpHeaders(httpRequest);
        zh4VarGenerateOkHttpHeaders.getClass();
        mu8Var.c = zh4VarGenerateOkHttpHeaders.i();
        return mu8Var.b();
    }
}
