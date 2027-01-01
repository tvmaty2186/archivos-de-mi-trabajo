package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nfb extends mfb {
    public static final SparseIntArray A;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.iv_left_option_bg, 5);
        sparseIntArray.put(R.id.tv_left_option, 6);
        sparseIntArray.put(R.id.iv_right_option_bg, 7);
        sparseIntArray.put(R.id.tv_right_option, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public nfb(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 9, A);
        super(null, viewArr[0], (FrameLayout) objArrN[0], (FrameLayout) objArrN[1], (ImageView) objArrN[2], (View) objArrN[5], (ImageView) objArrN[4], (View) objArrN[7], (AppCompatTextView) objArrN[6], (AppCompatTextView) objArrN[8], (AppCompatTextView) objArrN[3]);
        this.z = -1L;
        this.q.setTag(null);
        this.r.setTag(null);
        this.s.setTag(null);
        this.u.setTag(null);
        this.y.setTag(null);
        t(viewArr);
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
