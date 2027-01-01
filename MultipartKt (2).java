package io.ktor.http.cio;

import defpackage.bw0;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.m55;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.CountedByteReadChannel;
import io.ktor.utils.io.core.StringsKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MultipartKt {
    public static final bw0 a = new bw0(StringsKt.b("\r\n", Charsets.UTF_8), 0);
    public static final bw0 b = new bw0(new byte[]{45, 45});

    /* JADX WARN: Code duplicated, block: B:74:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x019b, code lost:
    
        if (r0 == r7) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.bw0 r27, io.ktor.utils.io.CountedByteReadChannel r28, io.ktor.utils.io.ByteChannel r29, io.ktor.http.cio.HttpHeadersMap r30, long r31, kotlin.coroutines.jvm.internal.ContinuationImpl r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.a(bw0, io.ktor.utils.io.CountedByteReadChannel, io.ktor.utils.io.ByteChannel, io.ktor.http.cio.HttpHeadersMap, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(CountedByteReadChannel countedByteReadChannel, ContinuationImpl continuationImpl) throws Throwable {
        MultipartKt$parsePartHeadersImpl$1 multipartKt$parsePartHeadersImpl$1;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        if (continuationImpl instanceof MultipartKt$parsePartHeadersImpl$1) {
            multipartKt$parsePartHeadersImpl$1 = (MultipartKt$parsePartHeadersImpl$1) continuationImpl;
            int i2 = multipartKt$parsePartHeadersImpl$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                multipartKt$parsePartHeadersImpl$1.label = i2 - Integer.MIN_VALUE;
            } else {
                multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuationImpl);
            }
        } else {
            multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuationImpl);
        }
        Object obj = multipartKt$parsePartHeadersImpl$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = multipartKt$parsePartHeadersImpl$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(0);
            try {
                multipartKt$parsePartHeadersImpl$1.L$0 = charArrayBuilder2;
                multipartKt$parsePartHeadersImpl$1.label = 1;
                Object objC = HttpParserKt.c(countedByteReadChannel, charArrayBuilder2, new MutableRange(), multipartKt$parsePartHeadersImpl$1);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objC;
                charArrayBuilder = charArrayBuilder2;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder2;
                charArrayBuilder.e();
                throw th;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = (CharArrayBuilder) multipartKt$parsePartHeadersImpl$1.L$0;
            try {
                kotlin.b.b(obj);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder.e();
                throw th;
            }
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) obj;
        if (httpHeadersMap != null) {
            return httpHeadersMap;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    public static final void c(Ref$IntRef ref$IntRef, byte[] bArr, byte b2) throws IOException {
        int i2 = ref$IntRef.element;
        if (i2 >= bArr.length) {
            ho3.h("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            ref$IntRef.element = i2 + 1;
            bArr[i2] = b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ByteReadChannel byteReadChannel, bw0 bw0Var, ContinuationImpl continuationImpl) {
        MultipartKt$skipIfFoundReadCount$1 multipartKt$skipIfFoundReadCount$1;
        if (continuationImpl instanceof MultipartKt$skipIfFoundReadCount$1) {
            multipartKt$skipIfFoundReadCount$1 = (MultipartKt$skipIfFoundReadCount$1) continuationImpl;
            int i2 = multipartKt$skipIfFoundReadCount$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                multipartKt$skipIfFoundReadCount$1.label = i2 - Integer.MIN_VALUE;
            } else {
                multipartKt$skipIfFoundReadCount$1 = new MultipartKt$skipIfFoundReadCount$1(continuationImpl);
            }
        } else {
            multipartKt$skipIfFoundReadCount$1 = new MultipartKt$skipIfFoundReadCount$1(continuationImpl);
        }
        Object objV = multipartKt$skipIfFoundReadCount$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = multipartKt$skipIfFoundReadCount$1.label;
        if (i3 == 0) {
            kotlin.b.b(objV);
            multipartKt$skipIfFoundReadCount$1.L$0 = bw0Var;
            multipartKt$skipIfFoundReadCount$1.label = 1;
            objV = ByteReadChannelOperationsKt.v(byteReadChannel, bw0Var, multipartKt$skipIfFoundReadCount$1);
            if (objV == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bw0Var = (bw0) multipartKt$skipIfFoundReadCount$1.L$0;
            kotlin.b.b(objV);
        }
        return Boxing.boxLong(((Boolean) objV).booleanValue() ? bw0Var.a.length : 0L);
    }
}
