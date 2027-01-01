package com.facebook.ads.redexgen.X;

import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2007iY {
    public static String[] A02 = {"M2pAxjSu7nMTN0L52z1HG", "Oj7dpXKJt8u9HX8PkBOtmY8GWQq8xFei", "fgP7oxhrfnrw7tpdsz9PEkCU3DKohM9c", "DjoZ5nSLMro4cQksWAoUzCyFIvukX2fT", "BtbDnGPUUM0y8q2pMjg8OyegT54lLRbg", "YpmoZ2F8p6dl9Oq9ddodcNmUDjjB58Sm", "7nkUe3zHu7FVR", "IF2bdXfh"};
    public final SparseIntArray A01 = new SparseIntArray();
    public boolean A00 = false;

    public abstract int A00(int i2);

    public abstract int A03(int i2, int i3);

    public final int A01(int i2, int i3) {
        if (!this.A00) {
            return A03(i2, i3);
        }
        int existing = this.A01.get(i2, -1);
        if (existing != -1) {
            return existing;
        }
        int iA03 = A03(i2, i3);
        this.A01.put(i2, iA03);
        int value = A02[4].charAt(2);
        if (value != 98) {
            throw new RuntimeException();
        }
        A02[4] = "Uzb8bGozErrqq3DrZ5kzDdRGTXNZZG1G";
        return iA03;
    }

    public final int A02(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int iA00 = A00(i2);
        for (int size = 0; size < i2; size++) {
            int span = A00(size);
            i4 += span;
            if (i4 == i3) {
                i4 = 0;
                i5++;
            } else if (i4 > i3) {
                i4 = span;
                int group = A02[1].charAt(7);
                if (group == 100) {
                    throw new RuntimeException();
                }
                String[] strArr = A02;
                strArr[5] = "qaKbL4HFQxJ8EsYIPwo8djbeZtUzhvLw";
                strArr[3] = "vBYHvtiSzKKTOlLTNAokAITiGNHhYzko";
                i5++;
            } else {
                continue;
            }
        }
        int i6 = i4 + iA00;
        int group2 = A02[1].charAt(7);
        if (group2 == 100) {
            throw new RuntimeException();
        }
        A02[4] = "JObd6IlQZBy3pGT3U4ZmxPZatKQE2Tlu";
        if (i6 > i3) {
            return i5 + 1;
        }
        return i5;
    }

    public final void A04() {
        this.A01.clear();
    }
}
