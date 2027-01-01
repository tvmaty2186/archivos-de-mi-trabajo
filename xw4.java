package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xw4 extends w7b {
    public static final rl7 w;
    public static final SparseIntArray x;
    public final ImageView q;
    public final tw4 r;
    public final ConstraintLayout s;
    public final AppCompatTextView t;
    public final TextView u;
    public long v;

    static {
        rl7 rl7Var = new rl7(5);
        w = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.iv_back, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_right, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw4(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 5, w, x);
        ImageView imageView = (ImageView) objArrM[2];
        tw4 tw4Var = (tw4) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        TextView textView = (TextView) objArrM[3];
        this.q = imageView;
        this.r = tw4Var;
        this.s = constraintLayout;
        this.t = appCompatTextView;
        this.u = textView;
        this.v = -1L;
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
        this.r.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.v != 0) {
                    return true;
                }
                return this.r.j();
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
        this.r.k();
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
        this.r.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
