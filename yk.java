package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.node.e;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yk extends r3 {
    public final /* synthetic */ e d;
    public final /* synthetic */ AndroidComposeView e;
    public final /* synthetic */ AndroidComposeView f;

    public yk(e eVar, AndroidComposeView androidComposeView, AndroidComposeView androidComposeView2) {
        this.d = eVar;
        this.e = androidComposeView;
        this.f = androidComposeView2;
    }

    @Override // defpackage.r3
    public final void e(View view, l4 l4Var) {
        view.getClass();
        AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
        this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        ua9 ua9VarC = sa2.C(this.d);
        ua9VarC.getClass();
        c cVarG = new c(ua9VarC, false).g();
        cVarG.getClass();
        int i2 = cVarG.f;
        if (i2 == this.e.getSemanticsOwner().a().f) {
            i2 = -1;
        }
        l4Var.b = i2;
        accessibilityNodeInfo.setParent(this.f, i2);
    }
}
