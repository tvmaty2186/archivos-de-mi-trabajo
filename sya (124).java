package com.bytedance.sdk.component.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sya<P, R> extends com.bytedance.sdk.component.ycx.zb<P, R> {
    private lud sya;
    private boolean ycx = true;
    private ycx zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(Object obj);

        void ycx(Throwable th);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        sya ycx();
    }

    private boolean lt() {
        if (this.ycx) {
            return true;
        }
        fby.ycx(new IllegalStateException("Jsb async call already finished: " + ycx() + ", hashcode: " + hashCode()));
        return false;
    }

    public void dj() {
        this.ycx = false;
        this.sya = null;
    }

    public void lud() {
        dj();
    }

    public final void sya() {
        ycx((Throwable) null);
    }

    public final void ycx(R r) {
        if (lt()) {
            this.zb.ycx(r);
            dj();
        }
    }

    public abstract void ycx(P p, lud ludVar) throws Exception;

    @Override // com.bytedance.sdk.component.ycx.zb
    public /* bridge */ /* synthetic */ String ycx() {
        return super.ycx();
    }

    public final void ycx(Throwable th) {
        if (lt()) {
            this.zb.ycx(th);
            dj();
        }
    }

    public void ycx(P p, lud ludVar, ycx ycxVar) throws Exception {
        this.sya = ludVar;
        this.zb = ycxVar;
        ycx(p, ludVar);
    }
}
