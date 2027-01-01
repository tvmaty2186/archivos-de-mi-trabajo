package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1258Qx implements InterfaceC1396Wm {
    public int A00;
    public int A01;
    public int A02;
    public C1394Wk[] A03;
    public final int A04;
    public final boolean A05;
    public final byte[] A06;

    public C1258Qx(boolean z, int i2) {
        this(z, i2, 0);
    }

    public C1258Qx(boolean z, int i2, int i3) {
        AbstractC1131Ln.A07(i2 > 0);
        AbstractC1131Ln.A07(i3 >= 0);
        this.A05 = z;
        this.A04 = i2;
        this.A01 = i3;
        this.A03 = new C1394Wk[i3 + 100];
        if (i3 > 0) {
            this.A06 = new byte[i3 * i2];
            for (int i4 = 0; i4 < i3; i4++) {
                this.A03[i4] = new C1394Wk(this.A06, i4 * i2);
            }
            return;
        }
        this.A06 = null;
    }

    public final synchronized int A00() {
        return this.A00 * this.A04;
    }

    public final synchronized void A01() {
        if (this.A05) {
            A02(0);
        }
    }

    public final synchronized void A02(int i2) {
        boolean targetBufferSizeReduced = i2 < this.A02;
        this.A02 = i2;
        if (targetBufferSizeReduced) {
            ALn();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1396Wm
    public final synchronized C1394Wk A4Z() {
        C1394Wk c1394Wk;
        this.A00++;
        if (this.A01 > 0) {
            C1394Wk[] c1394WkArr = this.A03;
            int i2 = this.A01 - 1;
            this.A01 = i2;
            c1394Wk = (C1394Wk) AbstractC1131Ln.A01(c1394WkArr[i2]);
            this.A03[this.A01] = null;
        } else {
            c1394Wk = new C1394Wk(new byte[this.A04], 0);
            if (this.A00 > this.A03.length) {
                this.A03 = (C1394Wk[]) Arrays.copyOf(this.A03, this.A03.length * 2);
            }
        }
        return c1394Wk;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1396Wm
    public final int A8u() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1396Wm
    public final synchronized void AIr(C1394Wk c1394Wk) {
        C1394Wk[] c1394WkArr = this.A03;
        int i2 = this.A01;
        this.A01 = i2 + 1;
        c1394WkArr[i2] = c1394Wk;
        this.A00--;
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1396Wm
    public final synchronized void AIs(InterfaceC1395Wl interfaceC1395Wl) {
        while (interfaceC1395Wl != null) {
            C1394Wk[] c1394WkArr = this.A03;
            int i2 = this.A01;
            this.A01 = i2 + 1;
            c1394WkArr[i2] = interfaceC1395Wl.A7U();
            this.A00--;
            interfaceC1395Wl = interfaceC1395Wl.ADT();
        }
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1396Wm
    public final synchronized void ALn() {
        int iA05 = N1.A05(this.A02, this.A04);
        int targetAllocationCount = this.A00;
        int iMax = Math.max(0, iA05 - targetAllocationCount);
        int targetAllocationCount2 = this.A01;
        if (iMax >= targetAllocationCount2) {
            return;
        }
        if (this.A06 != null) {
            int lowIndex = 0;
            int targetAllocationCount3 = this.A01;
            int highIndex = targetAllocationCount3 - 1;
            while (lowIndex <= highIndex) {
                C1394Wk highAllocation = (C1394Wk) AbstractC1131Ln.A01(this.A03[lowIndex]);
                if (highAllocation.A01 == this.A06) {
                    lowIndex++;
                } else {
                    C1394Wk lowAllocation = (C1394Wk) AbstractC1131Ln.A01(this.A03[highIndex]);
                    if (lowAllocation.A01 != this.A06) {
                        highIndex--;
                    } else {
                        this.A03[lowIndex] = lowAllocation;
                        int targetAllocationCount4 = highIndex - 1;
                        this.A03[highIndex] = highAllocation;
                        highIndex = targetAllocationCount4;
                        lowIndex++;
                    }
                }
            }
            iMax = Math.max(iMax, lowIndex);
            int targetAllocationCount5 = this.A01;
            if (iMax >= targetAllocationCount5) {
                return;
            }
        }
        C1394Wk[] c1394WkArr = this.A03;
        int targetAvailableCount = this.A01;
        Arrays.fill(c1394WkArr, iMax, targetAvailableCount, (Object) null);
        this.A01 = iMax;
    }
}
