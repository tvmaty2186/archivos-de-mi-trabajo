package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q75 extends w7b {
    public static final SparseIntArray t;
    public final AppCompatTextView q;
    public final AppCompatTextView r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.tv_description, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 3, null, t);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[1];
        this.q = appCompatTextView;
        this.r = appCompatTextView2;
        this.s = -1L;
        ((LinearLayout) objArrM[0]).setTag(null);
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
