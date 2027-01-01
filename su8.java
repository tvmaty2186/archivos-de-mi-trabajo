package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.text.Charsets;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class su8 {
    public static ru8 a(cg6 cg6Var, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        Util.checkOffsetAndCount(bArr.length, i2, i3);
        return new ru8(cg6Var, bArr, i3, i2);
    }

    public static ru8 b(String str, cg6 cg6Var) {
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
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return a(cg6Var, bytes, 0, bytes.length);
    }

    public static ru8 c(su8 su8Var, cg6 cg6Var, byte[] bArr, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        int length = bArr.length;
        su8Var.getClass();
        bArr.getClass();
        return a(cg6Var, bArr, i2, length);
    }

    public static /* synthetic */ ru8 d(su8 su8Var, byte[] bArr, cg6 cg6Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            cg6Var = null;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        int length = bArr.length;
        su8Var.getClass();
        return a(cg6Var, bArr, i2, length);
    }
}
