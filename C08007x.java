package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C08007x implements InterfaceC1154Ml {
    public static byte[] A03;

    @MetaExoPlayerCustomization
    public long A00;

    @MetaExoPlayerCustomization
    public final long A01;

    @MetaExoPlayerCustomization
    public final TreeSet<C1750eL> A02 = new TreeSet<>(new Comparator() { // from class: com.facebook.ads.redexgen.X.eZ
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C08007x.A00((C1750eL) obj, (C1750eL) obj2);
        }
    });

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 123);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{-9, 8, -5, -11, 6, -43, -13, -11, -6, -9};
    }

    public C08007x(long j) {
        this.A01 = j;
    }

    @MetaExoPlayerCustomization
    public static int A00(C1750eL c1750eL, C1750eL c1750eL2) {
        if (c1750eL.A00 - c1750eL2.A00 == 0) {
            return c1750eL.compareTo(c1750eL2);
        }
        return c1750eL.A00 < c1750eL2.A00 ? -1 : 1;
    }

    private void A03(InterfaceC1740eB interfaceC1740eB, long j) {
        AbstractC1162Mt.A02(A01(0, 10, 23));
        while (this.A00 + j > this.A01 && !this.A02.isEmpty()) {
            interfaceC1740eB.AJm(this.A02.first());
        }
        AbstractC1162Mt.A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1739eA
    public final void AH9(InterfaceC1740eB interfaceC1740eB, C1750eL c1750eL) {
        this.A02.add(c1750eL);
        this.A00 += c1750eL.A01;
        A03(interfaceC1740eB, 0L);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1739eA
    public final void AHA(InterfaceC1740eB interfaceC1740eB, C1750eL c1750eL) {
        this.A02.remove(c1750eL);
        this.A00 -= c1750eL.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1739eA
    public final void AHB(InterfaceC1740eB interfaceC1740eB, C1750eL c1750eL, C1750eL c1750eL2) {
        AHA(interfaceC1740eB, c1750eL);
        AH9(interfaceC1740eB, c1750eL2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1154Ml
    public final void AHC(InterfaceC1740eB interfaceC1740eB, String str, long j, long j2) {
        if (j2 != -1) {
            A03(interfaceC1740eB, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1154Ml
    public final boolean AK1() {
        return true;
    }
}
