package defpackage;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i86 extends cwb {
    public final boolean l;
    public final ida m;
    public final gda n;
    public e86 o;
    public c86 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public i86(af0 af0Var, boolean z) {
        super(af0Var);
        this.l = z && af0Var.i();
        this.m = new ida();
        this.n = new gda();
        lda ldaVarG = af0Var.g();
        if (ldaVarG == null) {
            this.o = new e86(new g86(af0Var.h()), ida.p, e86.e);
        } else {
            this.o = new e86(ldaVarG, null, null);
            this.s = true;
        }
    }

    @Override // defpackage.cwb
    public final void A() {
        if (this.l) {
            return;
        }
        this.q = true;
        x(null, this.k);
    }

    @Override // defpackage.af0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final c86 b(xe6 xe6Var, e52 e52Var, long j) {
        c86 c86Var = new c86(xe6Var, e52Var, j);
        bxb.m(c86Var.d == null);
        af0 af0Var = this.k;
        c86Var.d = af0Var;
        if (!this.r) {
            this.p = c86Var;
            if (!this.q) {
                this.q = true;
                x(null, af0Var);
            }
            return c86Var;
        }
        Object obj = xe6Var.a;
        if (this.o.d != null && obj.equals(e86.e)) {
            obj = this.o.d;
        }
        c86Var.a(xe6Var.a(obj));
        return c86Var;
    }

    public final boolean C(long j) {
        c86 c86Var = this.p;
        int iB = this.o.b(c86Var.a.a);
        if (iB == -1) {
            return false;
        }
        e86 e86Var = this.o;
        gda gdaVar = this.n;
        e86Var.f(iB, gdaVar, false);
        long j2 = gdaVar.d;
        if (j2 != C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        c86Var.g = j;
        return true;
    }

    @Override // defpackage.af0
    public final void n(je6 je6Var) {
        c86 c86Var = (c86) je6Var;
        if (c86Var.e != null) {
            af0 af0Var = c86Var.d;
            af0Var.getClass();
            af0Var.n(c86Var.e);
        }
        if (je6Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.tl1, defpackage.af0
    public final void p() {
        this.r = false;
        this.q = false;
        super.p();
    }

    @Override // defpackage.cwb, defpackage.af0
    public final void s(ud6 ud6Var) {
        if (this.s) {
            e86 e86Var = this.o;
            this.o = new e86(new f18(this.o.b, ud6Var), e86Var.c, e86Var.d);
        } else {
            this.o = new e86(new g86(ud6Var), ida.p, e86.e);
        }
        this.k.s(ud6Var);
    }

    @Override // defpackage.cwb
    public final xe6 y(xe6 xe6Var) {
        Object obj = xe6Var.a;
        Object obj2 = this.o.d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = e86.e;
        }
        return xe6Var.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.cwb
    public final void z(lda ldaVar) {
        long j;
        e86 e86Var;
        xe6 xe6VarA;
        e86 e86Var2;
        if (this.r) {
            e86 e86Var3 = this.o;
            this.o = new e86(ldaVar, e86Var3.c, e86Var3.d);
            c86 c86Var = this.p;
            if (c86Var != null) {
                C(c86Var.g);
            }
        } else {
            if (!ldaVar.p()) {
                ida idaVar = this.m;
                ldaVar.n(0, idaVar);
                long j2 = idaVar.k;
                Object obj = idaVar.a;
                c86 c86Var2 = this.p;
                if (c86Var2 != null) {
                    long j3 = c86Var2.b;
                    e86 e86Var4 = this.o;
                    Object obj2 = c86Var2.a.a;
                    gda gdaVar = this.n;
                    e86Var4.g(obj2, gdaVar);
                    long j4 = gdaVar.e + j3;
                    this.o.m(0, idaVar, 0L);
                    if (j4 != idaVar.k) {
                        j = j4;
                    } else {
                        j = j2;
                    }
                } else {
                    j = j2;
                }
                Pair pairI = ldaVar.i(this.m, this.n, 0, j);
                Object obj3 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.s) {
                    e86 e86Var5 = this.o;
                    e86Var = new e86(ldaVar, e86Var5.c, e86Var5.d);
                } else {
                    e86Var = new e86(ldaVar, obj, obj3);
                }
                this.o = e86Var;
                c86 c86Var3 = this.p;
                if (c86Var3 != null && C(jLongValue)) {
                    xe6 xe6Var = c86Var3.a;
                    Object obj4 = xe6Var.a;
                    if (this.o.d != null && obj4.equals(e86.e)) {
                        obj4 = this.o.d;
                    }
                    xe6VarA = xe6Var.a(obj4);
                }
                this.s = true;
                this.r = true;
                m(this.o);
                if (xe6VarA != null) {
                    c86 c86Var4 = this.p;
                    c86Var4.getClass();
                    c86Var4.a(xe6VarA);
                }
            }
            if (this.s) {
                e86 e86Var6 = this.o;
                e86Var2 = new e86(ldaVar, e86Var6.c, e86Var6.d);
            } else {
                e86Var2 = new e86(ldaVar, ida.p, e86.e);
            }
            this.o = e86Var2;
        }
        xe6VarA = null;
        this.s = true;
        this.r = true;
        m(this.o);
        if (xe6VarA != null) {
            c86 c86Var5 = this.p;
            c86Var5.getClass();
            c86Var5.a(xe6VarA);
        }
    }

    @Override // defpackage.tl1, defpackage.af0
    public final void j() {
    }
}
