package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fa5 extends w7b {
    public static final rl7 u;
    public static final SparseIntArray v;
    public final TextView q;
    public final TextView r;
    public final gf5 s;
    public long t;

    static {
        rl7 rl7Var = new rl7(5);
        u = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"item_unlock_button_layout"}, new int[]{R.layout.item_unlock_button_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_tips_price, 2);
        sparseIntArray.put(R.id.img_icon_coins2, 3);
        sparseIntArray.put(R.id.tv_price_coins, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa5(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 5, u, v);
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[2];
        gf5 gf5Var = (gf5) objArrM[1];
        this.q = textView;
        this.r = textView2;
        this.s = gf5Var;
        this.t = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (gf5Var != null) {
            gf5Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.t != 0) {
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
            this.t = 2L;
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
            this.t |= 1;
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
