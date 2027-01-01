package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class va extends w7b {
    public static final rl7 P;
    public static final SparseIntArray Q;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final AppCompatTextView I;
    public final TextView J;
    public final TextView K;
    public final AppCompatTextView L;
    public final TextView M;
    public final View N;
    public long O;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final View w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final ww4 z;

    static {
        rl7 rl7Var = new rl7(29);
        P = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.cl_coins_module, 2);
        sparseIntArray.put(R.id.ll_balance, 3);
        sparseIntArray.put(R.id.cl_coins, 4);
        sparseIntArray.put(R.id.iv_coins, 5);
        sparseIntArray.put(R.id.tv_coin_label, 6);
        sparseIntArray.put(R.id.iv_no_split_coin_icon, 7);
        sparseIntArray.put(R.id.tv_coin_total, 8);
        sparseIntArray.put(R.id.cl_bonus, 9);
        sparseIntArray.put(R.id.iv_bonus, 10);
        sparseIntArray.put(R.id.tv_bonus_label, 11);
        sparseIntArray.put(R.id.tv_bonus, 12);
        sparseIntArray.put(R.id.tv_top_up, 13);
        sparseIntArray.put(R.id.line1, 14);
        sparseIntArray.put(R.id.iv_bonus_expire_icon, 15);
        sparseIntArray.put(R.id.tv_bonus_expire_desc, 16);
        sparseIntArray.put(R.id.cl_points_module, 17);
        sparseIntArray.put(R.id.view_point_bg1, 18);
        sparseIntArray.put(R.id.tv_my_points, 19);
        sparseIntArray.put(R.id.iv_point_icon, 20);
        sparseIntArray.put(R.id.tv_reward_points, 21);
        sparseIntArray.put(R.id.tv_point_earn, 22);
        sparseIntArray.put(R.id.ll_view_group1, 23);
        sparseIntArray.put(R.id.tv_coins_bonus_history, 24);
        sparseIntArray.put(R.id.tv_points_history, 25);
        sparseIntArray.put(R.id.tv_transaction_history, 26);
        sparseIntArray.put(R.id.ll_view_group2, 27);
        sparseIntArray.put(R.id.tv_auto_ulock, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 29, P, Q);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[9];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[2];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[17];
        ImageView imageView = (ImageView) objArrM[15];
        ImageView imageView2 = (ImageView) objArrM[5];
        ImageView imageView3 = (ImageView) objArrM[7];
        View view2 = (View) objArrM[14];
        LinearLayout linearLayout = (LinearLayout) objArrM[23];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[27];
        ww4 ww4Var = (ww4) objArrM[1];
        TextView textView = (TextView) objArrM[28];
        TextView textView2 = (TextView) objArrM[12];
        TextView textView3 = (TextView) objArrM[16];
        TextView textView4 = (TextView) objArrM[11];
        TextView textView5 = (TextView) objArrM[6];
        TextView textView6 = (TextView) objArrM[8];
        TextView textView7 = (TextView) objArrM[24];
        TextView textView8 = (TextView) objArrM[19];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[22];
        TextView textView9 = (TextView) objArrM[25];
        TextView textView10 = (TextView) objArrM[21];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[13];
        TextView textView11 = (TextView) objArrM[26];
        View view3 = (View) objArrM[18];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = constraintLayout3;
        this.t = imageView;
        this.u = imageView2;
        this.v = imageView3;
        this.w = view2;
        this.x = linearLayout;
        this.y = linearLayout2;
        this.z = ww4Var;
        this.A = textView;
        this.B = textView2;
        this.C = textView3;
        this.D = textView4;
        this.E = textView5;
        this.F = textView6;
        this.G = textView7;
        this.H = textView8;
        this.I = appCompatTextView;
        this.J = textView9;
        this.K = textView10;
        this.L = appCompatTextView2;
        this.M = textView11;
        this.N = view3;
        this.O = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (ww4Var != null) {
            ww4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.O = 0L;
        }
        this.z.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.z.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.O = 2L;
        }
        this.z.k();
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
            this.O |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.z.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
