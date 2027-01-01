package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1328Tp implements InterfaceC1087Jt {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public static final C1328Tp A05 = new C1328Tp(0, 0);
    public static final String A09 = N1.A0h(0);
    public static final String A06 = N1.A0h(1);
    public static final String A08 = N1.A0h(2);
    public static final String A07 = N1.A0h(3);
    public static final InterfaceC1086Js<C1328Tp> A04 = new InterfaceC1086Js() { // from class: com.facebook.ads.redexgen.X.Tv
        @Override // com.facebook.ads.redexgen.X.InterfaceC1086Js
        public final InterfaceC1087Jt A7F(Bundle bundle) {
            return C1328Tp.A00(bundle);
        }
    };

    public C1328Tp(int i2, int i3) {
        this(i2, i3, 0, 1.0f);
    }

    public C1328Tp(int i2, int i3, int i4, float f) {
        this.A03 = i2;
        this.A01 = i3;
        this.A02 = i4;
        this.A00 = f;
    }

    public static /* synthetic */ C1328Tp A00(Bundle bundle) {
        int i2 = bundle.getInt(A09, 0);
        int i3 = bundle.getInt(A06, 0);
        int height = bundle.getInt(A08, 0);
        return new C1328Tp(i2, i3, height, bundle.getFloat(A07, 1.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1328Tp)) {
            return false;
        }
        C1328Tp c1328Tp = (C1328Tp) obj;
        return this.A03 == c1328Tp.A03 && this.A01 == c1328Tp.A01 && this.A02 == c1328Tp.A02 && this.A00 == c1328Tp.A00;
    }

    public final int hashCode() {
        int result = this.A03;
        int result2 = ((((7 * 31) + result) * 31) + this.A01) * 31;
        int result3 = this.A02;
        return ((result2 + result3) * 31) + Float.floatToRawIntBits(this.A00);
    }
}
