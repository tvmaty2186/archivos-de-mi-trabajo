package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JB implements InterfaceC2012ie {
    public static byte[] A08;
    public static String[] A09 = {"X1JWoRd1RTsi5LXg3YfkE890Z0SkAp6s", "8cHG76lMVFwKxBGRg2kgut24eHhxfbd", "G9TzZa55JFGh4eGgvGtqHGY1m3qrW6LM", "T7A4lgHZzGr7V1uQcw7LfDSO4lerGRH7", "wT7nveBXif1G6UL4LkiEJi9kfhK", "XR1Jqmc9zxsTs7lfyBsyi3NvUHLKhP3K", "pVA6ZWYUVwE4UScIoRBBosOqE3FsfWwK", "nWmw"};
    public int A00;
    public InterfaceC1920h7<C1990iH> A01;
    public final InterfaceC1989iG A02;
    public final Cif A03;

    @Nullable
    public final Runnable A04;
    public final ArrayList<C1990iH> A05;
    public final ArrayList<C1990iH> A06;
    public final boolean A07;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-100, -75, -78, -75, -74, -66, -75, 103, -68, -73, -85, -88, -69, -84, 103, -74, -73, 103, -69, -64, -73, -84, 103, -83, -74, -71, 103, -44, -45, -47, -34, -123, -41, -54, -46, -44, -37, -54, -123, -58, -45, -55, -123, -38, -43, -55, -58, -39, -54, -123, -44, -43, -40, -123, -56, -58, -45, -123, -57, -54, -123, -55, -50, -40, -43, -58, -39, -56, -51, -54, -55, -123, -50, -45, -123, -53, -50, -41, -40, -39, -123, -43, -58, -40, -40, -24, -23, -103, -20, -31, -24, -18, -27, -35, -103, -37, -34, -103, -21, -34, -26, -24, -17, -34, -103, -24, -21, -103, -18, -23, -35, -38, -19, -34, -89, 30, 19, 26, 32, 23, 15, -53, 25, 26, 31, -53, 15, 20, 30, 27, 12, 31, 14, 19, -53, 12, 15, 15, -53, 26, 29, -53, 24, 26, 33, 16, -53, 17, 26, 29, -53, 27, 29, 16, -53, 23, 12, 36, 26, 32, 31};
    }

    static {
        A03();
    }

    public JB(InterfaceC1989iG interfaceC1989iG) {
        this(interfaceC1989iG, false);
    }

    public JB(InterfaceC1989iG interfaceC1989iG, boolean z) {
        this.A01 = new JP(30);
        this.A05 = new ArrayList<>();
        this.A06 = new ArrayList<>();
        this.A00 = 0;
        this.A02 = interfaceC1989iG;
        this.A07 = z;
        this.A03 = new Cif(this);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    private int A00(int i2, int i3) {
        int i4;
        int count;
        int count2 = this.A06.size();
        for (int i5 = count2 - 1; i5 >= 0; i5--) {
            C1990iH c1990iH = this.A06.get(i5);
            int count3 = c1990iH.A00;
            if (count3 == 8) {
                int i6 = c1990iH.A02;
                int count4 = c1990iH.A01;
                if (i6 < count4) {
                    i4 = c1990iH.A02;
                    count = c1990iH.A01;
                } else {
                    i4 = c1990iH.A01;
                    count = c1990iH.A02;
                }
                if (i2 >= i4 && i2 <= count) {
                    int count5 = c1990iH.A02;
                    if (i4 == count5) {
                        if (i3 == 1) {
                            int count6 = c1990iH.A01;
                            c1990iH.A01 = count6 + 1;
                        } else if (i3 == 2) {
                            int count7 = c1990iH.A01;
                            c1990iH.A01 = count7 - 1;
                        }
                        i2++;
                    } else {
                        if (i3 == 1) {
                            int count8 = c1990iH.A02;
                            c1990iH.A02 = count8 + 1;
                        } else if (i3 == 2) {
                            int count9 = c1990iH.A02;
                            c1990iH.A02 = count9 - 1;
                        }
                        i2--;
                    }
                } else {
                    int count10 = c1990iH.A02;
                    if (i2 < count10) {
                        if (i3 == 1) {
                            int count11 = c1990iH.A02;
                            c1990iH.A02 = count11 + 1;
                            int count12 = c1990iH.A01;
                            c1990iH.A01 = count12 + 1;
                        } else if (i3 == 2) {
                            int count13 = c1990iH.A02;
                            c1990iH.A02 = count13 - 1;
                            int count14 = c1990iH.A01;
                            c1990iH.A01 = count14 - 1;
                        }
                    }
                }
            } else {
                int count15 = c1990iH.A02;
                if (count15 <= i2) {
                    int count16 = c1990iH.A00;
                    if (count16 == 1) {
                        int i7 = c1990iH.A01;
                        int i8 = A09[7].length();
                        if (i8 != 4) {
                            throw new RuntimeException();
                        }
                        A09[7] = "N0sU";
                        i2 -= i7;
                    } else {
                        int count17 = c1990iH.A00;
                        if (count17 == 2) {
                            int count18 = c1990iH.A01;
                            i2 += count18;
                        }
                    }
                } else if (i3 == 1) {
                    int count19 = c1990iH.A02;
                    c1990iH.A02 = count19 + 1;
                } else if (i3 == 2) {
                    int count20 = c1990iH.A02;
                    c1990iH.A02 = count20 - 1;
                }
            }
        }
        for (int size = this.A06.size() - 1; size >= 0; size--) {
            C1990iH c1990iH2 = this.A06.get(size);
            int count21 = c1990iH2.A00;
            if (count21 == 8) {
                int i9 = c1990iH2.A01;
                int count22 = c1990iH2.A02;
                if (i9 != count22) {
                    int count23 = c1990iH2.A01;
                    if (count23 < 0) {
                        this.A06.remove(size);
                        AIj(c1990iH2);
                    }
                } else {
                    this.A06.remove(size);
                    AIj(c1990iH2);
                }
            } else {
                int count24 = c1990iH2.A01;
                if (count24 <= 0) {
                    this.A06.remove(size);
                    AIj(c1990iH2);
                }
            }
        }
        return i2;
    }

    private final int A01(int i2, int i3) {
        int size = this.A06.size();
        while (i3 < size) {
            C1990iH c1990iH = this.A06.get(i3);
            int i4 = c1990iH.A00;
            if (i4 == 8) {
                int count = c1990iH.A02;
                if (count == i2) {
                    i2 = c1990iH.A01;
                } else {
                    int count2 = c1990iH.A02;
                    if (count2 < i2) {
                        i2--;
                    }
                    int count3 = c1990iH.A01;
                    if (count3 <= i2) {
                        i2++;
                    }
                }
            } else {
                int count4 = c1990iH.A02;
                if (count4 <= i2) {
                    int i5 = c1990iH.A00;
                    if (i5 == 2) {
                        int i6 = c1990iH.A02;
                        int count5 = c1990iH.A01;
                        if (i2 < i6 + count5) {
                            return -1;
                        }
                        int count6 = c1990iH.A01;
                        i2 -= count6;
                    } else {
                        int i7 = c1990iH.A00;
                        String[] strArr = A09;
                        String str = strArr[6];
                        String str2 = strArr[5];
                        int i8 = str.charAt(31);
                        int count7 = str2.charAt(31);
                        if (i8 != count7) {
                            throw new RuntimeException();
                        }
                        A09[1] = "6d2Cvy1MfGwOem3AHh21iiz4RwVuOhP";
                        if (i7 == 1) {
                            int count8 = c1990iH.A01;
                            i2 += count8;
                        }
                    }
                } else {
                    continue;
                }
            }
            i3++;
        }
        return i2;
    }

    private void A04(C1990iH c1990iH) {
        A09(c1990iH);
    }

    private void A05(C1990iH c1990iH) {
        A09(c1990iH);
    }

    private void A06(C1990iH c1990iH) {
        int i2 = c1990iH.A02;
        int i3 = 0;
        int i4 = c1990iH.A02;
        int tmpStart = c1990iH.A01;
        int i5 = i4 + tmpStart;
        byte b = -1;
        int i6 = c1990iH.A02;
        while (i6 < i5) {
            int tmpEnd = 0;
            if (this.A02.A79(i6) != null || A0C(i6)) {
                if (b == 0) {
                    A08(ADb(2, i2, i3, null));
                    tmpEnd = 1;
                }
                b = 1;
            } else {
                if (b == 1) {
                    A09(ADb(2, i2, i3, null));
                    tmpEnd = 1;
                }
                b = 0;
            }
            if (tmpEnd != 0) {
                i6 -= i3;
                i5 -= i3;
                i3 = 1;
            } else {
                i3++;
            }
            i6++;
        }
        int tmpStart2 = c1990iH.A01;
        if (i3 != tmpStart2) {
            AIj(c1990iH);
            c1990iH = ADb(2, i2, i3, null);
        }
        if (b == 0) {
            A08(c1990iH);
        } else {
            A09(c1990iH);
        }
    }

    private void A07(C1990iH c1990iH) {
        int i2 = c1990iH.A02;
        int i3 = 0;
        int i4 = c1990iH.A02;
        int tmpStart = c1990iH.A01;
        int i5 = i4 + tmpStart;
        byte b = -1;
        int position = c1990iH.A02;
        while (true) {
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int tmpCount = str.charAt(31);
            int tmpStart2 = str2.charAt(31);
            if (tmpCount != tmpStart2) {
                throw new RuntimeException();
            }
            A09[0] = "QVMb2fRXyzWHiAZPpRD1aZXDVthvAAWC";
            if (position < i5) {
                if (this.A02.A79(position) != null || A0C(position)) {
                    if (b == 0) {
                        A08(ADb(4, i2, i3, c1990iH.A03));
                        i3 = 0;
                        i2 = position;
                    }
                    b = 1;
                } else {
                    if (b == 1) {
                        A09(ADb(4, i2, i3, c1990iH.A03));
                        i3 = 0;
                        i2 = position;
                    }
                    b = 0;
                }
                i3++;
                position++;
            } else {
                int tmpStart3 = c1990iH.A01;
                if (i3 != tmpStart3) {
                    Object obj = c1990iH.A03;
                    AIj(c1990iH);
                    c1990iH = ADb(4, i2, i3, obj);
                }
                if (b == 0) {
                    A08(c1990iH);
                    return;
                } else {
                    A09(c1990iH);
                    return;
                }
            }
        }
    }

    private void A08(C1990iH c1990iH) {
        int i2;
        if (c1990iH.A00 != 1) {
            int i3 = c1990iH.A00;
            if (A09[4].length() == 28) {
                throw new RuntimeException();
            }
            A09[7] = "fuh7";
            if (i3 != 8) {
                int offsetPositionForPartial = A00(c1990iH.A02, c1990iH.A00);
                int tmpCnt = 1;
                int positionMultiplier = c1990iH.A02;
                int tmpStart = c1990iH.A00;
                switch (tmpStart) {
                    case 2:
                        i2 = 0;
                        break;
                    case 3:
                    default:
                        throw new IllegalArgumentException(A02(85, 30, 55) + c1990iH);
                    case 4:
                        i2 = 1;
                        break;
                }
                for (int p = 1; p < tmpStart; p++) {
                    int tmpStart2 = i2 * p;
                    int i4 = c1990iH.A02 + tmpStart2;
                    int tmpStart3 = c1990iH.A00;
                    int iA00 = A00(i4, tmpStart3);
                    int pos = 0;
                    int tmpStart4 = c1990iH.A00;
                    switch (tmpStart4) {
                        case 2:
                            pos = iA00 == offsetPositionForPartial ? 1 : 0;
                            break;
                        case 4:
                            int tmpStart5 = offsetPositionForPartial + 1;
                            pos = iA00 == tmpStart5 ? 1 : 0;
                            break;
                    }
                    if (pos != 0) {
                        tmpCnt++;
                    } else {
                        C1990iH c1990iHADb = ADb(c1990iH.A00, offsetPositionForPartial, tmpCnt, c1990iH.A03);
                        A0A(c1990iHADb, positionMultiplier);
                        AIj(c1990iHADb);
                        if (c1990iH.A00 == 4) {
                            positionMultiplier += tmpCnt;
                        }
                        offsetPositionForPartial = iA00;
                        String[] strArr = A09;
                        String str = strArr[3];
                        String str2 = strArr[2];
                        int iCharAt = str.charAt(27);
                        int tmpStart6 = str2.charAt(27);
                        if (iCharAt != tmpStart6) {
                            tmpCnt = 1;
                        } else {
                            A09[1] = "yo86shE8ew7ry1OmrvVtBHjQ2wHk5Ec";
                            tmpCnt = 1;
                        }
                    }
                }
                Object payload = c1990iH.A03;
                AIj(c1990iH);
                if (tmpCnt > 0) {
                    int tmpStart7 = c1990iH.A00;
                    C1990iH c1990iHADb2 = ADb(tmpStart7, offsetPositionForPartial, tmpCnt, payload);
                    if (A09[7].length() != 4) {
                        throw new RuntimeException();
                    }
                    A09[4] = "6SUXoeHtz7oI0Lc";
                    A0A(c1990iHADb2, positionMultiplier);
                    AIj(c1990iHADb2);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException(A02(115, 46, 105));
    }

    private void A09(C1990iH c1990iH) {
        this.A06.add(c1990iH);
        switch (c1990iH.A00) {
            case 1:
                this.A02.ADc(c1990iH.A02, c1990iH.A01);
                return;
            case 2:
                this.A02.ADf(c1990iH.A02, c1990iH.A01);
                return;
            case 3:
            case 5:
            case 6:
            case 7:
            default:
                throw new IllegalArgumentException(A02(0, 27, 5) + c1990iH);
            case 4:
                this.A02.ADE(c1990iH.A02, c1990iH.A01, c1990iH.A03);
                return;
            case 8:
                this.A02.ADd(c1990iH.A02, c1990iH.A01);
                return;
        }
    }

    private final void A0A(C1990iH c1990iH, int i2) {
        this.A02.AEg(c1990iH);
        switch (c1990iH.A00) {
            case 2:
                this.A02.ADe(i2, c1990iH.A01);
                return;
            case 3:
            default:
                throw new IllegalArgumentException(A02(27, 58, 35));
            case 4:
                this.A02.ADE(i2, c1990iH.A01, c1990iH.A03);
                return;
        }
    }

    private final void A0B(List<C1990iH> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            AIj(list.get(i2));
        }
        list.clear();
    }

    private boolean A0C(int i2) {
        int size = this.A06.size();
        for (int pos = 0; pos < size; pos++) {
            C1990iH c1990iH = this.A06.get(pos);
            int i3 = c1990iH.A00;
            if (i3 == 8) {
                int i4 = c1990iH.A01;
                int count = pos + 1;
                if (A01(i4, count) == i2) {
                    return true;
                }
            } else {
                int i5 = c1990iH.A00;
                int i6 = A09[4].length();
                if (i6 == 28) {
                    throw new RuntimeException();
                }
                A09[7] = "h3FT";
                if (i5 == 1) {
                    int i7 = c1990iH.A02;
                    int count2 = c1990iH.A01;
                    int i8 = i7 + count2;
                    for (int i9 = c1990iH.A02; i9 < i8; i9++) {
                        int count3 = pos + 1;
                        if (A01(i9, count3) == i2) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final int A0D(int i2) {
        return A01(i2, 0);
    }

    public final int A0E(int i2) {
        int size = this.A05.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1990iH op = this.A05.get(i3);
            int size2 = op.A00;
            switch (size2) {
                case 1:
                    int size3 = op.A02;
                    if (size3 <= i2) {
                        int size4 = op.A01;
                        i2 += size4;
                    }
                    break;
                case 2:
                    int size5 = op.A02;
                    if (size5 <= i2) {
                        int i4 = op.A02;
                        int size6 = op.A01;
                        if (i4 + size6 > i2) {
                            return -1;
                        }
                        int size7 = op.A01;
                        i2 -= size7;
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    int size8 = op.A02;
                    if (size8 == i2) {
                        i2 = op.A01;
                    } else {
                        int size9 = op.A02;
                        if (size9 < i2) {
                            i2--;
                        }
                        int size10 = op.A01;
                        if (size10 <= i2) {
                            i2++;
                        }
                    }
                    break;
            }
        }
        return i2;
    }

    public final void A0F() {
        int size = this.A06.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.A02.AEi(this.A06.get(i2));
        }
        A0B(this.A06);
        this.A00 = 0;
    }

    public final void A0G() {
        A0F();
        int size = this.A05.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1990iH c1990iH = this.A05.get(i2);
            int count = c1990iH.A00;
            switch (count) {
                case 1:
                    this.A02.AEi(c1990iH);
                    InterfaceC1989iG interfaceC1989iG = this.A02;
                    int i3 = c1990iH.A02;
                    int count2 = c1990iH.A01;
                    interfaceC1989iG.ADc(i3, count2);
                    break;
                case 2:
                    this.A02.AEi(c1990iH);
                    InterfaceC1989iG interfaceC1989iG2 = this.A02;
                    int i4 = c1990iH.A02;
                    int count3 = c1990iH.A01;
                    interfaceC1989iG2.ADe(i4, count3);
                    break;
                case 4:
                    this.A02.AEi(c1990iH);
                    InterfaceC1989iG interfaceC1989iG3 = this.A02;
                    int i5 = c1990iH.A02;
                    int i6 = c1990iH.A01;
                    interfaceC1989iG3.ADE(i5, i6, c1990iH.A03);
                    break;
                case 8:
                    this.A02.AEi(c1990iH);
                    InterfaceC1989iG interfaceC1989iG4 = this.A02;
                    int i7 = c1990iH.A02;
                    int count4 = c1990iH.A01;
                    interfaceC1989iG4.ADd(i7, count4);
                    break;
            }
            if (this.A04 != null) {
                this.A04.run();
            }
        }
        A0B(this.A05);
        this.A00 = 0;
        if (A09[0].charAt(28) != 'A') {
            throw new RuntimeException();
        }
        A09[1] = "6Qpi3zwbHCTXm3nhA4JhLro11ECL3LU";
    }

    public final void A0H() {
        this.A03.A05(this.A05);
        int size = this.A05.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1990iH c1990iH = this.A05.get(i2);
            int i3 = c1990iH.A00;
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int i4 = str.charAt(31);
            int count = str2.charAt(31);
            if (i4 != count) {
                throw new RuntimeException();
            }
            A09[1] = "1BDdKJQJlsgxETOK14Gjs1hC7fjbuKK";
            switch (i3) {
                case 1:
                    A04(c1990iH);
                    break;
                case 2:
                    A06(c1990iH);
                    break;
                case 4:
                    A07(c1990iH);
                    break;
                case 8:
                    A05(c1990iH);
                    break;
            }
            if (this.A04 != null) {
                this.A04.run();
            }
        }
        this.A05.clear();
    }

    public final void A0I() {
        A0B(this.A05);
        A0B(this.A06);
        this.A00 = 0;
    }

    public final boolean A0J() {
        return this.A05.size() > 0;
    }

    public final boolean A0K() {
        return (this.A06.isEmpty() || this.A05.isEmpty()) ? false : true;
    }

    public final boolean A0L(int i2) {
        return (this.A00 & i2) != 0;
    }

    public final boolean A0M(@Nullable int i2, int i3, Object obj) {
        if (i3 < 1) {
            return false;
        }
        this.A05.add(ADb(4, i2, i3, obj));
        this.A00 |= 4;
        return this.A05.size() == 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2012ie
    public final C1990iH ADb(@Nullable int i2, int i3, int i4, Object obj) {
        C1990iH op = this.A01.A3X();
        if (op == null) {
            return new C1990iH(i2, i3, i4, obj);
        }
        op.A00 = i2;
        op.A02 = i3;
        op.A01 = i4;
        op.A03 = obj;
        return op;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2012ie
    public final void AIj(C1990iH c1990iH) {
        if (!this.A07) {
            c1990iH.A03 = null;
            this.A01.AIt(c1990iH);
        }
    }
}
