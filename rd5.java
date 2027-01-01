package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rd5 extends w7b {
    public static final SparseIntArray s;
    public final FrameLayout q;
    public long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(R.id.tv_view_all, 1);
        sparseIntArray.put(R.id.iv_view_all_container, 2);
        sparseIntArray.put(R.id.iv_view_all, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, s);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        FrameLayout frameLayout = (FrameLayout) objArrM[2];
        this.q = frameLayout;
        this.r = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.r = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.r != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.r = 1L;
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
