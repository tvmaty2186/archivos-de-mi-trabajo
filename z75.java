package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z75 extends w7b {
    public static final SparseIntArray v;
    public final ImageView q;
    public final ImageView r;
    public final TextView s;
    public final FrameLayout t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_tab, 1);
        sparseIntArray.put(R.id.iv_tab, 2);
        sparseIntArray.put(R.id.iv_red_point, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, v);
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[2];
        TextView textView = (TextView) objArrM[1];
        this.q = imageView;
        this.r = imageView2;
        this.s = textView;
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
