package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.SensorEventListener;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import com.applovin.impl.h0;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.h;
import com.facebook.appevents.i;
import com.facebook.appevents.s;
import com.facebook.g;
import com.facebook.k;
import com.facebook.m;
import com.facebook.n0;
import com.facebook.s0;
import com.facebook.t0;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.mbridge.msdk.config.component.info.provider.listener.a;
import com.mbridge.msdk.config.component.info.provider.subprovider.e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityShowCallback;
import com.moloco.sdk.publisher.MolocoAdError;
import com.tapjoy.TJError;
import com.tapjoy.TJOfferwallDiscoverRequestListener;
import com.tapjoy.TJTaskHandler;
import com.tapjoy.c0;
import com.tapjoy.internal.d1;
import com.tapjoy.internal.f2;
import com.vungle.ads.internal.load.l;
import io.adjoe.core.net.ag;
import io.adjoe.core.net.cg;
import io.adjoe.core.net.p;
import io.adjoe.logger.LogTag;
import io.bidmachine.ads.networks.gam_dynamic.f;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a2c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a2c(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        int i2;
        int size;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((c0) this.b).a((TJError) this.c);
                return;
            case 1:
                ((c0) this.b).a((TJTaskHandler) this.c);
                return;
            case 2:
                AppOpsManager appOpsManager = (AppOpsManager) this.b;
                ag agVar = (ag) this.c;
                LogTag logTag = cg.a;
                appOpsManager.stopWatchingMode(agVar);
                return;
            case 3:
                ArrayList arrayList2 = (ArrayList) this.b;
                s0 s0Var = (s0) this.c;
                s0Var.getClass();
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    Pair pair = (Pair) obj;
                    n0 n0Var = (n0) pair.first;
                    Object obj2 = pair.second;
                    obj2.getClass();
                    n0Var.a((t0) obj2);
                }
                ArrayList arrayList3 = s0Var.d;
                int size3 = arrayList3.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList3.get(i4);
                    i4++;
                    k kVar = (k) obj3;
                    ao1 ao1Var = kVar.a;
                    AccessToken accessToken = kVar.b;
                    AtomicBoolean atomicBoolean = kVar.c;
                    Set<String> permissions = kVar.d;
                    Set<String> declinedPermissions = kVar.e;
                    Set<String> expiredPermissions = kVar.f;
                    AtomicBoolean atomicBoolean2 = kVar.g.d;
                    String token = (String) ao1Var.c;
                    int i5 = ao1Var.a;
                    Long l = (Long) ao1Var.d;
                    String graphDomain = (String) ao1Var.e;
                    try {
                        g gVar = m.f;
                        if (gVar.j().c != null) {
                            try {
                                AccessToken accessToken2 = gVar.j().c;
                                if ((accessToken2 != null ? accessToken2.getUserId() : null) != accessToken.getUserId()) {
                                    z2 = false;
                                } else if (!atomicBoolean.get() && token == null && i5 == 0) {
                                    atomicBoolean2.set(false);
                                    arrayList = arrayList3;
                                    size3 = size3;
                                    z2 = false;
                                } else {
                                    Date expires = accessToken.getExpires();
                                    if (ao1Var.a != 0) {
                                        arrayList = arrayList3;
                                        size3 = size3;
                                        expires = new Date(((long) ao1Var.a) * 1000);
                                    } else {
                                        arrayList = arrayList3;
                                        size3 = size3;
                                        if (ao1Var.b != 0) {
                                            expires = new Date((((long) ao1Var.b) * 1000) + new Date().getTime());
                                        }
                                    }
                                    Date date = expires;
                                    if (token == null) {
                                        token = accessToken.getToken();
                                    }
                                    String str = token;
                                    String applicationId = accessToken.getApplicationId();
                                    String userId = accessToken.getUserId();
                                    if (!atomicBoolean.get()) {
                                        permissions = accessToken.getPermissions();
                                    }
                                    Set<String> set = permissions;
                                    if (!atomicBoolean.get()) {
                                        declinedPermissions = accessToken.getDeclinedPermissions();
                                    }
                                    Set<String> set2 = declinedPermissions;
                                    if (!atomicBoolean.get()) {
                                        expiredPermissions = accessToken.getExpiredPermissions();
                                    }
                                    Set<String> set3 = expiredPermissions;
                                    AccessTokenSource source = accessToken.getSource();
                                    Date date2 = new Date();
                                    Date date3 = l != null ? new Date(l.longValue() * 1000) : accessToken.getDataAccessExpirationTime();
                                    if (graphDomain == null) {
                                        graphDomain = accessToken.getGraphDomain();
                                    }
                                    gVar.j().d(new AccessToken(str, applicationId, userId, set, set2, set3, source, date, date2, date3, graphDomain), true);
                                    z2 = false;
                                    atomicBoolean2.set(z2);
                                }
                                z3 = z2;
                                arrayList3 = arrayList;
                                size3 = size3;
                            } catch (Throwable th) {
                                th = th;
                                z = false;
                                atomicBoolean2.set(z);
                                throw th;
                            }
                        } else {
                            z2 = z3;
                        }
                        arrayList = arrayList3;
                        atomicBoolean2.set(z2);
                        z3 = z2;
                        arrayList3 = arrayList;
                        size3 = size3;
                    } catch (Throwable th2) {
                        th = th2;
                        z = z3;
                    }
                    break;
                }
                return;
            case 4:
                AccessTokenAppIdPair accessTokenAppIdPair = (AccessTokenAppIdPair) this.b;
                AppEvent appEvent = (AppEvent) this.c;
                if (st1.a.contains(h.class)) {
                    return;
                }
                try {
                    accessTokenAppIdPair.getClass();
                    com.facebook.h hVar = h.a;
                    synchronized (hVar) {
                        s sVarB = hVar.b(accessTokenAppIdPair);
                        if (sVarB != null) {
                            sVarB.a(appEvent);
                        }
                        break;
                    }
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = com.facebook.appevents.k.c;
                    if (g.i() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY) {
                        com.facebook.h hVar2 = h.a;
                        synchronized (hVar2) {
                            i2 = 0;
                            for (s sVar : ((HashMap) hVar2.a).values()) {
                                synchronized (sVar) {
                                    try {
                                        if (!st1.a.contains(sVar)) {
                                            try {
                                                size = sVar.c.size();
                                            } catch (Throwable th3) {
                                                st1.a(sVar, th3);
                                                size = 0;
                                            }
                                        }
                                        size = 0;
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                i2 += size;
                            }
                        }
                        if (i2 > 100) {
                            h.d(FlushReason.EVENT_THRESHOLD);
                            return;
                        }
                    }
                    if (h.c == null) {
                        h.c = h.b.schedule(h.d, 15L, TimeUnit.SECONDS);
                        return;
                    }
                    return;
                } catch (Throwable th5) {
                    st1.a(h.class, th5);
                    return;
                }
            case 5:
                AccessTokenAppIdPair accessTokenAppIdPair2 = (AccessTokenAppIdPair) this.b;
                s sVar2 = (s) this.c;
                if (st1.a.contains(h.class)) {
                    return;
                }
                try {
                    i.x(accessTokenAppIdPair2, sVar2);
                    return;
                } catch (Throwable th6) {
                    st1.a(h.class, th6);
                    return;
                }
            case 6:
                Context context = (Context) this.b;
                com.facebook.appevents.k kVar2 = (com.facebook.appevents.k) this.c;
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i6 = 0;
                for (int i7 = 0; i7 < 11; i7++) {
                    String str2 = strArr[i7];
                    String str3 = strArr2[i7];
                    try {
                        Class.forName(str2);
                        bundle.putInt(str3, 1);
                        i6 |= 1 << i7;
                    } catch (ClassNotFoundException unused) {
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                if (sharedPreferences.getInt("kitsBitmask", 0) != i6) {
                    sharedPreferences.edit().putInt("kitsBitmask", i6).apply();
                    kVar2.g(bundle, "fb_sdk_initialize");
                    return;
                }
                return;
            case 7:
                com.facebook.internal.n0 n0Var2 = (com.facebook.internal.n0) this.b;
                a36 a36Var = (a36) this.c;
                try {
                    ((Runnable) n0Var2.b).run();
                    return;
                } finally {
                    a36Var.c(n0Var2);
                }
            case 8:
                com.facebook.login.c0 c0Var = (com.facebook.login.c0) this.b;
                Bundle bundle2 = (Bundle) this.c;
                if (st1.a.contains(com.facebook.login.c0.class)) {
                    return;
                }
                try {
                    c0Var.b.c(bundle2, "fb_mobile_login_heartbeat");
                    return;
                } catch (Throwable th7) {
                    st1.a(com.facebook.login.c0.class, th7);
                    return;
                }
            case 9:
                ((MolocoUnityShowCallback) this.b).onAdShowFailed((String) this.c, "Ad cannot be shown as it was not loaded");
                return;
            case 10:
                MolocoUnityShowCallback molocoUnityShowCallback = (MolocoUnityShowCallback) this.b;
                MolocoAdError molocoAdError = (MolocoAdError) this.c;
                molocoUnityShowCallback.onAdShowFailed(molocoAdError.getAdUnitId(), molocoAdError.toString());
                return;
            case 11:
                View view = (View) this.b;
                Function0 function0 = (Function0) this.c;
                view.setVisibility(8);
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 12:
                q2c q2cVar = (q2c) this.b;
                RewardedAd rewardedAd = (RewardedAd) this.c;
                z2c z2cVar = (z2c) q2cVar.c;
                j45 j45Var = rewardedAd == null ? null : new j45(h3c.c(rewardedAd, new String[]{"zzb", "zza", "b", CampaignEx.JSON_KEY_AD_K, "ae"}), rewardedAd.getResponseInfo().toString());
                z2cVar.e(j45Var);
                ((f) q2cVar.b).b(z2cVar, j45Var);
                return;
            case 13:
                q2c q2cVar2 = (q2c) this.b;
                LoadAdError loadAdError = (LoadAdError) this.c;
                ((f) q2cVar2.b).a((a3c) q2cVar2.c, new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage()));
                return;
            case 14:
                q2c q2cVar3 = (q2c) this.b;
                LoadAdError loadAdError2 = (LoadAdError) this.c;
                ((f) q2cVar3.b).a((y2c) q2cVar3.c, new eb0(eb0.p, loadAdError2.getCode(), loadAdError2.getMessage()));
                return;
            case 15:
                q2c q2cVar4 = (q2c) this.b;
                LoadAdError loadAdError3 = (LoadAdError) this.c;
                ((f) q2cVar4.b).a((z2c) q2cVar4.c, new eb0(eb0.p, loadAdError3.getCode(), loadAdError3.getMessage()));
                return;
            case 16:
                q2c q2cVar5 = (q2c) this.b;
                RewardedAd rewardedAd2 = (RewardedAd) this.c;
                a3c a3cVar = (a3c) q2cVar5.c;
                j45 j45Var2 = rewardedAd2 == null ? null : new j45(i3c.c(rewardedAd2, new String[]{"zzb", "zza", "b", CampaignEx.JSON_KEY_AD_K, "ae"}), rewardedAd2.getResponseInfo().toString());
                a3cVar.e(j45Var2);
                ((f) q2cVar5.b).b(a3cVar, j45Var2);
                return;
            case 17:
                q2c q2cVar6 = (q2c) this.b;
                RewardedAd rewardedAd3 = (RewardedAd) this.c;
                y2c y2cVar = (y2c) q2cVar6.c;
                j45 j45Var3 = rewardedAd3 == null ? null : new j45(g3c.c(rewardedAd3, new String[]{"zzb", "zza", "b", CampaignEx.JSON_KEY_AD_K, "ae"}), rewardedAd3.getResponseInfo().toString());
                y2cVar.e(j45Var3);
                ((f) q2cVar6.b).b(y2cVar, j45Var3);
                return;
            case 18:
                ((s2c) this.b).a.h(h3c.b((AdValue) this.c));
                return;
            case 19:
                ((t2c) this.b).a.h(i3c.b((AdValue) this.c));
                return;
            case 20:
                ((v2c) this.b).a.h(g3c.b((AdValue) this.c));
                return;
            case 21:
                d1.a((f2) this.b, (TJOfferwallDiscoverRequestListener) this.c);
                return;
            case 22:
                ((e) this.b).b((a) this.c);
                return;
            case 23:
                ((e) this.b).b((Context) this.c);
                return;
            case 24:
                io.bidmachine.rendering.internal.view.f fVar = (io.bidmachine.rendering.internal.view.f) this.b;
                ps0 ps0Var = (ps0) this.c;
                int i8 = io.bidmachine.rendering.internal.view.f.e;
                r3c r3cVar = fVar.d;
                if (r3cVar != null) {
                    ((io.bidmachine.rendering.internal.controller.a) r3cVar).a.a(ps0Var);
                    return;
                }
                return;
            case 25:
                ((p) this.b).a(this.c);
                return;
            case 26:
                ((com.applovin.impl.mediation.h) this.b).a((Runnable) this.c);
                return;
            case 27:
                ((h0) this.b).a((SensorEventListener) this.c);
                return;
            case 28:
                ((com.mbridge.msdk.setting.i) this.b).j((String) this.c);
                return;
            default:
                com.vungle.ads.internal.load.k.a((l) this.b, (Throwable) this.c);
                return;
        }
    }
}
