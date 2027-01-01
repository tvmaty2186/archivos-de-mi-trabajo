package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import com.facebook.appevents.m;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.service_locator.i;
import defpackage.c81;
import defpackage.ema;
import defpackage.j2b;
import defpackage.m55;
import defpackage.wq8;
import defpackage.ws1;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLParserKt;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static final Lazy a = kotlin.a.b(new i(26));

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt", f = "HttpRequestClient.kt", i = {}, l = {36}, m = "sendGetRequest", n = {}, s = {})
    public final class a extends ContinuationImpl {
        public /* synthetic */ Object a;
        public int b;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return m.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt$sendGetRequest$2", f = "HttpRequestClient.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
        public int a;
        public final /* synthetic */ HttpClient b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HttpClient httpClient, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = httpClient;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x006f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                HttpClient httpClient = this.b;
                String str = this.c;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                AttributeKey attributeKey = HttpRequestKt.a;
                str.getClass();
                URLParserKt.b(httpRequestBuilder.a, str);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.n(httpRequestBuilder, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                HttpMethod.b.getClass();
                httpRequestBuilder.d(HttpMethod.c);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                this.a = 1;
                obj = httpStatement.b(this);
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
            HttpStatusCode c = ((HttpResponse) obj).getC();
            HttpStatusCode.c.getClass();
            HttpStatusCode httpStatusCode = HttpStatusCode.e;
            c.getClass();
            int i3 = c.a;
            httpStatusCode.getClass();
            if (i3 - httpStatusCode.a >= 0) {
                HttpStatusCode httpStatusCode2 = HttpStatusCode.m;
                httpStatusCode2.getClass();
                z = i3 - httpStatusCode2.a < 0;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt", f = "HttpRequestClient.kt", i = {}, l = {52}, m = "sendPostRequest", n = {}, s = {})
    public final class c extends ContinuationImpl {
        public /* synthetic */ Object a;
        public int b;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return m.d(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt$sendPostRequest$2", f = "HttpRequestClient.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
        public int a;
        public final /* synthetic */ HttpClient b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ byte[] e;
        public final /* synthetic */ ContentType f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(HttpClient httpClient, String str, String str2, byte[] bArr, ContentType contentType, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = httpClient;
            this.c = str;
            this.d = str2;
            this.e = bArr;
            this.f = contentType;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, this.c, this.d, this.e, this.f, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            ema emaVarC = null;
            if (i2 == 0) {
                kotlin.b.b(obj);
                HttpClient httpClient = this.b;
                String str = this.c;
                String str2 = this.d;
                byte[] bArr = this.e;
                ContentType contentType = this.f;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpMethod.b.getClass();
                httpRequestBuilder.d(HttpMethod.d);
                AttributeKey attributeKey = HttpRequestKt.a;
                str.getClass();
                URLParserKt.b(httpRequestBuilder.a, str);
                if (str2 != null && (!StringsKt.V(str2))) {
                    a(str2, httpRequestBuilder.c);
                }
                if (bArr == null) {
                    NullBody nullBody = NullBody.a;
                    nullBody.getClass();
                    httpRequestBuilder.d = nullBody;
                    c81 c81VarA = wq8.a(byte[].class);
                    try {
                        emaVarC = wq8.c(byte[].class);
                    } catch (Throwable unused) {
                    }
                    httpRequestBuilder.b(new TypeInfo(c81VarA, emaVarC));
                } else if (bArr instanceof OutgoingContent) {
                    httpRequestBuilder.d = bArr;
                    httpRequestBuilder.b(null);
                } else {
                    httpRequestBuilder.d = bArr;
                    c81 c81VarA2 = wq8.a(byte[].class);
                    try {
                        emaVarC = wq8.c(byte[].class);
                    } catch (Throwable unused2) {
                    }
                    httpRequestBuilder.b(new TypeInfo(c81VarA2, emaVarC));
                }
                HttpMessagePropertiesKt.d(httpRequestBuilder, contentType);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.n(httpRequestBuilder, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                HttpMethod.b.getClass();
                httpRequestBuilder.d(HttpMethod.d);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                this.a = 1;
                obj = httpStatement.b(this);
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
            HttpStatusCode c = ((HttpResponse) obj).getC();
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "HttpClient", "Response status: " + c + " for url: " + this.c, false, 4, null);
            HttpStatusCode.c.getClass();
            HttpStatusCode httpStatusCode = HttpStatusCode.e;
            c.getClass();
            int i3 = c.a;
            httpStatusCode.getClass();
            if (i3 - httpStatusCode.a >= 0) {
                HttpStatusCode httpStatusCode2 = HttpStatusCode.m;
                httpStatusCode2.getClass();
                z = i3 - httpStatusCode2.a < 0;
            }
            return Boxing.boxBoolean(z);
        }

        public static final Unit a(String str, HeadersBuilder headersBuilder) {
            HttpHeaders.a.getClass();
            headersBuilder.d(HttpHeaders.f3299h, str);
            return Unit.a;
        }
    }
}
