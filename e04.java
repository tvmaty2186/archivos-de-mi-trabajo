package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e04 extends w7b {
    public static final SparseIntArray v;
    public final LoadFailView q;
    public final RecyclerView r;
    public final SmartRefreshLayout s;
    public final View t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 1);
        sparseIntArray.put(R.id.rv_list, 2);
        sparseIntArray.put(R.id.v_space, 3);
        sparseIntArray.put(R.id.load_fail_view, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e04(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, v);
        LoadFailView loadFailView = (LoadFailView) objArrM[4];
        RecyclerView recyclerView = (RecyclerView) objArrM[2];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[1];
        View view2 = (View) objArrM[3];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = smartRefreshLayout;
        this.t = view2;
        this.u = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
            this.u = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
