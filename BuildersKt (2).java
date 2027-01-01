package io.ktor.client.plugins.sse;

import defpackage.c81;
import defpackage.d33;
import defpackage.ema;
import defpackage.wq8;
import defpackage.xq8;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BuildersKt {
    public static final AttributeKey a;
    public static final AttributeKey b;
    public static final AttributeKey c;
    public static final AttributeKey d;
    public static final AttributeKey e;

    static {
        ema emaVarC;
        ema emaVarC2;
        ema emaVarC3;
        ema emaVarC4;
        Class cls = Boolean.TYPE;
        c81 c81VarA = wq8.a(Boolean.class);
        ema emaVarE = null;
        try {
            emaVarC = wq8.c(cls);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        a = new AttributeKey("SSERequestFlag", new TypeInfo(c81VarA, emaVarC));
        c81 c81VarA2 = wq8.a(d33.class);
        try {
            emaVarC2 = wq8.c(d33.class);
        } catch (Throwable unused2) {
            emaVarC2 = null;
        }
        b = new AttributeKey("SSEReconnectionTime", new TypeInfo(c81VarA2, emaVarC2));
        c81 c81VarA3 = wq8.a(Boolean.class);
        try {
            emaVarC3 = wq8.c(cls);
        } catch (Throwable unused3) {
            emaVarC3 = null;
        }
        c = new AttributeKey("SSEShowCommentEvents", new TypeInfo(c81VarA3, emaVarC3));
        c81 c81VarA4 = wq8.a(Boolean.class);
        try {
            emaVarC4 = wq8.c(cls);
        } catch (Throwable unused4) {
            emaVarC4 = null;
        }
        d = new AttributeKey("SSEShowRetryEvents", new TypeInfo(c81VarA4, emaVarC4));
        c81 c81VarA5 = wq8.a(Function2.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            KTypeProjection kTypeProjectionInvariant = companion.invariant(wq8.c(TypeInfo.class));
            KTypeProjection kTypeProjectionInvariant2 = companion.invariant(wq8.c(String.class));
            xq8 xq8Var = wq8.a;
            c81 c81VarA6 = wq8.a(Object.class);
            List list = Collections.EMPTY_LIST;
            xq8Var.getClass();
            emaVarE = wq8.e(Function2.class, kTypeProjectionInvariant, kTypeProjectionInvariant2, companion.invariant(new ema(c81VarA6, list, true)));
        } catch (Throwable unused5) {
        }
        e = new AttributeKey("SSEDeserializer", new TypeInfo(c81VarA5, emaVarE));
    }

    public static final SSEClientException a(HttpResponse httpResponse, Throwable th) {
        if (th instanceof SSEClientException) {
            SSEClientException sSEClientException = (SSEClientException) th;
            if (sSEClientException.getResponse() != null) {
                return sSEClientException;
            }
        }
        return new SSEClientException(httpResponse, th, th.getMessage());
    }
}
