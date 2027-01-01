package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.viewexperimental.ReactVirtualViewExperimental;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class eib extends dib {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f2685i;

    public eib(FrameLayout frameLayout) {
        super(frameLayout);
        this.f2685i = new LinkedHashSet();
    }

    @Override // defpackage.dib
    public final Collection a() {
        return this.f2685i;
    }

    @Override // defpackage.dib
    public final void c(ReactVirtualViewExperimental reactVirtualViewExperimental) {
        Rect rect;
        FrameLayout frameLayout = this.f2624h;
        Rect rect2 = this.d;
        frameLayout.getDrawingRect(rect2);
        if (rect2.isEmpty()) {
            return;
        }
        Rect rect3 = this.e;
        rect3.set(rect2);
        double d = -rect3.width();
        double d2 = this.a;
        rect3.inset((int) (d * d2), (int) (((double) (-rect3.height())) * d2));
        double d3 = this.b;
        Rect rect4 = this.f;
        if (d3 > 0.0d) {
            rect4.set(rect3);
            rect4.inset((int) (((double) (-rect2.width())) * d3), (int) (((double) (-rect2.height())) * d3));
        }
        for (ReactVirtualViewExperimental reactVirtualViewExperimental2 : reactVirtualViewExperimental != null ? a.b(reactVirtualViewExperimental) : CollectionsKt.s0(this.f2685i)) {
            Rect containerRelativeRect = reactVirtualViewExperimental2.getContainerRelativeRect();
            VirtualViewMode virtualViewMode = VirtualViewMode.Hidden;
            if (hw6.j0(containerRelativeRect, rect2)) {
                virtualViewMode = (this.g == null || frameLayout.hasWindowFocus()) ? VirtualViewMode.Visible : VirtualViewMode.Prerender;
                rect = rect2;
            } else if (hw6.j0(containerRelativeRect, rect3)) {
                virtualViewMode = VirtualViewMode.Prerender;
                rect = rect3;
            } else {
                rect = this.c;
                if (d3 > 0.0d && hw6.j0(containerRelativeRect, rect4)) {
                    virtualViewMode = null;
                }
            }
            if (virtualViewMode != null) {
                reactVirtualViewExperimental2.r(virtualViewMode, rect);
            }
        }
    }
}
