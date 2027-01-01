package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.foryou.view.RecyclerViewAtForYou;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.e;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tz3 extends w7b {
    public static final SparseIntArray y;
    public final LoadFailView q;
    public final LottieAnimationView r;
    public final VictorRefreshLayoutV3 s;
    public final RecyclerViewAtForYou t;
    public final SmartRefreshLayout u;
    public final View v;
    public e w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 3);
        sparseIntArray.put(R.id.rv_list, 4);
        sparseIntArray.put(R.id.lottie_loading_view, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 6, null, y);
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[5];
        VictorRefreshLayoutV3 victorRefreshLayoutV3 = (VictorRefreshLayoutV3) objArrM[0];
        RecyclerViewAtForYou recyclerViewAtForYou = (RecyclerViewAtForYou) objArrM[4];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[3];
        View view2 = (View) objArrM[1];
        this.q = loadFailView;
        this.r = lottieAnimationView;
        this.s = victorRefreshLayoutV3;
        this.t = recyclerViewAtForYou;
        this.u = smartRefreshLayout;
        this.v = view2;
        this.x = -1L;
        loadFailView.setTag(null);
        victorRefreshLayoutV3.setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        e eVar = this.w;
        long j2 = 4 & j;
        int i2 = j2 != 0 ? z69.b : 0;
        long j3 = j & 7;
        UIStatus uIStatus = null;
        if (j3 != 0) {
            mr6 mr6Var = eVar != null ? eVar.f2051h : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j3 != 0) {
            c6b.f(this.q, uIStatus);
        }
        if (j2 != 0) {
            c6b.a(this.v, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 4L;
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
            this.x |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.w = (e) obj;
        synchronized (this) {
            this.x |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
