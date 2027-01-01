package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1032Hn extends AbstractRunnableC2388oq {
    public final /* synthetic */ InterfaceC2147kr A00;
    public final /* synthetic */ C2148ks A01;
    public final /* synthetic */ C2155kz A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ ArrayList A04;

    public C1032Hn(C2155kz c2155kz, ArrayList arrayList, C2148ks c2148ks, InterfaceC2147kr interfaceC2147kr, ArrayList arrayList2) {
        this.A02 = c2155kz;
        this.A03 = arrayList;
        this.A01 = c2148ks;
        this.A00 = interfaceC2147kr;
        this.A04 = arrayList2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        AtomicBoolean atomicBooleanA0D = C2155kz.A0D(this.A03);
        if (this.A02.A04 instanceof C1027Hi) {
            C1027Hi c1027Hi = (C1027Hi) this.A02.A04;
            if (this.A01.A00 == -1) {
                if (atomicBooleanA0D.get()) {
                    c1027Hi.A0F().A5L(C2485qS.A01(this.A02.A00));
                } else {
                    c1027Hi.A0F().A5J(C2485qS.A01(this.A02.A00));
                }
            } else if (atomicBooleanA0D.get()) {
                c1027Hi.A0F().A5M(C2485qS.A01(this.A02.A00), this.A01.A00);
            } else {
                c1027Hi.A0F().A5K(C2485qS.A01(this.A02.A00), this.A01.A00);
            }
        }
        this.A02.A02.post(new C1033Ho(this, atomicBooleanA0D));
        C2155kz.A0D(this.A04);
    }
}
