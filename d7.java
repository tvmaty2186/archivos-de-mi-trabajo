package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d7 extends w7b {
    public static final SparseIntArray v;
    public final FragmentContainerView q;
    public final FragmentContainerView r;
    public final FragmentContainerView s;
    public final LoadFailView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.fl_unlock_helper, 1);
        sparseIntArray.put(R.id.fl_read, 2);
        sparseIntArray.put(R.id.fl_control, 3);
        sparseIntArray.put(R.id.load_fail_view, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, v);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM[3];
        FragmentContainerView fragmentContainerView2 = (FragmentContainerView) objArrM[2];
        FragmentContainerView fragmentContainerView3 = (FragmentContainerView) objArrM[1];
        LoadFailView loadFailView = (LoadFailView) objArrM[4];
        this.q = fragmentContainerView;
        this.r = fragmentContainerView2;
        this.s = fragmentContainerView3;
        this.t = loadFailView;
        this.u = -1L;
        constraintLayout.setTag(null);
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
