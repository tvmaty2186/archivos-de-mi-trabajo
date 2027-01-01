package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2677tY implements Runnable {
    public final /* synthetic */ C2678tZ A00;
    public final /* synthetic */ InterfaceC2679ta A01;

    public RunnableC2677tY(C2678tZ c2678tZ, InterfaceC2679ta interfaceC2679ta) {
        this.A00 = c2678tZ;
        this.A01 = interfaceC2679ta;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A01.ADv();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
