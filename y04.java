package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.profile.myprops.props.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y04 extends w7b {
    public static final SparseIntArray w;
    public final LoadFailView q;
    public final RecyclerView r;
    public final SmartRefreshLayout s;
    public a t;
    public final FrameLayout u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.recycle_view, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(View view) {
        super(view, 3, null);
        Object[] objArrM = w7b.m(view, 4, null, w);
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        RecyclerView recyclerView = (RecyclerView) objArrM[3];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[1];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = smartRefreshLayout;
        this.v = -1L;
        loadFailView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.u = frameLayout;
        frameLayout.setTag(null);
        smartRefreshLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    @Override // defpackage.w7b
    public final void d() {
        long j;
        UIStatus uIStatus;
        UIStatus uIStatus2;
        UIStatus uIStatus3;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        a aVar = this.t;
        UIStatus uIStatus4 = null;
        if ((31 & j) != 0) {
            if ((j & 25) == 0) {
                uIStatus2 = null;
            } else {
                mr6 mr6Var = aVar != null ? aVar.f2272h : null;
                v(0, mr6Var);
                if (mr6Var != null) {
                    uIStatus2 = (UIStatus) mr6Var.getValue();
                } else {
                    uIStatus2 = null;
                }
            }
            if ((j & 26) == 0) {
                uIStatus3 = null;
            } else {
                mr6 mr6Var2 = aVar != null ? aVar.j : null;
                v(1, mr6Var2);
                if (mr6Var2 != null) {
                    uIStatus3 = (UIStatus) mr6Var2.getValue();
                } else {
                    uIStatus3 = null;
                }
            }
            if ((j & 28) != 0) {
                mr6 mr6Var3 = aVar != null ? aVar.f2273i : null;
                v(2, mr6Var3);
                if (mr6Var3 != null) {
                    uIStatus4 = (UIStatus) mr6Var3.getValue();
                }
            }
            uIStatus = uIStatus4;
            uIStatus4 = uIStatus3;
        } else {
            uIStatus = null;
            uIStatus2 = null;
        }
        if ((26 & j) != 0) {
            c6b.e(this.q, uIStatus4);
        }
        if ((28 & j) != 0) {
            c6b.c(this.s, uIStatus);
        }
        if ((j & 25) != 0) {
            c6b.d(this.s, uIStatus2);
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
            this.v = 16L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.v |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.v |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.v |= 4;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (8 != i2) {
            return false;
        }
        this.t = (a) obj;
        synchronized (this) {
            this.v |= 8;
        }
        notifyPropertyChanged(8);
        q();
        return true;
    }
}
