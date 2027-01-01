package com.newleaf.app.android.victor.ad.splash;

import android.app.Activity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdActivity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.h;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ad;
import defpackage.ds5;
import defpackage.kc;
import defpackage.lc;
import defpackage.lt8;
import defpackage.os6;
import defpackage.ps6;
import defpackage.xxa;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final SplashAdShowFailReason a() {
        a aVar = b.n;
        AdFromChannel adFromChannel = c.a;
        if (!c.k()) {
            return SplashAdShowFailReason.GLOBAL_SWITCH_OFF;
        }
        if (xxa.a.g0()) {
            return SplashAdShowFailReason.IS_PAY_USER;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public static boolean b(Activity activity, String str, boolean z, boolean z2) {
        String str2;
        activity.getClass();
        AdFromChannel adFromChannel = c.a;
        if (c.i() == z && Intrinsics.b(lt8.a.f2313h, str)) {
            ps6 ps6Var = os6.a;
            ?? r0 = ps6Var.c;
            ?? r2 = 0;
            r2 = 0;
            r2 = 0;
            if (r0 != null && (r0 instanceof ds5) && ((ds5) r0).getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                r2 = r0;
            }
            if (!d(r2, str)) {
                if (activity.isDestroyed()) {
                    str2 = "activity_destroyed";
                } else if (activity.isFinishing()) {
                    str2 = "activity_finishing";
                } else if (r0 != activity) {
                    str2 = "activity_changed";
                } else if (!ps6Var.b.contains(activity)) {
                    str2 = "not_business_activity";
                } else if (activity.isInPictureInPictureMode()) {
                    str2 = "picture_in_picture";
                } else if (!(activity instanceof ds5)) {
                    str2 = "not_lifecycle_owner";
                } else {
                    if (r2 != 0) {
                        return true;
                    }
                    str2 = "activity_not_resumed";
                }
                if (z2) {
                    e(SplashAdShowFailReason.SPLASH_NOT_READY, str, str2);
                    return false;
                }
            }
        }
        return false;
    }

    public static void c(Activity activity, String str) {
        activity.getClass();
        str.getClass();
        AdFromChannel adFromChannel = c.a;
        b bVar = c.b;
        if (d(activity, str)) {
            return;
        }
        if (bVar != null) {
            bVar.f.post(new ad(activity, str, c.i(), bVar));
        } else {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.a(new AdMobSplashAdManager$Companion$onAppForeground$2(str, null));
        }
    }

    public static boolean d(Activity activity, String str) {
        b bVar;
        EpisodeEntity episodeEntity;
        kc kcVarA;
        AtomicBoolean atomicBoolean;
        AdFromChannel adFromChannel = c.a;
        if (c.c || !((bVar = c.b) == null || (atomicBoolean = bVar.c) == null || !atomicBoolean.get())) {
            e(SplashAdShowFailReason.IS_SHOWING_CURRENT_AD, str, "");
            return true;
        }
        String str2 = null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            activity = null;
        }
        if (activity instanceof MapleAdActivity) {
            str2 = "maple_ad";
        } else if (activity instanceof EpisodePlayerActivity) {
            EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) activity;
            if (episodePlayerActivity.A != null && (episodeEntity = ((h) episodePlayerActivity.D()).F) != null && episodeEntity.getViewType() == 1 && Intrinsics.b(((h) episodePlayerActivity.D()).N1.getValue(), Boolean.TRUE)) {
                str2 = "player_native";
            }
        }
        if (str2 != null) {
            e(SplashAdShowFailReason.IS_SHOWING_OTHER_AD, str, str2);
            return true;
        }
        kc kcVarB = lc.g.b();
        if (kcVarB == null && (kcVarB = lc.e.b()) == null && (kcVarB = lc.f.b()) == null && (kcVarB = lc.c.b()) == null && (kcVarB = lc.d.b()) == null) {
            kcVarB = lc.f3552h.b();
        }
        if (kcVarB == null) {
            kcVarA = lc.e.a();
            if (kcVarA == null && (kcVarA = lc.f.a()) == null && (kcVarA = lc.c.a()) == null) {
                return false;
            }
        } else {
            kcVarA = kcVarB;
        }
        SplashAdShowFailReason splashAdShowFailReason = kcVarB != null ? SplashAdShowFailReason.IS_SHOWING_OTHER_AD : SplashAdShowFailReason.SPLASH_NOT_READY;
        String strConcat = kcVarA.a;
        if (kcVarB == null) {
            strConcat = strConcat.concat("_pending");
        }
        Lazy lazy = g.u;
        e(splashAdShowFailReason, str, strConcat);
        return true;
    }

    public static void e(SplashAdShowFailReason splashAdShowFailReason, String str, String str2) {
        Lazy lazy = g.u;
        com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "fail", null, Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), null, null, null, null, null, null, null, str2, null, null, null, 0, null, null, splashAdShowFailReason.getReason(), null, null, null, null, null, null, null, str, 33422330);
    }
}
