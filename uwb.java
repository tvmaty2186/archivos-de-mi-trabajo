package defpackage;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import kotlin.collections.CollectionsKt;
import okio.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class uwb extends fm3 {
    public static final ul7 e;
    public final ul7 b;
    public final fm3 c;
    public final LinkedHashMap d;

    static {
        String str = ul7.b;
        e = nl4.x("/");
    }

    public uwb(ul7 ul7Var, fm3 fm3Var, LinkedHashMap linkedHashMap) {
        this.b = ul7Var;
        this.c = fm3Var;
        this.d = linkedHashMap;
    }

    @Override // defpackage.fm3
    public final im9 a(ul7 ul7Var) throws IOException {
        ul7Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.fm3
    public final void b(ul7 ul7Var, ul7 ul7Var2) throws IOException {
        ul7Var.getClass();
        ul7Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.fm3
    public final void c(ul7 ul7Var) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.fm3
    public final void d(ul7 ul7Var) throws IOException {
        ul7Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.fm3
    public final List g(ul7 ul7Var) throws IOException {
        ul7 ul7Var2 = e;
        ul7Var2.getClass();
        twb twbVar = (twb) this.d.get(e.b(ul7Var2, ul7Var, true));
        if (twbVar == null) {
            j2b.g(ul7Var, "not a directory: ");
            return null;
        }
        List listQ0 = CollectionsKt.q0(twbVar.f4239h);
        listQ0.getClass();
        return listQ0;
    }

    @Override // defpackage.fm3
    public final ef2 i(ul7 ul7Var) throws Throwable {
        ef2 ef2VarE;
        Throwable th;
        ul7Var.getClass();
        ul7 ul7Var2 = e;
        ul7Var2.getClass();
        twb twbVar = (twb) this.d.get(e.b(ul7Var2, ul7Var, true));
        Throwable th2 = null;
        if (twbVar == null) {
            return null;
        }
        long j = twbVar.g;
        boolean z = twbVar.b;
        ef2 ef2Var = new ef2(!z, z, null, z ? null : Long.valueOf(twbVar.d), null, twbVar.f, null);
        if (j == -1) {
            return ef2Var;
        }
        zk5 zk5VarJ = this.c.j(this.b);
        try {
            in8 in8Var = new in8(zk5VarJ.h(j));
            try {
                ef2VarE = b.e(in8Var, ef2Var);
                ef2VarE.getClass();
                try {
                    in8Var.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                try {
                    in8Var.close();
                } catch (Throwable th5) {
                    nd3.a(th4, th5);
                }
                th = th4;
                ef2VarE = null;
            }
            if (th != null) {
                throw th;
            }
            ef2VarE.getClass();
            try {
                zk5VarJ.close();
            } catch (Throwable th6) {
                th2 = th6;
            }
            if (th2 != null) {
                throw th2;
            }
            ef2VarE.getClass();
            return ef2VarE;
        } catch (Throwable th7) {
            if (zk5VarJ != null) {
                try {
                    zk5VarJ.close();
                } catch (Throwable th8) {
                    nd3.a(th7, th8);
                }
            }
            th2 = th7;
            ef2VarE = null;
        }
    }

    @Override // defpackage.fm3
    public final zk5 j(ul7 ul7Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // defpackage.fm3
    public final im9 k(ul7 ul7Var) throws IOException {
        ul7Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.fm3
    public final fq9 l(ul7 ul7Var) throws Throwable {
        Throwable th;
        in8 in8Var;
        ul7Var.getClass();
        ul7 ul7Var2 = e;
        ul7Var2.getClass();
        twb twbVar = (twb) this.d.get(e.b(ul7Var2, ul7Var, true));
        if (twbVar == null) {
            m53.h(ul7Var, "no such file: ");
            return null;
        }
        long j = twbVar.d;
        zk5 zk5VarJ = this.c.j(this.b);
        try {
            in8Var = new in8(zk5VarJ.h(twbVar.g));
            try {
                zk5VarJ.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (zk5VarJ != null) {
                try {
                    zk5VarJ.close();
                } catch (Throwable th4) {
                    nd3.a(th3, th4);
                }
            }
            th = th3;
            in8Var = null;
        }
        if (th != null) {
            throw th;
        }
        in8Var.getClass();
        b.e(in8Var, null);
        if (twbVar.e == 0) {
            return new ip3(in8Var, j, true);
        }
        return new ip3(new mx4(new in8(new ip3(in8Var, twbVar.c, true)), new Inflater(true)), j, false);
    }
}
