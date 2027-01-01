package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.activity.ComponentActivity;
import com.facebook.q;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.sr5;
import defpackage.u44;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g {
    public final n a;
    public final String b;
    public final q c;
    public final c d;
    public final b e;
    public final com.moloco.sdk.acm.recorder.b f;
    public final AtomicBoolean g;

    public g(n nVar, String str, q qVar, c cVar, b bVar, com.moloco.sdk.acm.recorder.b bVar2) {
        nVar.getClass();
        this.a = nVar;
        this.b = str;
        this.c = qVar;
        this.d = cVar;
        this.e = bVar;
        this.f = bVar2;
        this.g = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    public final void a(p0 p0Var, String str, Function1 function1) {
        String lowerCase;
        String lowerCase2;
        String str2;
        String lowerCase3;
        String lowerCase4;
        String queryParameter;
        Regex regex = (Regex) this.c.a;
        String queryParameter2 = this.b;
        if (queryParameter2 != null && regex.matches(queryParameter2)) {
            str2 = queryParameter2;
        } else if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                uri.getClass();
                String scheme = uri.getScheme();
                if (scheme != null) {
                    lowerCase = scheme.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                String host = uri.getHost();
                if (host != null) {
                    lowerCase2 = host.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                } else {
                    lowerCase2 = null;
                }
                if (Intrinsics.b(lowerCase, "market")) {
                    queryParameter2 = uri.getQueryParameter("id");
                } else {
                    queryParameter2 = (lowerCase2 == null || !StringsKt.M(lowerCase2, "play.google.com", false)) ? null : uri.getQueryParameter("id");
                }
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "BundleExtractor", "Failed to parse URL for bundle ID", e, false, 8, null);
            }
            str2 = queryParameter2;
        } else {
            str2 = null;
        }
        if (str != null) {
            try {
                Uri uri2 = Uri.parse(str);
                uri2.getClass();
                String scheme2 = uri2.getScheme();
                if (scheme2 != null) {
                    lowerCase3 = scheme2.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                } else {
                    lowerCase3 = null;
                }
                String host2 = uri2.getHost();
                if (host2 != null) {
                    lowerCase4 = host2.toLowerCase(Locale.ROOT);
                    lowerCase4.getClass();
                } else {
                    lowerCase4 = null;
                }
                if (Intrinsics.b(lowerCase3, "market")) {
                    queryParameter = uri2.getQueryParameter("referrer");
                } else if (lowerCase4 == null || !StringsKt.M(lowerCase4, "play.google.com", false)) {
                    queryParameter = null;
                } else {
                    queryParameter = uri2.getQueryParameter("referrer");
                }
            } catch (Exception e2) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "BundleExtractor", "Failed to parse URL for referrer", e2, false, 8, null);
            }
        } else {
            queryParameter = null;
        }
        i iVar = i.a;
        if (str2 == null || !regex.matches(str2)) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InlineInstallLauncher", jl5.h("Store URL found but bundle extraction/validation failed: ", str), null, false, 12, null);
            if (str == null || str.length() == 0) {
                return;
            }
            p0Var.a(str);
            function1.invoke(iVar);
            return;
        }
        com.moloco.sdk.acm.db.b bVar = new com.moloco.sdk.acm.db.b(function1, 10);
        n nVar = this.a;
        nVar.getClass();
        sr5 sr5Var = nVar.c;
        nVar.b();
        u44 u44Var = nVar.f;
        ComponentActivity componentActivity = nVar.a;
        String packageName = componentActivity.getPackageName();
        packageName.getClass();
        Intent intent = (Intent) u44Var.invoke(str2, queryParameter, packageName);
        Function2 function2 = nVar.g;
        PackageManager packageManager = componentActivity.getPackageManager();
        packageManager.getClass();
        if (((Boolean) function2.invoke(packageManager, intent)).booleanValue()) {
            nVar.f1768h = new m(bVar, ki1.C(sr5Var, null, null, new m.c(nVar, null), 3), ki1.C(sr5Var, null, null, new m.b(nVar, null), 3));
            nVar.b.b(intent);
        } else if (str != null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "InlineInstallLauncher", "Cannot resolve app install intent", null, false, 12, null);
            MolocoLogger.info$default(molocoLogger, "InlineInstallLauncher", "inline_install_fallback", null, false, 12, null);
            p0Var.a(str);
            function1.invoke(iVar);
        }
    }

    public final void b(String str, p0 p0Var) {
        b bVar = this.e;
        if (bVar == null || !bVar.a) {
            return;
        }
        com.moloco.sdk.acm.recorder.b bVar2 = this.f;
        if (bVar2 != null) {
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchStarted.c());
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Step.c(), "auto_inline");
            ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar);
        }
        String str2 = bVar.d;
        if (str2 != null) {
            str = str2;
        }
        a(p0Var, str, new f(this, 0));
        String str3 = bVar.c;
        if (str3 != null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "InlineInstallLauncher", "auto_halfsheet_shown success", null, false, 12, null);
            com.moloco.sdk.service_locator.j.b().a(str3);
            MolocoLogger.info$default(molocoLogger, "InlineInstallLauncher", "auto_inline_success fire this event once: ".concat(str3), null, false, 12, null);
            if (bVar2 != null) {
                com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "auto_halfsheet_shown");
                ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar2);
            }
        }
    }
}
