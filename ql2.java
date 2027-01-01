package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.SpeedRateView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ql2 extends w7b {
    public static final SparseIntArray v;
    public final ImageView q;
    public final SpeedRateView r;
    public final TextView s;
    public final View t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.fl_close, 2);
        sparseIntArray.put(R.id.v_bg, 3);
        sparseIntArray.put(R.id.speed_rate, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, v);
        ImageView imageView = (ImageView) objArrM[2];
        SpeedRateView speedRateView = (SpeedRateView) objArrM[4];
        TextView textView = (TextView) objArrM[1];
        View view2 = (View) objArrM[3];
        this.q = imageView;
        this.r = speedRateView;
        this.s = textView;
        this.t = view2;
        this.u = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
