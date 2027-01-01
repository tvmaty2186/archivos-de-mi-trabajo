package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.virtual.VirtualViewMode;
import com.facebook.react.views.virtual.viewexperimental.ReactVirtualViewExperimental;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fib extends dib {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k55 f2775i;
    public LinkedHashSet j;
    public LinkedHashSet k;
    public HashSet l;

    public fib(FrameLayout frameLayout) {
        super(frameLayout);
        boolean z = false;
        if (!(frameLayout instanceof ReactScrollView) && (frameLayout instanceof ReactHorizontalScrollView)) {
            z = true;
        }
        this.f2775i = new k55(z);
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.l = new LinkedHashSet();
    }

    @Override // defpackage.dib
    public final Collection a() {
        return this.f2775i;
    }

    @Override // defpackage.dib
    public final void b(ReactVirtualViewExperimental reactVirtualViewExperimental) {
        this.f2775i.add(reactVirtualViewExperimental);
        c(reactVirtualViewExperimental);
    }

    @Override // defpackage.dib
    public final void c(ReactVirtualViewExperimental reactVirtualViewExperimental) {
        VirtualViewMode virtualViewMode;
        FrameLayout frameLayout = this.f2624h;
        Rect rect = this.d;
        frameLayout.getDrawingRect(rect);
        boolean zIsEmpty = rect.isEmpty();
        double d = this.b;
        Rect rect2 = this.f;
        Rect rect3 = this.e;
        if (zIsEmpty) {
            rect3.set(rect);
            rect2.set(rect3);
        } else {
            rect3.set(rect);
            double d2 = -rect3.width();
            double d3 = this.a;
            rect3.inset((int) (d2 * d3), (int) (((double) (-rect3.height())) * d3));
            rect2.set(rect3);
            rect2.inset((int) (((double) (-rect.width())) * d), (int) (((double) (-rect.height())) * d));
        }
        Rect rect4 = this.c;
        if (reactVirtualViewExperimental == null) {
            k55 k55Var = this.f2775i;
            HashSet hashSetO = k55Var.o(rect);
            HashSet hashSetO2 = k55Var.o(rect3);
            HashSet hashSetO3 = k55Var.o(rect2);
            Set setD = dg9.d(hashSetO2, hashSetO);
            Set setD2 = dg9.d(hashSetO, this.l);
            Set setD3 = dg9.d(setD, this.k);
            Set setD4 = dg9.d(this.j, hashSetO3);
            Iterator it = setD2.iterator();
            while (it.hasNext()) {
                ReactVirtualViewExperimental reactVirtualViewExperimentalL = k55Var.l((String) it.next());
                if (reactVirtualViewExperimentalL != null) {
                    reactVirtualViewExperimentalL.r(VirtualViewMode.Visible, rect);
                }
            }
            Iterator it2 = setD3.iterator();
            while (it2.hasNext()) {
                ReactVirtualViewExperimental reactVirtualViewExperimentalL2 = k55Var.l((String) it2.next());
                if (reactVirtualViewExperimentalL2 != null) {
                    reactVirtualViewExperimentalL2.r(VirtualViewMode.Prerender, rect3);
                }
            }
            Iterator it3 = setD4.iterator();
            while (it3.hasNext()) {
                ReactVirtualViewExperimental reactVirtualViewExperimentalL3 = k55Var.l((String) it3.next());
                if (reactVirtualViewExperimentalL3 != null) {
                    reactVirtualViewExperimentalL3.r(VirtualViewMode.Hidden, rect4);
                }
            }
            this.l = hashSetO;
            this.k = CollectionsKt.s0(setD);
            this.j = CollectionsKt.s0(hashSetO3);
            return;
        }
        Rect containerRelativeRect = reactVirtualViewExperimental.getContainerRelativeRect();
        VirtualViewMode virtualViewMode2 = VirtualViewMode.Hidden;
        if (hw6.j0(containerRelativeRect, rect)) {
            virtualViewMode = (this.g == null || frameLayout.hasWindowFocus()) ? VirtualViewMode.Visible : VirtualViewMode.Prerender;
        } else if (hw6.j0(containerRelativeRect, rect3)) {
            virtualViewMode = VirtualViewMode.Prerender;
            rect = rect3;
        } else if (d <= 0.0d || !hw6.j0(containerRelativeRect, rect2)) {
            rect = rect4;
            virtualViewMode = virtualViewMode2;
        } else {
            virtualViewMode = null;
            rect = rect4;
        }
        if (virtualViewMode != null) {
            reactVirtualViewExperimental.r(virtualViewMode, rect);
        }
        if (virtualViewMode == VirtualViewMode.Visible) {
            this.j.add(reactVirtualViewExperimental.getVirtualViewID());
            this.k.remove(reactVirtualViewExperimental.getVirtualViewID());
            this.l.add(reactVirtualViewExperimental.getVirtualViewID());
            return;
        }
        VirtualViewMode virtualViewMode3 = VirtualViewMode.Prerender;
        LinkedHashSet linkedHashSet = this.j;
        if (virtualViewMode == virtualViewMode3) {
            linkedHashSet.add(reactVirtualViewExperimental.getVirtualViewID());
            this.k.add(reactVirtualViewExperimental.getVirtualViewID());
            this.l.remove(reactVirtualViewExperimental.getVirtualViewID());
        } else if (virtualViewMode == virtualViewMode2) {
            linkedHashSet.remove(reactVirtualViewExperimental.getVirtualViewID());
            this.k.remove(reactVirtualViewExperimental.getVirtualViewID());
            this.l.remove(reactVirtualViewExperimental.getVirtualViewID());
        } else {
            linkedHashSet.add(reactVirtualViewExperimental.getVirtualViewID());
            this.k.remove(reactVirtualViewExperimental.getVirtualViewID());
            this.l.remove(reactVirtualViewExperimental.getVirtualViewID());
        }
    }
}
