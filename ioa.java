package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.SoftAssertions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ioa extends yoa {
    public final int b;
    public final boolean c;
    public final boolean d;
    public final /* synthetic */ zoa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ioa(zoa zoaVar, int i2, int i3, boolean z, boolean z2) {
        super(i2);
        this.e = zoaVar;
        this.b = i3;
        this.d = z;
        this.c = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.voa
    public final void execute() {
        boolean z = this.d;
        zoa zoaVar = this.e;
        if (z) {
            mx6 mx6Var = zoaVar.b;
            synchronized (mx6Var) {
                nh5 nh5Var = mx6Var.e;
                nh5Var.a = -1;
                ViewParent viewParent = nh5Var.b;
                if (viewParent != null) {
                    viewParent.requestDisallowInterceptTouchEvent(false);
                }
                nh5Var.b = null;
            }
            return;
        }
        mx6 mx6Var2 = zoaVar.b;
        int i2 = this.a;
        int i3 = this.b;
        boolean z2 = this.c;
        synchronized (mx6Var2) {
            try {
                if (!z2) {
                    mx6Var2.e.a(i3, null);
                    return;
                }
                View view = (View) mx6Var2.a.get(i2);
                if (i3 != i2 && (view instanceof ViewParent)) {
                    mx6Var2.e.a(i3, (ViewParent) view);
                    return;
                }
                if (mx6Var2.c.get(i2)) {
                    SoftAssertions.assertUnreachable("Cannot block native responder on " + i2 + " that is a root view");
                }
                mx6Var2.e.a(i3, view.getParent());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
