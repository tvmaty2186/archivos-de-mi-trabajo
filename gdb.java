package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.bannertextview.TextBannerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gdb extends w7b {
    public static final SparseIntArray D;
    public final TextView A;
    public final View B;
    public long C;
    public final View q;
    public final View r;
    public final ConstraintLayout s;
    public final MotionLayout t;
    public final RoundImageView u;
    public final RoundImageView v;
    public final ImageView w;
    public final ImageView x;
    public final TextView y;
    public final TextBannerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.view_small_level_bg, 2);
        sparseIntArray.put(R.id.iv_image, 3);
        sparseIntArray.put(R.id.tv_promotion_title, 4);
        sparseIntArray.put(R.id.tv_promotion_desc, 5);
        sparseIntArray.put(R.id.action_bg1, 6);
        sparseIntArray.put(R.id.action_bg2, 7);
        sparseIntArray.put(R.id.tv_promotion_action, 8);
        sparseIntArray.put(R.id.iv_promotion_pop1_close, 9);
        sparseIntArray.put(R.id.iv_large_image, 10);
        sparseIntArray.put(R.id.iv_promotion_close, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gdb(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 12, D);
        View view = viewArr[0];
        View view2 = (View) objArrN[6];
        View view3 = (View) objArrN[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrN[1];
        MotionLayout motionLayout = (MotionLayout) objArrN[0];
        RoundImageView roundImageView = (RoundImageView) objArrN[3];
        RoundImageView roundImageView2 = (RoundImageView) objArrN[10];
        ImageView imageView = (ImageView) objArrN[11];
        ImageView imageView2 = (ImageView) objArrN[9];
        TextView textView = (TextView) objArrN[8];
        TextBannerView textBannerView = (TextBannerView) objArrN[5];
        TextView textView2 = (TextView) objArrN[4];
        View view4 = (View) objArrN[2];
        super(view, 0, null);
        this.q = view2;
        this.r = view3;
        this.s = constraintLayout;
        this.t = motionLayout;
        this.u = roundImageView;
        this.v = roundImageView2;
        this.w = imageView;
        this.x = imageView2;
        this.y = textView;
        this.z = textBannerView;
        this.A = textView2;
        this.B = view4;
        this.C = -1L;
        constraintLayout.setTag(null);
        motionLayout.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 1L;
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
