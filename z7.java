package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.ranking.b;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z7 extends w7b {
    public static final rl7 H;
    public static final SparseIntArray I;
    public final XSlidingTabLayout2 A;
    public final ww4 B;
    public final AppCompatTextView C;
    public final AppCompatTextView D;
    public final ViewPager2 E;
    public b F;
    public long G;
    public final View q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final LinearLayout u;
    public final LinearLayout v;
    public final LoadFailView w;
    public final FrameLayout x;
    public final CustomNestedScrollView y;
    public final tw4 z;

    static {
        rl7 rl7Var = new rl7(16);
        H = rl7Var;
        rl7Var.g0(0, new int[]{4}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        rl7Var.g0(1, new int[]{3}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.scroll_layout, 5);
        sparseIntArray.put(R.id.img_bg, 6);
        sparseIntArray.put(R.id.header_mask_bottom, 7);
        sparseIntArray.put(R.id.ll_title, 8);
        sparseIntArray.put(R.id.iv_title_wheat_start, 9);
        sparseIntArray.put(R.id.tv_title, 10);
        sparseIntArray.put(R.id.iv_title_wheat_end, 11);
        sparseIntArray.put(R.id.tv_subtitle, 12);
        sparseIntArray.put(R.id.ll_page, 13);
        sparseIntArray.put(R.id.tab_layout, 14);
        sparseIntArray.put(R.id.vp2, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(View view) {
        super(view, 3, null);
        Object[] objArrM = w7b.m(view, 16, H, I);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        View view2 = (View) objArrM[7];
        ImageView imageView = (ImageView) objArrM[6];
        ImageView imageView2 = (ImageView) objArrM[11];
        ImageView imageView3 = (ImageView) objArrM[9];
        LinearLayout linearLayout = (LinearLayout) objArrM[13];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[8];
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        CustomNestedScrollView customNestedScrollView = (CustomNestedScrollView) objArrM[5];
        tw4 tw4Var = (tw4) objArrM[3];
        XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) objArrM[14];
        ww4 ww4Var = (ww4) objArrM[4];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[12];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[10];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[15];
        this.q = view2;
        this.r = imageView;
        this.s = imageView2;
        this.t = imageView3;
        this.u = linearLayout;
        this.v = linearLayout2;
        this.w = loadFailView;
        this.x = frameLayout;
        this.y = customNestedScrollView;
        this.z = tw4Var;
        this.A = xSlidingTabLayout2;
        this.B = ww4Var;
        this.C = appCompatTextView;
        this.D = appCompatTextView2;
        this.E = viewPager2;
        this.G = -1L;
        constraintLayout.setTag(null);
        loadFailView.setTag(null);
        frameLayout.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        if (ww4Var != null) {
            ww4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.G;
            this.G = 0L;
        }
        b bVar = this.F;
        long j2 = j & 28;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = bVar != null ? bVar.j : null;
            v(2, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.w, uIStatus);
        }
        this.z.g();
        this.B.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.z.j() || this.B.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 16L;
        }
        this.z.k();
        this.B.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 4;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.z.s(ds5Var);
        this.B.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.F = (b) obj;
        synchronized (this) {
            this.G |= 8;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
