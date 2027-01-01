package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xe5 extends w7b {
    public static final SparseIntArray u;
    public final AppCompatTextView q;
    public final View r;
    public final View s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.v_line_start, 1);
        sparseIntArray.put(R.id.tv_divider, 2);
        sparseIntArray.put(R.id.v_line_end, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, u);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        View view2 = (View) objArrM[3];
        View view3 = (View) objArrM[1];
        this.q = appCompatTextView;
        this.r = view2;
        this.s = view3;
        this.t = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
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
