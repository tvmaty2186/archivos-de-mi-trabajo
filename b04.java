package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b04 extends w7b {
    public static final SparseIntArray z;
    public final ImageView q;
    public final LoadFailView r;
    public final XSlidingTabLayout2 s;
    public final View t;
    public final View u;
    public final ContinueWatchCardView v;
    public final ViewPager2 w;
    public a x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.view_page2, 3);
        sparseIntArray.put(R.id.tab_layout, 4);
        sparseIntArray.put(R.id.table, 5);
        sparseIntArray.put(R.id.iv_search, 6);
        sparseIntArray.put(R.id.v_continue_watch, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b04(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, null, z);
        ImageView imageView = (ImageView) objArrM[6];
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) objArrM[4];
        View view2 = (View) objArrM[5];
        View view3 = (View) objArrM[1];
        ContinueWatchCardView continueWatchCardView = (ContinueWatchCardView) objArrM[7];
        ViewPager2 viewPager2 = (ViewPager2) objArrM[3];
        this.q = imageView;
        this.r = loadFailView;
        this.s = xSlidingTabLayout2;
        this.t = view2;
        this.u = view3;
        this.v = continueWatchCardView;
        this.w = viewPager2;
        this.y = -1L;
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        a aVar = this.x;
        long j2 = 4 & j;
        int i2 = j2 != 0 ? z69.b : 0;
        long j3 = j & 7;
        UIStatus uIStatus = null;
        if (j3 != 0) {
            mr6 mr6Var = aVar != null ? aVar.g : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j3 != 0) {
            c6b.f(this.r, uIStatus);
        }
        if (j2 != 0) {
            c6b.a(this.u, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 4L;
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
            this.y |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.x = (a) obj;
        synchronized (this) {
            this.y |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
