package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.seeall.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ka extends w7b {
    public static final rl7 x;
    public static final SparseIntArray y;
    public final LoadFailView q;
    public final RecyclerView r;
    public final SmartRefreshLayout s;
    public final ww4 t;
    public final View u;
    public a v;
    public long w;

    static {
        rl7 rl7Var = new rl7(6);
        x = rl7Var;
        rl7Var.g0(0, new int[]{2}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 3);
        sparseIntArray.put(R.id.smart_layout, 4);
        sparseIntArray.put(R.id.rc_list, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(View view) {
        super(view, 2, null);
        Object[] objArrM = w7b.m(view, 6, x, y);
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[5];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[4];
        ww4 ww4Var = (ww4) objArrM[2];
        View view2 = (View) objArrM[3];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = smartRefreshLayout;
        this.t = ww4Var;
        this.u = view2;
        this.w = -1L;
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (ww4Var != null) {
            ww4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        a aVar = this.v;
        long j2 = j & 13;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = aVar != null ? aVar.g : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.q, uIStatus);
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.w != 0) {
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
            this.w = 8L;
        }
        this.t.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.w |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.w |= 2;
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
        if (4 != i2) {
            return false;
        }
        this.v = (a) obj;
        synchronized (this) {
            this.w |= 4;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
