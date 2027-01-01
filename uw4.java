package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class uw4 extends w7b {
    public static final SparseIntArray x;
    public final FrameLayout q;
    public final FrameLayout r;
    public final ImageView s;
    public final LinearLayout t;
    public final View u;
    public final AppCompatTextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.fl_back, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.fl_more, 4);
        sparseIntArray.put(R.id.iv_more, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw4(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, x);
        FrameLayout frameLayout = (FrameLayout) objArrM[2];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[4];
        ImageView imageView = (ImageView) objArrM[5];
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        View view2 = (View) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[3];
        this.q = frameLayout;
        this.r = frameLayout2;
        this.s = imageView;
        this.t = linearLayout;
        this.u = view2;
        this.v = appCompatTextView;
        this.w = -1L;
        linearLayout.setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.u, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
