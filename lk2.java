package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.HDExperienceToWatchTopHintView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lk2 extends w7b {
    public static final SparseIntArray t;
    public final HDExperienceToWatchTopHintView q;
    public final FrameLayout r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.continueView, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 2, null, t);
        HDExperienceToWatchTopHintView hDExperienceToWatchTopHintView = (HDExperienceToWatchTopHintView) objArrM[1];
        this.q = hDExperienceToWatchTopHintView;
        this.s = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.r = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.s = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.s = 1L;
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
