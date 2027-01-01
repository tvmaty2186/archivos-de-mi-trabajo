package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.vM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2789vM implements Runnable {
    public final /* synthetic */ C07495y A00;

    public RunnableC2789vM(C07495y c07495y) {
        this.A00 = c07495y;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0J) {
                this.A00.A0T();
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
