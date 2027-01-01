package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2696tr implements Runnable {
    public final /* synthetic */ AbstractC0960Es A00;

    public RunnableC2696tr(AbstractC0960Es abstractC0960Es) {
        this.A00 = abstractC0960Es;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A0r();
            this.A00.A0v(1000L);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
