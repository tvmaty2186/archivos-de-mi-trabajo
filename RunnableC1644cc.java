package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC1644cc implements Runnable {
    public final /* synthetic */ C1631cP A00;

    public RunnableC1644cc(C1631cP c1631cP) {
        this.A00 = c1631cP;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A0A();
            this.A00.A01.removeCallbacks(this);
            this.A00.A01.postDelayed(this, 250L);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
