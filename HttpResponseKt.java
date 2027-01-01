package io.ktor.client.statement;

import defpackage.c81;
import defpackage.ema;
import defpackage.gq9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.wq8;
import io.ktor.client.call.HttpClientCall;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpResponseKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpResponseKt$bodyAsChannel$1 httpResponseKt$bodyAsChannel$1;
        ema emaVarC;
        if (continuationImpl instanceof HttpResponseKt$bodyAsChannel$1) {
            httpResponseKt$bodyAsChannel$1 = (HttpResponseKt$bodyAsChannel$1) continuationImpl;
            int i2 = httpResponseKt$bodyAsChannel$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpResponseKt$bodyAsChannel$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpResponseKt$bodyAsChannel$1 = new HttpResponseKt$bodyAsChannel$1(continuationImpl);
            }
        } else {
            httpResponseKt$bodyAsChannel$1 = new HttpResponseKt$bodyAsChannel$1(continuationImpl);
        }
        Object objA = httpResponseKt$bodyAsChannel$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpResponseKt$bodyAsChannel$1.label;
        if (i3 == 0) {
            b.b(objA);
            HttpClientCall a = httpResponse.getA();
            c81 c81VarA = wq8.a(ByteReadChannel.class);
            try {
                emaVarC = wq8.c(ByteReadChannel.class);
            } catch (Throwable unused) {
                emaVarC = null;
            }
            TypeInfo typeInfo = new TypeInfo(c81VarA, emaVarC);
            httpResponseKt$bodyAsChannel$1.label = 1;
            objA = a.a(typeInfo, httpResponseKt$bodyAsChannel$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objA);
        }
        if (objA != null) {
            return (ByteReadChannel) objA;
        }
        j2b.o("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(HttpResponse httpResponse, Charset charset, ContinuationImpl continuationImpl) {
        HttpResponseKt$bodyAsText$1 httpResponseKt$bodyAsText$1;
        ContentType contentTypeA;
        ema emaVarC;
        CharsetDecoder charsetDecoder;
        if (continuationImpl instanceof HttpResponseKt$bodyAsText$1) {
            httpResponseKt$bodyAsText$1 = (HttpResponseKt$bodyAsText$1) continuationImpl;
            int i2 = httpResponseKt$bodyAsText$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpResponseKt$bodyAsText$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuationImpl);
            }
        } else {
            httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuationImpl);
        }
        Object objA = httpResponseKt$bodyAsText$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpResponseKt$bodyAsText$1.label;
        if (i3 == 0) {
            b.b(objA);
            httpResponse.getClass();
            Headers f3294h = httpResponse.getF3294h();
            HttpHeaders.a.getClass();
            String str = f3294h.get(HttpHeaders.k);
            if (str != null) {
                ContentType.f.getClass();
                contentTypeA = ContentType.Companion.a(str);
            } else {
                contentTypeA = null;
            }
            Charset charsetA = contentTypeA != null ? ContentTypesKt.a(contentTypeA) : null;
            if (charsetA != null) {
                charset = charsetA;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            HttpClientCall a = httpResponse.getA();
            c81 c81VarA = wq8.a(gq9.class);
            try {
                emaVarC = wq8.c(gq9.class);
            } catch (Throwable unused) {
                emaVarC = null;
            }
            TypeInfo typeInfo = new TypeInfo(c81VarA, emaVarC);
            httpResponseKt$bodyAsText$1.L$0 = charsetDecoderNewDecoder;
            httpResponseKt$bodyAsText$1.label = 1;
            objA = a.a(typeInfo, httpResponseKt$bodyAsText$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charsetDecoder = (CharsetDecoder) httpResponseKt$bodyAsText$1.L$0;
            b.b(objA);
        }
        if (objA != null) {
            charsetDecoder.getClass();
            return EncodingKt.a(charsetDecoder, (gq9) objA);
        }
        j2b.o("null cannot be cast to non-null type kotlinx.io.Source");
        return null;
    }
}
