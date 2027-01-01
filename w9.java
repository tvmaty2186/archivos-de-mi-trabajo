package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w9 extends w7b {
    public static final rl7 B;
    public static final SparseIntArray C;
    public long A;
    public final View q;
    public final ConstraintLayout r;
    public final AppCompatEditText s;
    public final ImageView t;
    public final ImageView u;
    public final tw4 v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        rl7 rl7Var = new rl7(11);
        B = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.bg_page, 2);
        sparseIntArray.put(R.id.iv_exit, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_password, 5);
        sparseIntArray.put(R.id.cl_input_password_view, 6);
        sparseIntArray.put(R.id.et_input_password, 7);
        sparseIntArray.put(R.id.iv_input_password_eye, 8);
        sparseIntArray.put(R.id.tv_input_password_error_tips, 9);
        sparseIntArray.put(R.id.tv_reset_action, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 11, B, C);
        View view2 = (View) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[6];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[7];
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[8];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[9];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[10];
        TextView textView4 = (TextView) objArrM[4];
        this.q = view2;
        this.r = constraintLayout;
        this.s = appCompatEditText;
        this.t = imageView;
        this.u = imageView2;
        this.v = tw4Var;
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.A = -1L;
        constraintLayout2.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
        }
        this.v.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.A != 0) {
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
            this.A = 2L;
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
            this.A |= 1;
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
