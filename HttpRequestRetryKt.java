package io.ktor.client.plugins;

import defpackage.c81;
import defpackage.cz5;
import defpackage.ema;
import defpackage.fz5;
import defpackage.mm4;
import defpackage.nm4;
import defpackage.rq;
import defpackage.u44;
import defpackage.wq8;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpRequestRetryKt {
    public static final cz5 a;
    public static final EventDefinition b;
    public static final ClientPlugin c;
    public static final AttributeKey d;
    public static final AttributeKey e;
    public static final AttributeKey f;
    public static final AttributeKey g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AttributeKey f3284h;

    static {
        ema emaVarC;
        ema emaVarE;
        ema emaVarE2;
        ema emaVarE3;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.HttpRequestRetry");
        cz5VarB.getClass();
        a = cz5VarB;
        b = new EventDefinition();
        c = CreatePluginUtilsKt.a("RetryFeature", HttpRequestRetryKt$HttpRequestRetry$1.INSTANCE, new a(7));
        c81 c81VarA = wq8.a(Integer.class);
        ema emaVarE4 = null;
        try {
            emaVarC = wq8.c(cls2);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        d = new AttributeKey("MaxRetriesPerRequestAttributeKey", new TypeInfo(c81VarA, emaVarC));
        c81 c81VarA2 = wq8.a(u44.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            emaVarE = wq8.e(u44.class, companion.invariant(wq8.c(HttpRetryShouldRetryContext.class)), companion.invariant(wq8.c(HttpRequest.class)), companion.invariant(wq8.c(HttpResponse.class)), companion.invariant(wq8.c(cls)));
        } catch (Throwable unused2) {
            emaVarE = null;
        }
        e = new AttributeKey("ShouldRetryPerRequestAttributeKey", new TypeInfo(c81VarA2, emaVarE));
        c81 c81VarA3 = wq8.a(u44.class);
        try {
            KTypeProjection.Companion companion2 = KTypeProjection.INSTANCE;
            emaVarE2 = wq8.e(u44.class, companion2.invariant(wq8.c(HttpRetryShouldRetryContext.class)), companion2.invariant(wq8.c(HttpRequestBuilder.class)), companion2.invariant(wq8.c(Throwable.class)), companion2.invariant(wq8.c(cls)));
        } catch (Throwable unused3) {
            emaVarE2 = null;
        }
        f = new AttributeKey("ShouldRetryOnExceptionPerRequestAttributeKey", new TypeInfo(c81VarA3, emaVarE2));
        c81 c81VarA4 = wq8.a(Function2.class);
        try {
            KTypeProjection.Companion companion3 = KTypeProjection.INSTANCE;
            emaVarE3 = wq8.e(Function2.class, companion3.invariant(wq8.c(HttpRetryModifyRequestContext.class)), companion3.invariant(wq8.c(HttpRequestBuilder.class)), companion3.invariant(wq8.c(Unit.class)));
        } catch (Throwable unused4) {
            emaVarE3 = null;
        }
        g = new AttributeKey("ModifyRequestPerRequestAttributeKey", new TypeInfo(c81VarA4, emaVarE3));
        c81 c81VarA5 = wq8.a(Function2.class);
        try {
            KTypeProjection.Companion companion4 = KTypeProjection.INSTANCE;
            emaVarE4 = wq8.e(Function2.class, companion4.invariant(wq8.c(HttpRetryDelayContext.class)), companion4.invariant(wq8.c(cls2)), companion4.invariant(wq8.c(Long.TYPE)));
        } catch (Throwable unused5) {
        }
        f3284h = new AttributeKey("RetryDelayPerRequestAttributeKey", new TypeInfo(c81VarA5, emaVarE4));
    }

    public static final void a(HttpRequestBuilder httpRequestBuilder, Function1 function1) {
        HttpRequestRetryConfig httpRequestRetryConfig = new HttpRequestRetryConfig();
        function1.invoke(httpRequestRetryConfig);
        Attributes attributes = httpRequestBuilder.f;
        rq rqVar = httpRequestRetryConfig.a;
        if (rqVar == null) {
            Intrinsics.h("shouldRetry");
            throw null;
        }
        attributes.a(e, rqVar);
        mm4 mm4Var = httpRequestRetryConfig.b;
        if (mm4Var == null) {
            Intrinsics.h("shouldRetryOnException");
            throw null;
        }
        attributes.a(f, mm4Var);
        nm4 nm4Var = httpRequestRetryConfig.c;
        if (nm4Var == null) {
            Intrinsics.h("delayMillis");
            throw null;
        }
        attributes.a(f3284h, nm4Var);
        attributes.a(d, Integer.valueOf(httpRequestRetryConfig.f));
        attributes.a(g, httpRequestRetryConfig.e);
    }
}
