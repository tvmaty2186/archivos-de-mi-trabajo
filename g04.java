package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g04 extends w7b {
    public static final SparseIntArray w;
    public final LinearLayout q;
    public final LottieAnimationView r;
    public final TextView s;
    public final AppCompatTextView t;
    public final FrameLayout u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.tv_tips, 1);
        sparseIntArray.put(R.id.ll_count_down, 2);
        sparseIntArray.put(R.id.tv_count_down, 3);
        sparseIntArray.put(R.id.svg_count_down, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g04(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, w);
        LinearLayout linearLayout = (LinearLayout) objArrM[2];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[4];
        TextView textView = (TextView) objArrM[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        this.q = linearLayout;
        this.r = lottieAnimationView;
        this.s = textView;
        this.t = appCompatTextView;
        this.v = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.u = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
