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
public final class ww4 extends w7b {
    public static final rl7 y;
    public static final SparseIntArray z;
    public final ImageView q;
    public final ImageView r;
    public final tw4 s;
    public final ConstraintLayout t;
    public final View u;
    public final AppCompatTextView v;
    public final TextView w;
    public long x;

    static {
        rl7 rl7Var = new rl7(8);
        y = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.iv_back, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.iv_more, 4);
        sparseIntArray.put(R.id.tv_right, 5);
        sparseIntArray.put(R.id.title_end_anchor, 6);
        sparseIntArray.put(R.id.title_end_barrier, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww4(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, y, z);
        ImageView imageView = (ImageView) objArrM[2];
        ImageView imageView2 = (ImageView) objArrM[4];
        tw4 tw4Var = (tw4) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        View view2 = (View) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        TextView textView = (TextView) objArrM[3];
        this.q = imageView;
        this.r = imageView2;
        this.s = tw4Var;
        this.t = constraintLayout;
        this.u = view2;
        this.v = appCompatTextView;
        this.w = textView;
        this.x = -1L;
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
            this.x = 0L;
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.x != 0) {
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
            this.x = 2L;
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
            this.x |= 1;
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
