package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j14 extends w7b {
    public static final rl7 C;
    public static final SparseIntArray D;
    public k A;
    public long B;
    public final FrameLayout q;
    public final vw4 r;
    public final ImageView s;
    public final ImageView t;
    public final LinearLayout u;
    public final FrameLayout v;
    public final LinearLayout w;
    public final LoadFailView x;
    public final RecyclerViewAtViewPager2 y;
    public final SmartRefreshLayout z;

    static {
        rl7 rl7Var = new rl7(11);
        C = rl7Var;
        rl7Var.g0(0, new int[]{2}, new String[]{"include_title_playing_detail"}, new int[]{R.layout.include_title_playing_detail});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.fl_mask, 3);
        sparseIntArray.put(R.id.iv_bg_pic, 4);
        sparseIntArray.put(R.id.smart_layout, 5);
        sparseIntArray.put(R.id.rv_list, 6);
        sparseIntArray.put(R.id.ll_playing_detail_tab_bar, 7);
        sparseIntArray.put(R.id.ll_detail_collect, 8);
        sparseIntArray.put(R.id.iv_detail_collect, 9);
        sparseIntArray.put(R.id.ll_continue_watch, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j14(View view) {
        super(view, 2, null);
        Object[] objArrM = w7b.m(view, 11, C, D);
        FrameLayout frameLayout = (FrameLayout) objArrM[3];
        vw4 vw4Var = (vw4) objArrM[2];
        ImageView imageView = (ImageView) objArrM[4];
        ImageView imageView2 = (ImageView) objArrM[9];
        LinearLayout linearLayout = (LinearLayout) objArrM[10];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[8];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[7];
        LoadFailView loadFailView = (LoadFailView) objArrM[1];
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = (RecyclerViewAtViewPager2) objArrM[6];
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) objArrM[5];
        this.q = frameLayout;
        this.r = vw4Var;
        this.s = imageView;
        this.t = imageView2;
        this.u = linearLayout;
        this.v = frameLayout2;
        this.w = linearLayout2;
        this.x = loadFailView;
        this.y = recyclerViewAtViewPager2;
        this.z = smartRefreshLayout;
        this.B = -1L;
        if (vw4Var != null) {
            vw4Var.f4466i = this;
        }
        loadFailView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        k kVar = this.A;
        long j2 = j & 13;
        UIStatus uIStatus = null;
        if (j2 != 0) {
            mr6 mr6Var = kVar != null ? kVar.j : null;
            v(0, mr6Var);
            if (mr6Var != null) {
                uIStatus = (UIStatus) mr6Var.getValue();
            }
        }
        if (j2 != 0) {
            c6b.f(this.x, uIStatus);
        }
        this.r.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.r.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 8L;
        }
        this.r.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.r.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.A = (k) obj;
        synchronized (this) {
            this.B |= 4;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
