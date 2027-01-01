package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vg3 extends gz6 {
    public final /* synthetic */ wg3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg3(wg3 wg3Var) {
        super(2);
        this.f = wg3Var;
    }

    @Override // defpackage.gz6
    public final boolean M(int i2, int i3, Bundle bundle) {
        int i4;
        wg3 wg3Var = this.f;
        View view = wg3Var.f4492i;
        if (i2 == -1) {
            WeakHashMap weakHashMap = d7b.a;
            return view.performAccessibilityAction(i3, bundle);
        }
        if (i3 == 1) {
            return wg3Var.z(i2);
        }
        if (i3 == 2) {
            return wg3Var.k(i2);
        }
        if (i3 != 64) {
            if (i3 != 128) {
                return wg3Var.v(i2, i3, bundle);
            }
            if (wg3Var.k != i2) {
                return false;
            }
            wg3Var.k = Integer.MIN_VALUE;
            view.invalidate();
            wg3Var.A(i2, 65536);
            return true;
        }
        AccessibilityManager accessibilityManager = wg3Var.f4491h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i4 = wg3Var.k) == i2) {
            return false;
        }
        if (i4 != Integer.MIN_VALUE) {
            wg3Var.k = Integer.MIN_VALUE;
            view.invalidate();
            wg3Var.A(i4, 65536);
        }
        wg3Var.k = i2;
        view.invalidate();
        wg3Var.A(i2, 32768);
        return true;
    }

    @Override // defpackage.gz6
    public final l4 o(int i2) {
        return new l4(AccessibilityNodeInfo.obtain(this.f.t(i2).a));
    }

    @Override // defpackage.gz6
    public final l4 t(int i2) {
        wg3 wg3Var = this.f;
        int i3 = i2 == 2 ? wg3Var.k : wg3Var.l;
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        return o(i3);
    }
}
