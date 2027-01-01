package io.ktor.client.plugins;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.c81;
import defpackage.gq9;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.l57;
import defpackage.m55;
import defpackage.op0;
import defpackage.u44;
import defpackage.wq8;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.yh5;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueParam;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.content.MultiPartData;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.WriterJob;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", f = "DefaultTransform.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9}, l = {72, Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE, Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE, 81, 81, 85, 92, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {"$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
final class DefaultTransformKt$defaultTransformers$2 extends SuspendLambda implements u44 {
    final /* synthetic */ HttpClient $this_defaultTransformers;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTransformKt$defaultTransformers$2(HttpClient httpClient, Continuation<? super DefaultTransformKt$defaultTransformers$2> continuation) {
        super(3, continuation);
        this.$this_defaultTransformers = httpClient;
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
        DefaultTransformKt$defaultTransformers$2 defaultTransformKt$defaultTransformers$2 = new DefaultTransformKt$defaultTransformers$2(this.$this_defaultTransformers, continuation);
        defaultTransformKt$defaultTransformers$2.L$0 = pipelineContext;
        defaultTransformKt$defaultTransformers$2.L$1 = httpResponseContainer;
        return defaultTransformKt$defaultTransformers$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0393  */
    /* JADX WARN: Code duplicated, block: B:128:0x039b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0163  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d7  */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x039b, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        PipelineContext pipelineContext;
        TypeInfo typeInfo;
        Object objP;
        PipelineContext pipelineContext2;
        TypeInfo typeInfo2;
        Object objG;
        TypeInfo typeInfo3;
        Object objG2;
        Object objG3;
        Object objW;
        Object objP2;
        PipelineContext pipelineContext3;
        TypeInfo typeInfo4;
        Object objG4;
        Object objG5;
        Object objG6;
        Object objG7;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        HttpResponseContainer httpResponseContainer = null;
        switch (this.label) {
            case 0:
                b.b(obj);
                pipelineContext = (PipelineContext) this.L$0;
                HttpResponseContainer httpResponseContainer2 = (HttpResponseContainer) this.L$1;
                typeInfo = httpResponseContainer2.a;
                Object obj2 = httpResponseContainer2.b;
                if (!(obj2 instanceof ByteReadChannel)) {
                    return Unit.a;
                }
                Object obj3 = pipelineContext.a;
                HttpResponse httpResponseF = ((HttpClientCall) obj3).f();
                c81 c81Var = typeInfo.a;
                if (c81Var.equals(wq8.a(Unit.class))) {
                    ByteReadChannelKt.a((ByteReadChannel) obj2);
                    HttpResponseContainer httpResponseContainer3 = new HttpResponseContainer(typeInfo, Unit.a);
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.label = 1;
                    objG4 = pipelineContext.g(httpResponseContainer3, this);
                    if (objG4 != coroutine_suspended) {
                        typeInfo3 = typeInfo;
                        httpResponseContainer = (HttpResponseContainer) objG4;
                        typeInfo = typeInfo3;
                        if (httpResponseContainer != null) {
                            DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                        }
                        return Unit.a;
                    }
                } else if (c81Var.equals(wq8.a(Integer.TYPE))) {
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.L$2 = pipelineContext;
                    this.L$3 = typeInfo;
                    this.label = 2;
                    objP2 = ByteReadChannelOperationsKt.p((ByteReadChannel) obj2, this);
                    if (objP2 != coroutine_suspended) {
                        pipelineContext3 = pipelineContext;
                        typeInfo4 = typeInfo;
                        gq9 gq9Var = (gq9) objP2;
                        gq9Var.getClass();
                        HttpResponseContainer httpResponseContainer4 = new HttpResponseContainer(typeInfo4, Boxing.boxInt(Integer.parseInt(iw6.S(gq9Var))));
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfo;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 3;
                        objG5 = pipelineContext3.g(httpResponseContainer4, this);
                        if (objG5 != coroutine_suspended) {
                            typeInfo3 = typeInfo;
                            httpResponseContainer = (HttpResponseContainer) objG5;
                            typeInfo = typeInfo3;
                            if (httpResponseContainer != null) {
                                DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                            }
                            return Unit.a;
                        }
                    }
                } else if (c81Var.equals(wq8.a(gq9.class)) || c81Var.equals(wq8.a(gq9.class))) {
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.L$2 = pipelineContext;
                    this.L$3 = typeInfo;
                    this.label = 4;
                    objP = ByteReadChannelOperationsKt.p((ByteReadChannel) obj2, this);
                    if (objP != coroutine_suspended) {
                        pipelineContext2 = pipelineContext;
                        typeInfo2 = typeInfo;
                        HttpResponseContainer httpResponseContainer5 = new HttpResponseContainer(typeInfo2, objP);
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfo;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 5;
                        objG6 = pipelineContext2.g(httpResponseContainer5, this);
                        if (objG6 != coroutine_suspended) {
                            typeInfo3 = typeInfo;
                            httpResponseContainer = (HttpResponseContainer) objG6;
                            typeInfo = typeInfo3;
                            if (httpResponseContainer != null) {
                                DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                            }
                            return Unit.a;
                        }
                    }
                } else if (c81Var.equals(wq8.a(byte[].class))) {
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.label = 6;
                    objW = ByteReadChannelOperationsKt.w((ByteReadChannel) obj2, this);
                    if (objW != coroutine_suspended) {
                        byte[] bArr = (byte[]) objW;
                        UtilsKt.a(HttpMessagePropertiesKt.b(((HttpClientCall) pipelineContext.a).f()), bArr.length, ((HttpClientCall) pipelineContext.a).e().getA());
                        HttpResponseContainer httpResponseContainer6 = new HttpResponseContainer(typeInfo, bArr);
                        this.L$0 = pipelineContext;
                        this.L$1 = typeInfo;
                        this.label = 7;
                        objG7 = pipelineContext.g(httpResponseContainer6, this);
                        if (objG7 != coroutine_suspended) {
                            typeInfo3 = typeInfo;
                            httpResponseContainer = (HttpResponseContainer) objG7;
                            typeInfo = typeInfo3;
                            if (httpResponseContainer != null) {
                                DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                            }
                            return Unit.a;
                        }
                    }
                } else if (c81Var.equals(wq8.a(ByteReadChannel.class))) {
                    yh5 yh5Var = new yh5((xh5) httpResponseF.getB().get(xj6.f4567h));
                    WriterJob writerJobK = ByteWriteChannelOperationsKt.k(pipelineContext, this.$this_defaultTransformers.d, new DefaultTransformKt$defaultTransformers$2$result$channel$1(obj2, httpResponseF, null), 2);
                    writerJobK.b.r(new op0(yh5Var, 26));
                    HttpResponseContainer httpResponseContainer7 = new HttpResponseContainer(typeInfo, writerJobK.a);
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.label = 8;
                    objG3 = pipelineContext.g(httpResponseContainer7, this);
                    if (objG3 != coroutine_suspended) {
                        typeInfo3 = typeInfo;
                        httpResponseContainer = (HttpResponseContainer) objG3;
                        typeInfo = typeInfo3;
                        if (httpResponseContainer != null) {
                            DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                        }
                        return Unit.a;
                    }
                } else {
                    if (!c81Var.equals(wq8.a(HttpStatusCode.class))) {
                        if (c81Var.equals(wq8.a(MultiPartData.class))) {
                            HttpClientCall httpClientCall = (HttpClientCall) obj3;
                            Headers d = httpClientCall.f().getD();
                            HttpHeaders.a.getClass();
                            String str = d.get(HttpHeaders.k);
                            if (str == null) {
                                j2b.h("No content type provided for multipart");
                                return null;
                            }
                            ContentType.f.getClass();
                            ContentType contentTypeA = ContentType.Companion.a(str);
                            ContentType.MultiPart.a.getClass();
                            ContentType contentType = ContentType.MultiPart.b;
                            contentTypeA.getClass();
                            contentType.getClass();
                            String str2 = contentType.d;
                            String str3 = contentType.e;
                            if ((Intrinsics.b(str2, Marker.ANY_MARKER) || d.q(str2, contentTypeA.d, true)) && (Intrinsics.b(str3, Marker.ANY_MARKER) || d.q(str3, contentTypeA.e, true))) {
                                Iterator it = contentType.b.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        Headers d2 = httpClientCall.f().getD();
                                        HttpHeaders.a.getClass();
                                        String str4 = d2.get(HttpHeaders.f3300i);
                                        HttpResponseContainer httpResponseContainer8 = new HttpResponseContainer(typeInfo, new CIOMultipartDataBase(pipelineContext.getB(), (ByteReadChannel) obj2, str, str4 != null ? Boxing.boxLong(Long.parseLong(str4)) : null));
                                        this.L$0 = pipelineContext;
                                        this.L$1 = typeInfo;
                                        this.label = 10;
                                        objG = pipelineContext.g(httpResponseContainer8, this);
                                        if (objG != coroutine_suspended) {
                                            typeInfo3 = typeInfo;
                                            break;
                                        }
                                    } else {
                                        HeaderValueParam headerValueParam = (HeaderValueParam) it.next();
                                        String str5 = headerValueParam.a;
                                        String str6 = headerValueParam.b;
                                        boolean zQ = false;
                                        if (!Intrinsics.b(str5, Marker.ANY_MARKER)) {
                                            String strA = contentTypeA.a(str5);
                                            if (!Intrinsics.b(str6, Marker.ANY_MARKER)) {
                                                zQ = d.q(strA, str6, true);
                                            } else if (strA != null) {
                                                zQ = true;
                                            }
                                        } else if (Intrinsics.b(str6, Marker.ANY_MARKER)) {
                                            zQ = true;
                                        } else {
                                            List list = contentTypeA.b;
                                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                                Iterator it2 = list.iterator();
                                                while (it2.hasNext()) {
                                                    if (d.q(((HeaderValueParam) it2.next()).b, str6, true)) {
                                                        zQ = true;
                                                    }
                                                }
                                            }
                                        }
                                        if (zQ) {
                                        }
                                    }
                                }
                                httpResponseContainer = (HttpResponseContainer) objG;
                                typeInfo = typeInfo3;
                            }
                            l57.q(contentTypeA, "Expected multipart/form-data, got ");
                            return null;
                        }
                        if (httpResponseContainer != null) {
                            DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                        }
                        return Unit.a;
                    }
                    ByteReadChannelKt.a((ByteReadChannel) obj2);
                    HttpResponseContainer httpResponseContainer9 = new HttpResponseContainer(typeInfo, httpResponseF.getC());
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.label = 9;
                    objG2 = pipelineContext.g(httpResponseContainer9, this);
                    if (objG2 != coroutine_suspended) {
                        typeInfo3 = typeInfo;
                        httpResponseContainer = (HttpResponseContainer) objG2;
                        typeInfo = typeInfo3;
                        if (httpResponseContainer != null) {
                            DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                        }
                        return Unit.a;
                    }
                }
                return coroutine_suspended;
            case 1:
                typeInfo3 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext4 = (PipelineContext) this.L$0;
                b.b(obj);
                pipelineContext = pipelineContext4;
                objG4 = obj;
                httpResponseContainer = (HttpResponseContainer) objG4;
                typeInfo = typeInfo3;
                if (httpResponseContainer != null) {
                    DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                }
                return Unit.a;
            case 2:
                TypeInfo typeInfo5 = (TypeInfo) this.L$3;
                PipelineContext pipelineContext5 = (PipelineContext) this.L$2;
                typeInfo = (TypeInfo) this.L$1;
                PipelineContext pipelineContext6 = (PipelineContext) this.L$0;
                b.b(obj);
                typeInfo4 = typeInfo5;
                pipelineContext = pipelineContext6;
                pipelineContext3 = pipelineContext5;
                objP2 = obj;
                gq9 gq9Var2 = (gq9) objP2;
                gq9Var2.getClass();
                HttpResponseContainer httpResponseContainer10 = new HttpResponseContainer(typeInfo4, Boxing.boxInt(Integer.parseInt(iw6.S(gq9Var2))));
                this.L$0 = pipelineContext;
                this.L$1 = typeInfo;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 3;
                objG5 = pipelineContext3.g(httpResponseContainer10, this);
                if (objG5 != coroutine_suspended) {
                    typeInfo3 = typeInfo;
                    httpResponseContainer = (HttpResponseContainer) objG5;
                    typeInfo = typeInfo3;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                    }
                    return Unit.a;
                }
                return coroutine_suspended;
            case 3:
                typeInfo3 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext7 = (PipelineContext) this.L$0;
                b.b(obj);
                pipelineContext = pipelineContext7;
                objG5 = obj;
                httpResponseContainer = (HttpResponseContainer) objG5;
                typeInfo = typeInfo3;
                if (httpResponseContainer != null) {
                    DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                }
                return Unit.a;
            case 4:
                TypeInfo typeInfo6 = (TypeInfo) this.L$3;
                PipelineContext pipelineContext8 = (PipelineContext) this.L$2;
                typeInfo = (TypeInfo) this.L$1;
                PipelineContext pipelineContext9 = (PipelineContext) this.L$0;
                b.b(obj);
                typeInfo2 = typeInfo6;
                pipelineContext = pipelineContext9;
                pipelineContext2 = pipelineContext8;
                objP = obj;
                HttpResponseContainer httpResponseContainer11 = new HttpResponseContainer(typeInfo2, objP);
                this.L$0 = pipelineContext;
                this.L$1 = typeInfo;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 5;
                objG6 = pipelineContext2.g(httpResponseContainer11, this);
                if (objG6 != coroutine_suspended) {
                    typeInfo3 = typeInfo;
                    httpResponseContainer = (HttpResponseContainer) objG6;
                    typeInfo = typeInfo3;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                    }
                    return Unit.a;
                }
                return coroutine_suspended;
            case 5:
                typeInfo3 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext10 = (PipelineContext) this.L$0;
                b.b(obj);
                pipelineContext = pipelineContext10;
                objG6 = obj;
                httpResponseContainer = (HttpResponseContainer) objG6;
                typeInfo = typeInfo3;
                if (httpResponseContainer != null) {
                    DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                }
                return Unit.a;
            case 6:
                TypeInfo typeInfo7 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext11 = (PipelineContext) this.L$0;
                b.b(obj);
                typeInfo = typeInfo7;
                pipelineContext = pipelineContext11;
                objW = obj;
                byte[] bArr2 = (byte[]) objW;
                UtilsKt.a(HttpMessagePropertiesKt.b(((HttpClientCall) pipelineContext.a).f()), bArr2.length, ((HttpClientCall) pipelineContext.a).e().getA());
                HttpResponseContainer httpResponseContainer12 = new HttpResponseContainer(typeInfo, bArr2);
                this.L$0 = pipelineContext;
                this.L$1 = typeInfo;
                this.label = 7;
                objG7 = pipelineContext.g(httpResponseContainer12, this);
                if (objG7 != coroutine_suspended) {
                    typeInfo3 = typeInfo;
                    httpResponseContainer = (HttpResponseContainer) objG7;
                    typeInfo = typeInfo3;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                    }
                    return Unit.a;
                }
                return coroutine_suspended;
            case 7:
                typeInfo3 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext12 = (PipelineContext) this.L$0;
                b.b(obj);
                pipelineContext = pipelineContext12;
                objG7 = obj;
                httpResponseContainer = (HttpResponseContainer) objG7;
                typeInfo = typeInfo3;
                if (httpResponseContainer != null) {
                    DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                }
                return Unit.a;
            case 8:
                typeInfo3 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext13 = (PipelineContext) this.L$0;
                b.b(obj);
                pipelineContext = pipelineContext13;
                objG3 = obj;
                httpResponseContainer = (HttpResponseContainer) objG3;
                typeInfo = typeInfo3;
                if (httpResponseContainer != null) {
                    DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                }
                return Unit.a;
            case 9:
                typeInfo3 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext14 = (PipelineContext) this.L$0;
                b.b(obj);
                pipelineContext = pipelineContext14;
                objG2 = obj;
                httpResponseContainer = (HttpResponseContainer) objG2;
                typeInfo = typeInfo3;
                if (httpResponseContainer != null) {
                    DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                }
                return Unit.a;
            case 10:
                typeInfo3 = (TypeInfo) this.L$1;
                PipelineContext pipelineContext15 = (PipelineContext) this.L$0;
                b.b(obj);
                pipelineContext = pipelineContext15;
                objG = obj;
                httpResponseContainer = (HttpResponseContainer) objG;
                typeInfo = typeInfo3;
                if (httpResponseContainer != null) {
                    DefaultTransformKt.a.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.a).e().getB() + " to " + typeInfo.a);
                }
                return Unit.a;
            default:
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
