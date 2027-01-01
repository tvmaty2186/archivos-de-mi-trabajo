package defpackage;

import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.mounting.mountitems.MountItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class eb9 implements MountItem {
    public final int a;
    public final int b;
    public final int c;

    public eb9(int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        ao6Var.getClass();
        try {
            int i2 = this.a;
            int i3 = this.b;
            int i4 = this.c;
            ao6Var.getClass();
            UiThreadUtil.assertOnUiThread();
            if (i2 == -1) {
                ao6Var.d(i3).h(i3, i4);
            } else {
                ao6Var.b(i2, "sendAccessibilityEvent").h(i3, i4);
            }
        } catch (RetryableMountingLayerException e) {
            ReactSoftExceptionLogger.logSoftException("SendAccessibilityEventMountItem", new ReactNoCrashSoftException(e));
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.a;
    }

    public final String toString() {
        return jl5.e(this.b, this.c, "SendAccessibilityEventMountItem [", "] ");
    }
}
