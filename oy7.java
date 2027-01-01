package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oy7 extends w7b {
    public static final rl7 v;
    public static final SparseIntArray w;
    public final ConstraintLayout q;
    public final ImageView r;
    public final RoundImageView s;
    public final gf5 t;
    public long u;

    static {
        rl7 rl7Var = new rl7(5);
        v = rl7Var;
        rl7Var.g0(1, new int[]{2}, new String[]{"item_unlock_button_layout"}, new int[]{R.layout.item_unlock_button_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.iv_poster, 3);
        sparseIntArray.put(R.id.iv_close, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy7(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 5, v, w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        ImageView imageView = (ImageView) objArrM[4];
        RoundImageView roundImageView = (RoundImageView) objArrM[3];
        gf5 gf5Var = (gf5) objArrM[2];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = roundImageView;
        this.t = gf5Var;
        this.u = -1L;
        constraintLayout.setTag(null);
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
            this.u = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.u != 0) {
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
            this.u = 2L;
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
            this.u |= 1;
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
