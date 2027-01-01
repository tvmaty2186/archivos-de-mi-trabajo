package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vrb implements k1a, l1a {
    public final /* synthetic */ int a;
    public final List b;
    public final long[] c;
    public final long[] d;

    public vrb(ArrayList arrayList, int i2) {
        this.a = i2;
        int i3 = 0;
        switch (i2) {
            case 1:
                this.b = Collections.unmodifiableList(new ArrayList(arrayList));
                this.c = new long[arrayList.size() * 2];
                while (i3 < arrayList.size()) {
                    hrb hrbVar = (hrb) arrayList.get(i3);
                    int i4 = i3 * 2;
                    long[] jArr = this.c;
                    jArr[i4] = hrbVar.b;
                    jArr[i4 + 1] = hrbVar.c;
                    i3++;
                }
                long[] jArr2 = this.c;
                long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
                this.d = jArrCopyOf;
                Arrays.sort(jArrCopyOf);
                break;
            default:
                this.b = Collections.unmodifiableList(new ArrayList(arrayList));
                this.c = new long[arrayList.size() * 2];
                while (i3 < arrayList.size()) {
                    grb grbVar = (grb) arrayList.get(i3);
                    int i5 = i3 * 2;
                    long[] jArr3 = this.c;
                    jArr3[i5] = grbVar.b;
                    jArr3[i5 + 1] = grbVar.c;
                    i3++;
                }
                long[] jArr4 = this.c;
                long[] jArrCopyOf2 = Arrays.copyOf(jArr4, jArr4.length);
                this.d = jArrCopyOf2;
                Arrays.sort(jArrCopyOf2);
                break;
        }
    }

    @Override // defpackage.k1a
    public final List getCues(long j) {
        int i2 = this.a;
        long[] jArr = this.c;
        int i3 = 0;
        List list = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int i5 = i4 * 2;
                    if (jArr[i5] <= j && j < jArr[i5 + 1]) {
                        grb grbVar = (grb) list.get(i4);
                        ax1 ax1Var = grbVar.a;
                        if (ax1Var.e == -3.4028235E38f) {
                            arrayList2.add(grbVar);
                        } else {
                            arrayList.add(ax1Var);
                        }
                    }
                }
                Collections.sort(arrayList2, new v54(22));
                while (i3 < arrayList2.size()) {
                    yw1 yw1VarA = ((grb) arrayList2.get(i3)).a.a();
                    yw1VarA.e = (-1) - i3;
                    yw1VarA.f = 1;
                    arrayList.add(yw1VarA.a());
                    i3++;
                }
                return arrayList;
            default:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    int i7 = i6 * 2;
                    if (jArr[i7] <= j && j < jArr[i7 + 1]) {
                        hrb hrbVar = (hrb) list.get(i6);
                        bx1 bx1Var = hrbVar.a;
                        if (bx1Var.e == -3.4028235E38f) {
                            arrayList4.add(hrbVar);
                        } else {
                            arrayList3.add(bx1Var);
                        }
                    }
                }
                Collections.sort(arrayList4, new v54(23));
                while (i3 < arrayList4.size()) {
                    zw1 zw1VarA = ((hrb) arrayList4.get(i3)).a.a();
                    zw1VarA.e = (-1) - i3;
                    zw1VarA.f = 1;
                    arrayList3.add(zw1VarA.a());
                    i3++;
                }
                return arrayList3;
        }
    }

    @Override // defpackage.k1a
    public final long getEventTime(int i2) {
        int i3 = this.a;
        long[] jArr = this.d;
        switch (i3) {
            case 0:
                bxb.h(i2 >= 0);
                bxb.h(i2 < jArr.length);
                break;
            default:
                jna.d(i2 >= 0);
                jna.d(i2 < jArr.length);
                break;
        }
        return jArr[i2];
    }

    @Override // defpackage.k1a
    public final int getEventTimeCount() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.d.length;
    }

    @Override // defpackage.k1a
    public final int getNextEventTimeIndex(long j) {
        switch (this.a) {
            case 0:
                long[] jArr = this.d;
                int iA = jya.a(jArr, j, false);
                if (iA < jArr.length) {
                    return iA;
                }
                return -1;
            default:
                long[] jArr2 = this.d;
                int iB = iya.b(jArr2, j, false);
                if (iB < jArr2.length) {
                    return iB;
                }
                return -1;
        }
    }
}
