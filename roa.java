package defpackage;

import android.view.View;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class roa extends yoa {
    public final /* synthetic */ zoa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public roa(zoa zoaVar, int i2) {
        super(i2);
        this.b = zoaVar;
    }

    @Override // defpackage.voa
    public final void execute() {
        mx6 mx6Var = this.b.b;
        int i2 = this.a;
        synchronized (mx6Var) {
            try {
                UiThreadUtil.assertOnUiThread();
                if (!mx6Var.c.get(i2)) {
                    SoftAssertions.assertUnreachable("View with tag " + i2 + " is not registered as a root view");
                }
                View view = (View) mx6Var.a.get(i2);
                mx6Var.g(view);
                mx6Var.c.delete(i2);
                if (view != null) {
                    view.setId(-1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
