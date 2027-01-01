package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zz3 extends w7b {
    public static final rl7 w;
    public static final SparseIntArray x;
    public final FrameLayout q;
    public final tw4 r;
    public final ViewPager2 s;
    public final geb t;
    public final geb u;
    public long v;

    static {
        rl7 rl7Var = new rl7(6);
        w = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.view_page2, 2);
        sparseIntArray.put(R.id.fl_second_tab, 3);
        sparseIntArray.put(R.id.vs_second_tab, 4);
        sparseIntArray.put(R.id.vs_filter_tab, 5);
    }

    public zz3(View view) {
        Object[] objArrM = w7b.m(view, 6, w, x);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        FrameLayout frameLayout = (FrameLayout) objArrM[3];
        tw4 tw4Var = (tw4) objArrM[1];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[2];
        geb gebVar = new geb((ViewStub) objArrM[5]);
        geb gebVar2 = new geb((ViewStub) objArrM[4]);
        super(view, 1, null);
        this.q = frameLayout;
        this.r = tw4Var;
        this.s = viewPager2;
        this.t = gebVar;
        this.u = gebVar2;
        this.v = -1L;
        constraintLayout.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        gebVar.c = this;
        gebVar2.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
        this.r.g();
        w7b w7bVar = (w7b) this.t.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
        w7b w7bVar2 = (w7b) this.u.b;
        if (w7bVar2 != null) {
            w7bVar2.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.v != 0) {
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
            this.v = 2L;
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
            this.v |= 1;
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
        return true;
    }
}
