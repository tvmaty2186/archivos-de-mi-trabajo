package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1389Wf {
    public static String[] A00 = {"jsVhdVkaQoCpk9KqdUAiZca4HdZ2VVO0", "D9A5ubdEJQxBxuviQtQcaIh1QCjphQXE", "t3y8COzLe6b7c3W4fCOR2xqoMo7h91TQ", "250QQQYDlpiJvnAVvgjaLcARF5fQeBWe", "4NgAlkrALB1AimkMTk2", "8PyrEemzYI2i9iihWWfG6VVolxMAEh9s", "D9D38dcf2ayuNZnqNBbJQDMXQAgSRVHD", "tcAsi5BxMJnV5APEnVOV6WmreK2eaHE7"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1335Tx A01(C1385Wa c1385Wa, List<? extends InterfaceC1387Wc>[] listArr) {
        int i2;
        C07034e c07034e = new C07034e();
        int i3 = 0;
        while (true) {
            int iA02 = c1385Wa.A02();
            boolean z = false;
            if (A00[0].charAt(10) != 'C') {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[1] = "brWzkEokkFcQw4vyUvC8JO4cJLMTqZBM";
            strArr[5] = "v1B965bQbGNWWFTrgvUnhF0h5u0jOZNM";
            if (i3 >= iA02) {
                RY ryA06 = c1385Wa.A06();
                for (int i4 = 0; i4 < ryA06.A01; i4++) {
                    U8 u8A05 = ryA06.A05(i4);
                    int[] iArr = new int[u8A05.A01];
                    Arrays.fill(iArr, 0);
                    c07034e.A04(new C1336Ty(u8A05, false, iArr, new boolean[u8A05.A01]));
                }
                return new C1335Tx(c07034e.A05());
            }
            RY ryA07 = c1385Wa.A07(i3);
            List<? extends InterfaceC1387Wc> list = listArr[i3];
            if (A00[0].charAt(10) != 'C') {
                i2 = 0;
            } else {
                A00[0] = "6BWgFNJJitCY6EVz4s0Yvv4BaRAgKqgK";
                i2 = 0;
            }
            while (i2 < ryA07.A01) {
                U8 u8A06 = ryA07.A05(i2);
                int iA05 = c1385Wa.A05(i3, i2, z);
                String[] strArr2 = A00;
                if (strArr2[1].charAt(15) == strArr2[5].charAt(15)) {
                    throw new RuntimeException();
                }
                A00[3] = "y8ieqpQvb32JVrwa5hE6uK92vPBw6tqw";
                boolean z2 = iA05 != 0;
                int[] iArr2 = new int[u8A06.A01];
                boolean[] zArr = new boolean[u8A06.A01];
                for (int i5 = 0; i5 < u8A06.A01; i5++) {
                    iArr2[i5] = c1385Wa.A04(i3, i2, i5);
                    boolean z3 = false;
                    for (int i6 = 0; i6 < list.size(); i6++) {
                        InterfaceC1387Wc interfaceC1387Wc = list.get(i6);
                        if (interfaceC1387Wc.A9y().equals(u8A06) && interfaceC1387Wc.AAk(i5) != -1) {
                            z3 = true;
                            break;
                        }
                    }
                    zArr[i5] = z3;
                }
                c07034e.A04(new C1336Ty(u8A06, z2, iArr2, zArr));
                i2++;
                z = false;
            }
            i3++;
        }
    }

    public static C1335Tx A00(C1385Wa c1385Wa, InterfaceC1387Wc[] interfaceC1387WcArr) {
        List listA01;
        List[] listArr = new List[interfaceC1387WcArr.length];
        for (int i2 = 0; i2 < interfaceC1387WcArr.length; i2++) {
            InterfaceC1387Wc interfaceC1387Wc = interfaceC1387WcArr[i2];
            if (interfaceC1387Wc != null) {
                listA01 = AbstractC08239l.A04(interfaceC1387Wc);
            } else {
                listA01 = XR.A01();
            }
            listArr[i2] = listA01;
        }
        return A01(c1385Wa, listArr);
    }
}
