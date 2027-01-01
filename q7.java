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
public final class q7 extends w7b {
    public static final rl7 H;
    public static final SparseIntArray I;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public long G;
    public final View q;
    public final ConstraintLayout r;
    public final AppCompatEditText s;
    public final AppCompatEditText t;
    public final ImageView u;
    public final ImageView v;
    public final tw4 w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        rl7 rl7Var = new rl7(17);
        H = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.bg_page, 2);
        sparseIntArray.put(R.id.iv_exit, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_email, 5);
        sparseIntArray.put(R.id.et_input_email, 6);
        sparseIntArray.put(R.id.tv_email_error_tips, 7);
        sparseIntArray.put(R.id.tv_password, 8);
        sparseIntArray.put(R.id.cl_input_password_view, 9);
        sparseIntArray.put(R.id.et_input_password, 10);
        sparseIntArray.put(R.id.iv_password_eye, 11);
        sparseIntArray.put(R.id.tv_password_error_tips, 12);
        sparseIntArray.put(R.id.tv_login_action, 13);
        sparseIntArray.put(R.id.tv_forgot_password, 14);
        sparseIntArray.put(R.id.tv_sign_up, 15);
        sparseIntArray.put(R.id.tv_no_account, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 17, H, I);
        View view2 = (View) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[9];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[6];
        AppCompatEditText appCompatEditText2 = (AppCompatEditText) objArrM[10];
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[11];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[14];
        TextView textView4 = (TextView) objArrM[13];
        TextView textView5 = (TextView) objArrM[16];
        TextView textView6 = (TextView) objArrM[8];
        TextView textView7 = (TextView) objArrM[12];
        TextView textView8 = (TextView) objArrM[15];
        TextView textView9 = (TextView) objArrM[4];
        this.q = view2;
        this.r = constraintLayout;
        this.s = appCompatEditText;
        this.t = appCompatEditText2;
        this.u = imageView;
        this.v = imageView2;
        this.w = tw4Var;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
        this.B = textView5;
        this.C = textView6;
        this.D = textView7;
        this.E = textView8;
        this.F = textView9;
        this.G = -1L;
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
            this.G = 0L;
        }
        this.w.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.w.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 2L;
        }
        this.w.k();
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
            this.G |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.w.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
