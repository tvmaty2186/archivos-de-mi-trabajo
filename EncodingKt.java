package io.ktor.utils.io.charsets;

import defpackage.at0;
import defpackage.gq9;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.r34;
import java.io.EOFException;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EncodingKt {
    public static final String a(CharsetDecoder charsetDecoder, gq9 gq9Var) throws EOFException {
        charsetDecoder.getClass();
        gq9Var.getClass();
        StringBuilder sb = new StringBuilder((int) Math.min(2147483647L, gq9Var.getBuffer().c));
        Charset charset = charsetDecoder.charset();
        charset.getClass();
        if (charset.equals(Charsets.UTF_8)) {
            sb.append((CharSequence) iw6.S(gq9Var));
        } else {
            long j = gq9Var.getBuffer().c;
            byte[] bArrC = r34.C(gq9Var, -1);
            Charset charset2 = charsetDecoder.charset();
            charset2.getClass();
            sb.append((CharSequence) new String(bArrC, charset2));
        }
        return sb.toString();
    }

    public static final void b(CharsetEncoder charsetEncoder, at0 at0Var, CharSequence charSequence, int i2, int i3) throws CharacterCodingException {
        charsetEncoder.getClass();
        at0Var.getClass();
        charSequence.getClass();
        if (i2 >= i3) {
            return;
        }
        do {
            charsetEncoder.getClass();
            charSequence.getClass();
            at0Var.getClass();
            byte[] bArrA = CharsetJVMKt.a(charsetEncoder, charSequence, i2, i3);
            at0Var.write(bArrA, 0, bArrA.length);
            int length = bArrA.length;
            if (length < 0) {
                j2b.h("Check failed.");
                return;
            }
            i2 += length;
        } while (i2 < i3);
    }
}
