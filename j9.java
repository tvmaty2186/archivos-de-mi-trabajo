package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j9 extends w7b {
    public static final SparseIntArray w;
    public final ConstraintLayout q;
    public final FragmentContainerView r;
    public final FragmentContainerView s;
    public final FragmentContainerView t;
    public final LoadFailView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.fl_unlock_helper, 1);
        sparseIntArray.put(R.id.fl_read, 2);
        sparseIntArray.put(R.id.fl_control, 3);
        sparseIntArray.put(R.id.load_fail_view, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM[3];
        FragmentContainerView fragmentContainerView2 = (FragmentContainerView) objArrM[2];
        FragmentContainerView fragmentContainerView3 = (FragmentContainerView) objArrM[1];
        LoadFailView loadFailView = (LoadFailView) objArrM[4];
        this.q = constraintLayout;
        this.r = fragmentContainerView;
        this.s = fragmentContainerView2;
        this.t = fragmentContainerView3;
        this.u = loadFailView;
        this.v = -1L;
        constraintLayout.setTag(null);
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
