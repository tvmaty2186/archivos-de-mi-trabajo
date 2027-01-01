package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o6 extends w7b {
    public static final SparseIntArray A;
    public static final rl7 z;
    public final LottieAnimationView q;
    public final LoadFailView r;
    public final SmartRefreshLayout s;
    public final RecyclerView t;
    public final uw4 u;
    public final TextView v;
    public final View w;
    public final View x;
    public long y;

    static {
        rl7 rl7Var = new rl7(9);
        z = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_bar"}, new int[]{R.layout.include_title_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.v_filter, 2);
        sparseIntArray.put(R.id.tv_filter, 3);
        sparseIntArray.put(R.id.iv_filter, 4);
        sparseIntArray.put(R.id.v_filter_divider, 5);
        sparseIntArray.put(R.id.refresh_view, 6);
        sparseIntArray.put(R.id.rlv_record, 7);
        sparseIntArray.put(R.id.loadFailView, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 9, z, A);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[4];
        LoadFailView loadFailView = (LoadFailView) objArrM[8];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[6];
        RecyclerView recyclerView = (RecyclerView) objArrM[7];
        uw4 uw4Var = (uw4) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        View view2 = (View) objArrM[2];
        View view3 = (View) objArrM[5];
        this.q = lottieAnimationView;
        this.r = loadFailView;
        this.s = smartRefreshLayout;
        this.t = recyclerView;
        this.u = uw4Var;
        this.v = textView;
        this.w = view2;
        this.x = view3;
        this.y = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (uw4Var != null) {
            uw4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
        this.u.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.y != 0) {
                    return true;
                }
                return this.u.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 2L;
        }
        this.u.k();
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
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.u.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
