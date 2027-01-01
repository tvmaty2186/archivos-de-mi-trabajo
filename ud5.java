package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ud5 extends w7b {
    public static final SparseIntArray t;
    public g89 q;
    public final AppCompatTextView r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.iv_img, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 3, null, t);
        this.s = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        this.r = appCompatTextView;
        appCompatTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.s;
            this.s = 0L;
        }
        g89 g89Var = this.q;
        long j2 = j & 3;
        String str = (j2 == 0 || g89Var == null) ? null : g89Var.a;
        if (j2 != 0) {
            sa2.O(this.r, str);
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
            this.s = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.q = (g89) obj;
        synchronized (this) {
            this.s |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
