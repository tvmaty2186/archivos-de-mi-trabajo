package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.IaaVipOutDisplayRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kc5 extends w7b {
    public static final SparseIntArray t;
    public final FrameLayout q;
    public final IaaVipOutDisplayRecyclerView r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.rv_list, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 2, null, t);
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        IaaVipOutDisplayRecyclerView iaaVipOutDisplayRecyclerView = (IaaVipOutDisplayRecyclerView) objArrM[1];
        this.q = frameLayout;
        this.r = iaaVipOutDisplayRecyclerView;
        this.s = -1L;
        frameLayout.setTag(null);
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
