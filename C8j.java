package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8j, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class C8j implements RA {
    public int A00;

    @MetaExoPlayerCustomization
    public boolean A01;
    public final int A02;
    public final long[] A03;
    public final VC[] A04;
    public final int A05;
    public final U8 A06;
    public final int[] A07;

    public C8j(U8 u8, int[] iArr, int i2) {
        AbstractC1131Ln.A08(iArr.length > 0);
        this.A02 = i2;
        this.A06 = (U8) AbstractC1131Ln.A01(u8);
        this.A05 = iArr.length;
        this.A04 = new VC[this.A05];
        for (int i3 = 0; i3 < i; i3++) {
            VC[] vcArr = this.A04;
            int i4 = iArr[i3];
            vcArr[i3] = u8.A08(i4);
        }
        Arrays.sort(this.A04, new Comparator() { // from class: com.facebook.ads.redexgen.X.WH
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C8j.A07((VC) obj, (VC) obj2);
            }
        });
        this.A07 = new int[this.A05];
        for (int i5 = 0; i5 < i; i5++) {
            int[] iArr2 = this.A07;
            int i6 = u8.A07(this.A04[i5]);
            iArr2[i5] = i6;
        }
        int i7 = this.A05;
        this.A03 = new long[i7];
        this.A01 = false;
    }

    public static /* synthetic */ int A07(VC vc, VC vc2) {
        return vc2.A05 - vc.A05;
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public void A6W() {
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public void A6t() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1387Wc
    public final VC A8m(int i2) {
        return this.A04[i2];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1387Wc
    public final int A8t(int i2) {
        return this.A07[i2];
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public final VC A9f() {
        return this.A04[A9g()];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1387Wc
    public final U8 A9y() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1387Wc
    public final int AAk(int i2) {
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = this.A07[i3];
            if (i4 == i2) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public void AGO(float f) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C8j c8j = (C8j) obj;
        return this.A06 == c8j.A06 && Arrays.equals(this.A07, c8j.A07);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            this.A00 = (System.identityHashCode(this.A06) * 31) + Arrays.hashCode(this.A07);
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1387Wc
    public final int length() {
        return this.A07.length;
    }
}
