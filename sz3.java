package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.foryou.view.RecyclerViewAtForYou;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sz3 extends w7b {
    public static final SparseIntArray A;
    public final ConstraintLayout q;
    public final LoadFailView r;
    public final LottieAnimationView s;
    public final VictorRefreshLayoutV3 t;
    public final RecyclerViewAtForYou u;
    public final SmartRefreshLayout v;
    public final View w;
    public final TextView x;
    public d y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 3);
        sparseIntArray.put(R.id.rv_list, 4);
        sparseIntArray.put(R.id.cl_coupon_view, 5);
        sparseIntArray.put(R.id.iv_icon_coupons, 6);
        sparseIntArray.put(R.id.tv_my_coupons, 7);
        sparseIntArray.put(R.id.iv_right_arrow, 8);
        sparseIntArray.put(R.id.lottie_loading_view, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz3(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 10, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[5];
        LoadFailView loadFailView = (LoadFailView) objArrM[2];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[9];
        VictorRefreshLayoutV3 victorRefreshLayoutV3 = (VictorRefreshLayoutV3) objArrM[0];
        RecyclerViewAtForYou recyclerViewAtForYou = (RecyclerViewAtForYou) objArrM[4];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[3];
        View view2 = (View) objArrM[1];
        TextView textView = (TextView) objArrM[7];
        this.q = constraintLayout;
        this.r = loadFailView;
        this.s = lottieAnimationView;
        this.t = victorRefreshLayoutV3;
        this.u = recyclerViewAtForYou;
        this.v = smartRefreshLayout;
        this.w = view2;
        this.x = textView;
        this.z = -1L;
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
            j = this.z;
            this.z = 0L;
        }
        d dVar = this.y;
        long j2 = 4 & j;
        int i2 = j2 != 0 ? z69.b : 0;
        long j3 = j & 7;
        UIStatus uIStatus = null;
        if (j3 != 0) {
            mr6 mr6Var = dVar != null ? dVar.g : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j3 != 0) {
            c6b.f(this.r, uIStatus);
        }
        if (j2 != 0) {
            c6b.a(this.w, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 4L;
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
            this.z |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.y = (d) obj;
        synchronized (this) {
            this.z |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
