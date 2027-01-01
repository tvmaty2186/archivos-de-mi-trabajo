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
public final class xz3 extends w7b {
    public static final SparseIntArray A;
    public final geb q;
    public final VictorRefreshLayoutV4 r;
    public final RecyclerViewAtViewPager2 s;
    public final SmartRefreshLayout t;
    public final View u;
    public final View v;
    public final View w;
    public final View x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 2);
        sparseIntArray.put(R.id.smart_layout, 3);
        sparseIntArray.put(R.id.rv_list, 4);
        sparseIntArray.put(R.id.view_space, 5);
        sparseIntArray.put(R.id.view_title_mask, 6);
        sparseIntArray.put(R.id.view_title_mask2, 7);
        sparseIntArray.put(R.id.load_fail_view_stub, 8);
    }

    public xz3(View view) {
        Object[] objArrM = w7b.m(view, 9, null, A);
        geb gebVar = new geb((ViewStub) objArrM[8]);
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = (VictorRefreshLayoutV4) objArrM[0];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[4];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[3];
        View view2 = (View) objArrM[1];
        View view3 = (View) objArrM[2];
        View view4 = (View) objArrM[5];
        View view5 = (View) objArrM[6];
        View view6 = (View) objArrM[7];
        super(view, 0, null);
        this.q = gebVar;
        this.r = victorRefreshLayoutV4;
        this.s = recyclerViewAtViewPager2;
        this.t = smartRefreshLayout;
        this.u = view2;
        this.v = view3;
        this.w = view4;
        this.x = view5;
        this.y = view6;
        this.z = -1L;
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
            j = this.z;
            this.z = 0L;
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
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 1L;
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
