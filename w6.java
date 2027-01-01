package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import com.newleaf.app.android.victor.hall.category.b;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w6 extends w7b {
    public static final rl7 D;
    public static final SparseIntArray E;
    public final View A;
    public b B;
    public long C;
    public final LinearLayout q;
    public final FrameLayout r;
    public final ConstraintLayout s;
    public final CategoryFilterView t;
    public final FrameLayout u;
    public final FragmentContainerView v;
    public final LoadFailView w;
    public final CustomNestedScrollView x;
    public final ww4 y;
    public final AppCompatTextView z;

    static {
        rl7 rl7Var = new rl7(13);
        D = rl7Var;
        rl7Var.g0(0, new int[]{2}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.main_scroll_view, 3);
        sparseIntArray.put(R.id.v_top_bg, 4);
        sparseIntArray.put(R.id.content_layout, 5);
        sparseIntArray.put(R.id.filter_view_container, 6);
        sparseIntArray.put(R.id.filter_view, 7);
        sparseIntArray.put(R.id.fragment_view, 8);
        sparseIntArray.put(R.id.filter_bar_layout, 9);
        sparseIntArray.put(R.id.tv_filter_bar, 10);
        sparseIntArray.put(R.id.icon_arrow_filter_bar, 11);
        sparseIntArray.put(R.id.filter_bar_container, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(View view) {
        super(view, 2, null);
        Object[] objArrM = w7b.m(view, 13, D, E);
        LinearLayout linearLayout = (LinearLayout) objArrM[5];
        FrameLayout frameLayout = (FrameLayout) objArrM[12];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[9];
        CategoryFilterView categoryFilterView = (CategoryFilterView) objArrM[7];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[6];
        FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM[8];
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        CustomNestedScrollView customNestedScrollView = (CustomNestedScrollView) objArrM[3];
        ww4 ww4Var = (ww4) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[10];
        View view2 = (View) objArrM[4];
        this.q = linearLayout;
        this.r = frameLayout;
        this.s = constraintLayout;
        this.t = categoryFilterView;
        this.u = frameLayout2;
        this.v = fragmentContainerView;
        this.w = loadFailView;
        this.x = customNestedScrollView;
        this.y = ww4Var;
        this.z = appCompatTextView;
        this.A = view2;
        this.C = -1L;
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
            j = this.C;
            this.C = 0L;
        }
        b bVar = this.B;
        long j2 = j & 14;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = bVar != null ? bVar.g : null;
            v(1, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.w, uIStatus);
        }
        this.y.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.y.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 8L;
        }
        this.y.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.y.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.B = (b) obj;
        synchronized (this) {
            this.C |= 4;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
