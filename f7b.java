package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f7b extends e7b {
    public static final SparseIntArray x;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.view_mask, 1);
        sparseIntArray.put(R.id.lottie_view, 2);
        sparseIntArray.put(R.id.tv_desc, 3);
        sparseIntArray.put(R.id.iv_icon_coin, 4);
        sparseIntArray.put(R.id.tv_coins, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f7b(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 6, x);
        super(null, viewArr[0], (ImageView) objArrN[4], (LottieAnimationView) objArrN[2], (ConstraintLayout) objArrN[0], (TextView) objArrN[5], (TextView) objArrN[3], (View) objArrN[1]);
        this.w = -1L;
        this.s.setTag(null);
        t(viewArr);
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
