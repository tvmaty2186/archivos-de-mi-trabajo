package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l9 extends w7b {
    public static final SparseIntArray A;
    public static final rl7 z;
    public final AppCompatImageView q;
    public final AppCompatImageView r;
    public final AppCompatImageView s;
    public final LoadFailView t;
    public final RecyclerView u;
    public final tw4 v;
    public final AppCompatTextView w;
    public final View x;
    public long y;

    static {
        rl7 rl7Var = new rl7(10);
        z = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.rv_list, 2);
        sparseIntArray.put(R.id.load_fail_view, 3);
        sparseIntArray.put(R.id.v_title_covert, 4);
        sparseIntArray.put(R.id.cl_title, 5);
        sparseIntArray.put(R.id.iv_back, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.iv_share, 8);
        sparseIntArray.put(R.id.iv_more, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 10, z, A);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[6];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrM[9];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrM[8];
        LoadFailView loadFailView = (LoadFailView) objArrM[3];
        RecyclerView recyclerView = (RecyclerView) objArrM[2];
        tw4 tw4Var = (tw4) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[7];
        View view2 = (View) objArrM[4];
        this.q = appCompatImageView;
        this.r = appCompatImageView2;
        this.s = appCompatImageView3;
        this.t = loadFailView;
        this.u = recyclerView;
        this.v = tw4Var;
        this.w = appCompatTextView;
        this.x = view2;
        this.y = -1L;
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
            this.y = 0L;
        }
        this.v.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.v.j();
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
        this.v.k();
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
        this.v.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
