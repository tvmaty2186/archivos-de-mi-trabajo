package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n24 extends w7b {
    public static final SparseIntArray u;
    public final LoadFailView q;
    public final RecyclerView r;
    public final SmartRefreshLayout s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 1);
        sparseIntArray.put(R.id.rv_list, 2);
        sparseIntArray.put(R.id.load_fail_view, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n24(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, u);
        LoadFailView loadFailView = (LoadFailView) objArrM[3];
        RecyclerView recyclerView = (RecyclerView) objArrM[2];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[1];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = smartRefreshLayout;
        this.t = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.t = 1L;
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
