package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lz3 extends w7b {
    public static final SparseIntArray w;
    public final LoadFailView q;
    public final RecyclerViewAtViewPager2 r;
    public final SmartRefreshLayout s;
    public d t;
    public final FrameLayout u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 2);
        sparseIntArray.put(R.id.rv_list, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 4, null, w);
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[3];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[2];
        this.q = loadFailView;
        this.r = recyclerViewAtViewPager2;
        this.s = smartRefreshLayout;
        this.v = -1L;
        loadFailView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.u = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        d dVar = this.t;
        long j2 = j & 7;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = dVar != null ? dVar.q : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.q, uIStatus);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 4L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.v |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.t = (d) obj;
        synchronized (this) {
            this.v |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
