package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2735uU implements Runnable {
    public final /* synthetic */ C07495y A00;

    public RunnableC2735uU(C07495y c07495y) {
        this.A00 = c07495y;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A0H = true;
            this.A00.A0p.AH3(true);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
