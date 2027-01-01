package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1614c8 {
    public static byte[] A0D;
    public static String[] A0E = {"KSt7NOfMbdIyAUysXnIXXFlyTN1YPvlO", "JMwE5qL", "27JttR1a422Nako8YGMY5Ahc", "AlDOUBu3jeBnT50Pq4keLXgXJoF39fy6", "TjvrkKyuYEJ7Y3OZAZEHWsPhg82qs4NN", "wARTkO3aZV9vURkyYIzsPp86MDPaDDjR", "y3qNnTbXyBY4yqPfqr1AOySQgGqBWdXR", "fm1NDxkWExV"};
    public List<C1614c8> A00;
    public final long A01;
    public final long A02;
    public final C1614c8 A03;
    public final C1621cF A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final HashMap<String, Integer> A0A;
    public final HashMap<String, Integer> A0B;
    public final String[] A0C;

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0E;
            if (strArr[0].charAt(12) == strArr[3].charAt(12)) {
                throw new RuntimeException();
            }
            A0E[1] = "UOyBgZY";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 63);
            i5++;
        }
    }

    public static void A04() {
        A0D = new byte[]{2, 18, 1, 12, 19, 71, 79, 94, 75, 78, 75, 94, 75, 81};
    }

    static {
        A04();
    }

    public C1614c8(String str, String str2, long j, long j2, C1621cF c1621cF, String[] strArr, String str3, String str4, C1614c8 c1614c8) {
        this.A07 = str;
        this.A08 = str2;
        this.A05 = str4;
        this.A04 = c1621cF;
        this.A0C = strArr;
        this.A09 = str2 != null;
        this.A02 = j;
        this.A01 = j2;
        this.A06 = (String) AbstractC1131Ln.A01(str3);
        this.A03 = c1614c8;
        this.A0B = new HashMap<>();
        this.A0A = new HashMap<>();
    }

    public static SpannableStringBuilder A00(String str, Map<String, C1121Ld> map) {
        if (!map.containsKey(str)) {
            C1121Ld c1121Ld = new C1121Ld();
            c1121Ld.A0G(new SpannableStringBuilder());
            map.put(str, c1121Ld);
        }
        C1121Ld regionOutput = map.get(str);
        return (SpannableStringBuilder) AbstractC1131Ln.A01(regionOutput.A0I());
    }

    public static C1614c8 A01(String str) {
        return new C1614c8(null, AbstractC1616cA.A04(str), C.TIME_UNSET, C.TIME_UNSET, null, null, A03(0, 0, 63), null, null);
    }

    public static C1614c8 A02(String str, long j, long j2, C1621cF c1621cF, String[] strArr, String str2, String str3, C1614c8 c1614c8) {
        return new C1614c8(str, null, j, j2, c1621cF, strArr, str2, str3, c1614c8);
    }

    private void A05(long j, String str, List<Pair<String, String>> regionImageList) {
        if (!A03(0, 0, 63).equals(this.A06)) {
            str = this.A06;
        }
        if (A0B(j)) {
            String strA03 = A03(2, 3, 90);
            String resolvedRegionId = this.A07;
            if (strA03.equals(resolvedRegionId)) {
                String resolvedRegionId2 = this.A05;
                if (resolvedRegionId2 != null) {
                    regionImageList.add(new Pair<>(str, this.A05));
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < A0C(); i2++) {
            A0D(i2).A05(j, str, regionImageList);
        }
    }

    private void A06(long j, Map<String, C1621cF> map, Map<String, C1615c9> map2, String str, Map<String, C1121Ld> map3) {
        int end;
        String str2 = str;
        if (A0B(j)) {
            if (!A03(0, 0, 63).equals(this.A06)) {
                str2 = this.A06;
            }
            for (Map.Entry<String, Integer> entry : this.A0A.entrySet()) {
                String key = entry.getKey();
                if (this.A0B.containsKey(key)) {
                    end = this.A0B.get(key).intValue();
                } else {
                    end = 0;
                }
                int iIntValue = entry.getValue().intValue();
                if (end != iIntValue) {
                    A09(map, (C1121Ld) AbstractC1131Ln.A01(map3.get(key)), end, iIntValue, ((C1615c9) AbstractC1131Ln.A01(map2.get(str2))).A08);
                }
            }
            for (int i2 = 0; i2 < i; i2++) {
                A0D(i2).A06(j, map, map2, str2, map3);
            }
        }
    }

    private void A07(long j, boolean z, String str, Map<String, C1121Ld> map) {
        String str2 = str;
        this.A0B.clear();
        this.A0A.clear();
        if (A03(5, 8, 21).equals(this.A07)) {
            return;
        }
        if (!A03(0, 0, 63).equals(this.A06)) {
            str2 = this.A06;
        }
        if (this.A09 && z) {
            SpannableStringBuilder spannableStringBuilderA00 = A00(str2, map);
            String resolvedRegionId = this.A08;
            spannableStringBuilderA00.append((CharSequence) AbstractC1131Ln.A01(resolvedRegionId));
            return;
        }
        String strA03 = A03(0, 2, 95);
        String resolvedRegionId2 = this.A07;
        if (strA03.equals(resolvedRegionId2) && z) {
            A00(str2, map).append('\n');
            return;
        }
        if (!A0B(j)) {
            return;
        }
        for (Map.Entry<String, C1121Ld> entry : map.entrySet()) {
            this.A0B.put(entry.getKey(), Integer.valueOf(((CharSequence) AbstractC1131Ln.A01(entry.getValue().A0I())).length()));
        }
        if (A0E[4].charAt(4) == '1') {
            throw new RuntimeException();
        }
        A0E[5] = "qSC9DshU3TyXUmFm7kodYAtB4RREv35I";
        String strA04 = A03(13, 1, 30);
        String resolvedRegionId3 = this.A07;
        boolean zEquals = strA04.equals(resolvedRegionId3);
        for (int i2 = 0; i2 < A0C(); i2++) {
            A0D(i2).A07(j, z || zEquals, str2, map);
        }
        if (zEquals) {
            AbstractC1616cA.A07(A00(str2, map));
        }
        for (Map.Entry<String, C1121Ld> entry2 : map.entrySet()) {
            this.A0A.put(entry2.getKey(), Integer.valueOf(((CharSequence) AbstractC1131Ln.A01(entry2.getValue().A0I())).length()));
        }
    }

    public static void A08(SpannableStringBuilder spannableStringBuilder) {
        for (C1607c1 c1607c1 : (C1607c1[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1607c1.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c1607c1), spannableStringBuilder.getSpanEnd(c1607c1), (CharSequence) A03(0, 0, 63));
        }
        for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
            if (spannableStringBuilder.charAt(i2) == ' ') {
                int i3 = i2 + 1;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - (i2 + 1);
                if (i4 > 0) {
                    spannableStringBuilder.delete(i2, i2 + i4);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        int i5 = 0;
        while (true) {
            int length = spannableStringBuilder.length();
            String[] strArr = A0E;
            String str = strArr[0];
            String str2 = strArr[3];
            int i6 = str.charAt(12);
            if (i6 == str2.charAt(12)) {
                break;
            }
            String[] strArr2 = A0E;
            strArr2[0] = "6SZc2y0oNAJcCe30DBBdmMKheHAeYTmm";
            strArr2[3] = "H4yKQZjUxsnBNeN6q82RYzViWhen0fm9";
            if (i5 < length - 1) {
                if (spannableStringBuilder.charAt(i5) == '\n') {
                    int i7 = i5 + 1;
                    int i8 = A0E[4].charAt(4);
                    if (i8 == 49) {
                        break;
                    }
                    A0E[5] = "Jg4Dhg8uc5bolCxlo8tjz92SrT1s3nhA";
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        int i9 = i5 + 1;
                        spannableStringBuilder.delete(i9, i5 + 2);
                    }
                }
                i5++;
            } else {
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                    spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                }
                for (int i10 = 0; i10 < spannableStringBuilder.length() - 1; i10++) {
                    if (spannableStringBuilder.charAt(i10) == ' ' && spannableStringBuilder.charAt(i10 + 1) == '\n') {
                        spannableStringBuilder.delete(i10, i10 + 1);
                    }
                }
                int length2 = spannableStringBuilder.length();
                if (A0E[2].length() != 24) {
                    break;
                }
                A0E[5] = "mX9dnwa7n6m9Q06j8dinNRsLxizQ6DFw";
                if (length2 > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                    spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                    return;
                }
                return;
            }
        }
        throw new RuntimeException();
    }

    private void A09(Map<String, C1621cF> map, C1121Ld c1121Ld, int i2, int i3, int i4) {
        C1621cF c1621cFA02 = AbstractC1616cA.A02(this.A04, this.A0C, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c1121Ld.A0I();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c1121Ld.A0G(spannableStringBuilder);
        }
        if (c1621cFA02 != null) {
            AbstractC1616cA.A06(spannableStringBuilder, i2, i3, c1621cFA02, this.A03, map, i4);
            if (A03(13, 1, 30).equals(this.A07)) {
                if (c1621cFA02.A04() != Float.MAX_VALUE) {
                    c1121Ld.A05((c1621cFA02.A04() * (-90.0f)) / 100.0f);
                }
                if (c1621cFA02.A0C() != null) {
                    c1121Ld.A0F(c1621cFA02.A0C());
                }
                if (c1621cFA02.A0B() != null) {
                    c1121Ld.A0E(c1621cFA02.A0B());
                }
            }
        }
    }

    private void A0A(TreeSet<Long> treeSet, boolean z) {
        boolean zEquals = A03(13, 1, 30).equals(this.A07);
        boolean isPNode = A03(2, 3, 90).equals(this.A07);
        if (z || zEquals || (isPNode && this.A05 != null)) {
            if (this.A02 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(this.A02));
            }
            if (this.A01 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(this.A01));
            }
        }
        if (this.A00 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.A00.size(); i2++) {
            C1614c8 c1614c8 = this.A00.get(i2);
            boolean isPNode2 = z || zEquals;
            c1614c8.A0A(treeSet, isPNode2);
        }
    }

    private final boolean A0B(long j) {
        return (this.A02 == C.TIME_UNSET && this.A01 == C.TIME_UNSET) || (this.A02 <= j && this.A01 == C.TIME_UNSET) || ((this.A02 == C.TIME_UNSET && j < this.A01) || (this.A02 <= j && j < this.A01));
    }

    public final int A0C() {
        if (this.A00 == null) {
            return 0;
        }
        return this.A00.size();
    }

    public final C1614c8 A0D(int i2) {
        if (this.A00 != null) {
            return this.A00.get(i2);
        }
        throw new IndexOutOfBoundsException();
    }

    public final List<C1320Th> A0E(long j, Map<String, C1621cF> map, Map<String, C1615c9> map2, Map<String, String> imageMap) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        A05(j, this.A06, arrayList);
        TreeMap treeMap = new TreeMap();
        A07(j, false, this.A06, treeMap);
        A06(j, map, map2, this.A06, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = imageMap.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C1615c9 c1615c9 = (C1615c9) AbstractC1131Ln.A01(map2.get(pair.first));
                arrayList2.add(new C1121Ld().A0D(bitmapDecodeByteArray).A04(c1615c9.A02).A0A(0).A07(c1615c9.A01, 0).A09(c1615c9.A05).A06(c1615c9.A04).A03(c1615c9.A00).A0B(c1615c9.A08).A0H());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C1615c9 c1615c10 = (C1615c9) AbstractC1131Ln.A01(map2.get(entry.getKey()));
            C1121Ld c1121Ld = (C1121Ld) entry.getValue();
            A08((SpannableStringBuilder) AbstractC1131Ln.A01(c1121Ld.A0I()));
            c1121Ld.A07(c1615c10.A01, c1615c10.A06);
            c1121Ld.A09(c1615c10.A05);
            c1121Ld.A04(c1615c10.A02);
            c1121Ld.A06(c1615c10.A04);
            c1121Ld.A08(c1615c10.A03, c1615c10.A07);
            c1121Ld.A0B(c1615c10.A08);
            arrayList2.add(c1121Ld.A0H());
        }
        return arrayList2;
    }

    public final void A0F(C1614c8 c1614c8) {
        if (this.A00 == null) {
            this.A00 = new ArrayList();
        }
        this.A00.add(c1614c8);
    }

    public final long[] A0G() {
        TreeSet<Long> treeSet = new TreeSet<>();
        A0A(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        int i2 = 0;
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        return jArr;
    }

    public final String[] A0H() {
        return this.A0C;
    }
}
