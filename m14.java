package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.series.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m14 extends w7b {
    public static final SparseIntArray v;
    public final LoadFailView q;
    public final RecyclerView r;
    public final SmartRefreshLayout s;
    public c t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 2);
        sparseIntArray.put(R.id.rc_list, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m14(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 4, null, v);
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[3];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[2];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = smartRefreshLayout;
        this.u = -1L;
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
        c cVar = this.t;
        long j2 = j & 7;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = cVar != null ? cVar.g : null;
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
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 4L;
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
            this.u |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.t = (c) obj;
        synchronized (this) {
            this.u |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
