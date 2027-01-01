package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.h;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.WebViewAtViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mz3 extends w7b {
    public static final SparseIntArray u;
    public final LoadFailView q;
    public final View r;
    public h s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.web_container, 2);
        sparseIntArray.put(R.id.view_title_mask, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 4, null, u);
        WebViewAtViewPager2 webViewAtViewPager2 = (WebViewAtViewPager2) objArrM[0];
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        View view2 = (View) objArrM[3];
        this.q = loadFailView;
        this.r = view2;
        this.t = -1L;
        webViewAtViewPager2.setTag(null);
        loadFailView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.t;
            this.t = 0L;
        }
        h hVar = this.s;
        long j2 = j & 7;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = hVar != null ? hVar.l : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.e(this.q, uIStatus);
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
            this.t = 4L;
        }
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
            this.t |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.s = (h) obj;
        synchronized (this) {
            this.t |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
