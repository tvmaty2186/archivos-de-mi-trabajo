package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vz3 extends w7b {
    public static final SparseIntArray D;
    public final View A;
    public final View B;
    public long C;
    public final FrameLayout q;
    public final LoadFailView r;
    public final VictorRefreshLayoutV4 s;
    public final RecyclerViewAtViewPager2 t;
    public final SmartRefreshLayout u;
    public final View v;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 2);
        sparseIntArray.put(R.id.smart_layout, 3);
        sparseIntArray.put(R.id.rv_list, 4);
        sparseIntArray.put(R.id.view_space, 5);
        sparseIntArray.put(R.id.view_title_mask, 6);
        sparseIntArray.put(R.id.view_title_mask2, 7);
        sparseIntArray.put(R.id.fl_anim, 8);
        sparseIntArray.put(R.id.v_mask, 9);
        sparseIntArray.put(R.id.v_anim, 10);
        sparseIntArray.put(R.id.load_fail_view, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz3(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, D);
        FrameLayout frameLayout = (FrameLayout) objArrM[8];
        LoadFailView loadFailView = (LoadFailView) objArrM[11];
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = (VictorRefreshLayoutV4) objArrM[0];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[4];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[3];
        View view2 = (View) objArrM[1];
        View view3 = (View) objArrM[10];
        View view4 = (View) objArrM[9];
        View view5 = (View) objArrM[2];
        View view6 = (View) objArrM[5];
        View view7 = (View) objArrM[6];
        View view8 = (View) objArrM[7];
        this.q = frameLayout;
        this.r = loadFailView;
        this.s = victorRefreshLayoutV4;
        this.t = recyclerViewAtViewPager2;
        this.u = smartRefreshLayout;
        this.v = view2;
        this.w = view3;
        this.x = view4;
        this.y = view5;
        this.z = view6;
        this.A = view7;
        this.B = view8;
        this.C = -1L;
        victorRefreshLayoutV4.setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.v, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 1L;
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
