package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2132kb {
    public static byte[] A00;
    public static String[] A01 = {"zJ7sRo3sU3MwvYkxVq5sKXU", "uwqdBBQkb", "sk1pAaPClwmr1DZFuM4XEVJDjMgj4luU", "2DEAuAVf", "LM1sVeBw6DNfIdZzIYsj5hqYQDPEhJFy", "hYSBjzGCwuKpFZFqojmwIwdxMJLMCyYz", "BWOi5Qn34m6VEGTMmYfzcDYeX0GTjOOy", "rscTiGR64sMWr7IEiXLU0M2EjoTwZlLg"};
    public static final AtomicReference<C2130kZ> A02;
    public static final AtomicReference<String> A03;

    public static String A04(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{-98, -90, -95, -100, -84, -77, -94, -81, -81, -90, -95, -94, -95, -97, -88, -97, -84, -93, -99, -20, -25, -23, -28, -30, -14, -7, -24, -11, -11, -20, -25, -24};
    }

    static {
        A05();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>(A04(0, 0, 68));
    }

    public static C2130kZ A00() {
        C2130kZ c2130kZ = A02.get();
        if (A01[6].charAt(15) == 'M') {
            String[] strArr = A01;
            strArr[3] = "GQnQs3ZS";
            strArr[1] = "yTwJu7KeR";
            C2130kZ c2130kZ2 = c2130kZ;
            if (c2130kZ2 == null) {
                C2130kZ c2130kZA00 = C2130kZ.A00();
                String[] strArr2 = A01;
                if (strArr2[3].length() != strArr2[1].length()) {
                    A01[0] = "yvynwBtI7EoQ7kGRkYf58OE";
                    return c2130kZA00;
                }
            } else {
                return c2130kZ2;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.A03()) != false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.ads.redexgen.X.C2130kZ A01(com.facebook.ads.redexgen.X.C2164lA r5, com.facebook.ads.redexgen.X.C2130kZ r6) {
        /*
            if (r6 == 0) goto Lc
            java.lang.String r0 = r6.A03()     // Catch: java.lang.Throwable -> L11
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L28
        Lc:
            com.facebook.ads.redexgen.X.kZ r0 = com.facebook.ads.redexgen.X.AbstractC2137kh.A00(r5)     // Catch: java.lang.Throwable -> L11
            return r0
        L11:
            r0 = move-exception
            com.facebook.ads.redexgen.X.le r5 = r5.A08()
            int r4 = com.facebook.ads.redexgen.X.AbstractC2195lf.A1Q
            com.facebook.ads.redexgen.X.lg r3 = new com.facebook.ads.redexgen.X.lg
            r3.<init>(r0)
            r2 = 12
            r1 = 7
            r0 = 6
            java.lang.String r0 = A04(r2, r1, r0)
            r5.ABz(r0, r4, r3)
        L28:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.AbstractC2132kb.A01(com.facebook.ads.redexgen.X.lA, com.facebook.ads.redexgen.X.kZ):com.facebook.ads.redexgen.X.kZ");
    }

    public static C2130kZ A02(C2164lA c2164lA, C2130kZ c2130kZ, C2131ka c2131ka) {
        C2133kc c2133kcA00 = null;
        try {
            if (AbstractC2270mt.A06(c2164lA) && (c2130kZ == null || TextUtils.isEmpty(c2130kZ.A03()))) {
                c2133kcA00 = AbstractC2134kd.A00(c2164lA.getContentResolver());
            }
        } catch (Throwable th) {
            c2164lA.A08().ABz(A04(12, 7, 6), AbstractC2195lf.A1S, new C2196lg(th));
        }
        if (c2133kcA00 != null && c2133kcA00.A01 != null) {
            A03.set(c2133kcA00.A01);
            c2131ka.A05(c2133kcA00.A01);
        }
        if (c2130kZ == null && c2133kcA00 != null && !TextUtils.isEmpty(c2133kcA00.A00)) {
            return new C2130kZ(c2133kcA00.A00, c2133kcA00.A02, EnumC2129kY.A05);
        }
        return c2130kZ;
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) {
            return A04(0, 0, 68);
        }
        return attributionId;
    }

    public static void A06(C2131ka c2131ka) {
        A02.set(c2131ka.A02());
        A03.set(c2131ka.A03());
    }

    public static void A07(C2164lA c2164lA) {
        long jA01;
        C2130kZ advertisingIdInfo;
        try {
            C2131ka c2131ka = new C2131ka(c2164lA);
            A06(c2131ka);
            if (A08()) {
                return;
            }
            C2130kZ advertisingIdInfo2 = A02.get();
            if (advertisingIdInfo2 != null && !TextUtils.isEmpty(advertisingIdInfo2.A03())) {
                jA01 = advertisingIdInfo2.A01();
            } else {
                jA01 = -1;
            }
            if (jA01 > 0 && System.currentTimeMillis() - jA01 < AbstractC2270mt.A00(c2164lA)) {
                return;
            }
            if (AbstractC2270mt.A07(c2164lA)) {
                advertisingIdInfo = A01(c2164lA, A02(c2164lA, null, c2131ka));
            } else {
                advertisingIdInfo = A02(c2164lA, A01(c2164lA, null), c2131ka);
            }
            if (advertisingIdInfo != null && !TextUtils.isEmpty(advertisingIdInfo.A03())) {
                A02.set(advertisingIdInfo);
                c2131ka.A04(advertisingIdInfo);
            }
        } catch (Throwable t) {
            c2164lA.A08().ABz(A04(12, 7, 6), AbstractC2195lf.A1R, new C2196lg(t));
        }
    }

    public static boolean A08() {
        boolean z = false;
        boolean updated = C2422pR.A04();
        if (updated) {
            if (A01[0].length() != 23) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "OqjdKmMb";
            strArr[1] = "Sbvi0a9C0";
            String strA04 = A04(0, 12, 9);
            boolean updated2 = C2422pR.A05(strA04);
            if (updated2) {
                A03.set(C2422pR.A01(strA04));
                z = true;
            }
        }
        boolean zA04 = C2422pR.A04();
        String[] strArr2 = A01;
        if (strArr2[5].charAt(29) != strArr2[4].charAt(29)) {
            A01[6] = "1QSggKSi3jrfAw1MbHCsavUz8mNGSj1M";
            if (!zA04) {
                return z;
            }
        } else {
            A01[6] = "SqTb5lTJEle7YRZML8ItyxwGEN07wws1";
            if (!zA04) {
                return z;
            }
        }
        String strA05 = A04(19, 13, 79);
        boolean updated3 = C2422pR.A05(strA05);
        if (updated3) {
            String strA01 = C2422pR.A01(strA05);
            AtomicReference<C2130kZ> atomicReference = A02;
            if (strA01 == null) {
                strA01 = A04(0, 0, 68);
            }
            atomicReference.set(new C2130kZ(strA01, false, EnumC2129kY.A04));
            return true;
        }
        return z;
    }
}
