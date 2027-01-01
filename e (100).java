package com.moloco.sdk.internal.services.init;

import android.net.Uri;
import android.os.Build;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.c5;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.services.a0;
import com.moloco.sdk.internal.services.n;
import com.moloco.sdk.internal.services.o;
import com.moloco.sdk.internal.services.q;
import com.moloco.sdk.internal.services.r;
import com.moloco.sdk.internal.services.s;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.tapjoy.TJAdUnitConstants;
import defpackage.c81;
import defpackage.ema;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.wq8;
import defpackage.ws1;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLParserKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements d {
    public final q a;
    public final s b;
    public final com.moloco.sdk.internal.services.usertracker.b c;
    public final HttpClient d;
    public final n e;
    public final Uri f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitApiImpl", f = "InitApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {70, 172, 114}, m = "invoke", n = {"this", "appKey", "mediationInfo", "metricsRecorder", "httpRequestTimerEvent", "deviceInfo", "appInfo", "this", "metricsRecorder", "httpRequestTimerEvent", "this", "metricsRecorder", "httpRequestTimerEvent"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public final class a extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public Object g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public /* synthetic */ Object f1702h;
        public int j;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f1702h = obj;
            this.j |= Integer.MIN_VALUE;
            return e.this.a(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitApiImpl$invoke$2", f = "InitApi.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super c5>, Object> {
        public int a;
        public final /* synthetic */ HttpResponse b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HttpResponse httpResponse, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = httpResponse;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super c5> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ema emaVarC;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitApi", "Successful Init", null, false, 12, null);
                HttpClientCall a = this.b.getA();
                c81 c81VarA = wq8.a(byte[].class);
                try {
                    emaVarC = wq8.c(byte[].class);
                } catch (Throwable unused) {
                    emaVarC = null;
                }
                TypeInfo typeInfo = new TypeInfo(c81VarA, emaVarC);
                this.a = 1;
                obj = a.a(typeInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            if (obj != null) {
                return c5.n((byte[]) obj);
            }
            j2b.o("null cannot be cast to non-null type kotlin.ByteArray");
            return null;
        }
    }

    public e(q qVar, s sVar, com.moloco.sdk.internal.services.usertracker.b bVar, HttpClient httpClient, n nVar) {
        qVar.getClass();
        sVar.getClass();
        bVar.getClass();
        httpClient.getClass();
        nVar.getClass();
        this.a = qVar;
        this.b = sVar;
        this.c = bVar;
        this.d = httpClient;
        this.e = nVar;
        this.f = Uri.parse(BuildConfig.MOLOCO_ENDPOINT_INIT_CONFIG);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0120 A[Catch: Exception -> 0x012f, TRY_ENTER, TryCatch #1 {Exception -> 0x012f, blocks: (B:35:0x00d3, B:38:0x0120, B:44:0x013f, B:47:0x0171, B:41:0x0132, B:43:0x013a, B:78:0x0298, B:79:0x029d), top: B:100:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0132 A[Catch: Exception -> 0x012f, TryCatch #1 {Exception -> 0x012f, blocks: (B:35:0x00d3, B:38:0x0120, B:44:0x013f, B:47:0x0171, B:41:0x0132, B:43:0x013a, B:78:0x0298, B:79:0x029d), top: B:100:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x013a A[Catch: Exception -> 0x012f, TryCatch #1 {Exception -> 0x012f, blocks: (B:35:0x00d3, B:38:0x0120, B:44:0x013f, B:47:0x0171, B:41:0x0132, B:43:0x013a, B:78:0x0298, B:79:0x029d), top: B:100:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x016f  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b9 A[Catch: Exception -> 0x01f7, TRY_LEAVE, TryCatch #5 {Exception -> 0x01f7, blocks: (B:51:0x01a6, B:53:0x01b9, B:67:0x01f9, B:69:0x0201, B:72:0x024b), top: B:107:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f9 A[Catch: Exception -> 0x01f7, TRY_ENTER, TryCatch #5 {Exception -> 0x01f7, blocks: (B:51:0x01a6, B:53:0x01b9, B:67:0x01f9, B:69:0x0201, B:72:0x024b), top: B:107:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0201 A[Catch: Exception -> 0x01f7, TRY_LEAVE, TryCatch #5 {Exception -> 0x01f7, blocks: (B:51:0x01a6, B:53:0x01b9, B:67:0x01f9, B:69:0x0201, B:72:0x024b), top: B:107:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x024b A[Catch: Exception -> 0x01f7, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01f7, blocks: (B:51:0x01a6, B:53:0x01b9, B:67:0x01f9, B:69:0x0201, B:72:0x024b), top: B:107:0x01a6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0298 A[Catch: Exception -> 0x012f, TRY_ENTER, TryCatch #1 {Exception -> 0x012f, blocks: (B:35:0x00d3, B:38:0x0120, B:44:0x013f, B:47:0x0171, B:41:0x0132, B:43:0x013a, B:78:0x0298, B:79:0x029d), top: B:100:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object a(String str, MediationInfo mediationInfo, com.moloco.sdk.acm.recorder.b bVar, ContinuationImpl continuationImpl) throws Throwable {
        a aVar;
        Exception exc;
        com.moloco.sdk.acm.i iVar;
        r rVarA;
        String str2;
        a0 a0Var;
        MediationInfo mediationInfo2;
        Object obj;
        Uri.Builder builderAppendQueryParameter;
        c0 c0VarA;
        String str3;
        e eVar;
        com.moloco.sdk.acm.i iVar2;
        Object obj2;
        HttpResponse httpResponse;
        HttpStatusCode a2;
        com.moloco.sdk.acm.recorder.c cVar;
        e eVar2;
        Object obj3;
        com.moloco.sdk.internal.services.init.b bVar2;
        Object obj4;
        e eVar3 = this;
        Object obj5 = "SDK Init failed with status code: ";
        if (continuationImpl instanceof a) {
            aVar = (a) continuationImpl;
            int i2 = aVar.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.j = i2 - Integer.MIN_VALUE;
            } else {
                aVar = eVar3.new a(continuationImpl);
            }
        } else {
            aVar = eVar3.new a(continuationImpl);
        }
        Object objB = aVar.f1702h;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.j;
        if (i3 == 0) {
            kotlin.b.b(objB);
            com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar;
            com.moloco.sdk.acm.i iVarC = cVar2.c(com.moloco.sdk.internal.client_metrics_data.e.SDKInitHttpRequest.c());
            try {
                a0 a0VarA = eVar3.a.a();
                rVarA = eVar3.b.a();
                com.moloco.sdk.internal.services.usertracker.b bVar3 = eVar3.c;
                aVar.a = eVar3;
                str2 = str;
                aVar.b = str2;
                aVar.c = mediationInfo;
                aVar.d = cVar2;
                aVar.e = iVarC;
                aVar.f = a0VarA;
                aVar.g = rVarA;
                aVar.j = 1;
                Object objA = bVar3.a(aVar);
                if (objA != coroutine_suspended) {
                    a0Var = a0VarA;
                    objB = objA;
                    iVar = iVarC;
                    mediationInfo2 = mediationInfo;
                    obj = cVar2;
                    String str4 = (String) objB;
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitApi", "Requesting Init with appKey: " + str2 + ", mref: " + str4 + ", url: " + eVar3.f, false, 4, null);
                    builderAppendQueryParameter = eVar3.f.buildUpon().appendQueryParameter("app_key", str2).appendQueryParameter("rid", str4);
                    c0VarA = ((o) eVar3.e).a();
                    if (c0VarA instanceof com.moloco.sdk.internal.services.l) {
                        builderAppendQueryParameter.appendQueryParameter("ifa", ((com.moloco.sdk.internal.services.l) c0VarA).a);
                        builderAppendQueryParameter.appendQueryParameter("dnt", TJAdUnitConstants.String.FALSE);
                    } else {
                        if (c0VarA.equals(com.moloco.sdk.internal.services.m.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        builderAppendQueryParameter.appendQueryParameter("dnt", "true");
                    }
                    HttpClient httpClient = eVar3.d;
                    String string = builderAppendQueryParameter.build().toString();
                    string.getClass();
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    AttributeKey attributeKey = HttpRequestKt.a;
                    URLParserKt.b(httpRequestBuilder.a, string);
                    HeadersBuilder headersBuilder = httpRequestBuilder.c;
                    headersBuilder.getClass();
                    a0Var.getClass();
                    String str5 = Build.VERSION.RELEASE;
                    com.facebook.appevents.m.l(headersBuilder, mediationInfo2);
                    str3 = rVarA.a;
                    if (Intrinsics.b(str3, "com.example.demo2")) {
                        str3 = "com.trickytribe.penetrator";
                    }
                    headersBuilder.d("X-Moloco-App-Bundle", str3);
                    Unit unit = Unit.a;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.n(httpRequestBuilder, 3000L);
                    HttpMethod.b.getClass();
                    httpRequestBuilder.d(HttpMethod.c);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                    aVar.a = eVar3;
                    aVar.b = obj;
                    aVar.c = iVar;
                    aVar.d = null;
                    aVar.e = null;
                    aVar.f = null;
                    aVar.g = null;
                    aVar.j = 2;
                    objB = httpStatement.b(aVar);
                    if (objB != coroutine_suspended) {
                        eVar = eVar3;
                        iVar2 = iVar;
                        obj2 = obj;
                        httpResponse = (HttpResponse) objB;
                        a2 = httpResponse.getC();
                        HttpStatusCode.c.getClass();
                        if (Intrinsics.b(a2, HttpStatusCode.e)) {
                            if (Intrinsics.b(a2, HttpStatusCode.n)) {
                                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(a2.a));
                                ((com.moloco.sdk.acm.recorder.c) obj2).b(iVar2);
                                MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "http status " + a2 + ": App not found or AppKey is not correct", null, false, 12, null);
                                return new l0(new h(a2.a));
                            }
                            iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                            iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(a2.a));
                            com.moloco.sdk.acm.recorder.c cVar3 = (com.moloco.sdk.acm.recorder.c) obj2;
                            cVar3.b(iVar2);
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "SDK Init failed with status code: " + a2, null, false, 12, null);
                            return new l0(new h(a2.a));
                        }
                        iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "success");
                        cVar = (com.moloco.sdk.acm.recorder.c) obj2;
                        cVar.b(iVar2);
                        pa2 pa2Var = ow2.a;
                        u82 u82Var = u82.b;
                        b bVar4 = new b(httpResponse, null);
                        aVar.a = eVar;
                        aVar.b = cVar;
                        aVar.c = iVar2;
                        aVar.j = 3;
                        objB = ki1.S(u82Var, bVar4, aVar);
                        if (objB != coroutine_suspended) {
                            eVar2 = eVar;
                            obj4 = cVar;
                            return new m0(objB);
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Exception e) {
                exc = e;
                iVar = iVarC;
                obj3 = cVar2;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                iVar2 = (com.moloco.sdk.acm.i) aVar.c;
                Object obj6 = (com.moloco.sdk.acm.recorder.b) aVar.b;
                eVar = (e) aVar.a;
                try {
                    kotlin.b.b(objB);
                    obj2 = obj6;
                    try {
                        httpResponse = (HttpResponse) objB;
                        a2 = httpResponse.getC();
                        HttpStatusCode.c.getClass();
                        try {
                            if (Intrinsics.b(a2, HttpStatusCode.e)) {
                                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "success");
                                cVar = (com.moloco.sdk.acm.recorder.c) obj2;
                                cVar.b(iVar2);
                                pa2 pa2Var2 = ow2.a;
                                u82 u82Var2 = u82.b;
                                b bVar5 = new b(httpResponse, null);
                                aVar.a = eVar;
                                aVar.b = cVar;
                                aVar.c = iVar2;
                                aVar.j = 3;
                                objB = ki1.S(u82Var2, bVar5, aVar);
                                if (objB != coroutine_suspended) {
                                    eVar2 = eVar;
                                    obj4 = cVar;
                                    return new m0(objB);
                                }
                                return coroutine_suspended;
                            }
                            if (Intrinsics.b(a2, HttpStatusCode.n)) {
                                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(a2.a));
                                ((com.moloco.sdk.acm.recorder.c) obj2).b(iVar2);
                                MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "http status " + a2 + ": App not found or AppKey is not correct", null, false, 12, null);
                                return new l0(new h(a2.a));
                            }
                            iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                            iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(a2.a));
                            com.moloco.sdk.acm.recorder.c cVar4 = (com.moloco.sdk.acm.recorder.c) obj2;
                            cVar4.b(iVar2);
                            try {
                                MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "SDK Init failed with status code: " + a2, null, false, 12, null);
                                return new l0(new h(a2.a));
                            } catch (Exception e2) {
                                e = e2;
                                obj5 = cVar4;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        obj5 = obj2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    obj5 = obj6;
                }
            } else {
                if (i3 != 3) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iVar2 = (com.moloco.sdk.acm.i) aVar.c;
                obj5 = (com.moloco.sdk.acm.recorder.b) aVar.b;
                eVar2 = (e) aVar.a;
                try {
                    kotlin.b.b(objB);
                    obj4 = obj5;
                    try {
                        return new m0(objB);
                    } catch (Exception e6) {
                        exc = e6;
                        iVar = iVar2;
                        obj3 = obj4;
                        eVar3 = eVar2;
                    }
                } catch (Exception e7) {
                    e = e7;
                    eVar = eVar2;
                    exc = e;
                    iVar = iVar2;
                    obj3 = obj5;
                    eVar3 = eVar;
                }
            }
            exc = e;
            iVar = iVar2;
            obj3 = obj5;
            eVar3 = eVar;
        } else {
            r rVar = (r) aVar.g;
            a0Var = (a0) aVar.f;
            iVar = (com.moloco.sdk.acm.i) aVar.e;
            Object obj7 = (com.moloco.sdk.acm.recorder.b) aVar.d;
            mediationInfo2 = (MediationInfo) aVar.c;
            str2 = (String) aVar.b;
            e eVar4 = (e) aVar.a;
            try {
                kotlin.b.b(objB);
                rVarA = rVar;
                eVar3 = eVar4;
                obj = obj7;
                try {
                    String str6 = (String) objB;
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitApi", "Requesting Init with appKey: " + str2 + ", mref: " + str6 + ", url: " + eVar3.f, false, 4, null);
                    builderAppendQueryParameter = eVar3.f.buildUpon().appendQueryParameter("app_key", str2).appendQueryParameter("rid", str6);
                    c0VarA = ((o) eVar3.e).a();
                    if (c0VarA instanceof com.moloco.sdk.internal.services.l) {
                        builderAppendQueryParameter.appendQueryParameter("ifa", ((com.moloco.sdk.internal.services.l) c0VarA).a);
                        builderAppendQueryParameter.appendQueryParameter("dnt", TJAdUnitConstants.String.FALSE);
                    } else {
                        if (c0VarA.equals(com.moloco.sdk.internal.services.m.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        builderAppendQueryParameter.appendQueryParameter("dnt", "true");
                    }
                    HttpClient httpClient2 = eVar3.d;
                    String string2 = builderAppendQueryParameter.build().toString();
                    string2.getClass();
                    HttpRequestBuilder httpRequestBuilder2 = new HttpRequestBuilder();
                    AttributeKey attributeKey2 = HttpRequestKt.a;
                    URLParserKt.b(httpRequestBuilder2.a, string2);
                    HeadersBuilder headersBuilder2 = httpRequestBuilder2.c;
                    headersBuilder2.getClass();
                    a0Var.getClass();
                    String str7 = Build.VERSION.RELEASE;
                    com.facebook.appevents.m.l(headersBuilder2, mediationInfo2);
                    str3 = rVarA.a;
                    if (Intrinsics.b(str3, "com.example.demo2")) {
                        str3 = "com.trickytribe.penetrator";
                    }
                    headersBuilder2.d("X-Moloco-App-Bundle", str3);
                    Unit unit2 = Unit.a;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.n(httpRequestBuilder2, 3000L);
                    HttpMethod.b.getClass();
                    httpRequestBuilder2.d(HttpMethod.c);
                    HttpStatement httpStatement2 = new HttpStatement(httpRequestBuilder2, httpClient2);
                    aVar.a = eVar3;
                    aVar.b = obj;
                    aVar.c = iVar;
                    aVar.d = null;
                    aVar.e = null;
                    aVar.f = null;
                    aVar.g = null;
                    aVar.j = 2;
                    objB = httpStatement2.b(aVar);
                    if (objB != coroutine_suspended) {
                        eVar = eVar3;
                        iVar2 = iVar;
                        obj2 = obj;
                        httpResponse = (HttpResponse) objB;
                        a2 = httpResponse.getC();
                        HttpStatusCode.c.getClass();
                        if (Intrinsics.b(a2, HttpStatusCode.e)) {
                            if (Intrinsics.b(a2, HttpStatusCode.n)) {
                                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(a2.a));
                                ((com.moloco.sdk.acm.recorder.c) obj2).b(iVar2);
                                MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "http status " + a2 + ": App not found or AppKey is not correct", null, false, 12, null);
                                return new l0(new h(a2.a));
                            }
                            iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                            iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(a2.a));
                            com.moloco.sdk.acm.recorder.c cVar5 = (com.moloco.sdk.acm.recorder.c) obj2;
                            cVar5.b(iVar2);
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "SDK Init failed with status code: " + a2, null, false, 12, null);
                            return new l0(new h(a2.a));
                        }
                        iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "success");
                        cVar = (com.moloco.sdk.acm.recorder.c) obj2;
                        cVar.b(iVar2);
                        pa2 pa2Var3 = ow2.a;
                        u82 u82Var3 = u82.b;
                        b bVar6 = new b(httpResponse, null);
                        aVar.a = eVar;
                        aVar.b = cVar;
                        aVar.c = iVar2;
                        aVar.j = 3;
                        objB = ki1.S(u82Var3, bVar6, aVar);
                        if (objB != coroutine_suspended) {
                            eVar2 = eVar;
                            obj4 = cVar;
                            return new m0(objB);
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e8) {
                    exc = e8;
                    obj3 = obj;
                }
            } catch (Exception e9) {
                exc = e9;
                eVar3 = eVar4;
                obj3 = obj7;
            }
        }
        eVar3.getClass();
        if (exc instanceof HttpRequestTimeoutException) {
            bVar2 = com.moloco.sdk.internal.services.init.b.RequestTimeout;
        } else if (exc instanceof SSLHandshakeException) {
            bVar2 = com.moloco.sdk.internal.services.init.b.HttpSslError;
        } else if (exc instanceof SocketException) {
            bVar2 = com.moloco.sdk.internal.services.init.b.HttpSocketError;
        } else {
            bVar2 = exc instanceof UnknownHostException ? com.moloco.sdk.internal.services.init.b.UnknownHostHttpError : com.moloco.sdk.internal.services.init.b.Unknown;
        }
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "SDK Init failed with client exception", exc, false, 8, null);
        iVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
        iVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), bVar2.name());
        ((com.moloco.sdk.acm.recorder.c) obj3).b(iVar);
        return new l0(new g(bVar2));
    }
}
