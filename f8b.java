package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f8b extends w7b {
    public static final SparseIntArray x;
    public final LottieAnimationView q;
    public final LottieAnimationView r;
    public final TextView s;
    public final TextView t;
    public final View u;
    public final View v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.v_filter, 1);
        sparseIntArray.put(R.id.v_sort, 2);
        sparseIntArray.put(R.id.tv_filter, 3);
        sparseIntArray.put(R.id.iv_filter, 4);
        sparseIntArray.put(R.id.tv_sort, 5);
        sparseIntArray.put(R.id.iv_sort, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8b(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[4];
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) objArrM[6];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[5];
        View view2 = (View) objArrM[1];
        View view3 = (View) objArrM[2];
        this.q = lottieAnimationView;
        this.r = lottieAnimationView2;
        this.s = textView;
        this.t = textView2;
        this.u = view2;
        this.v = view3;
        this.w = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
