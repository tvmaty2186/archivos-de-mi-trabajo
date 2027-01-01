package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2694tp implements Runnable {
    public final /* synthetic */ AbstractC0960Es A00;

    public RunnableC2694tp(AbstractC0960Es abstractC0960Es) {
        this.A00 = abstractC0960Es;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0J.getVisibility() == 0) {
                this.A00.A0t(8);
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
