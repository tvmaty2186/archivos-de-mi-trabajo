package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class bdc extends ve {
    public bdc(oec oecVar) {
        super(oecVar);
        Preconditions.checkNotNull(oecVar);
    }

    @Override // defpackage.ve
    public final void I() {
        gec gecVar = ((oec) this.b).j;
        oec.e(gecVar);
        gecVar.I();
    }

    public final bfc J() {
        bfc bfcVar = ((oec) this.b).p;
        oec.c(bfcVar);
        return bfcVar;
    }

    public final tfc K() {
        tfc tfcVar = ((oec) this.b).o;
        oec.c(tfcVar);
        return tfcVar;
    }

    public final ngc L() {
        ngc ngcVar = ((oec) this.b).k;
        oec.c(ngcVar);
        return ngcVar;
    }
}
