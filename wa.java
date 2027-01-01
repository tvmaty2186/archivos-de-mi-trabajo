package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wa extends w7b {
    public static final rl7 v;
    public static final SparseIntArray w;
    public final LoadFailView q;
    public final ProgressBar r;
    public final uw4 s;
    public final FrameLayout t;
    public long u;

    static {
        rl7 rl7Var = new rl7(5);
        v = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.webpage_frame_layout, 2);
        sparseIntArray.put(R.id.loadFailView, 3);
        sparseIntArray.put(R.id.progress_bar, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 5, v, w);
        LoadFailView loadFailView = (LoadFailView) objArrM[3];
        ProgressBar progressBar = (ProgressBar) objArrM[4];
        uw4 uw4Var = (uw4) objArrM[1];
        FrameLayout frameLayout = (FrameLayout) objArrM[2];
        this.q = loadFailView;
        this.r = progressBar;
        this.s = uw4Var;
        this.t = frameLayout;
        this.u = -1L;
        ((RelativeLayout) objArrM[0]).setTag(null);
        if (uw4Var != null) {
            uw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.u != 0) {
                    return true;
                }
                return this.s.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 2L;
        }
        this.s.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.u |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.s.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
