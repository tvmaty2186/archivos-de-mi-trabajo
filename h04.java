package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h04 extends w7b {
    public static final SparseIntArray u;
    public final geb q;
    public final RecyclerView r;
    public final SmartRefreshLayout s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 1);
        sparseIntArray.put(R.id.rv_list, 2);
        sparseIntArray.put(R.id.load_fail_view_stub, 3);
    }

    public h04(View view) {
        Object[] objArrM = w7b.m(view, 4, null, u);
        geb gebVar = new geb((ViewStub) objArrM[3]);
        RecyclerView recyclerView = (RecyclerView) objArrM[2];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[1];
        super(view, 0, null);
        this.q = gebVar;
        this.r = recyclerView;
        this.s = smartRefreshLayout;
        this.t = -1L;
        gebVar.c = this;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
        w7b w7bVar = (w7b) this.q.b;
        if (w7bVar != null) {
            w7bVar.g();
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
            this.t = 2L;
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
