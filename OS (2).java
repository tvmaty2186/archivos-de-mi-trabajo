package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OS implements InterfaceC1575bV {
    public final List<C1633cR> A00;
    public final long[] A01;
    public final long[] A02;

    public OS(List<C1633cR> list) {
        this.A00 = Collections.unmodifiableList(new ArrayList(list));
        this.A01 = new long[list.size() * 2];
        for (int i2 = 0; i2 < cueIndex; i2++) {
            C1633cR c1633cR = list.get(i2);
            int i3 = i2 * 2;
            this.A01[i3] = c1633cR.A01;
            int arrayIndex = i3 + 1;
            this.A01[arrayIndex] = c1633cR.A00;
        }
        this.A02 = Arrays.copyOf(this.A01, this.A01.length);
        Arrays.sort(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final List<C1320Th> A88(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.A00.size(); i2++) {
            if (this.A01[i2 * 2] <= j && j < this.A01[(i2 * 2) + 1]) {
                C1633cR c1633cR = this.A00.get(i2);
                if (c1633cR.A02.A01 == -3.4028235E38f) {
                    arrayList2.add(c1633cR);
                } else {
                    arrayList.add(c1633cR.A02);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.facebook.ads.redexgen.X.cb
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((C1633cR) obj).A01, ((C1633cR) obj2).A01);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((C1633cR) arrayList2.get(i3)).A02.A02().A07((-1) - i3, 1).A0H());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final long A8e(int i2) {
        boolean z = true;
        AbstractC1131Ln.A07(i2 >= 0);
        if (i2 >= this.A02.length) {
            z = false;
        }
        AbstractC1131Ln.A07(z);
        return this.A02[i2];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final int A8f() {
        return this.A02.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final int A9D(long j) {
        int iA0K = N1.A0K(this.A02, j, false, false);
        int index = this.A02.length;
        if (iA0K < index) {
            return iA0K;
        }
        return -1;
    }
}
