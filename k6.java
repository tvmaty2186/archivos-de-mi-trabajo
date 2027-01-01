package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k6 extends w7b {
    public static final rl7 w;
    public static final SparseIntArray x;
    public final uw4 q;
    public final AppCompatTextView r;
    public final TextView s;
    public final TextView t;
    public final View u;
    public long v;

    static {
        rl7 rl7Var = new rl7(7);
        w = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.v_content_bg, 2);
        sparseIntArray.put(R.id.tv_phone_number, 3);
        sparseIntArray.put(R.id.tv_des, 4);
        sparseIntArray.put(R.id.bottom_space, 5);
        sparseIntArray.put(R.id.tv_affirm, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 7, w, x);
        uw4 uw4Var = (uw4) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[3];
        View view2 = (View) objArrM[2];
        this.q = uw4Var;
        this.r = appCompatTextView;
        this.s = textView;
        this.t = textView2;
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
        this.q.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.v != 0) {
                    return true;
                }
                return this.q.j();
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
        this.q.k();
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
        this.q.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
