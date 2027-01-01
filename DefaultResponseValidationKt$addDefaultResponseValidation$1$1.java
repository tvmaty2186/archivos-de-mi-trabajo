package io.ktor.client.plugins;

import defpackage.j2b;
import defpackage.m55;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.utils.io.charsets.MalformedInputException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", f = "DefaultResponseValidation.kt", i = {0, 0, 1, 1, 1}, l = {42, 48}, m = "invokeSuspend", n = {"response", "statusCode", "response", "exceptionResponse", "statusCode"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
final class DefaultResponseValidationKt$addDefaultResponseValidation$1$1 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    public DefaultResponseValidationKt$addDefaultResponseValidation$1$1(Continuation<? super DefaultResponseValidationKt$addDefaultResponseValidation$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultResponseValidationKt$addDefaultResponseValidation$1$1 defaultResponseValidationKt$addDefaultResponseValidation$1$1 = new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(continuation);
        defaultResponseValidationKt$addDefaultResponseValidation$1$1.L$0 = obj;
        return defaultResponseValidationKt$addDefaultResponseValidation$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return ((DefaultResponseValidationKt$addDefaultResponseValidation$1$1) create(httpResponse, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        HttpResponse httpResponse;
        int i2;
        Object objA;
        HttpResponse httpResponseF;
        HttpResponse httpResponse2;
        int i3;
        HttpResponse httpResponse3;
        String str;
        Throwable responseException;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        try {
            if (i4 == 0) {
                b.b(obj);
                httpResponse = (HttpResponse) this.L$0;
                if (!((Boolean) httpResponse.getA().getAttributes().f(HttpCallValidatorKt.c)).booleanValue()) {
                    DefaultResponseValidationKt.b.trace("Skipping default response validation for " + httpResponse.getA().e().getB());
                    return Unit.a;
                }
                i2 = httpResponse.getC().a;
                HttpClientCall a = httpResponse.getA();
                if (i2 < 300 || a.getAttributes().d(DefaultResponseValidationKt.a)) {
                    return Unit.a;
                }
                this.L$0 = httpResponse;
                this.I$0 = i2;
                this.label = 1;
                objA = SavedCallKt.a(a, this);
                if (objA != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = this.I$0;
                httpResponse3 = (HttpResponse) this.L$1;
                httpResponse2 = (HttpResponse) this.L$0;
                try {
                    b.b(obj);
                    str = (String) obj;
                } catch (MalformedInputException unused) {
                    str = "<body failed decoding>";
                }
                if (300 > i3 && i3 < 400) {
                    responseException = new RedirectResponseException(httpResponse3, str);
                } else if (400 > i3 && i3 < 500) {
                    responseException = new ClientRequestException(httpResponse3, str);
                } else if (500 <= i3 || i3 >= 600) {
                    responseException = new ResponseException(httpResponse3, str);
                } else {
                    responseException = new ServerResponseException(httpResponse3, str);
                }
                DefaultResponseValidationKt.b.trace("Default response validation for " + httpResponse2.getA().e().getB() + " failed with " + responseException);
                throw responseException;
            }
            i2 = this.I$0;
            HttpResponse httpResponse4 = (HttpResponse) this.L$0;
            b.b(obj);
            objA = obj;
            httpResponse = httpResponse4;
            this.L$0 = httpResponse;
            this.L$1 = httpResponseF;
            this.I$0 = i2;
            this.label = 2;
            Object objB = HttpResponseKt.b(httpResponseF, Charsets.UTF_8, this);
            if (objB != coroutine_suspended) {
                HttpResponse httpResponse5 = httpResponse;
                obj = objB;
                httpResponse2 = httpResponse5;
                i3 = i2;
                httpResponse3 = httpResponseF;
                str = (String) obj;
                if (300 > i3) {
                    if (400 > i3) {
                        if (500 <= i3) {
                            responseException = new ResponseException(httpResponse3, str);
                        } else {
                            responseException = new ResponseException(httpResponse3, str);
                        }
                    } else if (500 <= i3) {
                        responseException = new ResponseException(httpResponse3, str);
                    } else {
                        responseException = new ResponseException(httpResponse3, str);
                    }
                } else if (400 > i3) {
                    if (500 <= i3) {
                        responseException = new ResponseException(httpResponse3, str);
                    } else {
                        responseException = new ResponseException(httpResponse3, str);
                    }
                } else if (500 <= i3) {
                    responseException = new ResponseException(httpResponse3, str);
                } else {
                    responseException = new ResponseException(httpResponse3, str);
                }
                DefaultResponseValidationKt.b.trace("Default response validation for " + httpResponse2.getA().e().getB() + " failed with " + responseException);
                throw responseException;
            }
            return coroutine_suspended;
        } catch (MalformedInputException unused2) {
            httpResponse2 = httpResponse;
            i3 = i2;
            httpResponse3 = httpResponseF;
            str = "<body failed decoding>";
        }
        HttpClientCall httpClientCall = (HttpClientCall) objA;
        httpClientCall.getAttributes().a(DefaultResponseValidationKt.a, Unit.a);
        httpResponseF = httpClientCall.f();
    }
}
