package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nj2 extends w7b {
    public static final SparseIntArray A;
    public final ConstraintLayout q;
    public final AppCompatImageView r;
    public final RoundImageView s;
    public final LottieAnimationView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.cl_sub_view, 1);
        sparseIntArray.put(R.id.cl_content1, 2);
        sparseIntArray.put(R.id.tv_earned_coupons, 3);
        sparseIntArray.put(R.id.tv_coupons_use_desc, 4);
        sparseIntArray.put(R.id.iv_episode_cover, 5);
        sparseIntArray.put(R.id.view_border_color, 6);
        sparseIntArray.put(R.id.tv_coupons_use_time, 7);
        sparseIntArray.put(R.id.cl_content2, 8);
        sparseIntArray.put(R.id.tv_claim_coupon, 9);
        sparseIntArray.put(R.id.svga_fireworks, 10);
        sparseIntArray.put(R.id.iv_close, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[11];
        RoundImageView roundImageView = (RoundImageView) objArrM[5];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[10];
        TextView textView = (TextView) objArrM[9];
        TextView textView2 = (TextView) objArrM[4];
        TextView textView3 = (TextView) objArrM[7];
        TextView textView4 = (TextView) objArrM[3];
        View view2 = (View) objArrM[6];
        this.q = constraintLayout;
        this.r = appCompatImageView;
        this.s = roundImageView;
        this.t = lottieAnimationView;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
        this.y = view2;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 1L;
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
