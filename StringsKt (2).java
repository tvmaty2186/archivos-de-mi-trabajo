package io.ktor.utils.io.core;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.aa9;
import defpackage.at0;
import defpackage.d12;
import defpackage.e1;
import defpackage.gq9;
import defpackage.i1;
import defpackage.iw6;
import defpackage.js1;
import defpackage.zg0;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringsKt {
    public static String a(gq9 gq9Var, Charset charset, int i2) {
        if ((i2 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        gq9Var.getClass();
        charset.getClass();
        return charset.equals(Charsets.UTF_8) ? iw6.S(gq9Var) : EncodingKt.a(charset.newDecoder(), gq9Var);
    }

    public static final byte[] b(String str, Charset charset) throws CharacterCodingException {
        str.getClass();
        charset.getClass();
        Charset charset2 = Charsets.UTF_8;
        if (!charset.equals(charset2)) {
            return CharsetJVMKt.a(charset.newEncoder(), str, 0, str.length());
        }
        int length = str.length();
        e1 e1Var = i1.Companion;
        int length2 = str.length();
        e1Var.getClass();
        e1.a(0, length, length2);
        CharsetEncoder charsetEncoderNewEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, 0, length));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            bArrArray.getClass();
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                bArrArray2.getClass();
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static void c(at0 at0Var, CharSequence charSequence) {
        long j;
        long j2;
        int length = charSequence.length();
        Charset charset = Charsets.UTF_8;
        at0Var.getClass();
        charSequence.getClass();
        charset.getClass();
        String string = charSequence.toString();
        string.getClass();
        d12.g(string.length(), 0L, length);
        int i2 = 0;
        while (i2 < length) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            char cCharAt = string.charAt(i2);
            ref$IntRef.element = cCharAt;
            if (cCharAt < 128) {
                aa9 aa9VarN = at0Var.n(1);
                byte[] bArr = aa9VarN.a;
                int i3 = -i2;
                int iMin = Math.min(length, aa9VarN.a() + i2);
                bArr[aa9VarN.c + i2 + i3] = (byte) ref$IntRef.element;
                i2++;
                while (i2 < iMin) {
                    char cCharAt2 = string.charAt(i2);
                    ref$IntRef.element = cCharAt2;
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[aa9VarN.c + i2 + i3] = (byte) cCharAt2;
                    i2++;
                }
                int i4 = i3 + i2;
                if (i4 == 1) {
                    aa9VarN.c += i4;
                    at0Var.c += (long) i4;
                } else if (i4 < 0 || i4 > aa9VarN.a()) {
                    zg0.l(aa9VarN.a(), js1.m(i4, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return;
                } else if (i4 != 0) {
                    aa9VarN.c += i4;
                    at0Var.c += (long) i4;
                } else if (d12.H(aa9VarN)) {
                    at0Var.h();
                }
            } else {
                if (cCharAt < 2048) {
                    aa9 aa9VarN2 = at0Var.n(2);
                    int i5 = ref$IntRef.element;
                    byte[] bArr2 = aa9VarN2.a;
                    int i6 = aa9VarN2.c;
                    bArr2[i6] = (byte) ((i5 >> 6) | 192);
                    bArr2[i6 + 1] = (byte) ((i5 & 63) | 128);
                    aa9VarN2.c = i6 + 2;
                    j = at0Var.c;
                    j2 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    aa9 aa9VarN3 = at0Var.n(3);
                    int i7 = ref$IntRef.element;
                    byte[] bArr3 = aa9VarN3.a;
                    int i8 = aa9VarN3.c;
                    bArr3[i8] = (byte) ((i7 >> 12) | 224);
                    bArr3[i8 + 1] = (byte) (((i7 >> 6) & 63) | 128);
                    bArr3[i8 + 2] = (byte) ((i7 & 63) | 128);
                    aa9VarN3.c = i8 + 3;
                    j = at0Var.c;
                    j2 = 3;
                } else {
                    int i9 = i2 + 1;
                    char cCharAt3 = i9 < length ? string.charAt(i9) : (char) 0;
                    int i10 = ref$IntRef.element;
                    if (i10 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        at0Var.p(Utf8.REPLACEMENT_BYTE);
                        i2 = i9;
                    } else {
                        int i11 = (((i10 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        aa9 aa9VarN4 = at0Var.n(4);
                        byte b = (byte) ((i11 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        byte[] bArr4 = aa9VarN4.a;
                        int i12 = aa9VarN4.c;
                        bArr4[i12] = b;
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        aa9VarN4.c = i12 + 4;
                        at0Var.c += 4;
                        i2 += 2;
                    }
                }
                at0Var.c = j + j2;
                i2++;
            }
        }
    }
}
