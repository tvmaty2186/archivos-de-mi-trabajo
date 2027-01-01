package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jx8 {
    public static ix8 a(String str, cg6 cg6Var) {
        str.getClass();
        Charset charset = Charsets.UTF_8;
        if (cg6Var != null) {
            Pattern pattern = cg6.e;
            Charset charsetA = cg6Var.a(null);
            if (charsetA == null) {
                try {
                    cg6Var = xz8.E(cg6Var + "; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    cg6Var = null;
                }
            } else {
                charset = charsetA;
            }
        }
        bt0 bt0Var = new bt0();
        charset.getClass();
        int length = str.length();
        str.getClass();
        if (length < 0) {
            gha.i(jl5.e(length, 0, "endIndex < beginIndex: ", " < "));
        } else if (length > str.length()) {
            gha.g(str.length(), js1.m(length, "endIndex > string.length: ", " > "));
        } else if (charset.equals(Charsets.UTF_8)) {
            bt0Var.B0(0, length, str);
        } else {
            byte[] bytes = str.substring(0, length).getBytes(charset);
            bytes.getClass();
            bt0Var.write(bytes, 0, bytes.length);
        }
        return new ix8(cg6Var, bt0Var.b, bt0Var);
    }

    public static ix8 b(byte[] bArr, cg6 cg6Var) {
        bArr.getClass();
        bt0 bt0Var = new bt0();
        bt0Var.write(bArr, 0, bArr.length);
        return new ix8(cg6Var, bArr.length, bt0Var);
    }
}
