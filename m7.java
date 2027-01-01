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
public final class m7 extends w7b {
    public static final rl7 F;
    public static final SparseIntArray G;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public long E;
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
        rl7 rl7Var = new rl7(15);
        F = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.bg_page, 2);
        sparseIntArray.put(R.id.iv_exit, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_subtitle, 5);
        sparseIntArray.put(R.id.tv_email, 6);
        sparseIntArray.put(R.id.et_input_email, 7);
        sparseIntArray.put(R.id.tv_email_error_tips, 8);
        sparseIntArray.put(R.id.tv_password, 9);
        sparseIntArray.put(R.id.cl_input_password_view, 10);
        sparseIntArray.put(R.id.et_input_password, 11);
        sparseIntArray.put(R.id.iv_password_eye, 12);
        sparseIntArray.put(R.id.tv_password_error_tips, 13);
        sparseIntArray.put(R.id.tv_binding_action, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 15, F, G);
        View view2 = (View) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[10];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[7];
        AppCompatEditText appCompatEditText2 = (AppCompatEditText) objArrM[11];
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[12];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[14];
        TextView textView2 = (TextView) objArrM[6];
        TextView textView3 = (TextView) objArrM[8];
        TextView textView4 = (TextView) objArrM[9];
        TextView textView5 = (TextView) objArrM[13];
        TextView textView6 = (TextView) objArrM[5];
        TextView textView7 = (TextView) objArrM[4];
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
        this.E = -1L;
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
            this.E = 0L;
        }
        this.w.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.E != 0) {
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
            this.E = 2L;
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
            this.E |= 1;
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
