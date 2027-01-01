package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k9 extends w7b {
    public static final rl7 M;
    public static final SparseIntArray N;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final View J;
    public final View K;
    public long L;
    public final View q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final AppCompatEditText t;
    public final AppCompatEditText u;
    public final ImageView v;
    public final ImageView w;
    public final LinearLayout x;
    public final tw4 y;
    public final TextView z;

    static {
        rl7 rl7Var = new rl7(24);
        M = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.bg_page, 2);
        sparseIntArray.put(R.id.iv_exit, 3);
        sparseIntArray.put(R.id.ll_ais_vip_entry, 4);
        sparseIntArray.put(R.id.iv_ais_vip_gift, 5);
        sparseIntArray.put(R.id.tv_ais_vip_entry, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.tv_subtitle, 8);
        sparseIntArray.put(R.id.tv_phone_number, 9);
        sparseIntArray.put(R.id.cl_input_phone_view, 10);
        sparseIntArray.put(R.id.ll_country_code, 11);
        sparseIntArray.put(R.id.tv_country_code, 12);
        sparseIntArray.put(R.id.iv_country_arrow, 13);
        sparseIntArray.put(R.id.v_divider, 14);
        sparseIntArray.put(R.id.et_input_phone, 15);
        sparseIntArray.put(R.id.tv_phone_error_tips, 16);
        sparseIntArray.put(R.id.tv_verification_code, 17);
        sparseIntArray.put(R.id.cl_input_code_view, 18);
        sparseIntArray.put(R.id.et_input_code, 19);
        sparseIntArray.put(R.id.v_code_divider, 20);
        sparseIntArray.put(R.id.tv_send_code, 21);
        sparseIntArray.put(R.id.tv_code_error_tips, 22);
        sparseIntArray.put(R.id.tv_continue_action, 23);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 24, M, N);
        View view2 = (View) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[18];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[10];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[0];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[19];
        AppCompatEditText appCompatEditText2 = (AppCompatEditText) objArrM[15];
        ImageView imageView = (ImageView) objArrM[13];
        ImageView imageView2 = (ImageView) objArrM[3];
        LinearLayout linearLayout = (LinearLayout) objArrM[4];
        tw4 tw4Var = (tw4) objArrM[1];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[22];
        TextView textView3 = (TextView) objArrM[23];
        TextView textView4 = (TextView) objArrM[12];
        TextView textView5 = (TextView) objArrM[16];
        TextView textView6 = (TextView) objArrM[9];
        TextView textView7 = (TextView) objArrM[21];
        TextView textView8 = (TextView) objArrM[8];
        TextView textView9 = (TextView) objArrM[7];
        TextView textView10 = (TextView) objArrM[17];
        View view3 = (View) objArrM[20];
        View view4 = (View) objArrM[14];
        this.q = view2;
        this.r = constraintLayout;
        this.s = constraintLayout2;
        this.t = appCompatEditText;
        this.u = appCompatEditText2;
        this.v = imageView;
        this.w = imageView2;
        this.x = linearLayout;
        this.y = tw4Var;
        this.z = textView;
        this.A = textView2;
        this.B = textView3;
        this.C = textView4;
        this.D = textView5;
        this.E = textView6;
        this.F = textView7;
        this.G = textView8;
        this.H = textView9;
        this.I = textView10;
        this.J = view3;
        this.K = view4;
        this.L = -1L;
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
            this.L = 0L;
        }
        this.y.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.L != 0) {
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
            this.L = 2L;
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
            this.L |= 1;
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
