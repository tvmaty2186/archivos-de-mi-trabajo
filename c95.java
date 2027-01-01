package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import com.newleaf.app.android.victor.view.HallBannerIndicatorView;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c95 extends w7b {
    public static final SparseIntArray v;
    public final BannerRecyclerView q;
    public final RoundFrameLayout r;
    public final LinearLayout s;
    public final HallBannerIndicatorView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.banner_container, 1);
        sparseIntArray.put(R.id.banner, 2);
        sparseIntArray.put(R.id.indicator, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, v);
        BannerRecyclerView bannerRecyclerView = (BannerRecyclerView) objArrM[2];
        RoundFrameLayout roundFrameLayout = (RoundFrameLayout) objArrM[1];
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        HallBannerIndicatorView hallBannerIndicatorView = (HallBannerIndicatorView) objArrM[3];
        this.q = bannerRecyclerView;
        this.r = roundFrameLayout;
        this.s = linearLayout;
        this.t = hallBannerIndicatorView;
        this.u = -1L;
        linearLayout.setTag(null);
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
