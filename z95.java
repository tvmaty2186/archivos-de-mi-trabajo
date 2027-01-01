package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.newunlock.SkuListViewStyle3;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z95 extends w7b {
    public static final SparseIntArray u;
    public final RoundConstraintLayout q;
    public final SkuListViewStyle3 r;
    public final AppCompatTextView s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.iap_view, 1);
        sparseIntArray.put(R.id.cl_view_all, 2);
        sparseIntArray.put(R.id.tv_view_all, 3);
        sparseIntArray.put(R.id.img_view_all_arrow, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, u);
        RoundConstraintLayout roundConstraintLayout = (RoundConstraintLayout) objArrM[2];
        SkuListViewStyle3 skuListViewStyle3 = (SkuListViewStyle3) objArrM[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[3];
        this.q = roundConstraintLayout;
        this.r = skuListViewStyle3;
        this.s = appCompatTextView;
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
