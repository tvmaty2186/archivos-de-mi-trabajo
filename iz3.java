package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class iz3 extends w7b {
    public static final rl7 w;
    public static final SparseIntArray x;
    public final LoadFailView q;
    public final RecyclerView r;
    public final uw4 s;
    public final AppCompatTextView t;
    public final View u;
    public long v;

    static {
        rl7 rl7Var = new rl7(6);
        w = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.rv_confirm_content, 2);
        sparseIntArray.put(R.id.v_footer_background, 3);
        sparseIntArray.put(R.id.tv_confirm_delete, 4);
        sparseIntArray.put(R.id.load_fail_view, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 6, w, x);
        LoadFailView loadFailView = (LoadFailView) objArrM[5];
        RecyclerView recyclerView = (RecyclerView) objArrM[2];
        uw4 uw4Var = (uw4) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        View view2 = (View) objArrM[3];
        this.q = loadFailView;
        this.r = recyclerView;
        this.s = uw4Var;
        this.t = appCompatTextView;
        this.u = view2;
        this.v = -1L;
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
            this.v = 0L;
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.v != 0) {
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
            this.v = 2L;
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
            this.v |= 1;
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
