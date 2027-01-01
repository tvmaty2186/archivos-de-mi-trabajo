package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1176Nh implements InterfaceC1662cu {
    public final C1152Mj A00 = new C1152Mj(new byte[4]);
    public final /* synthetic */ C1174Nf A01;

    public C1176Nh(C1174Nf c1174Nf) {
        this.A01 = c1174Nf;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1662cu
    public final void A5j(C1153Mk c1153Mk) {
        int tableId = c1153Mk.A0I();
        if (tableId != 0) {
            return;
        }
        int tableId2 = c1153Mk.A0I();
        if ((tableId2 & 128) == 0) {
            return;
        }
        c1153Mk.A0g(6);
        int iA07 = c1153Mk.A07() / 4;
        for (int i2 = 0; i2 < iA07; i2++) {
            c1153Mk.A0h(this.A00, 4);
            int programCount = this.A00.A04(16);
            this.A00.A09(3);
            if (programCount == 0) {
                this.A00.A09(13);
            } else {
                int iA04 = this.A00.A04(13);
                if (this.A01.A0B.get(iA04) == null) {
                    this.A01.A0B.put(iA04, new C1191Nw(new C1175Ng(this.A01, iA04)));
                    C1174Nf.A02(this.A01);
                }
            }
        }
        int secondHeaderByte = this.A01.A09;
        if (secondHeaderByte != 2) {
            this.A01.A0B.remove(0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1662cu
    public final void AAo(C1161Ms c1161Ms, InterfaceC1453Yw interfaceC1453Yw, C1670d2 c1670d2) {
    }
}
