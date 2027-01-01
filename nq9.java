package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nq9 extends bu4 {
    public final bxb a;
    public boolean b;
    public final lt0 c;

    public nq9(lt0 lt0Var, File file, bxb bxbVar) {
        this.a = bxbVar;
        this.c = lt0Var;
        if (file.isDirectory()) {
            return;
        }
        zg0.p("cacheDirectory must be a directory.");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.b = true;
        lt0 lt0Var = this.c;
        if (lt0Var != null) {
            i.a(lt0Var);
        }
    }

    @Override // defpackage.bu4
    public final bxb d() {
        return this.a;
    }

    @Override // defpackage.bu4
    public final synchronized lt0 h() {
        lt0 lt0Var;
        try {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            lt0Var = this.c;
            if (lt0Var == null) {
                al5 al5Var = fm3.a;
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return lt0Var;
    }
}
