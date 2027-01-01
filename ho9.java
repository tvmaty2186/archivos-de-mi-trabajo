package defpackage;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.MotionEvent;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ho9 implements Runnable {
    public int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ SmartRefreshLayout e;

    public ho9(SmartRefreshLayout smartRefreshLayout, int i2, boolean z, boolean z2) {
        this.e = smartRefreshLayout;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SmartRefreshLayout smartRefreshLayout = this.e;
        Handler handler = smartRefreshLayout.x0;
        boolean z = this.c;
        if (i2 == 0) {
            RefreshState refreshState = smartRefreshLayout.z0;
            RefreshState refreshState2 = RefreshState.None;
            if (refreshState == refreshState2 && smartRefreshLayout.A0 == RefreshState.Loading) {
                smartRefreshLayout.A0 = refreshState2;
            } else {
                ValueAnimator valueAnimator = smartRefreshLayout.I0;
                if (valueAnimator != null && ((refreshState.isDragging || refreshState == RefreshState.LoadReleased) && refreshState.isFooter)) {
                    valueAnimator.setDuration(0L);
                    smartRefreshLayout.I0.cancel();
                    smartRefreshLayout.I0 = null;
                    if (smartRefreshLayout.y0.t(0) == null) {
                        smartRefreshLayout.y(refreshState2);
                    } else {
                        smartRefreshLayout.y(RefreshState.PullUpCanceled);
                    }
                } else if (refreshState == RefreshState.Loading && smartRefreshLayout.u0 != null && smartRefreshLayout.v0 != null) {
                    this.a = i2 + 1;
                    handler.postDelayed(this, this.b);
                    smartRefreshLayout.y(RefreshState.LoadFinish);
                    return;
                }
            }
            if (z) {
                smartRefreshLayout.B(true);
                return;
            }
            return;
        }
        int iH = smartRefreshLayout.u0.h(smartRefreshLayout, this.d);
        v57 v57Var = smartRefreshLayout.b0;
        if (v57Var != null && smartRefreshLayout.u0 != null) {
            v57Var.getClass();
        }
        if (iH < Integer.MAX_VALUE) {
            boolean z2 = z && smartRefreshLayout.H && smartRefreshLayout.b < 0 && smartRefreshLayout.v0.a();
            int i3 = smartRefreshLayout.b;
            int iMax = i3 - (z2 ? Math.max(i3, -smartRefreshLayout.k0) : 0);
            if (smartRefreshLayout.n || smartRefreshLayout.e0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (smartRefreshLayout.n) {
                    float f = smartRefreshLayout.k;
                    smartRefreshLayout.f2450i = f;
                    smartRefreshLayout.d = smartRefreshLayout.b - iMax;
                    smartRefreshLayout.n = false;
                    float f2 = smartRefreshLayout.G ? iMax : 0;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout.j, f + f2 + (smartRefreshLayout.a * 2), 0));
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout.j, smartRefreshLayout.k + f2, 0));
                }
                if (smartRefreshLayout.e0) {
                    smartRefreshLayout.d0 = 0;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout.j, smartRefreshLayout.k, 0));
                    smartRefreshLayout.e0 = false;
                    smartRefreshLayout.d = 0;
                }
            }
            handler.postDelayed(new sy0(this, iMax, 6), smartRefreshLayout.b < 0 ? iH : 0L);
        }
    }
}
