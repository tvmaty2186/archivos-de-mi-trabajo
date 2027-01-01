package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class go9 implements Runnable {
    public int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ SmartRefreshLayout e;

    public go9(SmartRefreshLayout smartRefreshLayout, int i2, Boolean bool, boolean z) {
        this.e = smartRefreshLayout;
        this.b = i2;
        this.c = bool;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SmartRefreshLayout smartRefreshLayout = this.e;
        int i3 = smartRefreshLayout.f;
        ko9 ko9Var = smartRefreshLayout.z;
        si5 si5Var = smartRefreshLayout.y0;
        if (i2 == 0) {
            RefreshState refreshState = smartRefreshLayout.z0;
            RefreshState refreshState2 = RefreshState.None;
            Boolean bool = this.c;
            if (refreshState == refreshState2 && smartRefreshLayout.A0 == RefreshState.Refreshing) {
                smartRefreshLayout.A0 = refreshState2;
            } else {
                ValueAnimator valueAnimator = smartRefreshLayout.I0;
                if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                    valueAnimator.setDuration(0L);
                    smartRefreshLayout.I0.cancel();
                    smartRefreshLayout.I0 = null;
                    if (si5Var.t(0) == null) {
                        smartRefreshLayout.y(refreshState2);
                    } else {
                        smartRefreshLayout.y(RefreshState.PullDownCanceled);
                    }
                } else if (refreshState == RefreshState.Refreshing && smartRefreshLayout.t0 != null && smartRefreshLayout.v0 != null) {
                    this.a = i2 + 1;
                    smartRefreshLayout.x0.postDelayed(this, this.b);
                    smartRefreshLayout.y(RefreshState.RefreshFinish);
                    if (bool == Boolean.FALSE) {
                        smartRefreshLayout.B(false);
                    }
                }
            }
            if (bool == Boolean.TRUE) {
                smartRefreshLayout.B(true);
                return;
            }
            return;
        }
        int iH = smartRefreshLayout.t0.h(smartRefreshLayout, this.d);
        v57 v57Var = smartRefreshLayout.b0;
        if (v57Var != null && smartRefreshLayout.t0 != null) {
            v57Var.getClass();
        }
        if (iH < Integer.MAX_VALUE) {
            if (smartRefreshLayout.n || smartRefreshLayout.e0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (smartRefreshLayout.n) {
                    float f = smartRefreshLayout.k;
                    smartRefreshLayout.f2450i = f;
                    smartRefreshLayout.d = 0;
                    smartRefreshLayout.n = false;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout.j, (f + smartRefreshLayout.b) - (smartRefreshLayout.a * 2), 0));
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout.j, smartRefreshLayout.k + smartRefreshLayout.b, 0));
                }
                if (smartRefreshLayout.e0) {
                    smartRefreshLayout.d0 = 0;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout.j, smartRefreshLayout.k, 0));
                    smartRefreshLayout.e0 = false;
                    smartRefreshLayout.d = 0;
                }
            }
            int i4 = smartRefreshLayout.b;
            if (i4 <= 0) {
                if (i4 < 0) {
                    smartRefreshLayout.m(0, iH, ko9Var, i3);
                    return;
                } else {
                    si5Var.v(0, false);
                    si5Var.F(RefreshState.None);
                    return;
                }
            }
            ValueAnimator valueAnimatorM = smartRefreshLayout.m(0, iH, ko9Var, i3);
            zq8 zq8VarE = smartRefreshLayout.O ? smartRefreshLayout.v0.e(smartRefreshLayout.b) : null;
            if (valueAnimatorM == null || zq8VarE == null) {
                return;
            }
            valueAnimatorM.addUpdateListener(zq8VarE);
        }
    }
}
