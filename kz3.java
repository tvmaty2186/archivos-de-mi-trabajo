package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LinearLayoutAtViewPager2;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kz3 extends w7b {
    public static final SparseIntArray A;
    public static final rl7 z;
    public final ConstraintLayout q;
    public final LinearLayoutAtViewPager2 r;
    public final LoadFailView s;
    public final VictorRefreshLayoutV4 t;
    public final tw4 u;
    public final XSlidingTabLayout2 v;
    public final View w;
    public final ViewPager2 x;
    public long y;

    static {
        rl7 rl7Var = new rl7(8);
        z = rl7Var;
        rl7Var.g0(1, new int[]{2}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 3);
        sparseIntArray.put(R.id.ll_page, 4);
        sparseIntArray.put(R.id.tab_layout, 5);
        sparseIntArray.put(R.id.vp2, 6);
        sparseIntArray.put(R.id.load_fail_view, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, z, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        LinearLayoutAtViewPager2 linearLayoutAtViewPager2 = (LinearLayoutAtViewPager2) objArrM[4];
        LoadFailView loadFailView = (LoadFailView) objArrM[7];
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = (VictorRefreshLayoutV4) objArrM[0];
        tw4 tw4Var = (tw4) objArrM[2];
        XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) objArrM[5];
        View view2 = (View) objArrM[3];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[6];
        this.q = constraintLayout;
        this.r = linearLayoutAtViewPager2;
        this.s = loadFailView;
        this.t = victorRefreshLayoutV4;
        this.u = tw4Var;
        this.v = xSlidingTabLayout2;
        this.w = view2;
        this.x = viewPager2;
        this.y = -1L;
        constraintLayout.setTag(null);
        victorRefreshLayoutV4.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
        this.u.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.u.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 4L;
        }
        this.u.k();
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
            this.y |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.u.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
