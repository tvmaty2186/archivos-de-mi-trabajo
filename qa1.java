package defpackage;

import com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qa1 extends dwb {
    public final long l;
    public final long m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final ArrayList q;
    public final jda r;
    public oa1 s;
    public ClippingMediaSource$IllegalClippingException t;
    public long u;
    public long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa1(bf0 bf0Var, long j, long j2, boolean z, boolean z2, boolean z3) {
        super(bf0Var);
        bf0Var.getClass();
        jna.d(j >= 0);
        this.l = j;
        this.m = j2;
        this.n = z;
        this.o = z2;
        this.p = z3;
        this.q = new ArrayList();
        this.r = new jda();
    }

    @Override // defpackage.bf0
    public final ke6 a(ye6 ye6Var, e52 e52Var, long j) {
        la1 la1Var = new la1(this.k.a(ye6Var, e52Var, j), this.n, this.u, this.v);
        this.q.add(la1Var);
        return la1Var;
    }

    @Override // defpackage.ul1, defpackage.bf0
    public final void i() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.t;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        super.i();
    }

    @Override // defpackage.bf0
    public final void m(ke6 ke6Var) {
        ArrayList arrayList = this.q;
        jna.h(arrayList.remove(ke6Var));
        this.k.m(((la1) ke6Var).a);
        if (!arrayList.isEmpty() || this.o) {
            return;
        }
        oa1 oa1Var = this.s;
        oa1Var.getClass();
        z(oa1Var.b);
    }

    @Override // defpackage.ul1, defpackage.bf0
    public final void o() {
        super.o();
        this.t = null;
        this.s = null;
    }

    @Override // defpackage.dwb
    public final void x(kda kdaVar) {
        if (this.t != null) {
            return;
        }
        z(kdaVar);
    }

    public final void z(kda kdaVar) {
        long j;
        long j2;
        long j3;
        jda jdaVar = this.r;
        kdaVar.n(0, jdaVar);
        long j4 = jdaVar.p;
        oa1 oa1Var = this.s;
        long j5 = this.m;
        ArrayList arrayList = this.q;
        if (oa1Var == null || arrayList.isEmpty() || this.o) {
            boolean z = this.p;
            j = this.l;
            if (z) {
                long j6 = jdaVar.l;
                j += j6;
                j2 = j6 + j5;
            } else {
                j2 = j5;
            }
            this.u = j4 + j;
            this.v = j5 != Long.MIN_VALUE ? j4 + j2 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                la1 la1Var = (la1) arrayList.get(i2);
                long j7 = this.u;
                long j8 = this.v;
                la1Var.e = j7;
                la1Var.f = j8;
            }
            j3 = j2;
        } else {
            j = this.u - j4;
            j3 = j5 != Long.MIN_VALUE ? this.v - j4 : Long.MIN_VALUE;
        }
        try {
            oa1 oa1Var2 = new oa1(kdaVar, j, j3);
            this.s = oa1Var2;
            l(oa1Var2);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.t = e;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((la1) arrayList.get(i3)).g = this.t;
            }
        }
    }
}
