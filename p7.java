package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.VerifyCodeView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p7 extends w7b {
    public static final rl7 B;
    public static final SparseIntArray C;
    public long A;
    public final View q;
    public final VerifyCodeView r;
    public final ImageView s;
    public final tw4 t;
    public final TextView u;
    public final TextView v;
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
        sparseIntArray.put(R.id.tv_desc, 5);
        sparseIntArray.put(R.id.input_code, 6);
        sparseIntArray.put(R.id.tv_code_error_tips, 7);
        sparseIntArray.put(R.id.tv_code_countdown, 8);
        sparseIntArray.put(R.id.tv_code_resend, 9);
        sparseIntArray.put(R.id.tv_verify_action, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 11, B, C);
        View view2 = (View) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        VerifyCodeView verifyCodeView = (VerifyCodeView) objArrM[6];
        ImageView imageView = (ImageView) objArrM[3];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[8];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[9];
        TextView textView4 = (TextView) objArrM[5];
        TextView textView5 = (TextView) objArrM[4];
        TextView textView6 = (TextView) objArrM[10];
        this.q = view2;
        this.r = verifyCodeView;
        this.s = imageView;
        this.t = tw4Var;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
        this.y = textView5;
        this.z = textView6;
        this.A = -1L;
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
            this.A = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.A != 0) {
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
            this.A = 2L;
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
            this.A |= 1;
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
