package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2566rl implements Runnable {
    public final /* synthetic */ C0900Ck A00;

    public RunnableC2566rl(C0900Ck c0900Ck) {
        this.A00 = c0900Ck;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A0J(EnumC2300nN.A0b);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
