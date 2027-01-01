package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u6 extends w7b {
    public static final rl7 K;
    public static final SparseIntArray L;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final View G;
    public final View H;
    public final geb I;
    public long J;
    public final ConstraintLayout q;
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
        rl7 rl7Var = new rl7(21);
        K = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_subtitle, 3);
        sparseIntArray.put(R.id.tv_phone_number, 4);
        sparseIntArray.put(R.id.cl_input_phone_view, 5);
        sparseIntArray.put(R.id.ll_country_code, 6);
        sparseIntArray.put(R.id.tv_country_code, 7);
        sparseIntArray.put(R.id.iv_country_arrow, 8);
        sparseIntArray.put(R.id.v_divider, 9);
        sparseIntArray.put(R.id.et_input_phone, 10);
        sparseIntArray.put(R.id.tv_phone_error_tips, 11);
        sparseIntArray.put(R.id.tv_verification_code, 12);
        sparseIntArray.put(R.id.cl_input_code_view, 13);
        sparseIntArray.put(R.id.et_input_code, 14);
        sparseIntArray.put(R.id.v_code_divider, 15);
        sparseIntArray.put(R.id.tv_send_code, 16);
        sparseIntArray.put(R.id.tv_code_error_tips, 17);
        sparseIntArray.put(R.id.tv_continue_action, 18);
        sparseIntArray.put(R.id.vs_change_phone_success, 19);
        sparseIntArray.put(R.id.iv_exit, 20);
    }

    public u6(View view) {
        Object[] objArrM = w7b.m(view, 21, K, L);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[13];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[5];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[0];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[14];
        AppCompatEditText appCompatEditText2 = (AppCompatEditText) objArrM[10];
        ImageView imageView = (ImageView) objArrM[8];
        ImageView imageView2 = (ImageView) objArrM[20];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[17];
        TextView textView2 = (TextView) objArrM[18];
        TextView textView3 = (TextView) objArrM[7];
        TextView textView4 = (TextView) objArrM[11];
        TextView textView5 = (TextView) objArrM[4];
        TextView textView6 = (TextView) objArrM[16];
        TextView textView7 = (TextView) objArrM[3];
        TextView textView8 = (TextView) objArrM[2];
        TextView textView9 = (TextView) objArrM[12];
        View view2 = (View) objArrM[15];
        View view3 = (View) objArrM[9];
        geb gebVar = new geb((ViewStub) objArrM[19]);
        super(view, 1, null);
        this.q = constraintLayout;
        this.r = constraintLayout2;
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
        this.G = view2;
        this.H = view3;
        this.I = gebVar;
        this.J = -1L;
        constraintLayout3.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.J = 0L;
        }
        this.w.g();
        w7b w7bVar = (w7b) this.I.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.J != 0) {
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
            this.J = 2L;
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
            this.J |= 1;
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
