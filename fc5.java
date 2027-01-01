package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandTextView3;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fc5 extends w7b {
    public static final rl7 G;
    public static final SparseIntArray H;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public long F;
    public final Group q;
    public final AppCompatImageView r;
    public final RoundImageView s;
    public final tw4 t;
    public final AppCompatTextView u;
    public final ExpandTextView3 v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;
    public final AppCompatTextView z;

    static {
        rl7 rl7Var = new rl7(22);
        G = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.v_top_mask, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.iv_owner, 4);
        sparseIntArray.put(R.id.tv_owner, 5);
        sparseIntArray.put(R.id.v_info_bg, 6);
        sparseIntArray.put(R.id.tv_description, 7);
        sparseIntArray.put(R.id.v_divider, 8);
        sparseIntArray.put(R.id.group_description, 9);
        sparseIntArray.put(R.id.center_guideline, 10);
        sparseIntArray.put(R.id.ll_watched, 11);
        sparseIntArray.put(R.id.tv_watched_label, 12);
        sparseIntArray.put(R.id.tv_watched_value, 13);
        sparseIntArray.put(R.id.ll_saved, 14);
        sparseIntArray.put(R.id.tv_saved_label, 15);
        sparseIntArray.put(R.id.tv_saved_value, 16);
        sparseIntArray.put(R.id.info_value_bottom_barrier, 17);
        sparseIntArray.put(R.id.v_info_bottom_space, 18);
        sparseIntArray.put(R.id.v_collect_button, 19);
        sparseIntArray.put(R.id.iv_collect, 20);
        sparseIntArray.put(R.id.tv_collect_text, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc5(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 22, G, H);
        Group group = (Group) objArrM[9];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[20];
        RoundImageView roundImageView = (RoundImageView) objArrM[4];
        tw4 tw4Var = (tw4) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[21];
        ExpandTextView3 expandTextView3 = (ExpandTextView3) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[16];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[3];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[13];
        View view2 = (View) objArrM[19];
        View view3 = (View) objArrM[8];
        View view4 = (View) objArrM[6];
        View view5 = (View) objArrM[18];
        View view6 = (View) objArrM[2];
        this.q = group;
        this.r = appCompatImageView;
        this.s = roundImageView;
        this.t = tw4Var;
        this.u = appCompatTextView;
        this.v = expandTextView3;
        this.w = appCompatTextView2;
        this.x = appCompatTextView3;
        this.y = appCompatTextView4;
        this.z = appCompatTextView5;
        this.A = view2;
        this.B = view3;
        this.C = view4;
        this.D = view5;
        this.E = view6;
        this.F = -1L;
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
            this.F = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.t.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.F = 2L;
        }
        this.t.k();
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
            this.F |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.t.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
