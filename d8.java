package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d8 extends w7b {
    public static final rl7 w;
    public static final SparseIntArray x;
    public final LoadFailView q;
    public final SmartRefreshLayout r;
    public final RecyclerView s;
    public final uw4 t;
    public a u;
    public long v;

    static {
        rl7 rl7Var = new rl7(5);
        w = rl7Var;
        rl7Var.g0(0, new int[]{3}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.rlv_list, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(View view) {
        super(view, 4, null);
        Object[] objArrM = w7b.m(view, 5, w, x);
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[4];
        uw4 uw4Var = (uw4) objArrM[3];
        this.q = loadFailView;
        this.r = smartRefreshLayout;
        this.s = recyclerView;
        this.t = uw4Var;
        this.v = -1L;
        loadFailView.setTag(null);
        ((LinearLayout) objArrM[0]).setTag(null);
        smartRefreshLayout.setTag(null);
        if (uw4Var != null) {
            uw4Var.f4466i = this;
        }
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
        a aVar = this.u;
        UIStatus uIStatus4 = null;
        if ((62 & j) != 0) {
            if ((j & 50) == 0) {
                uIStatus3 = null;
            } else {
                mr6 mr6Var = aVar != null ? aVar.f2270h : null;
                v(1, mr6Var);
                if (mr6Var != null) {
                    uIStatus3 = (UIStatus) mr6Var.getValue();
                } else {
                    uIStatus3 = null;
                }
            }
            if ((j & 52) == 0) {
                uIStatus2 = null;
            } else {
                mr6 mr6Var2 = aVar != null ? aVar.f2271i : null;
                v(2, mr6Var2);
                if (mr6Var2 != null) {
                    uIStatus2 = (UIStatus) mr6Var2.getValue();
                } else {
                    uIStatus2 = null;
                }
            }
            if ((j & 56) != 0) {
                mr6 mr6Var3 = aVar != null ? aVar.j : null;
                v(3, mr6Var3);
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
        if ((50 & j) != 0) {
            c6b.e(this.q, uIStatus4);
        }
        if ((j & 56) != 0) {
            c6b.c(this.r, uIStatus);
        }
        if ((j & 52) != 0) {
            c6b.d(this.r, uIStatus2);
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.v != 0) {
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
            this.v = 32L;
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.v |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.v |= 8;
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
        if (8 != i2) {
            return false;
        }
        this.u = (a) obj;
        synchronized (this) {
            this.v |= 16;
        }
        notifyPropertyChanged(8);
        q();
        return true;
    }
}
