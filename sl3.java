package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sl3 extends bu4 {
    public final ul7 a;
    public final fm3 b;
    public final String c;
    public final Closeable d;
    public boolean e;
    public in8 f;

    public sl3(ul7 ul7Var, fm3 fm3Var, String str, Closeable closeable) {
        this.a = ul7Var;
        this.b = fm3Var;
        this.c = str;
        this.d = closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.e = true;
            in8 in8Var = this.f;
            if (in8Var != null) {
                i.a(in8Var);
            }
            Closeable closeable = this.d;
            if (closeable != null) {
                i.a(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.bu4
    public final bxb d() {
        return null;
    }

    @Override // defpackage.bu4
    public final synchronized lt0 h() {
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        in8 in8Var = this.f;
        if (in8Var != null) {
            return in8Var;
        }
        in8 in8VarD = sa2.d(this.b.l(this.a));
        this.f = in8VarD;
        return in8VarD;
    }
}
