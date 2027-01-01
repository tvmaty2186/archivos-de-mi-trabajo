package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m8 extends w7b {
    public static final rl7 v;
    public static final SparseIntArray w;
    public final AppCompatImageView q;
    public final tw4 r;
    public final XSlidingTabLayout2 s;
    public final ViewPager2 t;
    public long u;

    static {
        rl7 rl7Var = new rl7(5);
        v = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.iv_back, 2);
        sparseIntArray.put(R.id.tab_layout, 3);
        sparseIntArray.put(R.id.viewPage2, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 5, v, w);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[2];
        tw4 tw4Var = (tw4) objArrM[1];
        XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) objArrM[3];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[4];
        this.q = appCompatImageView;
        this.r = tw4Var;
        this.s = xSlidingTabLayout2;
        this.t = viewPager2;
        this.u = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
        this.r.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.u != 0) {
                    return true;
                }
                return this.r.j();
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
        this.r.k();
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
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.r.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (8 != i2) {
            return false;
        }
        return true;
    }
}
