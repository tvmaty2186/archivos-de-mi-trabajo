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
public final class m9 extends w7b {
    public static final rl7 v;
    public static final SparseIntArray w;
    public final LoadFailView q;
    public final RecyclerView r;
    public final SmartRefreshLayout s;
    public final uw4 t;
    public long u;

    static {
        rl7 rl7Var = new rl7(5);
        v = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 2);
        sparseIntArray.put(R.id.rv_list, 3);
        sparseIntArray.put(R.id.load_fail_view, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 5, v, w);
        LoadFailView loadFailView = (LoadFailView) objArrM[4];
        RecyclerView recyclerView = (RecyclerView) objArrM[3];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[2];
        uw4 uw4Var = (uw4) objArrM[1];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = smartRefreshLayout;
        this.t = uw4Var;
        this.u = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (uw4Var != null) {
            uw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.u != 0) {
                    return true;
                }
                return this.t.j();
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
        this.t.k();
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
            this.u |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.t.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
