package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.graphics.Rect;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.e94;
import defpackage.g90;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.ws1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p {
    public final boolean a;
    public final uq1 b;
    public final kotlinx.coroutines.flow.b0 c;
    public final kotlinx.coroutines.flow.b0 d;
    public final v e;
    public final v f;
    public final cv9 g;

    public i(Context context, ws1 ws1Var, boolean z) {
        context.getClass();
        ws1Var.getClass();
        this.a = z;
        pa2 pa2Var = ow2.a;
        this.b = abc.G(ws1Var, b46.a);
        kotlinx.coroutines.flow.b0 b0VarD = e94.d(0, 0, null, 7);
        this.c = b0VarD;
        this.d = b0VarD;
        v vVar = new v(context, new com.facebook.q(this));
        this.e = vVar;
        this.f = vVar;
        this.g = vVar.getUnrecoverableError();
    }

    public static String a(Rect rect) {
        StringBuilder sb = new StringBuilder();
        sb.append(rect.left);
        sb.append(',');
        sb.append(rect.top);
        sb.append(',');
        sb.append(rect.width());
        sb.append(',');
        sb.append(rect.height());
        return sb.toString();
    }

    public static String g(Rect rect) {
        StringBuilder sb = new StringBuilder();
        sb.append(rect.width());
        sb.append(',');
        sb.append(rect.height());
        return sb.toString();
    }

    public final void d(g90 g90Var) {
        g90Var.getClass();
        StringBuilder sb = new StringBuilder("\n                mraidbridge.setScreenSize(");
        sb.append(g((Rect) g90Var.c));
        sb.append(");\n                mraidbridge.setMaxSize(");
        sb.append(g((Rect) g90Var.e));
        sb.append(");\n                mraidbridge.setCurrentPosition(");
        Rect rect = (Rect) g90Var.g;
        sb.append(a(rect));
        sb.append(");\n                mraidbridge.setDefaultPosition(");
        sb.append(a((Rect) g90Var.f2841i));
        sb.append(")\n            ");
        h(sb.toString());
        h("mraidbridge.notifySizeChangeEvent(" + g(rect) + ')');
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        this.e.destroy();
    }

    public final void f(x xVar, String str) {
        xVar.getClass();
        h("mraidbridge.notifyErrorEvent(" + JSONObject.quote(xVar.a) + ", " + JSONObject.quote(str) + ')');
    }

    public final void h(String str) {
        this.e.loadUrl("javascript:".concat(str));
    }
}
