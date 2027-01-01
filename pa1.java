package defpackage;

import io.bidmachine.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class pa1 extends cwb {
    public final long l;
    public final boolean m;
    public final ArrayList n;
    public final ida o;
    public na1 p;
    public ClippingMediaSource$IllegalClippingException q;
    public long r;
    public long s;

    public pa1(ma1 ma1Var) {
        super(ma1Var.a);
        this.l = ma1Var.b;
        this.m = ma1Var.c;
        this.n = new ArrayList();
        this.o = new ida();
    }

    public final void B(lda ldaVar) {
        long j;
        ida idaVar = this.o;
        ldaVar.n(0, idaVar);
        long j2 = idaVar.o;
        na1 na1Var = this.p;
        long j3 = this.l;
        ArrayList arrayList = this.n;
        if (na1Var == null || arrayList.isEmpty()) {
            this.r = j2;
            this.s = j3 != Long.MIN_VALUE ? j2 + j3 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ka1 ka1Var = (ka1) arrayList.get(i2);
                long j4 = this.r;
                long j5 = this.s;
                ka1Var.e = j4;
                ka1Var.f = j5;
            }
            j = 0;
        } else {
            j = this.r - j2;
            j3 = j3 == Long.MIN_VALUE ? Long.MIN_VALUE : this.s - j2;
        }
        try {
            na1 na1Var2 = new na1(ldaVar, j, j3);
            this.p = na1Var2;
            m(na1Var2);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.q = e;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((ka1) arrayList.get(i3)).g = this.q;
            }
        }
    }

    @Override // defpackage.af0
    public final je6 b(xe6 xe6Var, e52 e52Var, long j) {
        ka1 ka1Var = new ka1(this.k.b(xe6Var, e52Var, j), this.m, this.r, this.s);
        this.n.add(ka1Var);
        return ka1Var;
    }

    @Override // defpackage.tl1, defpackage.af0
    public final void j() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.q;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        super.j();
    }

    @Override // defpackage.af0
    public final void n(je6 je6Var) {
        ArrayList arrayList = this.n;
        bxb.m(arrayList.remove(je6Var));
        this.k.n(((ka1) je6Var).a);
        if (arrayList.isEmpty()) {
            na1 na1Var = this.p;
            na1Var.getClass();
            B(na1Var.b);
        }
    }

    @Override // defpackage.tl1, defpackage.af0
    public final void p() {
        super.p();
        this.q = null;
        this.p = null;
    }

    @Override // defpackage.cwb
    public final void z(lda ldaVar) {
        if (this.q != null) {
            return;
        }
        B(ldaVar);
    }
}
