package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.y;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.tm3;
import defpackage.yz0;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLParserKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.cio.FileChannelsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final j a;
    public final y b;
    public final com.moloco.sdk.internal.error.b c;
    public final HttpClient d;

    public c(j jVar, y yVar, com.moloco.sdk.internal.error.b bVar, HttpClient httpClient) {
        jVar.getClass();
        yVar.getClass();
        bVar.getClass();
        httpClient.getClass();
        this.a = jVar;
        this.b = yVar;
        this.c = bVar;
        this.d = httpClient;
    }

    public static final g a(c cVar, File file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar) {
        cVar.getClass();
        h(file).delete();
        i(file).delete();
        if (aVar != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d(file);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) aVar;
            cVar2.a = dVar;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = cVar2.d;
            if (bVar != null) {
                bVar.invoke(dVar);
            }
        }
        return new g(file);
    }

    public static final h b(c cVar, File file, HttpResponse httpResponse, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar) {
        cVar.getClass();
        f fVar = f.f1732h;
        f fVar2 = f.e;
        int i2 = httpResponse.getC().a;
        if (400 <= i2 && i2 < 500) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "ChunkedMediaDownloader", "Failed to fetch media from url: " + httpResponse.getA().e().getB() + ", status: " + httpResponse.getC(), null, false, 12, null);
            if (aVar != null) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) aVar).a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e(fVar2));
            }
            return fVar2;
        }
        if (500 > i2 || i2 >= 600) {
            return new g(file);
        }
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "ChunkedMediaDownloader", "Failed to fetch media from url: " + httpResponse.getA().e().getB() + ", status: " + httpResponse.getC(), null, false, 12, null);
        if (aVar != null) {
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) aVar).a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e(fVar));
        }
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object c(c cVar, File file, HttpResponse httpResponse, ContinuationImpl continuationImpl) throws Throwable {
        b.a aVar;
        Object objA;
        HttpResponse httpResponse2;
        File file2;
        c cVar2;
        HttpResponse httpResponse3;
        c cVar3 = cVar;
        cVar3.getClass();
        if (continuationImpl instanceof b.a) {
            aVar = (b.a) continuationImpl;
            int i2 = aVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.f = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new b.a(cVar3, continuationImpl);
            }
        } else {
            aVar = new b.a(cVar3, continuationImpl);
        }
        Object obj = aVar.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.f;
        if (i3 == 0) {
            kotlin.b.b(obj);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", "Range header not supported, downloading full file", null, false, 12, null);
            if (file.exists()) {
                MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", "Deleting existing file and fully re-downloading it", null, false, 12, null);
                file.delete();
            }
            aVar.a = cVar3;
            aVar.b = file;
            aVar.c = httpResponse;
            aVar.f = 1;
            objA = HttpResponseKt.a(httpResponse, aVar);
            if (objA != coroutine_suspended) {
                httpResponse2 = httpResponse;
                file2 = file;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            HttpResponse httpResponse4 = (HttpResponse) aVar.c;
            file2 = (File) aVar.b;
            c cVar4 = (c) aVar.a;
            kotlin.b.b(obj);
            httpResponse2 = httpResponse4;
            cVar3 = cVar4;
            objA = obj;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpResponse3 = (HttpResponse) aVar.c;
            file2 = (File) aVar.b;
            cVar2 = (c) aVar.a;
            kotlin.b.b(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        cVar2.getClass();
        MolocoLogger.info$default(molocoLogger2, "ChunkedMediaDownloader", "Downloaded full response: " + HttpMessagePropertiesKt.b(httpResponse3) + " and saved to disk: " + jLongValue + " bytes, file size: " + file2.length(), null, false, 12, null);
        return Unit.a;
        ByteWriteChannel byteWriteChannelA = FileChannelsKt.a(file2);
        aVar.a = cVar3;
        aVar.b = file2;
        aVar.c = httpResponse2;
        aVar.f = 2;
        Object objB = ByteReadChannelOperationsKt.b((ByteReadChannel) objA, byteWriteChannelA, aVar);
        if (objB != coroutine_suspended) {
            cVar2 = cVar3;
            httpResponse3 = httpResponse2;
            obj = objB;
            long jLongValue2 = ((Number) obj).longValue();
            MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
            cVar2.getClass();
            MolocoLogger.info$default(molocoLogger3, "ChunkedMediaDownloader", "Downloaded full response: " + HttpMessagePropertiesKt.b(httpResponse3) + " and saved to disk: " + jLongValue2 + " bytes, file size: " + file2.length(), null, false, 12, null);
            return Unit.a;
        }
        return coroutine_suspended;
    }

    public static final Object d(final c cVar, String str, final long j, final int i2, final String str2, b.C0335b c0335b) {
        HttpClient httpClient = cVar.d;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        AttributeKey attributeKey = HttpRequestKt.a;
        str.getClass();
        URLParserKt.b(httpRequestBuilder.a, str);
        HttpRequestRetryKt.a(httpRequestBuilder, new com.moloco.sdk.acm.db.b(cVar, 8));
        new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                HeadersBuilder headersBuilder = (HeadersBuilder) obj;
                headersBuilder.getClass();
                StringBuilder sb = new StringBuilder("bytes=");
                long j2 = j;
                sb.append(j2);
                sb.append('-');
                sb.append(Math.min(j2 + ((long) cVar.a.a), i2));
                String string = sb.toString();
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                StringBuilder sb2 = new StringBuilder("Adding ");
                HttpHeaders.a.getClass();
                String str3 = HttpHeaders.w;
                MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", ij6.q(sb2, str3, " header: ", string), null, false, 12, null);
                headersBuilder.d(str3, string);
                String str4 = str2;
                if (str4 != null) {
                    StringBuilder sb3 = new StringBuilder("Adding ");
                    String str5 = HttpHeaders.s;
                    MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", ij6.q(sb3, str5, " header: ", str4), null, false, 12, null);
                    headersBuilder.d(str5, str4);
                    StringBuilder sb4 = new StringBuilder("Adding ");
                    String str6 = HttpHeaders.n;
                    MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", ij6.q(sb4, str6, " header: ", str4), null, false, 12, null);
                    headersBuilder.d(str6, str4);
                }
                return Unit.a;
            }
        }.invoke(httpRequestBuilder.getA());
        HttpMethod.b.getClass();
        httpRequestBuilder.d(HttpMethod.c);
        return new HttpStatement(httpRequestBuilder, httpClient).b(c0335b);
    }

    public static final void e(c cVar, File file, HttpResponse httpResponse) throws IOException {
        cVar.getClass();
        Headers f3294h = httpResponse.getE();
        HttpHeaders.a.getClass();
        String str = HttpHeaders.n;
        String str2 = f3294h.get(str);
        if (str2 != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ChunkedMediaDownloader", js1.i(str, ": ", str2), null, false, 12, null);
            tm3.g(h(file), str2, Charsets.UTF_8);
        } else {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ChunkedMediaDownloader", yz0.h("No ", str, " in header"), null, false, 12, null);
            h(file).delete();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071 A[EDGE_INSN: B:43:0x0071->B:20:0x0071 BREAK  A[LOOP:0: B:26:0x0090->B:30:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008b -> B:25:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:43:0x0071
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c r18, java.io.File r19, io.ktor.client.statement.HttpResponse r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c.f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c, java.io.File, io.ktor.client.statement.HttpResponse, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static File h(File file) {
        return new File(file.getParent(), file.getName() + ".etag");
    }

    public static File i(File file) {
        return new File(file.getParent(), file.getName() + ".range");
    }

    public final boolean g(File file) {
        return file.exists() && !i(file).exists();
    }
}
