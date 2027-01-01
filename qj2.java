package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qj2 extends w7b {
    public static final SparseIntArray D;
    public final View A;
    public final View B;
    public long C;
    public final ConstraintLayout q;
    public final FrameLayout r;
    public final FrameLayout s;
    public final ImageView t;
    public final RoundImageView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.cl_sub_view, 1);
        sparseIntArray.put(R.id.view_bottom_bg2, 2);
        sparseIntArray.put(R.id.iv_coupon_cover, 3);
        sparseIntArray.put(R.id.view_cover_mask, 4);
        sparseIntArray.put(R.id.view_bottom_bg, 5);
        sparseIntArray.put(R.id.tv_enjoyed_episode_question, 6);
        sparseIntArray.put(R.id.tv_feedback_episode_desc, 7);
        sparseIntArray.put(R.id.fl_enjoyed_no_view, 8);
        sparseIntArray.put(R.id.tv_enjoyed_yes, 9);
        sparseIntArray.put(R.id.fl_enjoyed_yes_view, 10);
        sparseIntArray.put(R.id.tv_enjoyed_no, 11);
        sparseIntArray.put(R.id.iv_close, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, D);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        FrameLayout frameLayout = (FrameLayout) objArrM[8];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[10];
        ImageView imageView = (ImageView) objArrM[12];
        RoundImageView roundImageView = (RoundImageView) objArrM[3];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[11];
        TextView textView3 = (TextView) objArrM[9];
        TextView textView4 = (TextView) objArrM[7];
        View view2 = (View) objArrM[5];
        View view3 = (View) objArrM[2];
        View view4 = (View) objArrM[4];
        this.q = constraintLayout;
        this.r = frameLayout;
        this.s = frameLayout2;
        this.t = imageView;
        this.u = roundImageView;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
        this.y = textView4;
        this.z = view2;
        this.A = view3;
        this.B = view4;
        this.C = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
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
