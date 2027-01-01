package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u75 extends w7b {
    public static final SparseIntArray t;
    public final AppCompatImageView q;
    public final AppCompatTextView r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.tv_reason, 1);
        sparseIntArray.put(R.id.iv_selected, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 3, null, t);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        this.q = appCompatImageView;
        this.r = appCompatTextView;
        this.s = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
