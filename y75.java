package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.widget.DiscoverFlowTagLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y75 extends w7b {
    public static final SparseIntArray w;
    public final ImageView q;
    public final LinearLayout r;
    public final DiscoverFlowTagLayout s;
    public final TextView t;
    public final TextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.ll_expand, 2);
        sparseIntArray.put(R.id.tv_expand, 3);
        sparseIntArray.put(R.id.iv_expand, 4);
        sparseIntArray.put(R.id.rlv_tags, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        ImageView imageView = (ImageView) objArrM[4];
        LinearLayout linearLayout = (LinearLayout) objArrM[2];
        DiscoverFlowTagLayout discoverFlowTagLayout = (DiscoverFlowTagLayout) objArrM[5];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[1];
        this.q = imageView;
        this.r = linearLayout;
        this.s = discoverFlowTagLayout;
        this.t = textView;
        this.u = textView2;
        this.v = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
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
