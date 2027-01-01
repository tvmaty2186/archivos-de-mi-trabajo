package defpackage;

import java.io.IOException;
import java.io.InputStream;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class sy4 implements sg8 {
    public final InputStream a;

    public sy4(InputStream inputStream) {
        inputStream.getClass();
        this.a = inputStream;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.sg8
    public final long q(at0 at0Var, long j) {
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            gha.i(ij6.l(j, "byteCount (", ") < 0"));
            return 0L;
        }
        try {
            aa9 aa9VarN = at0Var.n(1);
            byte[] bArr = aa9VarN.a;
            int i2 = aa9VarN.c;
            long j2 = this.a.read(bArr, i2, (int) Math.min(j, bArr.length - i2));
            int i3 = j2 == -1 ? 0 : (int) j2;
            if (i3 == 1) {
                aa9VarN.c += i3;
                at0Var.c += (long) i3;
                return j2;
            }
            if (i3 < 0 || i3 > aa9VarN.a()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i3 + ". Should be in 0.." + aa9VarN.a()).toString());
            }
            if (i3 != 0) {
                aa9VarN.c += i3;
                at0Var.c += (long) i3;
                return j2;
            }
            if (d12.H(aa9VarN)) {
                at0Var.h();
            }
            return j2;
        } catch (AssertionError e) {
            if (e.getCause() != null) {
                String message = e.getMessage();
                if (message != null ? StringsKt.M(message, "getsockname failed", false) : false) {
                    throw new IOException(e);
                }
            }
            throw e;
        }
    }

    public final String toString() {
        return "RawSource(" + this.a + ')';
    }
}
