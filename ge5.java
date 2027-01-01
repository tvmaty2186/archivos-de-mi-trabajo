package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.XBannerAtViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ge5 extends w7b {
    public final XBannerAtViewPager2 q;
    public long r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge5(View view) {
        super(view, 0, null);
        XBannerAtViewPager2 xBannerAtViewPager2 = (XBannerAtViewPager2) w7b.m(view, 1, null, null)[0];
        this.q = xBannerAtViewPager2;
        this.r = -1L;
        xBannerAtViewPager2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.r = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.r != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.r = 1L;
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
