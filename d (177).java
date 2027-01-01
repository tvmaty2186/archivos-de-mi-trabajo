package com.facebook.react;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s;
import defpackage.cl8;
import defpackage.d12;
import defpackage.dub;
import defpackage.j2b;
import defpackage.rj8;
import defpackage.yh2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class d {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public d() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public static void a(d dVar) {
        String strC = dVar.c();
        ReactActivity reactActivity = (ReactActivity) dVar.a;
        Window window = reactActivity.getWindow();
        if (window != null && dub.c) {
            dub.a(window);
        }
        rj8 rj8Var = d12.c;
        if (!rj8Var.enableBridgelessArchitecture()) {
            reactActivity.getApplication().getClass();
            j2b.c();
            return;
        }
        View viewD = null;
        yh2 yh2Var = new yh2(reactActivity, dVar.d(), strC, (Bundle) null);
        dVar.e = yh2Var;
        if (strC != null) {
            yh2Var.a(strC);
            yh2 yh2Var2 = (yh2) dVar.e;
            yh2Var2.getClass();
            if (rj8Var.enableBridgelessArchitecture()) {
                cl8 cl8Var = (cl8) yh2Var2.f4631h;
                if (cl8Var != null) {
                    viewD = cl8Var.d();
                }
            } else {
                viewD = (ReactRootView) yh2Var2.c;
            }
            reactActivity.setContentView(viewD);
        }
    }

    public void b(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar) {
        fVar.getClass();
        List list = (List) this.b;
        if (list != null) {
            p.h((s) this.e, list, ((q) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p) this.d)).b(), (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i) this.a, fVar);
            this.b = null;
        }
    }

    public String c() {
        return (String) this.b;
    }

    public f d() {
        ((ReactActivity) this.a).getApplication().getClass();
        throw new ClassCastException();
    }

    public boolean e() {
        return d12.c.enableFabricRenderer();
    }

    public d(ReactActivity reactActivity, String str) {
        this.a = reactActivity;
        this.b = str;
    }
}
