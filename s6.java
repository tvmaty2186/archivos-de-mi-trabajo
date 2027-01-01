package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s6 extends w7b {
    public static final rl7 x;
    public static final SparseIntArray y;
    public final View q;
    public final ImageView r;
    public final tw4 s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public long w;

    static {
        rl7 rl7Var = new rl7(8);
        x = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.bg_page, 2);
        sparseIntArray.put(R.id.iv_exit, 3);
        sparseIntArray.put(R.id.iv_img, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_subtitle, 6);
        sparseIntArray.put(R.id.tv_action, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, x, y);
        View view2 = (View) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[3];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[6];
        TextView textView3 = (TextView) objArrM[5];
        this.q = view2;
        this.r = imageView;
        this.s = tw4Var;
        this.t = textView;
        this.u = textView2;
        this.v = textView3;
        this.w = -1L;
        constraintLayout.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.w != 0) {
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
            this.w = 2L;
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
            this.w |= 1;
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
