package io.ktor.client.plugins;

import defpackage.c81;
import defpackage.cz5;
import defpackage.ema;
import defpackage.fz5;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import defpackage.wq8;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*B\u0010\u0005\"\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00002\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0000*B\u0010\u0007\"\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00002\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0000*N\u0010\n\"$\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2$\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b¨\u0006\u000b"}, d2 = {"Lkotlin/Function2;", "Lio/ktor/client/statement/HttpResponse;", "Lkotlin/coroutines/Continuation;", "", "", "ResponseValidator", "", "CallExceptionHandler", "Lkotlin/Function3;", "Lio/ktor/client/request/HttpRequest;", "CallRequestExceptionHandler", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpCallValidatorKt {
    public static final cz5 a;
    public static final ClientPlugin b;
    public static final AttributeKey c;

    static {
        ema emaVarC;
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.HttpCallValidator");
        cz5VarB.getClass();
        a = cz5VarB;
        b = CreatePluginUtilsKt.a("HttpResponseValidator", HttpCallValidatorKt$HttpCallValidator$1.INSTANCE, new a(3));
        c81 c81VarA = wq8.a(Boolean.class);
        try {
            emaVarC = wq8.c(Boolean.TYPE);
        } catch (Throwable unused) {
            emaVarC = null;
        }
        c = new AttributeKey("ExpectSuccessAttributeKey", new TypeInfo(c81VarA, emaVarC));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Unit a(List list, Throwable th, HttpRequest httpRequest, ContinuationImpl continuationImpl) {
        HttpCallValidatorKt$HttpCallValidator$2$processException$1 httpCallValidatorKt$HttpCallValidator$2$processException$1;
        Iterator it;
        if (continuationImpl instanceof HttpCallValidatorKt$HttpCallValidator$2$processException$1) {
            httpCallValidatorKt$HttpCallValidator$2$processException$1 = (HttpCallValidatorKt$HttpCallValidator$2$processException$1) continuationImpl;
            int i2 = httpCallValidatorKt$HttpCallValidator$2$processException$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCallValidatorKt$HttpCallValidator$2$processException$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCallValidatorKt$HttpCallValidator$2$processException$1 = new HttpCallValidatorKt$HttpCallValidator$2$processException$1(continuationImpl);
            }
        } else {
            httpCallValidatorKt$HttpCallValidator$2$processException$1 = new HttpCallValidatorKt$HttpCallValidator$2$processException$1(continuationImpl);
        }
        Object obj = httpCallValidatorKt$HttpCallValidator$2$processException$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCallValidatorKt$HttpCallValidator$2$processException$1.label;
        if (i3 == 0) {
            b.b(obj);
            a.trace("Processing exception " + th + " for request " + httpRequest.getC());
            it = list.iterator();
        } else {
            if (i3 != 1 && i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) httpCallValidatorKt$HttpCallValidator$2$processException$1.L$2;
            HttpRequest httpRequest2 = (HttpRequest) httpCallValidatorKt$HttpCallValidator$2$processException$1.L$1;
            Throwable th2 = (Throwable) httpCallValidatorKt$HttpCallValidator$2$processException$1.L$0;
            b.b(obj);
            httpRequest = httpRequest2;
            th = th2;
        }
        if (!it.hasNext()) {
            return Unit.a;
        }
        HandlerWrapper handlerWrapper = (HandlerWrapper) it.next();
        if (handlerWrapper instanceof ExceptionHandlerWrapper) {
            httpCallValidatorKt$HttpCallValidator$2$processException$1.L$0 = th;
            httpCallValidatorKt$HttpCallValidator$2$processException$1.L$1 = httpRequest;
            httpCallValidatorKt$HttpCallValidator$2$processException$1.L$2 = it;
            httpCallValidatorKt$HttpCallValidator$2$processException$1.label = 1;
            throw null;
        }
        if (!(handlerWrapper instanceof RequestExceptionHandlerWrapper)) {
            l2c.g();
            return null;
        }
        httpCallValidatorKt$HttpCallValidator$2$processException$1.L$0 = th;
        httpCallValidatorKt$HttpCallValidator$2$processException$1.L$1 = httpRequest;
        httpCallValidatorKt$HttpCallValidator$2$processException$1.L$2 = it;
        httpCallValidatorKt$HttpCallValidator$2$processException$1.label = 2;
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(List list, HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1 httpCallValidatorKt$HttpCallValidator$2$validateResponse$1;
        Iterator it;
        if (continuationImpl instanceof HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1) {
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = (HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1) continuationImpl;
            int i2 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = new HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1(continuationImpl);
            }
        } else {
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = new HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1(continuationImpl);
        }
        Object obj = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.label;
        if (i3 == 0) {
            b.b(obj);
            a.trace("Validating response for request " + httpResponse.getA().e().getC());
            it = list.iterator();
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.L$1;
            httpResponse = (HttpResponse) httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.L$0;
            b.b(obj);
        }
        while (it.hasNext()) {
            Function2 function2 = (Function2) it.next();
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.L$0 = httpResponse;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.L$1 = it;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.label = 1;
            if (function2.invoke(httpResponse, httpCallValidatorKt$HttpCallValidator$2$validateResponse$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}
