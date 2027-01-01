package com.moloco.sdk.internal.services.bidtoken;

import android.os.Build;
import com.google.protobuf.InvalidProtocolBufferException;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.a0;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.k1;
import com.moloco.sdk.o1;
import defpackage.c81;
import defpackage.ema;
import defpackage.j2b;
import defpackage.m55;
import defpackage.wq8;
import defpackage.ws1;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLParserKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.net.UnknownHostException;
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
public final class c {
    public final HttpClient a;
    public final i b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenApiImpl$fetchBidToken$2", f = "BidTokenApi.kt", i = {0, 0, 0, 1}, l = {80, 127}, m = "invokeSuspend", n = {"lastResult", "serverBidTokenApiTimer", "attempt", "lastResult"}, s = {"L$0", "L$3", "I$2", "L$0"})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public int f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1687h;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.moloco.sdk.acm.recorder.b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.j = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(this.j, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0081  */
        /* JADX WARN: Code duplicated, block: B:15:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:18:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:20:0x015b  */
        /* JADX WARN: Code duplicated, block: B:29:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:31:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:33:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:35:0x0208  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v1, types: [T, com.moloco.sdk.internal.n0, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v0, types: [T, com.moloco.sdk.internal.l0] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x01b4 -> B:30:0x01bc). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 529
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenApiImpl", f = "BidTokenApi.kt", i = {0}, l = {209, 210}, m = "fetchBidTokenWork", n = {"this"}, s = {"L$0"})
    public final class b extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return c.a(c.this, null, this);
        }
    }

    public c(HttpClient httpClient, i iVar, f fVar) {
        this.a = httpClient;
        this.b = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00fb A[Catch: InvalidProtocolBufferException -> 0x013c, TryCatch #5 {InvalidProtocolBufferException -> 0x013c, blocks: (B:12:0x002e, B:48:0x00fb, B:50:0x011b, B:52:0x012b, B:51:0x0129, B:54:0x0134, B:55:0x013b, B:40:0x00da, B:44:0x00e8), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x011b A[Catch: InvalidProtocolBufferException -> 0x013c, TryCatch #5 {InvalidProtocolBufferException -> 0x013c, blocks: (B:12:0x002e, B:48:0x00fb, B:50:0x011b, B:52:0x012b, B:51:0x0129, B:54:0x0134, B:55:0x013b, B:40:0x00da, B:44:0x00e8), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0129 A[Catch: InvalidProtocolBufferException -> 0x013c, TryCatch #5 {InvalidProtocolBufferException -> 0x013c, blocks: (B:12:0x002e, B:48:0x00fb, B:50:0x011b, B:52:0x012b, B:51:0x0129, B:54:0x0134, B:55:0x013b, B:40:0x00da, B:44:0x00e8), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0134 A[Catch: InvalidProtocolBufferException -> 0x013c, TryCatch #5 {InvalidProtocolBufferException -> 0x013c, blocks: (B:12:0x002e, B:48:0x00fb, B:50:0x011b, B:52:0x012b, B:51:0x0129, B:54:0x0134, B:55:0x013b, B:40:0x00da, B:44:0x00e8), top: B:67:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(c cVar, String str, ContinuationImpl continuationImpl) {
        b bVar;
        Object l0Var;
        ema emaVarC;
        ema emaVarC2;
        o1 o1VarF;
        e eVar;
        cVar.getClass();
        if (continuationImpl instanceof b) {
            bVar = (b) continuationImpl;
            int i2 = bVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bVar = cVar.new b(continuationImpl);
            }
        } else {
            bVar = cVar.new b(continuationImpl);
        }
        Object objB = bVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bVar.d;
        try {
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        cVar = (c) bVar.a;
                        kotlin.b.b(objB);
                    } else {
                        if (i3 != 2) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.b.b(objB);
                    }
                    if (objB != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
                    }
                    o1VarF = o1.f((byte[]) objB);
                    String strB = o1VarF.b();
                    strB.getClass();
                    String strD = o1VarF.d();
                    strD.getClass();
                    e eVar2 = d.a;
                    if (o1VarF.e()) {
                        eVar = new e(o1VarF.c().c());
                    } else {
                        eVar = d.a;
                    }
                    l0Var = new m0(new j(strB, strD, eVar));
                    return l0Var;
                }
                kotlin.b.b(objB);
                HttpClient httpClient = cVar.a;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpMethod.b.getClass();
                httpRequestBuilder.d(HttpMethod.d);
                AttributeKey attributeKey = HttpRequestKt.a;
                str.getClass();
                URLParserKt.b(httpRequestBuilder.a, str);
                HeadersBuilder headersBuilder = httpRequestBuilder.c;
                headersBuilder.getClass();
                String str2 = Build.VERSION.RELEASE;
                com.facebook.appevents.m.l(headersBuilder, null);
                Unit unit = Unit.a;
                ContentType.Application.a.getClass();
                HttpMessagePropertiesKt.d(httpRequestBuilder, ContentType.Application.d);
                byte[] bArrB = b();
                if (bArrB instanceof OutgoingContent) {
                    httpRequestBuilder.d = bArrB;
                    httpRequestBuilder.b(null);
                } else {
                    httpRequestBuilder.d = bArrB;
                    c81 c81VarA = wq8.a(byte[].class);
                    try {
                        emaVarC = wq8.c(byte[].class);
                    } catch (Throwable unused) {
                        emaVarC = null;
                    }
                    httpRequestBuilder.b(new TypeInfo(c81VarA, emaVarC));
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.n(httpRequestBuilder, 2800L);
                HttpMethod.b.getClass();
                httpRequestBuilder.d(HttpMethod.d);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                bVar.a = cVar;
                bVar.d = 1;
                objB = httpStatement.b(bVar);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                HttpResponse httpResponse = (HttpResponse) objB;
                HttpStatusCode a2 = httpResponse.getC();
                HttpStatusCode.c.getClass();
                if (!Intrinsics.b(a2, HttpStatusCode.e)) {
                    return new l0(new a0("bidtoken request failed", httpResponse.getC().a));
                }
                HttpClientCall a3 = httpResponse.getA();
                c81 c81VarA2 = wq8.a(byte[].class);
                try {
                    emaVarC2 = wq8.c(byte[].class);
                } catch (Throwable unused2) {
                    emaVarC2 = null;
                }
                TypeInfo typeInfo = new TypeInfo(c81VarA2, emaVarC2);
                bVar.a = null;
                bVar.d = 2;
                objB = a3.a(typeInfo, bVar);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objB != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
                }
                o1VarF = o1.f((byte[]) objB);
                String strB2 = o1VarF.b();
                strB2.getClass();
                String strD2 = o1VarF.d();
                strD2.getClass();
                e eVar3 = d.a;
                if (o1VarF.e()) {
                    eVar = new e(o1VarF.c().c());
                } else {
                    eVar = d.a;
                }
                l0Var = new m0(new j(strB2, strD2, eVar));
                return l0Var;
            } catch (InvalidProtocolBufferException e) {
                HttpStatusCode.c.getClass();
                l0Var = new l0(new a0("Bidtoken parsing failed. Reason: " + e, HttpStatusCode.m.a));
            }
        } catch (HttpRequestTimeoutException e2) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            cVar.getClass();
            MolocoLogger.error$default(molocoLogger, "BidTokenApi", "Request timeout exception", e2, false, 8, null);
            return new l0(new a0("bidtoken request failed due to timeout", EnumC2840b.HTTP_REQUEST_TIMEOUT.c()));
        } catch (UnknownHostException e3) {
            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
            cVar.getClass();
            MolocoLogger.error$default(molocoLogger2, "BidTokenApi", "Unknown Host Request exception", e3, false, 8, null);
            return new l0(new a0("bidtoken request failed due to not being able to connect to host", EnumC2840b.UNKNOWN_HOST.c()));
        } catch (Exception e4) {
            MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
            cVar.getClass();
            MolocoLogger.error$default(molocoLogger3, "BidTokenApi", "Bid Token API Request exception", e4, false, 8, null);
            return new l0(new a0("bidtoken request failed due to unknown exception", EnumC2840b.UNKNOWN.c()));
        }
    }

    public static byte[] b() {
        byte[] byteArray = ((k1) k1.b().build()).toByteArray();
        byteArray.getClass();
        return byteArray;
    }
}
