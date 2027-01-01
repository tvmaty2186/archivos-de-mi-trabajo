package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p61 extends w7b {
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
    public final TextView J;
    public final View K;
    public final View L;
    public long M;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final MaxDialogHeightNestedScrollView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.tv_subtitle, 2);
        sparseIntArray.put(R.id.nested_scroll_view, 3);
        sparseIntArray.put(R.id.cl_pre_uid_layout, 4);
        sparseIntArray.put(R.id.iv_pre_avatar_icon, 5);
        sparseIntArray.put(R.id.tv_pre_account_desc, 6);
        sparseIntArray.put(R.id.tv_pre_account_name, 7);
        sparseIntArray.put(R.id.tv_pre_account_uid, 8);
        sparseIntArray.put(R.id.iv_pre_check, 9);
        sparseIntArray.put(R.id.view_line1, 10);
        sparseIntArray.put(R.id.tv_pre_account_coins, 11);
        sparseIntArray.put(R.id.tv_pre_account_vip, 12);
        sparseIntArray.put(R.id.cl_cur_uid_layout, 13);
        sparseIntArray.put(R.id.iv_cur_avatar_icon, 14);
        sparseIntArray.put(R.id.tv_cur_account_desc, 15);
        sparseIntArray.put(R.id.tv_cur_account_name, 16);
        sparseIntArray.put(R.id.tv_cur_account_uid, 17);
        sparseIntArray.put(R.id.iv_cur_check, 18);
        sparseIntArray.put(R.id.view_line2, 19);
        sparseIntArray.put(R.id.tv_cur_account_coins, 20);
        sparseIntArray.put(R.id.tv_cur_account_vip, 21);
        sparseIntArray.put(R.id.tv_confirm_login, 22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p61(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 23, null, N);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[13];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[4];
        ImageView imageView = (ImageView) objArrM[14];
        ImageView imageView2 = (ImageView) objArrM[18];
        ImageView imageView3 = (ImageView) objArrM[5];
        ImageView imageView4 = (ImageView) objArrM[9];
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = (MaxDialogHeightNestedScrollView) objArrM[3];
        TextView textView = (TextView) objArrM[22];
        TextView textView2 = (TextView) objArrM[20];
        TextView textView3 = (TextView) objArrM[15];
        TextView textView4 = (TextView) objArrM[16];
        TextView textView5 = (TextView) objArrM[17];
        TextView textView6 = (TextView) objArrM[21];
        TextView textView7 = (TextView) objArrM[11];
        TextView textView8 = (TextView) objArrM[6];
        TextView textView9 = (TextView) objArrM[7];
        TextView textView10 = (TextView) objArrM[8];
        TextView textView11 = (TextView) objArrM[12];
        TextView textView12 = (TextView) objArrM[2];
        TextView textView13 = (TextView) objArrM[1];
        View view2 = (View) objArrM[10];
        View view3 = (View) objArrM[19];
        this.q = constraintLayout2;
        this.r = constraintLayout3;
        this.s = imageView;
        this.t = imageView2;
        this.u = imageView3;
        this.v = imageView4;
        this.w = maxDialogHeightNestedScrollView;
        this.x = textView;
        this.y = textView2;
        this.z = textView3;
        this.A = textView4;
        this.B = textView5;
        this.C = textView6;
        this.D = textView7;
        this.E = textView8;
        this.F = textView9;
        this.G = textView10;
        this.H = textView11;
        this.I = textView12;
        this.J = textView13;
        this.K = view2;
        this.L = view3;
        this.M = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.M = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.M = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
