package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.moloco.sdk.acm.recorder.a;
import defpackage.al1;
import defpackage.bm6;
import defpackage.d7b;
import defpackage.ds8;
import defpackage.hya;
import defpackage.qu4;
import defpackage.sl4;
import defpackage.to8;
import defpackage.tt4;
import defpackage.xp1;
import defpackage.zk1;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class r {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static final void a(ImageView imageView, String str) {
        if (str != null) {
            Context context = imageView.getContext();
            context.getClass();
            coil.b bVarL = ds8.l(context);
            Context context2 = imageView.getContext();
            context2.getClass();
            tt4 tt4Var = new tt4(context2);
            tt4Var.c = str;
            bVarL.b(tt4Var.a());
        }
        WeakHashMap weakHashMap = d7b.a;
        if (!imageView.isAttachedToWindow()) {
            imageView.addOnAttachStateChangeListener(new com.moloco.sdk.internal.c(imageView, imageView, str));
            return;
        }
        boolean zIsHardwareAccelerated = imageView.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            c();
        }
        coil.b bVarL2 = ds8.l(imageView.getContext());
        tt4 tt4Var2 = new tt4(imageView.getContext());
        tt4Var2.c = str;
        tt4Var2.d = new qu4(imageView);
        tt4Var2.o = null;
        tt4Var2.p = null;
        tt4Var2.q = null;
        tt4Var2.j = Boolean.valueOf(zIsHardwareAccelerated);
        bVarL2.b(tt4Var2.a());
    }

    public static final void b(String str, xp1 xp1Var, bm6 bm6Var, al1 al1Var, int i2) {
        int i3;
        bm6Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(481470006);
        if ((i2 & 6) == 0) {
            i3 = (dVar.e(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar.e(xp1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar.e(bm6Var) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && dVar.x()) {
            dVar.J();
        } else {
            boolean zIsHardwareAccelerated = ((View) dVar.j(AndroidCompositionLocals_androidKt.f)).isHardwareAccelerated();
            dVar.O(313993790);
            boolean zF = dVar.f(zIsHardwareAccelerated);
            Object objF = dVar.F();
            if (zF || objF == zk1.a) {
                objF = new sl4(zIsHardwareAccelerated, 5);
                dVar.V(objF);
            }
            dVar.p(false);
            hya.f((Function0) objF, dVar);
            tt4 tt4Var = new tt4((Context) dVar.j(AndroidCompositionLocals_androidKt.b));
            tt4Var.c = str;
            tt4Var.j = Boolean.valueOf(zIsHardwareAccelerated);
            coil.compose.b.a(tt4Var.a(), null, bm6Var, null, null, null, xp1Var, 0.0f, null, 0, dVar, (i3 & 896) | 48 | ((i3 << 15) & 3670016), 952);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new e(str, xp1Var, bm6Var, i2);
        }
    }

    public static final void c() {
        if (a.compareAndSet(false, true)) {
            com.moloco.sdk.internal.services.a0 a0VarA = com.moloco.sdk.service_locator.e.b().a();
            com.moloco.sdk.acm.recorder.b.Companion.getClass();
            com.moloco.sdk.acm.recorder.c cVarB = a.b();
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SoftwareRenderingDetected.c());
            dVar.a("manufacturer", a0VarA.a);
            dVar.a("model", a0VarA.b);
            dVar.a("os_version", Build.VERSION.RELEASE);
            dVar.a("api_level", String.valueOf(a0VarA.e));
            cVarB.a(dVar);
        }
    }
}
