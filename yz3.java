package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.VerticalScrollSearchView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yz3 extends w7b {
    public static final SparseIntArray C;
    public final View A;
    public long B;
    public final ConstraintLayout q;
    public final geb r;
    public final LottieAnimationView s;
    public final FrameLayout t;
    public final VerticalScrollSearchView u;
    public final XSlidingTabLayout3 v;
    public final XSlidingTabLayout3 w;
    public final ConstraintLayout x;
    public final View y;
    public final ViewPager2 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 2);
        sparseIntArray.put(R.id.view_page2, 3);
        sparseIntArray.put(R.id.title, 4);
        sparseIntArray.put(R.id.search_view, 5);
        sparseIntArray.put(R.id.tab_layout, 6);
        sparseIntArray.put(R.id.tab_layout_v2, 7);
        sparseIntArray.put(R.id.view_top_mask, 8);
        sparseIntArray.put(R.id.lottie_loading_view, 9);
        sparseIntArray.put(R.id.load_fail_view_stub, 10);
    }

    public yz3(x02 x02Var, View view, ConstraintLayout constraintLayout, geb gebVar, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, VerticalScrollSearchView verticalScrollSearchView, XSlidingTabLayout3 xSlidingTabLayout3, XSlidingTabLayout3 xSlidingTabLayout4, ConstraintLayout constraintLayout2, View view2, ViewPager2 viewPager2, View view3) {
        super(view, 0, x02Var);
        this.q = constraintLayout;
        this.r = gebVar;
        this.s = lottieAnimationView;
        this.t = frameLayout;
        this.u = verticalScrollSearchView;
        this.v = xSlidingTabLayout3;
        this.w = xSlidingTabLayout4;
        this.x = constraintLayout2;
        this.y = view2;
        this.z = viewPager2;
        this.A = view3;
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.y, -1, Integer.valueOf(i2));
        }
        w7b w7bVar = (w7b) this.r.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 1L;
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
