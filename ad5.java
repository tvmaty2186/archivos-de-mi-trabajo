package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.AutoSizeWrapContentTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ad5 extends w7b {
    public static final SparseIntArray t;
    public final AutoSizeWrapContentTextView q;
    public final AutoSizeWrapContentTextView r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.tv_subtitle, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 3, null, t);
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        AutoSizeWrapContentTextView autoSizeWrapContentTextView = (AutoSizeWrapContentTextView) objArrM[2];
        AutoSizeWrapContentTextView autoSizeWrapContentTextView2 = (AutoSizeWrapContentTextView) objArrM[1];
        this.q = autoSizeWrapContentTextView;
        this.r = autoSizeWrapContentTextView2;
        this.s = -1L;
        linearLayout.setTag(null);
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
