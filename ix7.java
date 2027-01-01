package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ix7 extends hx7 {
    public static final SparseIntArray x;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.fl_back, 3);
        sparseIntArray.put(R.id.tv_seek_time, 4);
        sparseIntArray.put(R.id.iv_play_thumbnail, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ix7(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 6, x);
        super(null, viewArr[0], (FrameLayout) objArrN[3], (RoundImageView) objArrN[5], (RelativeLayout) objArrN[2], (LinearLayout) objArrN[0], (View) objArrN[1], (TextView) objArrN[4]);
        this.w = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.u, -1, Integer.valueOf(i2));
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
