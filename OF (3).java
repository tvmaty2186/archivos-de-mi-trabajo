package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.applovin.shadow.okio.Utf8;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OF implements InterfaceC1668d0 {
    public static byte[] A02;
    public static String[] A03 = {"wmSfLwiS34X7me76LjGwJOiAVmheqQx3", "kIDwuFfh1FXECnAjTkU01CuzUe2tZ360", "M", "7ag8D6NRMPeXKfU4jajGTSlFcHc", "JHsxRuMNPRYK", "RGHD24dxQsRa6iJkFJzEedLaD7BbP", "2", "jKdIK5mZcRxsI7bpwKKzHsCNQNl7r"};
    public final int A00;
    public final List<VC> A01;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private List<VC> A03(C1667cz c1667cz) {
        String strA02;
        int i2;
        if (A05(32)) {
            return this.A01;
        }
        C1153Mk c1153Mk = new C1153Mk(c1667cz.A03);
        List<VC> arrayList = this.A01;
        while (c1153Mk.A07() > 0) {
            int iA0I = c1153Mk.A0I();
            int iA09 = c1153Mk.A09() + c1153Mk.A0I();
            if (iA0I == 134) {
                arrayList = new ArrayList<>();
                int iA0I2 = c1153Mk.A0I() & 31;
                for (int i3 = 0; i3 < iA0I2; i3++) {
                    String strA0W = c1153Mk.A0W(3);
                    int iA0I3 = c1153Mk.A0I();
                    boolean z = (iA0I3 & 128) != 0;
                    if (z) {
                        strA02 = A02(19, 19, 95);
                        i2 = iA0I3 & 63;
                    } else {
                        strA02 = A02(0, 19, 68);
                        i2 = 1;
                    }
                    byte bA0I = (byte) c1153Mk.A0I();
                    c1153Mk.A0g(1);
                    List<byte[]> listA04 = null;
                    if (z) {
                        int i4 = bA0I & 64;
                        if (A03[1].charAt(6) != 'f') {
                            throw new RuntimeException();
                        }
                        A03[4] = "FsV9Mfskg9pS";
                        listA04 = Lv.A04(i4 != 0);
                    }
                    arrayList.add(new C1098Ke().A11(strA02).A10(strA0W).A0Z(i2).A12(listA04).A14());
                }
            }
            c1153Mk.A0f(iA09);
        }
        return arrayList;
    }

    public static void A04() {
        A02 = new byte[]{6, 23, 23, 11, 14, 4, 6, 19, 14, 8, 9, 72, 4, 2, 6, 74, 81, 87, 95, 29, 12, 12, 16, 21, 31, 29, 8, 21, 19, 18, 83, 31, 25, 29, 81, 75, 76, 68, 113, 96, 96, 124, 121, 115, 113, 100, 121, 127, 126, Utf8.REPLACEMENT_BYTE, 102, 126, 116, 62, 116, 102, 114, 62, 113, 121, 100, 79, 94, 94, 66, 71, 77, 79, 90, 71, 65, 64, 1, 86, 3, 93, 77, 90, 75, 29, 27};
        if (A03[3].length() != 27) {
            throw new RuntimeException();
        }
        A03[5] = "XufL5Fc8nPS31dY2Hr";
    }

    static {
        A04();
    }

    public OF() {
        this(0);
    }

    @MetaExoPlayerCustomization
    public OF(int i2) {
        this(i2, XR.A03(new VC[0]));
    }

    public OF(int i2, List<VC> list) {
        this.A00 = i2;
        this.A01 = list;
    }

    private C1663cv A00(C1667cz c1667cz) {
        return new C1663cv(A03(c1667cz));
    }

    private C1673d5 A01(C1667cz c1667cz) {
        return new C1673d5(A03(c1667cz));
    }

    private boolean A05(int i2) {
        return (this.A00 & i2) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1668d0
    public final SparseArray<InterfaceC1671d3> A5z() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1668d0
    public final InterfaceC1671d3 A64(int i2, C1667cz c1667cz) {
        switch (i2) {
            case 2:
            case 128:
                return new O1(new OB(A01(c1667cz)));
            case 3:
            case 4:
                return new O1(new O3(c1667cz.A01));
            case 15:
                if (A05(2)) {
                    return null;
                }
                return new O1(new OG(false, c1667cz.A01));
            case 16:
                return new O1(new O9(A01(c1667cz)));
            case 17:
                if (A05(2)) {
                    return null;
                }
                return new O1(new O4(c1667cz.A01));
            case 21:
                return new O1(new O5());
            case 27:
                if (A05(4)) {
                    return null;
                }
                return new O1(new O8(A00(c1667cz), A05(1), A05(8)));
            case 36:
                return new O1(new O6(A00(c1667cz)));
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                return new O1(new OC(c1667cz.A02));
            case 129:
            case 135:
                return new O1(new ON(c1667cz.A01));
            case 130:
                if (!A05(64)) {
                    return null;
                }
                break;
            case 134:
                if (A05(16)) {
                    return null;
                }
                return new C1191Nw(new O2(A02(61, 20, 13)));
            case 138:
                break;
            case 172:
                return new O1(new OJ(c1667cz.A01));
            case 257:
                return new C1191Nw(new O2(A02(38, 23, 51)));
            default:
                return null;
        }
        return new O1(new OD(c1667cz.A01));
    }
}
