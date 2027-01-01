package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zp8 extends r3 {
    public final aq8 d;
    public final WeakHashMap e = new WeakHashMap();

    public zp8(aq8 aq8Var) {
        this.d = aq8Var;
    }

    @Override // defpackage.r3
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        r3 r3Var = (r3) this.e.get(view);
        return r3Var != null ? r3Var.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.r3
    public final gz6 b(View view) {
        r3 r3Var = (r3) this.e.get(view);
        return r3Var != null ? r3Var.b(view) : super.b(view);
    }

    @Override // defpackage.r3
    public final void d(View view, AccessibilityEvent accessibilityEvent) {
        r3 r3Var = (r3) this.e.get(view);
        if (r3Var != null) {
            r3Var.d(view, accessibilityEvent);
        } else {
            super.d(view, accessibilityEvent);
        }
    }

    @Override // defpackage.r3
    public final void e(View view, l4 l4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
        aq8 aq8Var = this.d;
        RecyclerView recyclerView = aq8Var.d;
        RecyclerView recyclerView2 = aq8Var.d;
        boolean zHasPendingAdapterUpdates = recyclerView.hasPendingAdapterUpdates();
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (zHasPendingAdapterUpdates || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, l4Var);
        r3 r3Var = (r3) this.e.get(view);
        if (r3Var != null) {
            r3Var.e(view, l4Var);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // defpackage.r3
    public final void f(View view, AccessibilityEvent accessibilityEvent) {
        r3 r3Var = (r3) this.e.get(view);
        if (r3Var != null) {
            r3Var.f(view, accessibilityEvent);
        } else {
            super.f(view, accessibilityEvent);
        }
    }

    @Override // defpackage.r3
    public final boolean g(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        r3 r3Var = (r3) this.e.get(viewGroup);
        return r3Var != null ? r3Var.g(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.r3
    public final boolean h(View view, int i2, Bundle bundle) {
        aq8 aq8Var = this.d;
        RecyclerView recyclerView = aq8Var.d;
        RecyclerView recyclerView2 = aq8Var.d;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView2.getLayoutManager() == null) {
            return super.h(view, i2, bundle);
        }
        r3 r3Var = (r3) this.e.get(view);
        if (r3Var != null) {
            if (r3Var.h(view, i2, bundle)) {
                return true;
            }
        } else if (super.h(view, i2, bundle)) {
            return true;
        }
        return recyclerView2.getLayoutManager().performAccessibilityActionForItem(view, i2, bundle);
    }

    @Override // defpackage.r3
    public final void i(View view, int i2) {
        r3 r3Var = (r3) this.e.get(view);
        if (r3Var != null) {
            r3Var.i(view, i2);
        } else {
            super.i(view, i2);
        }
    }

    @Override // defpackage.r3
    public final void j(View view, AccessibilityEvent accessibilityEvent) {
        r3 r3Var = (r3) this.e.get(view);
        if (r3Var != null) {
            r3Var.j(view, accessibilityEvent);
        } else {
            super.j(view, accessibilityEvent);
        }
    }
}
