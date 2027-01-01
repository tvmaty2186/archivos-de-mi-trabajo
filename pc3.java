package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pc3 extends ns1 {
    public static final /* synthetic */ int e = 0;
    public long b;
    public boolean c;
    public iy d;

    public final boolean A0() {
        iy iyVar = this.d;
        if (iyVar == null) {
            return false;
        }
        lw2 lw2Var = (lw2) (iyVar.isEmpty() ? null : iyVar.removeFirst());
        if (lw2Var == null) {
            return false;
        }
        lw2Var.run();
        return true;
    }

    @Override // defpackage.ns1
    public final ns1 h0(int i2) {
        abc.r(1);
        return this;
    }

    public final void n0(boolean z) {
        long j = this.b - (z ? 4294967296L : 1L);
        this.b = j;
        if (j <= 0 && this.c) {
            shutdown();
        }
    }

    public abstract void shutdown();

    public final void u0(lw2 lw2Var) {
        iy iyVar = this.d;
        if (iyVar == null) {
            iyVar = new iy();
            this.d = iyVar;
        }
        iyVar.addLast(lw2Var);
    }

    public final void v0(boolean z) {
        this.b = (z ? 4294967296L : 1L) + this.b;
        if (z) {
            return;
        }
        this.c = true;
    }

    public abstract long z0();
}
