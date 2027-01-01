package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n9 extends w7b {
    public static final SparseIntArray A;
    public static final rl7 z;
    public final AppCompatImageView q;
    public final LoadFailView r;
    public final RecyclerView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final View v;
    public final View w;
    public final tw4 x;
    public long y;

    static {
        rl7 rl7Var = new rl7(12);
        z = rl7Var;
        rl7Var.g0(1, new int[]{2}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.v_top_mask, 3);
        sparseIntArray.put(R.id.nav_content, 4);
        sparseIntArray.put(R.id.iv_back, 5);
        sparseIntArray.put(R.id.tv_reset, 6);
        sparseIntArray.put(R.id.rv_preference, 7);
        sparseIntArray.put(R.id.footer_container, 8);
        sparseIntArray.put(R.id.v_footer_divider, 9);
        sparseIntArray.put(R.id.tv_save, 10);
        sparseIntArray.put(R.id.load_fail_view, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, z, A);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[5];
        LoadFailView loadFailView = (LoadFailView) objArrM[11];
        LinearLayout linearLayout = (LinearLayout) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RecyclerView recyclerView = (RecyclerView) objArrM[7];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[10];
        View view2 = (View) objArrM[9];
        View view3 = (View) objArrM[3];
        this.q = appCompatImageView;
        this.r = loadFailView;
        this.s = recyclerView;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = view2;
        this.w = view3;
        this.y = -1L;
        tw4 tw4Var = (tw4) objArrM[2];
        this.x = tw4Var;
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
        this.x.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.x.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 1L;
        }
        this.x.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.x.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
