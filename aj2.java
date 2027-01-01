package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class aj2 extends w7b {
    public static final SparseIntArray v;
    public final ImageView q;
    public final AppCompatTextView r;
    public final AppCompatTextView s;
    public final FrameLayout t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.cl_root, 1);
        sparseIntArray.put(R.id.iv_status, 2);
        sparseIntArray.put(R.id.tv_message, 3);
        sparseIntArray.put(R.id.tv_action, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, v);
        ImageView imageView = (ImageView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        this.q = imageView;
        this.r = appCompatTextView;
        this.s = appCompatTextView2;
        this.u = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.t = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 1L;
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
