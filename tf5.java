package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tf5 extends w7b {
    public static final SparseIntArray O;
    public final LottieAnimationView A;
    public final ProgressBar B;
    public final RecyclerView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final AppCompatTextView G;
    public final TextView H;
    public final TextView I;
    public final AppCompatTextView J;
    public final AppCompatTextView K;
    public final View L;
    public final FrameLayout M;
    public long N;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final ConstraintLayout t;
    public final FrameLayout u;
    public final ImageView v;
    public final ImageView w;
    public final ImageView x;
    public final ImageView y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.cl_root, 1);
        sparseIntArray.put(R.id.cl_online_time, 2);
        sparseIntArray.put(R.id.tv_month, 3);
        sparseIntArray.put(R.id.tv_day, 4);
        sparseIntArray.put(R.id.tv_hour_minutes, 5);
        sparseIntArray.put(R.id.cl_content, 6);
        sparseIntArray.put(R.id.fl_video_container, 7);
        sparseIntArray.put(R.id.iv_book_cover, 8);
        sparseIntArray.put(R.id.iv_video_loading, 9);
        sparseIntArray.put(R.id.progress_bar, 10);
        sparseIntArray.put(R.id.iv_icon_play, 11);
        sparseIntArray.put(R.id.iv_icon_sound, 12);
        sparseIntArray.put(R.id.tv_book_name, 13);
        sparseIntArray.put(R.id.rv_theme, 14);
        sparseIntArray.put(R.id.tv_book_desc, 15);
        sparseIntArray.put(R.id.view_line, 16);
        sparseIntArray.put(R.id.cl_share, 17);
        sparseIntArray.put(R.id.iv_icon_share, 18);
        sparseIntArray.put(R.id.tv_share_text, 19);
        sparseIntArray.put(R.id.cl_coupons, 20);
        sparseIntArray.put(R.id.iv_icon_coupons, 21);
        sparseIntArray.put(R.id.tv_coupons_num, 22);
        sparseIntArray.put(R.id.tv_coupons_text, 23);
        sparseIntArray.put(R.id.cl_remind_me, 24);
        sparseIntArray.put(R.id.iv_icon_remind, 25);
        sparseIntArray.put(R.id.tv_remind_text, 26);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 27, null, O);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[20];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[24];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[1];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrM[17];
        FrameLayout frameLayout = (FrameLayout) objArrM[7];
        ImageView imageView = (ImageView) objArrM[8];
        ImageView imageView2 = (ImageView) objArrM[21];
        ImageView imageView3 = (ImageView) objArrM[11];
        ImageView imageView4 = (ImageView) objArrM[25];
        ImageView imageView5 = (ImageView) objArrM[12];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[9];
        ProgressBar progressBar = (ProgressBar) objArrM[10];
        RecyclerView recyclerView = (RecyclerView) objArrM[14];
        TextView textView = (TextView) objArrM[15];
        TextView textView2 = (TextView) objArrM[13];
        TextView textView3 = (TextView) objArrM[22];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[23];
        TextView textView4 = (TextView) objArrM[4];
        TextView textView5 = (TextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[26];
        View view2 = (View) objArrM[16];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = constraintLayout3;
        this.t = constraintLayout4;
        this.u = frameLayout;
        this.v = imageView;
        this.w = imageView2;
        this.x = imageView3;
        this.y = imageView4;
        this.z = imageView5;
        this.A = lottieAnimationView;
        this.B = progressBar;
        this.C = recyclerView;
        this.D = textView;
        this.E = textView2;
        this.F = textView3;
        this.G = appCompatTextView;
        this.H = textView4;
        this.I = textView5;
        this.J = appCompatTextView2;
        this.K = appCompatTextView3;
        this.L = view2;
        this.N = -1L;
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        this.M = frameLayout2;
        frameLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.N = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.N = 1L;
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
