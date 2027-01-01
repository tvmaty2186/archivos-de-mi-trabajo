package defpackage;

import androidx.room.coroutines.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e38 implements n29 {
    public final n29 a;
    public final long b;
    public final /* synthetic */ f c;

    public e38(f fVar, n29 n29Var) {
        n29Var.getClass();
        this.c = fVar;
        this.a = n29Var;
        this.b = zba.a();
    }

    @Override // defpackage.n29
    public final boolean N() {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            return this.a.N();
        }
        l8c.x(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.n29
    public final void a0(int i2, String str) {
        str.getClass();
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            this.a.a0(i2, str);
        } else {
            l8c.x(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            this.a.close();
        } else {
            l8c.x(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.n29
    public final void e(int i2, long j) {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            this.a.e(i2, j);
        } else {
            l8c.x(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.n29
    public final void f(int i2, byte[] bArr) {
        bArr.getClass();
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            this.a.f(i2, bArr);
        } else {
            l8c.x(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.n29
    public final void g(int i2) {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            this.a.g(i2);
        } else {
            l8c.x(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.n29
    public final byte[] getBlob(int i2) {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            return this.a.getBlob(i2);
        }
        l8c.x(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.n29
    public final int getColumnCount() {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            return this.a.getColumnCount();
        }
        l8c.x(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.n29
    public final String getColumnName(int i2) {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            return this.a.getColumnName(i2);
        }
        l8c.x(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.n29
    public final long getLong(int i2) {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            return this.a.getLong(i2);
        }
        l8c.x(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.n29
    public final boolean isNull(int i2) {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            return this.a.isNull(i2);
        }
        l8c.x(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.n29
    public final void reset() {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            this.a.reset();
        } else {
            l8c.x(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.n29
    public final String t0(int i2) {
        if (this.c.e.get()) {
            l8c.x(21, "Statement is recycled");
            throw null;
        }
        if (this.b == zba.a()) {
            return this.a.t0(i2);
        }
        l8c.x(21, "Attempted to use statement on a different thread");
        throw null;
    }
}
