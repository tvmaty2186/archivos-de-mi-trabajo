package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2747ug implements Runnable {
    public final /* synthetic */ C0948Eg A00;

    public RunnableC2747ug(C0948Eg c0948Eg) {
        this.A00 = c0948Eg;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A05 = true;
            if (((AbstractC2754un) this.A00).A08.A0D() != null) {
                ((AbstractC2754un) this.A00).A08.A0D().AH3(true);
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
