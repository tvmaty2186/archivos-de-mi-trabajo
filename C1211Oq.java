package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1211Oq implements InterfaceC1452Yv {
    public static byte[] A03;
    public static String[] A04 = {"x", "MiUD8Isflwo", "KZKaSVAY", "mp8bdMD1yg5xa0iWi32P6T4pt0URnEjo", "zIPFGAzXK1NPSfEVzLcBth4U9l189OV3", "ollVFlEdibIM6SsOFXYDJd5zCVU5wYsQ", "LVFdRt7YRf1", "WfjrlLhSwLMWW1ghpgSewv2b9IikS1nc"};
    public static final InterfaceC1456Yz A05;
    public InterfaceC1453Yw A00;
    public AbstractC1567bN A01;
    public boolean A02;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        String[] strArr = A04;
        if (strArr[1].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        A04[0] = "J";
        A03 = new byte[]{122, 93, 85, 80, 89, 88, 28, 72, 83, 28, 88, 89, 72, 89, 78, 81, 85, 82, 89, 28, 94, 85, 72, 79, 72, 78, 89, 93, 81, 28, 72, 69, 76, 89};
    }

    static {
        A02();
        A05 = new InterfaceC1456Yz() { // from class: com.facebook.ads.redexgen.X.Or
            @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
            public final InterfaceC1452Yv[] A5w() {
                return C1211Oq.A04();
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
            public final /* synthetic */ InterfaceC1452Yv[] A5x(Uri uri, Map map) {
                return AbstractC1455Yy.A01(this, uri, map);
            }
        };
    }

    public static C1153Mk A00(C1153Mk c1153Mk) {
        c1153Mk.A0f(0);
        return c1153Mk;
    }

    @EnsuresNonNullIf
    private boolean A03(Q9 q9) throws IOException {
        C1563bJ c1563bJ = new C1563bJ();
        if (!c1563bJ.A05(q9, true) || (c1563bJ.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(c1563bJ.A00, 8);
        C1153Mk c1153Mk = new C1153Mk(length);
        q9.AI6(c1153Mk.A0l(), 0, length);
        if (C1215Ou.A01(A00(c1153Mk))) {
            this.A01 = new C1215Ou();
        } else if (C1206Ol.A06(A00(c1153Mk))) {
            this.A01 = new C1206Ol();
        } else {
            if (!C1208On.A02(A00(c1153Mk))) {
                return false;
            }
            this.A01 = new C1208On();
        }
        return true;
    }

    public static /* synthetic */ InterfaceC1452Yv[] A04() {
        return new InterfaceC1452Yv[]{new C1211Oq()};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AAq(InterfaceC1453Yw interfaceC1453Yw) {
        this.A00 = interfaceC1453Yw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final int AIY(Q9 q9, ZH zh) throws IOException {
        AbstractC1131Ln.A02(this.A00);
        if (this.A01 == null) {
            if (A03(q9)) {
                q9.AK3();
            } else {
                throw L9.A01(A01(0, 34, 87), null);
            }
        }
        boolean z = this.A02;
        String[] strArr = A04;
        if (strArr[7].charAt(17) == strArr[5].charAt(17)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[1] = "R5brB6y4piA";
        strArr2[6] = "kwYf40qjcdA";
        if (!z) {
            ZP zpALm = this.A00.ALm(0, 1);
            this.A00.A6x();
            this.A01.A0H(this.A00, zpALm);
            this.A02 = true;
        }
        return this.A01.A0B(q9, zh);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AIp() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final void AKO(long j, long j2) {
        if (this.A01 != null) {
            this.A01.A0G(j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1452Yv
    public final boolean ALN(Q9 q9) throws IOException {
        try {
            return A03(q9);
        } catch (L9 unused) {
            return false;
        }
    }
}
