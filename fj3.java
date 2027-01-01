package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fj3 implements MountItem {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public fj3(int i2, int i3, int i4, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final void execute(ao6 ao6Var) {
        g3a g3aVarA = ao6Var.a(this.a);
        if (g3aVarA == null) {
            xi3.f(FabricUIManager.TAG, "setJSResponder skipped, surface no longer available [" + this.a + "]");
            return;
        }
        int i2 = this.b;
        int i3 = this.c;
        boolean z = this.d;
        synchronized (g3aVarA) {
            UiThreadUtil.assertOnUiThread();
            if (g3aVarA.a) {
                return;
            }
            if (!z) {
                g3aVarA.f.a(i3, null);
                return;
            }
            f3a f3aVarE = g3aVarA.e(i2);
            View view = f3aVarE.a;
            if (i3 != i2 && (view instanceof ViewParent)) {
                g3aVarA.f.a(i3, (ViewParent) view);
                return;
            }
            if (view == 0) {
                SoftAssertions.assertUnreachable("Cannot find view for tag [" + i2 + "].");
                return;
            }
            if (f3aVarE.c) {
                SoftAssertions.assertUnreachable("Cannot block native responder on [" + i2 + "] that is a root view");
            }
            g3aVarA.f.a(i3, view.getParent());
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public final int getSurfaceId() {
        return this.a;
    }

    public final String toString() {
        return String.format("SET_JS_RESPONDER [%d] [surface:%d]", Integer.valueOf(this.b), Integer.valueOf(this.a));
    }
}
