package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {
    public int[] a;
    public ArrayList b;

    public final void a(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        int size = this.b.size();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= size) {
                arrayList.add(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                return;
            }
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) arrayList.get(i2);
            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.a == staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a) {
                this.b.remove(i2);
            }
            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.a >= staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a) {
                this.b.add(i2, staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                return;
            }
            i2++;
        }
    }

    public final void b() {
        int[] iArr = this.a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.b = null;
    }

    public final void c(int i2) {
        int[] iArr = this.a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i2, 10) + 1];
            this.a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i2 >= iArr.length) {
            int length = iArr.length;
            while (length <= i2) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = this.a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public final void d(int i2) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.b.get(size)).a >= i2) {
                    this.b.remove(size);
                }
            }
        }
        g(i2);
    }

    public final StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem e(int i2, int i3, int i4) {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.b.get(i5);
            int i6 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a;
            if (i6 >= i3) {
                return null;
            }
            if (i6 >= i2 && (i4 == 0 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.b == i4 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.d)) {
                return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
            }
        }
        return null;
    }

    public final StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem f(int i2) {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return null;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.b.get(size);
            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a == i2) {
                return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000e  */
    public final int g(int i2) {
        int i3;
        int[] iArr = this.a;
        if (iArr == null || i2 >= iArr.length) {
            return -1;
        }
        if (this.b != null) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemF = f(i2);
            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemF != null) {
                this.b.remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItemF);
            }
            int size = this.b.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    i4 = -1;
                    break;
                }
                if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.b.get(i4)).a >= i2) {
                    break;
                }
                i4++;
            }
            if (i4 != -1) {
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.b.get(i4);
                this.b.remove(i4);
                i3 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a;
            } else {
                i3 = -1;
            }
        } else {
            i3 = -1;
        }
        int[] iArr2 = this.a;
        if (i3 == -1) {
            Arrays.fill(iArr2, i2, iArr2.length, -1);
            return this.a.length;
        }
        int iMin = Math.min(i3 + 1, iArr2.length);
        Arrays.fill(this.a, i2, iMin, -1);
        return iMin;
    }

    public final void h(int i2, int i3) {
        int[] iArr = this.a;
        if (iArr == null || i2 >= iArr.length) {
            return;
        }
        int i4 = i2 + i3;
        c(i4);
        int[] iArr2 = this.a;
        System.arraycopy(iArr2, i2, iArr2, i4, (iArr2.length - i2) - i3);
        Arrays.fill(this.a, i2, i4, -1);
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.b.get(size);
            int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a;
            if (i5 >= i2) {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a = i5 + i3;
            }
        }
    }

    public final void i(int i2, int i3) {
        int[] iArr = this.a;
        if (iArr == null || i2 >= iArr.length) {
            return;
        }
        int i4 = i2 + i3;
        c(i4);
        int[] iArr2 = this.a;
        System.arraycopy(iArr2, i4, iArr2, i2, (iArr2.length - i2) - i3);
        int[] iArr3 = this.a;
        Arrays.fill(iArr3, iArr3.length - i3, iArr3.length, -1);
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.b.get(size);
            int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a;
            if (i5 >= i2) {
                if (i5 < i4) {
                    this.b.remove(size);
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a = i5 - i3;
                }
            }
        }
    }
}
