package defpackage;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j86 extends dwb {
    public final boolean l;
    public final jda m;
    public final hda n;
    public f86 o;
    public d86 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public j86(bf0 bf0Var, boolean z) {
        super(bf0Var);
        this.l = z && bf0Var.h();
        this.m = new jda();
        this.n = new hda();
        kda kdaVarF = bf0Var.f();
        if (kdaVarF == null) {
            this.o = new f86(new h86(bf0Var.g()), jda.q, f86.e);
        } else {
            this.o = new f86(kdaVarF, null, null);
            this.s = true;
        }
    }

    public final void A(long j) {
        d86 d86Var = this.p;
        int iB = this.o.b(d86Var.a.a);
        if (iB == -1) {
            return;
        }
        f86 f86Var = this.o;
        hda hdaVar = this.n;
        f86Var.f(iB, hdaVar, false);
        long j2 = hdaVar.d;
        if (j2 != C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        d86Var.g = j;
    }

    @Override // defpackage.bf0
    public final void m(ke6 ke6Var) {
        d86 d86Var = (d86) ke6Var;
        if (d86Var.e != null) {
            bf0 bf0Var = d86Var.d;
            bf0Var.getClass();
            bf0Var.m(d86Var.e);
        }
        if (ke6Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.ul1, defpackage.bf0
    public final void o() {
        this.r = false;
        this.q = false;
        super.o();
    }

    @Override // defpackage.dwb
    public final ye6 w(ye6 ye6Var) {
        Object obj = ye6Var.a;
        Object obj2 = this.o.d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = f86.e;
        }
        return ye6Var.b(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.dwb
    public final void x(kda kdaVar) {
        long j;
        f86 f86Var;
        ye6 ye6VarB;
        f86 f86Var2;
        if (this.r) {
            f86 f86Var3 = this.o;
            this.o = new f86(kdaVar, f86Var3.c, f86Var3.d);
            d86 d86Var = this.p;
            if (d86Var != null) {
                A(d86Var.g);
            }
        } else {
            boolean zP = kdaVar.p();
            Object obj = f86.e;
            if (!zP) {
                jda jdaVar = this.m;
                kdaVar.n(0, jdaVar);
                long j2 = jdaVar.l;
                Object obj2 = jdaVar.a;
                d86 d86Var2 = this.p;
                if (d86Var2 != null) {
                    long j3 = d86Var2.b;
                    f86 f86Var4 = this.o;
                    Object obj3 = d86Var2.a.a;
                    hda hdaVar = this.n;
                    f86Var4.g(obj3, hdaVar);
                    long j4 = hdaVar.e + j3;
                    this.o.m(0, jdaVar, 0L);
                    if (j4 != jdaVar.l) {
                        j = j4;
                    } else {
                        j = j2;
                    }
                } else {
                    j = j2;
                }
                Pair pairI = kdaVar.i(this.m, this.n, 0, j);
                Object obj4 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.s) {
                    f86 f86Var5 = this.o;
                    f86Var = new f86(kdaVar, f86Var5.c, f86Var5.d);
                } else {
                    f86Var = new f86(kdaVar, obj2, obj4);
                }
                this.o = f86Var;
                d86 d86Var3 = this.p;
                if (d86Var3 != null) {
                    A(jLongValue);
                    ye6 ye6Var = d86Var3.a;
                    Object obj5 = ye6Var.a;
                    if (this.o.d != null && obj5.equals(obj)) {
                        obj5 = this.o.d;
                    }
                    ye6VarB = ye6Var.b(obj5);
                }
                this.s = true;
                this.r = true;
                l(this.o);
                if (ye6VarB != null) {
                    d86 d86Var4 = this.p;
                    d86Var4.getClass();
                    d86Var4.e(ye6VarB);
                }
            }
            if (this.s) {
                f86 f86Var6 = this.o;
                f86Var2 = new f86(kdaVar, f86Var6.c, f86Var6.d);
            } else {
                f86Var2 = new f86(kdaVar, jda.q, obj);
            }
            this.o = f86Var2;
        }
        ye6VarB = null;
        this.s = true;
        this.r = true;
        l(this.o);
        if (ye6VarB != null) {
            d86 d86Var5 = this.p;
            d86Var5.getClass();
            d86Var5.e(ye6VarB);
        }
    }

    @Override // defpackage.dwb
    public final void y() {
        if (this.l) {
            return;
        }
        this.q = true;
        v(null, this.k);
    }

    @Override // defpackage.bf0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final d86 a(ye6 ye6Var, e52 e52Var, long j) {
        d86 d86Var = new d86(ye6Var, e52Var, j);
        jna.h(d86Var.d == null);
        bf0 bf0Var = this.k;
        d86Var.d = bf0Var;
        if (!this.r) {
            this.p = d86Var;
            if (!this.q) {
                this.q = true;
                v(null, bf0Var);
            }
            return d86Var;
        }
        Object obj = ye6Var.a;
        if (this.o.d != null && obj.equals(f86.e)) {
            obj = this.o.d;
        }
        d86Var.e(ye6Var.b(obj));
        return d86Var;
    }

    @Override // defpackage.ul1, defpackage.bf0
    public final void i() {
    }
}
