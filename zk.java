package defpackage;

import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.c;
import com.google.android.material.search.SearchBar;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import razerdp.basepopup.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zk implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zk(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                view.getClass();
                break;
            case 1:
            case 2:
                break;
            case 3:
                view.getClass();
                try {
                    ((DiscoverCategoryFragment) obj).F();
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 4:
                view.getClass();
                try {
                    ((DiscoverContentFragment) obj).F();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            case 5:
                d93 d93Var = (d93) obj;
                AccessibilityManager accessibilityManager = d93Var.t;
                if (d93Var.u != null && accessibilityManager != null) {
                    WeakHashMap weakHashMap = d7b.a;
                    if (d93Var.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new e4(d93Var.u));
                    }
                    break;
                }
                break;
            case 6:
                break;
            case 7:
                SearchBar searchBar = (SearchBar) obj;
                searchBar.k0.addTouchExplorationStateChangeListener(new e4(searchBar.l0));
                break;
            case 8:
                Dialog dialog = (Dialog) ((WeakReference) obj).get();
                if (dialog != null) {
                    ro9.b(dialog);
                    ro9.c.add(new WeakReference(dialog));
                }
                break;
            case 9:
                break;
            case 10:
                view.getClass();
                view.getViewTreeObserver().addOnPreDrawListener((mb) obj);
                break;
            default:
                view.getClass();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                view.getClass();
                c cVar = (c) obj;
                cVar.g.removeCallbacks(cVar.w);
                break;
            case 1:
                view.removeOnAttachStateChangeListener(this);
                ((b) obj).onDestroy();
                break;
            case 2:
                v01 v01Var = (v01) obj;
                ViewTreeObserver viewTreeObserver = v01Var.x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        v01Var.x = view.getViewTreeObserver();
                    }
                    v01Var.x.removeGlobalOnLayoutListener(v01Var.f4330i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 3:
                view.getClass();
                break;
            case 4:
                view.getClass();
                break;
            case 5:
                d93 d93Var = (d93) obj;
                d4 d4Var = d93Var.u;
                if (d4Var != null && (accessibilityManager = d93Var.t) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new e4(d4Var));
                    break;
                }
                break;
            case 6:
                view.removeOnAttachStateChangeListener(this);
                io.bidmachine.nativead.b.e((io.bidmachine.nativead.b) obj);
                break;
            case 7:
                SearchBar searchBar = (SearchBar) obj;
                searchBar.k0.removeTouchExplorationStateChangeListener(new e4(searchBar.l0));
                break;
            case 8:
                ro9.b((Dialog) ((WeakReference) obj).get());
                break;
            case 9:
                eu9 eu9Var = (eu9) obj;
                ViewTreeObserver viewTreeObserver2 = eu9Var.o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        eu9Var.o = view.getViewTreeObserver();
                    }
                    eu9Var.o.removeGlobalOnLayoutListener(eu9Var.f2719i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 10:
                view.getClass();
                view.getViewTreeObserver().removeOnPreDrawListener((mb) obj);
                break;
            default:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                ((yt9) obj).h(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }
}
