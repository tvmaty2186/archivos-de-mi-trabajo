package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdClosedListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2593sC extends FrameLayout {
    public static String[] A0E = {"AAeZRN2H16PPhMJrfuA2G4PuGtT4Jjli", "OIhbSlqkB188ZcHiABYu6F5MkKYuApEU", "4dNIifo7dYPF8CZDUdmIVRVLxTf4KjLi", "nNT7Gm4j1GPvPSvjwdusJnzdrzE", "GlaPNPfWvOmZlDbzC", "MG9AH3sD678j7mtR5VZ1R1Wgg0cAPJ", "gwWnxwxKgg1hGV", "MUdeuAMc7brNflaDgveS0ucCfNh"};
    public int A00;
    public AdClosedListener A01;
    public EnumC1890gc A02;
    public C1891gd A03;
    public C1892ge A04;
    public InterfaceC2592sB A05;
    public final C1888ga A06;
    public final C1027Hi A07;
    public final InterfaceC2293nG A08;
    public final InterfaceC2528r9 A09;
    public final InterfaceC2529rA A0A;
    public final String A0B;
    public final C1825fZ A0C;
    public final InterfaceC2595sE A0D;

    public abstract void A0O();

    public abstract void A0P();

    public abstract void A0R(C1892ge c1892ge, EnumC1890gc enumC1890gc);

    public abstract boolean A0S();

    public AbstractC2593sC(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, String str) {
        this(c1027Hi, interfaceC2293nG, str, null, null, null);
    }

    public AbstractC2593sC(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, String str, C1825fZ c1825fZ, InterfaceC2529rA interfaceC2529rA, InterfaceC2528r9 interfaceC2528r9) {
        super(c1027Hi);
        this.A00 = 0;
        this.A02 = EnumC1890gc.A04;
        this.A04 = null;
        this.A0D = new FF(this);
        this.A07 = c1027Hi;
        this.A08 = interfaceC2293nG;
        this.A0A = interfaceC2529rA;
        this.A09 = interfaceC2528r9;
        this.A0B = str;
        this.A0C = c1825fZ;
        this.A06 = AbstractC1889gb.A00(this.A07.A02());
    }

    public static /* synthetic */ int A02(AbstractC2593sC abstractC2593sC) {
        int i2 = abstractC2593sC.A00;
        abstractC2593sC.A00 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int A03(AbstractC2593sC abstractC2593sC) {
        int i2 = abstractC2593sC.A00;
        abstractC2593sC.A00 = i2 - 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E() {
        if (this.A03 != null && this.A03.A0A()) {
            this.A08.ABo(this.A0B, this.A03.A02());
            this.A03.A03();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F() {
        this.A04 = null;
        if (this.A03 != null) {
            this.A03.A05();
        }
        A0O();
        if (A0E[4].length() != 17) {
            throw new RuntimeException();
        }
        String[] strArr = A0E;
        strArr[6] = "T97PvisYvRSslU";
        strArr[5] = "4m6IDlN75J4PWuz7VqWCz3A27IQvrs";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(C1892ge c1892ge) {
        if (this.A03 != null) {
            this.A03.A08(this.A02);
        }
        A0Q(c1892ge, this.A02);
        C1784eu.A01(this.A07).A0L();
        if (A0S()) {
            A0E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(C1892ge c1892ge) {
        this.A04 = c1892ge;
        if (this.A03 != null) {
            this.A03.A09(this.A02, this.A00);
        }
        A0R(c1892ge, this.A02);
    }

    public final void A0M() {
        A0E();
    }

    public final void A0N() {
        this.A03 = new C1891gd(new C2301nO(this.A0B, this.A08));
        if (this.A0A != null) {
            this.A0A.AGF(true);
        }
        if (this.A05 != null) {
            this.A05.ADo();
        }
        A0F();
    }

    public void A0Q(C1892ge c1892ge, EnumC1890gc enumC1890gc) {
        if (this.A01 != null) {
            this.A07.A0F().ACJ();
            this.A01.onAdClosed();
        }
    }

    public void setAdReportingCallbackListener(InterfaceC2592sB interfaceC2592sB) {
        this.A05 = interfaceC2592sB;
    }

    public void setOnAdClosedListener(AdClosedListener adClosedListener) {
        this.A01 = adClosedListener;
    }
}
