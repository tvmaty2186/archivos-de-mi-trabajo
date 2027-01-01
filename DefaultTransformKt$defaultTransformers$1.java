package io.ktor.client.plugins;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import defpackage.wq8;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.ReadingKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", TtmlNode.TAG_BODY}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
final class DefaultTransformKt$defaultTransformers$1 extends SuspendLambda implements u44 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public DefaultTransformKt$defaultTransformers$1(Continuation<? super DefaultTransformKt$defaultTransformers$1> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        DefaultTransformKt$defaultTransformers$1 defaultTransformKt$defaultTransformers$1 = new DefaultTransformKt$defaultTransformers$1(continuation);
        defaultTransformKt$defaultTransformers$1.L$0 = pipelineContext;
        defaultTransformKt$defaultTransformers$1.L$1 = obj;
        return defaultTransformKt$defaultTransformers$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OutgoingContent textContent;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            final PipelineContext pipelineContext = (PipelineContext) this.L$0;
            final Object obj2 = this.L$1;
            Object obj3 = pipelineContext.a;
            HeadersBuilder headersBuilder = ((HttpRequestBuilder) obj3).c;
            HttpHeaders.a.getClass();
            String str = HttpHeaders.b;
            if (headersBuilder.g(str) == null) {
                ((HttpRequestBuilder) obj3).c.d(str, "*/*");
            }
            final ContentType contentTypeC = HttpMessagePropertiesKt.c((HttpMessageBuilder) obj3);
            if (obj2 instanceof String) {
                String str2 = (String) obj2;
                if (contentTypeC == null) {
                    ContentType.Text.a.getClass();
                    contentTypeC = ContentType.Text.b;
                }
                textContent = new TextContent(str2, contentTypeC);
            } else if (obj2 instanceof byte[]) {
                textContent = new OutgoingContent.ByteArrayContent(contentTypeC, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$1
                    public final ContentType a;
                    public final long b;
                    public final /* synthetic */ Object c;

                    {
                        this.c = obj2;
                        if (contentTypeC == null) {
                            ContentType.Application.a.getClass();
                            contentType = ContentType.Application.c;
                        }
                        this.a = contentType;
                        this.b = ((byte[]) obj2).length;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a */
                    public final Long getA() {
                        return Long.valueOf(this.b);
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final ContentType getB() {
                        return this.a;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                    /* JADX INFO: renamed from: d */
                    public final byte[] getC() {
                        return (byte[]) this.c;
                    }
                };
            } else if (obj2 instanceof ByteReadChannel) {
                textContent = new OutgoingContent.ReadChannelContent(pipelineContext, contentTypeC, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$2
                    public final Long a;
                    public final ContentType b;
                    public final /* synthetic */ Object c;

                    {
                        this.c = obj2;
                        HeadersBuilder headersBuilder2 = ((HttpRequestBuilder) pipelineContext.a).c;
                        HttpHeaders.a.getClass();
                        String strG = headersBuilder2.g(HttpHeaders.f3300i);
                        this.a = strG != null ? Long.valueOf(Long.parseLong(strG)) : null;
                        if (contentTypeC == null) {
                            ContentType.Application.a.getClass();
                            contentType = ContentType.Application.c;
                        }
                        this.b = contentType;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final Long getA() {
                        return this.a;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final ContentType getB() {
                        return this.b;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                    public final ByteReadChannel d() {
                        return (ByteReadChannel) this.c;
                    }
                };
            } else if (obj2 instanceof OutgoingContent) {
                textContent = (OutgoingContent) obj2;
            } else {
                final HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj3;
                httpRequestBuilder.getClass();
                obj2.getClass();
                textContent = obj2 instanceof InputStream ? new OutgoingContent.ReadChannelContent(httpRequestBuilder, contentTypeC, obj2) { // from class: io.ktor.client.plugins.DefaultTransformersJvmKt$platformRequestDefaultTransform$1
                    public final Long a;
                    public final ContentType b;
                    public final /* synthetic */ Object c;

                    {
                        this.c = obj2;
                        HeadersBuilder headersBuilder2 = httpRequestBuilder.c;
                        HttpHeaders.a.getClass();
                        String strG = headersBuilder2.g(HttpHeaders.f3300i);
                        this.a = strG != null ? Long.valueOf(Long.parseLong(strG)) : null;
                        if (contentTypeC == null) {
                            ContentType.Application.a.getClass();
                            contentType = ContentType.Application.c;
                        }
                        this.b = contentType;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final Long getA() {
                        return this.a;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final ContentType getB() {
                        return this.b;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                    public final ByteReadChannel d() {
                        return ReadingKt.a((InputStream) this.c);
                    }
                } : null;
            }
            if ((textContent != null ? textContent.getB() : null) != null) {
                HttpRequestBuilder httpRequestBuilder2 = (HttpRequestBuilder) obj3;
                HeadersBuilder headersBuilder2 = httpRequestBuilder2.c;
                String str3 = HttpHeaders.k;
                headersBuilder2.getClass();
                str3.getClass();
                headersBuilder2.b.remove(str3);
                DefaultTransformKt.a.trace("Transformed with default transformers request body for " + httpRequestBuilder2.a + " from " + wq8.a(obj2.getClass()));
                this.L$0 = null;
                this.label = 1;
                if (pipelineContext.g(textContent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
