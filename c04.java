package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.foryou.view.RecyclerViewAtForYou;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c04 extends w7b {
    public static final rl7 C;
    public static final SparseIntArray D;
    public final WatchTaskFloatContainer A;
    public long B;
    public final ImageView q;
    public final LoadFailView r;
    public final LottieAnimationView s;
    public final VictorRefreshLayoutV3 t;
    public final RecyclerViewAtForYou u;
    public final SmartRefreshLayout v;
    public final tw4 w;
    public final View x;
    public final geb y;
    public final View z;

    static {
        rl7 rl7Var = new rl7(12);
        C = rl7Var;
        rl7Var.g0(1, new int[]{4}, new String[]{"include_statusbar_space"}, new int[]{R.layout.include_statusbar_space});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.smart_layout, 5);
        sparseIntArray.put(R.id.rv_list, 6);
        sparseIntArray.put(R.id.view_top_mask, 7);
        sparseIntArray.put(R.id.lottie_loading_view, 8);
        sparseIntArray.put(R.id.view_stub_collect_guide, 9);
        sparseIntArray.put(R.id.view_watch_float, 10);
        sparseIntArray.put(R.id.load_fail_view, 11);
    }

    public c04(View view) {
        Object[] objArrM = w7b.m(view, 12, C, D);
        ImageView imageView = (ImageView) objArrM[3];
        LoadFailView loadFailView = (LoadFailView) objArrM[11];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[8];
        VictorRefreshLayoutV3 victorRefreshLayoutV3 = (VictorRefreshLayoutV3) objArrM[0];
        RecyclerViewAtForYou recyclerViewAtForYou = (RecyclerViewAtForYou) objArrM[6];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[5];
        tw4 tw4Var = (tw4) objArrM[4];
        View view2 = (View) objArrM[2];
        geb gebVar = new geb((ViewStub) objArrM[9]);
        View view3 = (View) objArrM[7];
        WatchTaskFloatContainer watchTaskFloatContainer = (WatchTaskFloatContainer) objArrM[10];
        super(view, 1, null);
        this.q = imageView;
        this.r = loadFailView;
        this.s = lottieAnimationView;
        this.t = victorRefreshLayoutV3;
        this.u = recyclerViewAtForYou;
        this.v = smartRefreshLayout;
        this.w = tw4Var;
        this.x = view2;
        this.y = gebVar;
        this.z = view3;
        this.A = watchTaskFloatContainer;
        this.B = -1L;
        imageView.setTag(null);
        ((ConstraintLayout) objArrM[1]).setTag(null);
        victorRefreshLayoutV3.setTag(null);
        if (tw4Var != null) {
            tw4Var.f4466i = this;
        }
        view2.setTag(null);
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        int i2;
        int iA;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        long j2 = j & 4;
        if (j2 != 0) {
            i2 = z69.b;
            iA = z69.a(60.0f) + i2;
        } else {
            i2 = 0;
            iA = 0;
        }
        if (j2 != 0) {
            c6b.a(this.q, -1, Integer.valueOf(iA));
            c6b.a(this.x, -1, Integer.valueOf(i2));
        }
        this.w.g();
        w7b w7bVar = (w7b) this.y.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.w.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 4L;
        }
        this.w.k();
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
            this.B |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.w.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
