package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.view.RecyclerViewAtBottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j6b extends i6b {
    public long s;

    /* JADX WARN: Illegal instructions before constructor call */
    public j6b(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 2, null);
        super(null, viewArr[0], (RecyclerViewAtBottomSheetBehavior) objArrN[1], (RecyclerView) objArrN[0]);
        this.s = -1L;
        this.q.setTag(null);
        this.r.setTag(null);
        t(viewArr);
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
