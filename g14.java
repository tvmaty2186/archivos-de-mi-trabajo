package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g14 extends w7b {
    public static final rl7 v;
    public static final SparseIntArray w;
    public final LoadFailView q;
    public final RecyclerViewAtViewPager2 r;
    public final ww4 s;
    public zx9 t;
    public long u;

    static {
        rl7 rl7Var = new rl7(4);
        v = rl7Var;
        rl7Var.g0(0, new int[]{2}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.rlv_list, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(View view) {
        super(view, 2, null);
        Object[] objArrM = w7b.m(view, 4, v, w);
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[3];
        ww4 ww4Var = (ww4) objArrM[2];
        this.q = loadFailView;
        this.r = recyclerViewAtViewPager2;
        this.s = ww4Var;
        this.u = -1L;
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
            j = this.u;
            this.u = 0L;
        }
        zx9 zx9Var = this.t;
        long j2 = j & 14;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = zx9Var != null ? zx9Var.f4783h : null;
            v(1, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.q, uIStatus);
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.u != 0) {
                    return true;
                }
                return this.s.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 8L;
        }
        this.s.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.u |= 1;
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
            this.u |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.s.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (8 != i2) {
            return false;
        }
        this.t = (zx9) obj;
        synchronized (this) {
            this.u |= 4;
        }
        notifyPropertyChanged(8);
        q();
        return true;
    }
}
