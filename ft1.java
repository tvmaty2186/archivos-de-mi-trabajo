package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ft1 extends et1 {
    public static final SparseIntArray s;
    public final FrameLayout q;
    public long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(R.id.ll_split_container, 1);
        sparseIntArray.put(R.id.tv_day, 2);
        sparseIntArray.put(R.id.tv_hour, 3);
        sparseIntArray.put(R.id.tv_minute, 4);
        sparseIntArray.put(R.id.tv_second, 5);
        sparseIntArray.put(R.id.tv_inline_countdown, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft1(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, s);
        this.r = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.q = frameLayout;
        frameLayout.setTag(null);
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
