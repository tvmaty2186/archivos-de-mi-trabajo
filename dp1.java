package defpackage;

import java.io.FilterInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dp1 extends FilterInputStream {
    public boolean a;

    public dp1(cz6 cz6Var) {
        super(cz6Var);
        this.a = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a || ((FilterInputStream) this).in == null) {
            return;
        }
        try {
            int i2 = uv0.a;
            while (read(new byte[8192]) != -1) {
            }
            ((FilterInputStream) this).in.close();
        } finally {
            this.a = true;
        }
    }
}
