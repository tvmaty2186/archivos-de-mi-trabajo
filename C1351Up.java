package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1351Up implements InterfaceC1087Jt {
    public final long A00;
    public final long A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public static final C1351Up A06 = new C1104Kk().A0A();
    public static final InterfaceC1086Js<C9P> A05 = new InterfaceC1086Js() { // from class: com.facebook.ads.redexgen.X.Us
        @Override // com.facebook.ads.redexgen.X.InterfaceC1086Js
        public final InterfaceC1087Jt A7F(Bundle bundle) {
            return new C1104Kk().A06(bundle.getLong(C1351Up.A01(0), 0L)).A05(bundle.getLong(C1351Up.A01(1), Long.MIN_VALUE)).A08(bundle.getBoolean(C1351Up.A01(2), false)).A07(bundle.getBoolean(C1351Up.A01(3), false)).A09(bundle.getBoolean(C1351Up.A01(4), false)).A0B();
        }
    };

    public C1351Up(C1104Kk c1104Kk) {
        this.A01 = c1104Kk.A01;
        this.A00 = c1104Kk.A00;
        this.A03 = c1104Kk.A03;
        this.A02 = c1104Kk.A02;
        this.A04 = c1104Kk.A04;
    }

    public static String A01(int i2) {
        return Integer.toString(i2, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1351Up)) {
            return false;
        }
        C1351Up c1351Up = (C1351Up) obj;
        return this.A01 == c1351Up.A01 && this.A00 == c1351Up.A00 && this.A03 == c1351Up.A03 && this.A02 == c1351Up.A02 && this.A04 == c1351Up.A04;
    }

    public final int hashCode() {
        return (((((((((int) (this.A01 ^ (this.A01 >>> 32))) * 31) + ((int) (this.A00 ^ (this.A00 >>> 32)))) * 31) + (this.A03 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A04 ? 1 : 0);
    }
}
