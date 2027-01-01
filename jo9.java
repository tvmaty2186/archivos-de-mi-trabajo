package defpackage;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jo9 implements Runnable {
    public int a;
    public float b;
    public long c = 0;
    public long d = AnimationUtils.currentAnimationTimeMillis();
    public final /* synthetic */ SmartRefreshLayout e;

    public jo9(SmartRefreshLayout smartRefreshLayout, float f) {
        this.e = smartRefreshLayout;
        this.b = f;
        this.a = smartRefreshLayout.b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.e;
        si5 si5Var = smartRefreshLayout.y0;
        if (smartRefreshLayout.H0 != this || smartRefreshLayout.z0.isFinishing) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = jCurrentAnimationTimeMillis - this.d;
        float fPow = (float) (Math.pow(0.9800000190734863d, (jCurrentAnimationTimeMillis - this.c) / 100.0f) * ((double) this.b));
        this.b = fPow;
        float f = ((j * 1.0f) / 1000.0f) * fPow;
        if (Math.abs(f) <= 1.0f) {
            smartRefreshLayout.H0 = null;
            return;
        }
        this.d = jCurrentAnimationTimeMillis;
        int i2 = (int) (this.a + f);
        this.a = i2;
        if (smartRefreshLayout.b * i2 > 0) {
            si5Var.v(i2, true);
            smartRefreshLayout.x0.postDelayed(this, 10L);
            return;
        }
        smartRefreshLayout.H0 = null;
        si5Var.v(0, true);
        View view = smartRefreshLayout.v0.c;
        int i3 = (int) (-this.b);
        float f2 = ko9.a;
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i3);
        } else if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i3);
        } else if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i3);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).k(i3);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i3);
        }
        if (!smartRefreshLayout.E0 || f <= 0.0f) {
            return;
        }
        smartRefreshLayout.E0 = false;
    }
}
