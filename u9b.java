package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u9b extends t9b {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tv_desc, 5);
        sparseIntArray.put(R.id.iv_icon_card, 6);
        sparseIntArray.put(R.id.tv_card_num, 7);
        sparseIntArray.put(R.id.guidelines_lottile, 8);
        sparseIntArray.put(R.id.img_close_guidelines, 9);
        sparseIntArray.put(R.id.tv_options_guidelines, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u9b(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 11, B);
        View view = viewArr[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrN[2];
        FrameLayout frameLayout = (FrameLayout) objArrN[3];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrN[8];
        FrameLayout frameLayout2 = (FrameLayout) objArrN[4];
        ImageView imageView = (ImageView) objArrN[9];
        super(null, view, constraintLayout, frameLayout, lottieAnimationView, frameLayout2, imageView, (RecyclerView) objArrN[1], (TextView) objArrN[7], (TextView) objArrN[5], (TextView) objArrN[10], (TextView) objArrN[0]);
        this.A = -1L;
        this.q.setTag(null);
        this.r.setTag(null);
        this.t.setTag(null);
        this.v.setTag(null);
        this.z.setTag(null);
        t(viewArr);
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
