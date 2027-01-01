package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dw2 implements jv2 {
    public final File b;
    public final long c;
    public cw2 e;
    public final b72 d = new b72(7);
    public final ah6 a = new ah6(14);

    public dw2(File file, long j) {
        this.b = file;
        this.c = j;
    }

    @Override // defpackage.jv2
    public final File a(ll5 ll5Var) {
        String strY = this.a.y(ll5Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(ll5Var);
        }
        try {
            h9c h9cVarI = d().i(strY);
            if (h9cVarI != null) {
                return ((File[]) h9cVarI.b)[0];
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // defpackage.jv2
    public final void b(ll5 ll5Var) {
        try {
            d().U(this.a.y(ll5Var));
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.jv2
    public final void c(ll5 ll5Var, iv2 iv2Var) {
        qv2 qv2Var;
        String strY = this.a.y(ll5Var);
        b72 b72Var = this.d;
        synchronized (b72Var) {
            qv2Var = (qv2) ((HashMap) b72Var.b).get(strY);
            if (qv2Var == null) {
                opb opbVar = (opb) b72Var.c;
                synchronized (((ArrayDeque) opbVar.b)) {
                    qv2Var = (qv2) ((ArrayDeque) opbVar.b).poll();
                }
                if (qv2Var == null) {
                    qv2Var = new qv2();
                }
                ((HashMap) b72Var.b).put(strY, qv2Var);
            }
            qv2Var.b++;
        }
        qv2Var.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(ll5Var);
            }
            try {
                cw2 cw2VarD = d();
                if (cw2VarD.i(strY) == null) {
                    h20 h20VarD = cw2VarD.d(strY);
                    if (h20VarD == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strY));
                    }
                    try {
                        if (iv2Var.i(h20VarD.h())) {
                            cw2.a((cw2) h20VarD.d, h20VarD, true);
                            h20VarD.a = true;
                        }
                        if (!h20VarD.a) {
                            h20VarD.b();
                        }
                    } catch (Throwable th) {
                        if (!h20VarD.a) {
                            try {
                                h20VarD.b();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException unused2) {
            }
            this.d.I(strY);
        } catch (Throwable th2) {
            this.d.I(strY);
            throw th2;
        }
    }

    public final synchronized cw2 d() {
        try {
            if (this.e == null) {
                this.e = cw2.m(this.c, this.b);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
