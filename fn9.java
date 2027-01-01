package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewParent;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fn9 implements Runnable {
    public final View a;
    public final /* synthetic */ SlidingPaneLayout b;

    public fn9(SlidingPaneLayout slidingPaneLayout, View view) {
        this.b = slidingPaneLayout;
        this.a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a;
        ViewParent parent = view.getParent();
        SlidingPaneLayout slidingPaneLayout = this.b;
        if (parent == slidingPaneLayout) {
            view.setLayerType(0, null);
            int i2 = SlidingPaneLayout.t;
            Paint paint = ((SlidingPaneLayout.LayoutParams) view.getLayoutParams()).d;
            WeakHashMap weakHashMap = d7b.a;
            view.setLayerPaint(paint);
        }
        slidingPaneLayout.s.remove(this);
    }
}
