package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.SmartRefreshLayoutV2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dz3 extends w7b {
    public static final SparseIntArray v;
    public final LoadFailView q;
    public final SmartRefreshLayoutV2 r;
    public final MaxHeightRecyclerView s;
    public final FrameLayout t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.refresh_view, 1);
        sparseIntArray.put(R.id.rlv_list, 2);
        sparseIntArray.put(R.id.load_fail_view, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz3(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, v);
        LoadFailView loadFailView = (LoadFailView) objArrM[3];
        SmartRefreshLayoutV2 smartRefreshLayoutV2 = (SmartRefreshLayoutV2) objArrM[1];
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) objArrM[2];
        this.q = loadFailView;
        this.r = smartRefreshLayoutV2;
        this.s = maxHeightRecyclerView;
        this.u = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.t = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
