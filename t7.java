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
public final class t7 extends w7b {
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
    public final ConstraintLayout s;
    public final AppCompatEditText t;
    public final AppCompatEditText u;
    public final ImageView v;
    public final ImageView w;
    public final ImageView x;
    public final tw4 y;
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
        sparseIntArray.put(R.id.tv_subtitle, 5);
        sparseIntArray.put(R.id.tv_password, 6);
        sparseIntArray.put(R.id.cl_input_password_view, 7);
        sparseIntArray.put(R.id.et_input_password, 8);
        sparseIntArray.put(R.id.iv_input_password_eye, 9);
        sparseIntArray.put(R.id.tv_confirm_password, 10);
        sparseIntArray.put(R.id.cl_confirm_input_password_view, 11);
        sparseIntArray.put(R.id.et_confirm_input_password, 12);
        sparseIntArray.put(R.id.iv_confirm_input_password_eye, 13);
        sparseIntArray.put(R.id.tv_password_rules_tips, 14);
        sparseIntArray.put(R.id.tv_confirm_password_error_tips, 15);
        sparseIntArray.put(R.id.tv_next, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 17, H, I);
        View view2 = (View) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[11];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[7];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[0];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[12];
        AppCompatEditText appCompatEditText2 = (AppCompatEditText) objArrM[8];
        ImageView imageView = (ImageView) objArrM[13];
        ImageView imageView2 = (ImageView) objArrM[3];
        ImageView imageView3 = (ImageView) objArrM[9];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[10];
        TextView textView2 = (TextView) objArrM[15];
        TextView textView3 = (TextView) objArrM[16];
        TextView textView4 = (TextView) objArrM[6];
        TextView textView5 = (TextView) objArrM[14];
        TextView textView6 = (TextView) objArrM[5];
        TextView textView7 = (TextView) objArrM[4];
        this.q = view2;
        this.r = constraintLayout;
        this.s = constraintLayout2;
        this.t = appCompatEditText;
        this.u = appCompatEditText2;
        this.v = imageView;
        this.w = imageView2;
        this.x = imageView3;
        this.y = tw4Var;
        this.z = textView;
        this.A = textView2;
        this.B = textView3;
        this.C = textView4;
        this.D = textView5;
        this.E = textView6;
        this.F = textView7;
        this.G = -1L;
        constraintLayout3.setTag(null);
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
        this.y.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.y.j();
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
        this.y.k();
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
        this.y.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
