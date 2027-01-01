package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid;

import android.graphics.Rect;
import defpackage.abc;
import defpackage.b46;
import defpackage.g90;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c a;

    public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c cVar) {
        this.a = cVar;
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

    public static String c(Rect rect) {
        StringBuilder sb = new StringBuilder();
        sb.append(rect.width());
        sb.append(',');
        sb.append(rect.height());
        return sb.toString();
    }

    public final void b(g90 g90Var) {
        g90Var.getClass();
        StringBuilder sb = new StringBuilder("\n                mraidbridge.setScreenSize(");
        sb.append(c((Rect) g90Var.c));
        sb.append(");\n                mraidbridge.setMaxSize(");
        sb.append(c((Rect) g90Var.e));
        sb.append(");\n                mraidbridge.setCurrentPosition(");
        Rect rect = (Rect) g90Var.g;
        sb.append(a(rect));
        sb.append(");\n                mraidbridge.setDefaultPosition(");
        sb.append(a((Rect) g90Var.f2841i));
        sb.append(");\n                mraidbridge.notifySizeChangeEvent(");
        sb.append(c(rect));
        sb.append(");\n            ");
        d(sb.toString());
    }

    public final void d(String str) {
        pa2 pa2Var = ow2.a;
        ki1.C(abc.b(b46.a), null, null, new e$a(this, str, null), 3);
    }
}
