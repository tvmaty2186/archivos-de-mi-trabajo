package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2570rp {
    public String A02;
    public String A03;
    public final C1811fL A06;
    public final C1825fZ A07;
    public final C1027Hi A08;
    public C1813fN A01 = C1813fN.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;
    public String A04 = "";

    public C2570rp(C1027Hi c1027Hi, C1811fL c1811fL, C1825fZ c1825fZ) {
        this.A08 = c1027Hi;
        this.A06 = c1811fL;
        this.A07 = c1825fZ;
    }

    public final C2570rp A09(int i2) {
        this.A00 = i2;
        return this;
    }

    public final C2570rp A0A(C1813fN c1813fN) {
        this.A01 = c1813fN;
        return this;
    }

    public final C2570rp A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final C2570rp A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final C2570rp A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final C2570rp A0E(boolean z) {
        this.A05 = z;
        return this;
    }

    public final C2568rn A0F() {
        return new C2568rn(this, null);
    }
}
