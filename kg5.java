package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kg5 extends w7b {
    public static final SparseIntArray F;
    public final PriceAnimTextView A;
    public final View B;
    public final View C;
    public final LottieAnimationView D;
    public long E;
    public final ConstraintLayout q;
    public final RoundConstraintLayout r;
    public final ImageView s;
    public final LinearLayout t;
    public final NoTouchRecyclerView u;
    public final CountDownText v;
    public final AppCompatTextView w;
    public final TextView x;
    public final AppCompatTextView y;
    public final ObliqueLineTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.img_bg_icon, 1);
        sparseIntArray.put(R.id.rl_vip, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_subtitle, 4);
        sparseIntArray.put(R.id.fl_vip_btn, 5);
        sparseIntArray.put(R.id.tv_vip_price, 6);
        sparseIntArray.put(R.id.tv_underline_price, 7);
        sparseIntArray.put(R.id.ll_mark, 8);
        sparseIntArray.put(R.id.tv_count_down_mark, 9);
        sparseIntArray.put(R.id.v_dividing_line, 10);
        sparseIntArray.put(R.id.tv_text_mark, 11);
        sparseIntArray.put(R.id.cl_benefits, 12);
        sparseIntArray.put(R.id.rv_benefits_list, 13);
        sparseIntArray.put(R.id.vip_click_guide, 14);
        sparseIntArray.put(R.id.view_shimmer, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[12];
        RoundConstraintLayout roundConstraintLayout = (RoundConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[1];
        LinearLayout linearLayout = (LinearLayout) objArrM[8];
        NoTouchRecyclerView noTouchRecyclerView = (NoTouchRecyclerView) objArrM[13];
        CountDownText countDownText = (CountDownText) objArrM[9];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        TextView textView = (TextView) objArrM[11];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[7];
        PriceAnimTextView priceAnimTextView = (PriceAnimTextView) objArrM[6];
        View view2 = (View) objArrM[10];
        View view3 = (View) objArrM[15];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[14];
        this.q = constraintLayout;
        this.r = roundConstraintLayout;
        this.s = imageView;
        this.t = linearLayout;
        this.u = noTouchRecyclerView;
        this.v = countDownText;
        this.w = appCompatTextView;
        this.x = textView;
        this.y = appCompatTextView2;
        this.z = obliqueLineTextView;
        this.A = priceAnimTextView;
        this.B = view2;
        this.C = view3;
        this.D = lottieAnimationView;
        this.E = -1L;
        roundConstraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.E = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.E = 1L;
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
