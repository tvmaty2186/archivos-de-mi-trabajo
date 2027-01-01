package androidx.recyclerview.widget;

import defpackage.d7b;
import defpackage.ip8;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends ip8 {
    public final /* synthetic */ RecyclerView b;

    public x(RecyclerView recyclerView) {
        this.b = recyclerView;
    }

    public final void a() {
        boolean z = RecyclerView.POST_UPDATES_ON_ANIMATION;
        RecyclerView recyclerView = this.b;
        if (!z || !recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
        } else {
            Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
            WeakHashMap weakHashMap = d7b.a;
            recyclerView.postOnAnimation(runnable);
        }
    }

    @Override // defpackage.ip8
    public final void onChanged() {
        RecyclerView recyclerView = this.b;
        recyclerView.assertNotInLayoutOrScroll(null);
        recyclerView.mState.f = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (recyclerView.mAdapterHelper.g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // defpackage.ip8
    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        RecyclerView recyclerView = this.b;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.b;
        if (i3 < 1) {
            return;
        }
        arrayList.add(aVar.h(4, i2, i3, obj));
        aVar.f |= 4;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // defpackage.ip8
    public final void onItemRangeInserted(int i2, int i3) {
        RecyclerView recyclerView = this.b;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.b;
        if (i3 < 1) {
            return;
        }
        arrayList.add(aVar.h(1, i2, i3, null));
        aVar.f |= 1;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // defpackage.ip8
    public final void onItemRangeMoved(int i2, int i3, int i4) {
        RecyclerView recyclerView = this.b;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.b;
        if (i2 == i3) {
            return;
        }
        arrayList.add(aVar.h(8, i2, i3, null));
        aVar.f |= 8;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // defpackage.ip8
    public final void onItemRangeRemoved(int i2, int i3) {
        RecyclerView recyclerView = this.b;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.b;
        if (i3 < 1) {
            return;
        }
        arrayList.add(aVar.h(2, i2, i3, null));
        aVar.f |= 2;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // defpackage.ip8
    public final void onStateRestorationPolicyChanged() {
        q qVar;
        RecyclerView recyclerView = this.b;
        if (recyclerView.mPendingSavedState == null || (qVar = recyclerView.mAdapter) == null || !qVar.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }
}
