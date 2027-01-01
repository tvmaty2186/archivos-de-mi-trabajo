package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class sw4 extends w7b {
    public static final SparseIntArray w;
    public final FrameLayout q;
    public final ImageView r;
    public final LinearLayout s;
    public final View t;
    public final AppCompatTextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.fl_back, 2);
        sparseIntArray.put(R.id.iv_back, 3);
        sparseIntArray.put(R.id.tv_title, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw4(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, w);
        FrameLayout frameLayout = (FrameLayout) objArrM[2];
        ImageView imageView = (ImageView) objArrM[3];
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        View view2 = (View) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        this.q = frameLayout;
        this.r = imageView;
        this.s = linearLayout;
        this.t = view2;
        this.u = appCompatTextView;
        this.v = -1L;
        linearLayout.setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.t, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
