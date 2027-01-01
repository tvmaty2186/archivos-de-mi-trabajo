package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.RewardGuideView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class im2 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final View q;
    public final FrameLayout r;
    public final RewardGuideView s;
    public final LottieAnimationView t;
    public final LottieAnimationView u;
    public final TextView v;
    public final TextView w;
    public final FrameLayout x;
    public final TextView y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.custom_view, 1);
        sparseIntArray.put(R.id.tv_reward_tab_highlight, 2);
        sparseIntArray.put(R.id.lottie_view, 3);
        sparseIntArray.put(R.id.lottie_view2, 4);
        sparseIntArray.put(R.id.cl_tips, 5);
        sparseIntArray.put(R.id.tv_tips_layout, 6);
        sparseIntArray.put(R.id.tv_tips_view, 7);
        sparseIntArray.put(R.id.tv_count_down, 8);
        sparseIntArray.put(R.id.arrow_view, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, B);
        View view2 = (View) objArrM[9];
        FrameLayout frameLayout = (FrameLayout) objArrM[5];
        RewardGuideView rewardGuideView = (RewardGuideView) objArrM[1];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[3];
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) objArrM[4];
        TextView textView = (TextView) objArrM[8];
        TextView textView2 = (TextView) objArrM[2];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[6];
        TextView textView3 = (TextView) objArrM[7];
        this.q = view2;
        this.r = frameLayout;
        this.s = rewardGuideView;
        this.t = lottieAnimationView;
        this.u = lottieAnimationView2;
        this.v = textView;
        this.w = textView2;
        this.x = frameLayout2;
        this.y = textView3;
        this.A = -1L;
        FrameLayout frameLayout3 = (FrameLayout) objArrM[0];
        this.z = frameLayout3;
        frameLayout3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.A = 1L;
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
