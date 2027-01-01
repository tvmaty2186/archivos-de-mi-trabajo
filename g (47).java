package androidx.recyclerview.widget;

import defpackage.np8;
import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements np8 {
    public int a;
    public int b;
    public int[] c;
    public int d;

    public final void a(int i2, int i3) {
        if (i2 < 0) {
            zg0.p("Layout positions must be non-negative");
            return;
        }
        if (i3 < 0) {
            zg0.p("Pixel distance must be non-negative");
            return;
        }
        int i4 = this.d;
        int i5 = i4 * 2;
        int[] iArr = this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i5 >= iArr.length) {
            int[] iArr3 = new int[i4 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.c;
        iArr4[i5] = i2;
        iArr4[i5 + 1] = i3;
        this.d++;
    }

    public final void b(RecyclerView recyclerView, boolean z) {
        this.d = 0;
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        v vVar = recyclerView.mLayout;
        if (recyclerView.mAdapter == null || vVar == null || !vVar.isItemPrefetchEnabled()) {
            return;
        }
        if (z) {
            if (!recyclerView.mAdapterHelper.g()) {
                vVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
            }
        } else if (!recyclerView.hasPendingAdapterUpdates()) {
            vVar.collectAdjacentPrefetchPositions(this.a, this.b, recyclerView.mState, this);
        }
        int i2 = this.d;
        if (i2 > vVar.mPrefetchMaxCountObserved) {
            vVar.mPrefetchMaxCountObserved = i2;
            vVar.mPrefetchMaxObservedInInitialPrefetch = z;
            recyclerView.mRecycler.p();
        }
    }
}
