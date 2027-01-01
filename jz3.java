package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jz3 extends w7b {
    public static final rl7 y;
    public static final SparseIntArray z;
    public final LoadFailView q;
    public final RecyclerView r;
    public final NestedScrollView s;
    public final uw4 t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final View w;
    public long x;

    static {
        rl7 rl7Var = new rl7(8);
        y = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.scroll_view, 2);
        sparseIntArray.put(R.id.tv_reason_title, 3);
        sparseIntArray.put(R.id.rv_reasons, 4);
        sparseIntArray.put(R.id.v_footer_background, 5);
        sparseIntArray.put(R.id.tv_continue, 6);
        sparseIntArray.put(R.id.load_fail_view, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, y, z);
        LoadFailView loadFailView = (LoadFailView) objArrM[7];
        RecyclerView recyclerView = (RecyclerView) objArrM[4];
        NestedScrollView nestedScrollView = (NestedScrollView) objArrM[2];
        uw4 uw4Var = (uw4) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        View view2 = (View) objArrM[5];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = nestedScrollView;
        this.t = uw4Var;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = view2;
        this.x = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (uw4Var != null) {
            uw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.x != 0) {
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
            this.x = 2L;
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
            this.x |= 1;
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
