package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.ObservableScrollView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m6 extends w7b {
    public static final rl7 k0;
    public static final SparseIntArray l0;
    public final ProgressBar A;
    public final Space B;
    public final RecyclerView C;
    public final RecyclerView D;
    public final RecyclerView E;
    public final ObservableScrollView F;
    public final tw4 G;
    public final View H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final TextView T;
    public final TextView U;
    public final TextView V;
    public final TextView W;
    public final TextView X;
    public final TextView Y;
    public final TextView Z;
    public final TextView a0;
    public final TextView b0;
    public final TextView c0;
    public final TextView d0;
    public final TextView e0;
    public final View f0;
    public final View g0;
    public final View h0;
    public final View i0;
    public long j0;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final AppDescImageDetailView t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final ImageView x;
    public final ImageView y;
    public final LoadFailView z;

    static {
        rl7 rl7Var = new rl7(51);
        k0 = rl7Var;
        rl7Var.g0(1, new int[]{2}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        l0 = sparseIntArray;
        sparseIntArray.put(R.id.cl_head_view, 3);
        sparseIntArray.put(R.id.iv_head_img, 4);
        sparseIntArray.put(R.id.view_head_gradient, 5);
        sparseIntArray.put(R.id.view_gradient_mask, 6);
        sparseIntArray.put(R.id.view_black_mask, 7);
        sparseIntArray.put(R.id.scroll_view, 8);
        sparseIntArray.put(R.id.view_space, 9);
        sparseIntArray.put(R.id.iv_app_logo, 10);
        sparseIntArray.put(R.id.tv_app_name, 11);
        sparseIntArray.put(R.id.tv_open_now, 12);
        sparseIntArray.put(R.id.cl_reward_view, 13);
        sparseIntArray.put(R.id.cl_reward_view_title, 14);
        sparseIntArray.put(R.id.tv_rewards, 15);
        sparseIntArray.put(R.id.iv_bonus_icon, 16);
        sparseIntArray.put(R.id.tv_total_bonus, 17);
        sparseIntArray.put(R.id.iv_bonus_question, 18);
        sparseIntArray.put(R.id.question_guide_line, 19);
        sparseIntArray.put(R.id.iv_task_download, 20);
        sparseIntArray.put(R.id.tv_download_text, 21);
        sparseIntArray.put(R.id.iv_task_read, 22);
        sparseIntArray.put(R.id.tv_read_text, 23);
        sparseIntArray.put(R.id.iv_task_claim, 24);
        sparseIntArray.put(R.id.tv_claim_text, 25);
        sparseIntArray.put(R.id.rv_claim_calendar, 26);
        sparseIntArray.put(R.id.tv_task_action, 27);
        sparseIntArray.put(R.id.pb_claim_loading, 28);
        sparseIntArray.put(R.id.barrier, 29);
        sparseIntArray.put(R.id.tv_app_desc, 30);
        sparseIntArray.put(R.id.rv_app_desc_img, 31);
        sparseIntArray.put(R.id.tv_more_mobile_game, 32);
        sparseIntArray.put(R.id.rv_more_game, 33);
        sparseIntArray.put(R.id.tv_more_detail, 34);
        sparseIntArray.put(R.id.tv_category_name, 35);
        sparseIntArray.put(R.id.tv_category_value, 36);
        sparseIntArray.put(R.id.tv_rating_name, 37);
        sparseIntArray.put(R.id.tv_rating_value, 38);
        sparseIntArray.put(R.id.tv_languages_name, 39);
        sparseIntArray.put(R.id.tv_languages_value, 40);
        sparseIntArray.put(R.id.tv_size_name, 41);
        sparseIntArray.put(R.id.tv_size_value, 42);
        sparseIntArray.put(R.id.tv_internet_name, 43);
        sparseIntArray.put(R.id.tv_internet_value, 44);
        sparseIntArray.put(R.id.tv_seller_name, 45);
        sparseIntArray.put(R.id.tv_seller_value, 46);
        sparseIntArray.put(R.id.load_fail_view, 47);
        sparseIntArray.put(R.id.title_space, 48);
        sparseIntArray.put(R.id.iv_back, 49);
        sparseIntArray.put(R.id.detail_image_desc, 50);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 51, k0, l0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[13];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[14];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrM[1];
        AppDescImageDetailView appDescImageDetailView = (AppDescImageDetailView) objArrM[50];
        ImageView imageView = (ImageView) objArrM[10];
        ImageView imageView2 = (ImageView) objArrM[49];
        ImageView imageView3 = (ImageView) objArrM[16];
        ImageView imageView4 = (ImageView) objArrM[18];
        ImageView imageView5 = (ImageView) objArrM[4];
        LoadFailView loadFailView = (LoadFailView) objArrM[47];
        ProgressBar progressBar = (ProgressBar) objArrM[28];
        Space space = (Space) objArrM[19];
        RecyclerView recyclerView = (RecyclerView) objArrM[31];
        RecyclerView recyclerView2 = (RecyclerView) objArrM[26];
        RecyclerView recyclerView3 = (RecyclerView) objArrM[33];
        ObservableScrollView observableScrollView = (ObservableScrollView) objArrM[8];
        tw4 tw4Var = (tw4) objArrM[2];
        View view2 = (View) objArrM[48];
        TextView textView = (TextView) objArrM[30];
        TextView textView2 = (TextView) objArrM[11];
        TextView textView3 = (TextView) objArrM[35];
        TextView textView4 = (TextView) objArrM[36];
        TextView textView5 = (TextView) objArrM[25];
        TextView textView6 = (TextView) objArrM[21];
        TextView textView7 = (TextView) objArrM[43];
        TextView textView8 = (TextView) objArrM[44];
        TextView textView9 = (TextView) objArrM[39];
        TextView textView10 = (TextView) objArrM[40];
        TextView textView11 = (TextView) objArrM[34];
        TextView textView12 = (TextView) objArrM[32];
        TextView textView13 = (TextView) objArrM[12];
        TextView textView14 = (TextView) objArrM[37];
        TextView textView15 = (TextView) objArrM[38];
        TextView textView16 = (TextView) objArrM[23];
        TextView textView17 = (TextView) objArrM[15];
        TextView textView18 = (TextView) objArrM[45];
        TextView textView19 = (TextView) objArrM[46];
        TextView textView20 = (TextView) objArrM[41];
        TextView textView21 = (TextView) objArrM[42];
        TextView textView22 = (TextView) objArrM[27];
        TextView textView23 = (TextView) objArrM[17];
        View view3 = (View) objArrM[7];
        View view4 = (View) objArrM[6];
        View view5 = (View) objArrM[5];
        View view6 = (View) objArrM[9];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = constraintLayout3;
        this.t = appDescImageDetailView;
        this.u = imageView;
        this.v = imageView2;
        this.w = imageView3;
        this.x = imageView4;
        this.y = imageView5;
        this.z = loadFailView;
        this.A = progressBar;
        this.B = space;
        this.C = recyclerView;
        this.D = recyclerView2;
        this.E = recyclerView3;
        this.F = observableScrollView;
        this.G = tw4Var;
        this.H = view2;
        this.I = textView;
        this.J = textView2;
        this.K = textView3;
        this.L = textView4;
        this.M = textView5;
        this.N = textView6;
        this.O = textView7;
        this.P = textView8;
        this.Q = textView9;
        this.R = textView10;
        this.S = textView11;
        this.T = textView12;
        this.U = textView13;
        this.V = textView14;
        this.W = textView15;
        this.X = textView16;
        this.Y = textView17;
        this.Z = textView18;
        this.a0 = textView19;
        this.b0 = textView20;
        this.c0 = textView21;
        this.d0 = textView22;
        this.e0 = textView23;
        this.f0 = view3;
        this.g0 = view4;
        this.h0 = view5;
        this.i0 = view6;
        this.j0 = -1L;
        constraintLayout4.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.j0 = 0L;
        }
        this.G.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.j0 != 0) {
                    return true;
                }
                return this.G.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.j0 = 2L;
        }
        this.G.k();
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
            this.j0 |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.G.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
