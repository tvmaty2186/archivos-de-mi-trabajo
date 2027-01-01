package defpackage;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nu0 implements fi3 {
    public static final sp3 j = new sp3(3);
    public final bi3 a;
    public final int b;
    public final b c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public pz f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m99 f3757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b[] f3758i;

    public nu0(bi3 bi3Var, int i2, b bVar) {
        this.a = bi3Var;
        this.b = i2;
        this.c = bVar;
    }

    public final void a(pz pzVar, long j2, long j3) {
        this.f = pzVar;
        this.g = j3;
        boolean z = this.e;
        bi3 bi3Var = this.a;
        if (!z) {
            bi3Var.b(this);
            if (j2 != C.TIME_UNSET) {
                bi3Var.seek(0L, j2);
            }
            this.e = true;
            return;
        }
        if (j2 == C.TIME_UNSET) {
            j2 = 0;
        }
        bi3Var.seek(0L, j2);
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i2 >= sparseArray.size()) {
                return;
            }
            mu0 mu0Var = (mu0) sparseArray.valueAt(i2);
            if (pzVar == null) {
                mu0Var.e = mu0Var.c;
            } else {
                mu0Var.f = j3;
                cha chaVarS0 = pzVar.s0(mu0Var.a);
                mu0Var.e = chaVarS0;
                b bVar = mu0Var.d;
                if (bVar != null) {
                    chaVarS0.d(bVar);
                }
            }
            i2++;
        }
    }

    @Override // defpackage.fi3
    public final void endTracks() {
        SparseArray sparseArray = this.d;
        b[] bVarArr = new b[sparseArray.size()];
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            b bVar = ((mu0) sparseArray.valueAt(i2)).d;
            bxb.n(bVar);
            bVarArr[i2] = bVar;
        }
        this.f3758i = bVarArr;
    }

    @Override // defpackage.fi3
    public final void f(m99 m99Var) {
        this.f3757h = m99Var;
    }

    @Override // defpackage.fi3
    public final cha track(int i2, int i3) {
        SparseArray sparseArray = this.d;
        mu0 mu0Var = (mu0) sparseArray.get(i2);
        if (mu0Var == null) {
            bxb.m(this.f3758i == null);
            mu0Var = new mu0(i2, i3, i3 == this.b ? this.c : null);
            pz pzVar = this.f;
            long j2 = this.g;
            if (pzVar == null) {
                mu0Var.e = mu0Var.c;
            } else {
                mu0Var.f = j2;
                cha chaVarS0 = pzVar.s0(i3);
                mu0Var.e = chaVarS0;
                b bVar = mu0Var.d;
                if (bVar != null) {
                    chaVarS0.d(bVar);
                }
            }
            sparseArray.put(i2, mu0Var);
        }
        return mu0Var;
    }
}
