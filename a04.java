package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a04 extends w7b {
    public static final SparseIntArray x;
    public final geb q;
    public final VictorRefreshLayoutV4 r;
    public final RecyclerViewAtViewPager2 s;
    public final SmartRefreshLayout t;
    public final View u;
    public final View v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 2);
        sparseIntArray.put(R.id.rv_list, 3);
        sparseIntArray.put(R.id.view_title_mask, 4);
        sparseIntArray.put(R.id.load_fail_view_stub, 5);
    }

    public a04(View view) {
        Object[] objArrM = w7b.m(view, 6, null, x);
        geb gebVar = new geb((ViewStub) objArrM[5]);
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = (VictorRefreshLayoutV4) objArrM[0];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[3];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[2];
        View view2 = (View) objArrM[1];
        View view3 = (View) objArrM[4];
        super(view, 0, null);
        this.q = gebVar;
        this.r = victorRefreshLayoutV4;
        this.s = recyclerViewAtViewPager2;
        this.t = smartRefreshLayout;
        this.u = view2;
        this.v = view3;
        this.w = -1L;
        gebVar.c = this;
        victorRefreshLayoutV4.setTag(null);
        view2.setTag(null);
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
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.u, -1, Integer.valueOf(i2));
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
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
