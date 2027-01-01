package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleShimmerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j8b extends i8b {
    public long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public j8b(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 3, null);
        super(null, viewArr[0], (EarnRewardBubbleShimmerView) objArrN[2], (TextView) objArrN[0], (View) objArrN[1]);
        this.t = -1L;
        this.q.setTag(null);
        this.r.setTag(null);
        this.s.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.t = 1L;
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
