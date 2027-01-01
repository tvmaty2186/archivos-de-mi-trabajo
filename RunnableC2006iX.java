package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RunnableC2006iX implements Runnable {
    public static Comparator<C2005iW> A04;
    public static byte[] A05;
    public static String[] A06 = {"C", "g", "thIgEQWd9nx", "UJ", "nKFIv9xSQBz", "WKzZJ6F0j2u08DpGCnjDR9E", "2Nt4JwZoKXCf4OpJNcF1oxTto7W5gJbD", "RW"};
    public static final ThreadLocal<RunnableC2006iX> A07;
    public long A00;
    public long A01;
    public ArrayList<C7O> A02 = new ArrayList<>();
    public ArrayList<C2005iW> A03 = new ArrayList<>();

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{97, 101, 47, 93, 116, -126, -125, 116, 115, 47, 95, -127, 116, 117, 116, -125, 114, 119, 92, 96, 42, 90, 124, 111, 112, 111, 126, 109, 114};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new C2004iV();
    }

    private AbstractC2047jE A00(C7O c7o, int i2, long j) {
        if (A08(c7o, i2)) {
            return null;
        }
        C2037j4 c2037j4 = c7o.A0r;
        try {
            c7o.A1O();
            AbstractC2047jE abstractC2047jEA0J = c2037j4.A0J(i2, false, j);
            if (abstractC2047jEA0J != null) {
                if (abstractC2047jEA0J.A0l() && !abstractC2047jEA0J.A0m()) {
                    c2037j4.A0Y(abstractC2047jEA0J.A0H);
                } else {
                    c2037j4.A0e(abstractC2047jEA0J, false);
                }
            }
            return abstractC2047jEA0J;
        } finally {
            c7o.A1v(false);
        }
    }

    private void A02() {
        C2005iW c2005iW;
        int i2 = this.A02.size();
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            C7O c7o = this.A02.get(i4);
            int viewCount = c7o.getWindowVisibility();
            if (viewCount == 0) {
                c7o.A02.A04(c7o, false);
                int viewCount2 = c7o.A02.A00;
                i3 += viewCount2;
            }
        }
        this.A03.ensureCapacity(i3);
        int i5 = 0;
        String[] strArr = A06;
        String str = strArr[3];
        String str2 = strArr[7];
        int totalTaskCount = str.length();
        int viewCount3 = str2.length();
        if (totalTaskCount != viewCount3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[3] = "OH";
        strArr2[7] = "7S";
        for (int i6 = 0; i6 < i2; i6++) {
            C7O c7o2 = this.A02.get(i6);
            int viewCount4 = c7o2.getWindowVisibility();
            if (viewCount4 == 0) {
                JA ja = c7o2.A02;
                int viewCount5 = ja.A01;
                int iAbs = Math.abs(viewCount5);
                int viewCount6 = ja.A02;
                int iAbs2 = iAbs + Math.abs(viewCount6);
                for (int i7 = 0; i7 < viewCount * 2; i7 += 2) {
                    int viewCount7 = this.A03.size();
                    if (i5 >= viewCount7) {
                        c2005iW = new C2005iW();
                        this.A03.add(c2005iW);
                    } else {
                        c2005iW = this.A03.get(i5);
                    }
                    int totalTaskCount2 = i7 + 1;
                    int totalTaskIndex = ja.A03[totalTaskCount2];
                    c2005iW.A04 = totalTaskIndex <= iAbs2;
                    c2005iW.A02 = iAbs2;
                    c2005iW.A00 = totalTaskIndex;
                    c2005iW.A03 = c7o2;
                    int totalTaskCount3 = ja.A03[i7];
                    c2005iW.A01 = totalTaskCount3;
                    i5++;
                }
            }
        }
        Collections.sort(this.A03, A04);
    }

    private void A04(long j) {
        for (int i2 = 0; i2 < i; i2++) {
            C2005iW task = this.A03.get(i2);
            if (task.A03 == null) {
                return;
            }
            A06(task, j);
            task.A00();
        }
    }

    private final void A05(long j) {
        A02();
        A04(j);
    }

    private void A06(C2005iW c2005iW, long j) {
        AbstractC2047jE abstractC2047jEA00 = A00(c2005iW.A03, c2005iW.A01, c2005iW.A04 ? Long.MAX_VALUE : j);
        if (abstractC2047jEA00 != null && abstractC2047jEA00.A09 != null && abstractC2047jEA00.A0l() && !abstractC2047jEA00.A0m()) {
            A07(abstractC2047jEA00.A09.get(), j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x006e, blocks: (B:13:0x0030, B:14:0x0043, B:19:0x0064), top: B:27:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[EDGE_INSN: B:29:0x0077->B:25:0x0077 BREAK  A[LOOP:0: B:14:0x0043->B:31:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void A07(C7O c7o, long j) {
        JA ja;
        int i2;
        int i3;
        int i4;
        if (c7o == null) {
            return;
        }
        if (c7o.A0C) {
            C1993iK c1993iK = c7o.A01;
            if (A06[5].length() != 17) {
                A06[6] = "t2x0aSlbBonOFe0N5m1ttILNz4IaYpUW";
                if (c1993iK.A06() != 0) {
                    c7o.A1R();
                }
                ja = c7o.A02;
                ja.A04(c7o, true);
                if (ja.A00 != 0) {
                    try {
                        AbstractC1911gy.A01(A01(0, 18, 7));
                        c7o.A0s.A05(c7o.A04);
                        i2 = 0;
                        while (true) {
                            i3 = ja.A00 * 2;
                            i4 = A06[6].charAt(8);
                            if (i4 != 73) {
                                break;
                            }
                            String[] strArr = A06;
                            strArr[3] = "nG";
                            strArr[7] = "TD";
                            if (i2 < i3) {
                                A00(c7o, ja.A03[i2], j);
                                i2 += 2;
                            } else {
                                AbstractC1911gy.A00();
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        AbstractC1911gy.A00();
                        throw th;
                    }
                } else {
                    return;
                }
            }
        } else {
            ja = c7o.A02;
            ja.A04(c7o, true);
            if (ja.A00 != 0) {
                AbstractC1911gy.A01(A01(0, 18, 7));
                c7o.A0s.A05(c7o.A04);
                i2 = 0;
                while (true) {
                    i3 = ja.A00 * 2;
                    i4 = A06[6].charAt(8);
                    if (i4 != 73) {
                        break;
                        break;
                    }
                    String[] strArr2 = A06;
                    strArr2[3] = "nG";
                    strArr2[7] = "TD";
                    if (i2 < i3) {
                        A00(c7o, ja.A03[i2], j);
                        i2 += 2;
                    } else {
                        AbstractC1911gy.A00();
                        return;
                    }
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    public static boolean A08(C7O c7o, int i2) {
        int iA06 = c7o.A01.A06();
        for (int i3 = 0; i3 < iA06; i3++) {
            AbstractC2047jE abstractC2047jEA0F = C7O.A0F(c7o.A01.A0A(i3));
            int childCount = abstractC2047jEA0F.A03;
            if (childCount == i2 && !abstractC2047jEA0F.A0m()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(C7O c7o) {
        this.A02.add(c7o);
    }

    public final void A0A(C7O c7o) {
        this.A02.remove(c7o);
    }

    public final void A0B(C7O c7o, int i2, int i3) {
        if (c7o.isAttachedToWindow() && this.A01 == 0) {
            this.A01 = c7o.getNanoTime();
            c7o.post(this);
        }
        c7o.A02.A03(i2, i3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC1911gy.A01(A01(18, 11, 2));
            if (this.A02.isEmpty()) {
                this.A01 = 0L;
                AbstractC1911gy.A00();
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C7O c7o = this.A02.get(i2);
                if (c7o.getWindowVisibility() == 0) {
                    jMax = Math.max(c7o.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.A01 = 0L;
                if (A06[5].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "H4nD1dOrFb1";
                AbstractC1911gy.A00();
                return;
            }
            A05(TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00);
            this.A01 = 0L;
            AbstractC1911gy.A00();
        } catch (Throwable th) {
            this.A01 = 0L;
            AbstractC1911gy.A00();
            throw th;
        }
    }
}
