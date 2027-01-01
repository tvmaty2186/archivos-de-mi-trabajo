package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qw4 extends w7b {
    public static final SparseIntArray R;
    public final View A;
    public final AppCompatTextView B;
    public final TextView C;
    public final ExpandTextView D;
    public final AppCompatTextView E;
    public final AppCompatTextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final View N;
    public final LinearLayout O;
    public final FrameLayout P;
    public long Q;
    public final FrameLayout q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final LottieAnimationView w;
    public final ConstraintLayout x;
    public final LinearLayout y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.layout_details, 1);
        sparseIntArray.put(R.id.view_ad_measurement, 2);
        sparseIntArray.put(R.id.ll_details, 3);
        sparseIntArray.put(R.id.tv_ai_badge, 4);
        sparseIntArray.put(R.id.img_details_poster, 5);
        sparseIntArray.put(R.id.fl_title, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.ll_landing_toast, 8);
        sparseIntArray.put(R.id.iv_hot, 9);
        sparseIntArray.put(R.id.tv_landing_rank, 10);
        sparseIntArray.put(R.id.ll_tag, 11);
        sparseIntArray.put(R.id.tv_tag1, 12);
        sparseIntArray.put(R.id.tv_tag2, 13);
        sparseIntArray.put(R.id.tv_detaile_content, 14);
        sparseIntArray.put(R.id.tv_watch, 15);
        sparseIntArray.put(R.id.vs_hd_experience, 16);
        sparseIntArray.put(R.id.tv_1080, 17);
        sparseIntArray.put(R.id.tv_hd_experience, 18);
        sparseIntArray.put(R.id.tv_right, 19);
        sparseIntArray.put(R.id.iv_play_status, 20);
        sparseIntArray.put(R.id.layout_more, 21);
        sparseIntArray.put(R.id.iv_vote, 22);
        sparseIntArray.put(R.id.tv_vote_num, 23);
        sparseIntArray.put(R.id.iv_collect, 24);
        sparseIntArray.put(R.id.tv_collect_num, 25);
        sparseIntArray.put(R.id.iv_like, 26);
        sparseIntArray.put(R.id.tv_like_num, 27);
        sparseIntArray.put(R.id.iv_more, 28);
        sparseIntArray.put(R.id.red_dot, 29);
        sparseIntArray.put(R.id.tv_more, 30);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw4(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 31, null, R);
        FrameLayout frameLayout = (FrameLayout) objArrM[6];
        ImageView imageView = (ImageView) objArrM[24];
        ImageView imageView2 = (ImageView) objArrM[9];
        ImageView imageView3 = (ImageView) objArrM[26];
        ImageView imageView4 = (ImageView) objArrM[28];
        ImageView imageView5 = (ImageView) objArrM[20];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[22];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        LinearLayout linearLayout = (LinearLayout) objArrM[21];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[8];
        View view2 = (View) objArrM[29];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        TextView textView = (TextView) objArrM[25];
        ExpandTextView expandTextView = (ExpandTextView) objArrM[14];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[18];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[10];
        TextView textView2 = (TextView) objArrM[27];
        TextView textView3 = (TextView) objArrM[30];
        TextView textView4 = (TextView) objArrM[12];
        TextView textView5 = (TextView) objArrM[13];
        TextView textView6 = (TextView) objArrM[7];
        TextView textView7 = (TextView) objArrM[23];
        TextView textView8 = (TextView) objArrM[15];
        View view3 = (View) objArrM[2];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[16];
        this.q = frameLayout;
        this.r = imageView;
        this.s = imageView2;
        this.t = imageView3;
        this.u = imageView4;
        this.v = imageView5;
        this.w = lottieAnimationView;
        this.x = constraintLayout;
        this.y = linearLayout;
        this.z = linearLayout2;
        this.A = view2;
        this.B = appCompatTextView;
        this.C = textView;
        this.D = expandTextView;
        this.E = appCompatTextView2;
        this.F = appCompatTextView3;
        this.G = textView2;
        this.H = textView3;
        this.I = textView4;
        this.J = textView5;
        this.K = textView6;
        this.L = textView7;
        this.M = textView8;
        this.N = view3;
        this.O = linearLayout3;
        this.Q = -1L;
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        this.P = frameLayout2;
        frameLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.Q = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.Q = 1L;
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
