package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.SwitchButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class dd5 extends w7b {
    public static final SparseIntArray u;
    public final SwitchButton q;
    public final AppCompatTextView r;
    public final AppCompatTextView s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.switch_auto, 2);
        sparseIntArray.put(R.id.tv_message, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, u);
        SwitchButton switchButton = (SwitchButton) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[1];
        this.q = switchButton;
        this.r = appCompatTextView;
        this.s = appCompatTextView2;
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
