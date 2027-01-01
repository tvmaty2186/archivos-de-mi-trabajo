package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.AutoSizeWrapContentTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z85 extends w7b {
    public static final SparseIntArray A;
    public static final rl7 z;
    public final ConstraintLayout q;
    public final RecyclerView r;
    public final tw4 s;
    public final AppCompatTextView t;
    public final AutoSizeWrapContentTextView u;
    public final AutoSizeWrapContentTextView v;
    public final View w;
    public final FrameLayout x;
    public long y;

    static {
        rl7 rl7Var = new rl7(10);
        z = rl7Var;
        rl7Var.g0(1, new int[]{2}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.v_preference_mask, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_subtitle, 5);
        sparseIntArray.put(R.id.rv_tags, 6);
        sparseIntArray.put(R.id.tv_save, 7);
        sparseIntArray.put(R.id.iv_swipe_hint_arrow, 8);
        sparseIntArray.put(R.id.tv_swipe_hint, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z85(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 10, z, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[6];
        tw4 tw4Var = (tw4) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[7];
        AutoSizeWrapContentTextView autoSizeWrapContentTextView = (AutoSizeWrapContentTextView) objArrM[5];
        AutoSizeWrapContentTextView autoSizeWrapContentTextView2 = (AutoSizeWrapContentTextView) objArrM[4];
        View view2 = (View) objArrM[3];
        this.q = constraintLayout;
        this.r = recyclerView;
        this.s = tw4Var;
        this.t = appCompatTextView;
        this.u = autoSizeWrapContentTextView;
        this.v = autoSizeWrapContentTextView2;
        this.w = view2;
        this.y = -1L;
        constraintLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.x = frameLayout;
        frameLayout.setTag(null);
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
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.s.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 2L;
        }
        this.s.k();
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
        this.s.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
