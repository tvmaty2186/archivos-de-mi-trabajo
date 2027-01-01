package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class p34 implements w2a {
    public final SQLiteProgram a;

    public p34(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.a = sQLiteProgram;
    }

    @Override // defpackage.w2a
    public final void V(int i2, double d) {
        this.a.bindDouble(i2, d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.w2a
    public final void e(int i2, long j) {
        this.a.bindLong(i2, j);
    }

    @Override // defpackage.w2a
    public final void f(int i2, byte[] bArr) {
        bArr.getClass();
        this.a.bindBlob(i2, bArr);
    }

    @Override // defpackage.w2a
    public final void g(int i2) {
        this.a.bindNull(i2);
    }

    @Override // defpackage.w2a
    public final void t(int i2, String str) {
        str.getClass();
        this.a.bindString(i2, str);
    }
}
