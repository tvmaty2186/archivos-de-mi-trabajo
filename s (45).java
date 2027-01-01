package com.vungle.ads.internal;

import android.content.Context;
import com.tiktok.appevents.ErrorData;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdExpiredOnPlayError;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.AdMarkupJsonError;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.EmptyBidPayloadError;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.InvalidBannerSizeError;
import com.vungle.ads.InvalidCSBDataError;
import com.vungle.ads.PlacementAdTypeMismatchError;
import com.vungle.ads.PlacementNotFoundError;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.dv9;
import defpackage.f94;
import defpackage.fj5;
import defpackage.l2c;
import defpackage.mq5;
import defpackage.wq8;
import defpackage.yz0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.NotImplementedError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class s implements com.vungle.ads.internal.load.a {
    public static final fj5 p = mq5.a(i.a);
    public final Context a;
    public volatile h b;
    public com.vungle.ads.internal.model.i0 c;
    public j3 d;
    public com.vungle.ads.internal.model.q0 e;
    public com.vungle.ads.internal.load.a f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.vungle.ads.internal.load.i f2545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l2 f2546i;
    public l2 j;
    public final q1 k;
    public final q1 l;
    public com.vungle.ads.internal.util.s m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;

    public s(Context context) {
        context.getClass();
        this.a = context;
        this.b = h.a;
        this.g = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new r(context));
        this.k = new q1(Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS);
        this.l = new q1(Sdk.SDKMetric.SDKMetricType.AD_VALIDATION_TO_PRESENT_DURATION_MS);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
    }

    public final void a(String str, String str2, VungleCSBData vungleCSBData, com.vungle.ads.internal.load.a aVar) {
        InvalidCSBDataError invalidCSBDataError;
        Sdk.SDKError.Reason reason;
        str.getClass();
        aVar.getClass();
        com.vungle.ads.internal.util.s sVar = this.m;
        if (sVar != null) {
            sVar.a(this.b);
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.LOAD_AD_API, 0L, this.m, null, 10);
        l2 l2Var = new l2(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_ADO_DURATION_MS);
        this.j = l2Var;
        l2Var.e();
        this.f = aVar;
        if (!VungleAds.INSTANCE.isInitialized()) {
            aVar.onFailure(new SdkNotInitialized(ErrorData.TT_DDL_MSG_NOT_INIT).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        }
        ConfigManager.INSTANCE.getClass();
        j3 j3VarA = ConfigManager.a(str);
        if (j3VarA != null) {
            this.d = j3VarA;
            if (!a(j3VarA)) {
                aVar.onFailure(new PlacementAdTypeMismatchError(j3VarA.b()).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            } else if (vungleCSBData == null && j3VarA.a() && (str2 == null || str2.length() == 0)) {
                aVar.onFailure(new EmptyBidPayloadError(str).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            }
        } else if (ConfigManager.b() != -1) {
            aVar.onFailure(new PlacementNotFoundError(str).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        } else {
            j3VarA = new j3(str);
            this.d = j3VarA;
        }
        VungleAdSize vungleAdSizeB = b();
        if (!a(vungleAdSizeB)) {
            aVar.onFailure(new InvalidBannerSizeError(vungleAdSizeB != null ? vungleAdSizeB.toString() : null).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        }
        if (this.b != h.a) {
            switch (this.b.ordinal()) {
                case 0:
                    throw new NotImplementedError(null, 1, null);
                case 1:
                    reason = Sdk.SDKError.Reason.AD_IS_LOADING;
                    break;
                case 2:
                    reason = Sdk.SDKError.Reason.AD_ALREADY_LOADED;
                    break;
                case 3:
                    reason = Sdk.SDKError.Reason.AD_IS_PLAYING;
                    break;
                case 4:
                    reason = Sdk.SDKError.Reason.AD_IS_PLAYING;
                    break;
                case 5:
                    reason = Sdk.SDKError.Reason.AD_CONSUMED;
                    break;
                case 6:
                    reason = Sdk.SDKError.Reason.AD_ALREADY_FAILED;
                    break;
                default:
                    l2c.g();
                    return;
            }
            aVar.onFailure(new InvalidAdStateError(reason, this.b + " state is incorrect for load").setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        }
        l2 l2Var2 = new l2(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS);
        this.f2546i = l2Var2;
        l2Var2.e();
        if (str2 != null && str2.length() != 0) {
            try {
                fj5 fj5Var = p;
                this.e = (com.vungle.ads.internal.model.q0) fj5Var.a(str2, f94.H(fj5Var.b, wq8.c(com.vungle.ads.internal.model.q0.class)));
            } catch (IllegalArgumentException e) {
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Unable to decode payload into BidPayload object. Error: ");
                sbA.append(e.getLocalizedMessage());
                aVar.onFailure(new AdMarkupInvalidError(sbA.toString()).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            } catch (Throwable th) {
                aVar.onFailure(new AdMarkupJsonError(th.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            }
        }
        if (vungleCSBData != null) {
            double bidFloor = vungleCSBData.getBidFloor();
            if (bidFloor < 0.0d) {
                invalidCSBDataError = new InvalidCSBDataError("bidFloor must be >= 0, got: " + bidFloor);
            } else {
                invalidCSBDataError = null;
            }
            if (invalidCSBDataError == null) {
                int phase = vungleCSBData.getPhase();
                invalidCSBDataError = (1 > phase || phase >= 3) ? new InvalidCSBDataError(dv9.h("phase must be 1 or 2, got: ", phase)) : null;
                if (invalidCSBDataError == null) {
                    invalidCSBDataError = vungleCSBData.getAuctionId().length() > 500 ? new InvalidCSBDataError("auctionId exceeds maximum length of 500") : null;
                    if (invalidCSBDataError == null) {
                        invalidCSBDataError = vungleCSBData.getCreativeId().length() > 500 ? new InvalidCSBDataError("creativeId exceeds maximum length of 500") : null;
                        if (invalidCSBDataError == null) {
                            invalidCSBDataError = vungleCSBData.getAdUnitId().length() > 500 ? new InvalidCSBDataError("adUnitId exceeds maximum length of 500") : null;
                        }
                    }
                    if (invalidCSBDataError == null) {
                        Map<String, String> extras = vungleCSBData.getExtras();
                        if (extras == null) {
                            invalidCSBDataError = null;
                            break;
                        }
                        if (extras.size() <= 50) {
                            Iterator<Map.Entry<String, String>> it = extras.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    invalidCSBDataError = null;
                                    break;
                                }
                                Map.Entry<String, String> next = it.next();
                                String key = next.getKey();
                                String value = next.getValue();
                                if (key.length() == 0) {
                                    invalidCSBDataError = new InvalidCSBDataError("extras contains empty key");
                                    break;
                                } else if (key.length() > 100) {
                                    invalidCSBDataError = new InvalidCSBDataError(com.iab.omid.library.vungle.d.a("extras key exceeds maximum length of 100: ", key));
                                    break;
                                } else if (value.length() > 500) {
                                    invalidCSBDataError = new InvalidCSBDataError(yz0.h("extras value for key '", key, "' exceeds maximum length of 500"));
                                    break;
                                }
                            }
                        } else {
                            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("extras map exceeds maximum of 50 entries, got: ");
                            sbA2.append(extras.size());
                            invalidCSBDataError = new InvalidCSBDataError(sbA2.toString());
                        }
                    }
                }
            }
            if (invalidCSBDataError != null) {
                aVar.onFailure(invalidCSBDataError.setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            }
        }
        a(h.b);
        Context context = this.a;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        Lazy lazyA = kotlin.a.a(lazyThreadSafetyMode, new k(context));
        Lazy lazyA2 = kotlin.a.a(lazyThreadSafetyMode, new l(this.a));
        Lazy lazyA3 = kotlin.a.a(lazyThreadSafetyMode, new m(this.a));
        Lazy lazyA4 = kotlin.a.a(lazyThreadSafetyMode, new n(this.a));
        if (vungleCSBData != null) {
            com.vungle.ads.internal.util.s sVar2 = this.m;
            if (sVar2 != null) {
                sVar2.a(vungleCSBData.getPhase() == 2 ? 4L : 3L);
            }
            this.f2545h = new com.vungle.ads.internal.load.j(this.a, (VungleApiClient) this.g.getValue(), (com.vungle.ads.internal.executor.d) lazyA2.getValue(), (com.vungle.ads.internal.omsdk.c) lazyA.getValue(), (com.vungle.ads.internal.downloader.n) lazyA4.getValue(), (PathProvider) lazyA3.getValue(), new com.vungle.ads.internal.load.b(j3VarA, null, vungleAdSizeB, vungleCSBData));
        } else if (str2 == null || str2.length() == 0) {
            com.vungle.ads.internal.util.s sVar3 = this.m;
            if (sVar3 != null) {
                sVar3.a((Long) 1L);
            }
            this.f2545h = new com.vungle.ads.internal.load.l(this.a, (VungleApiClient) this.g.getValue(), (com.vungle.ads.internal.executor.d) lazyA2.getValue(), (com.vungle.ads.internal.omsdk.c) lazyA.getValue(), (com.vungle.ads.internal.downloader.n) lazyA4.getValue(), (PathProvider) lazyA3.getValue(), new com.vungle.ads.internal.load.b(j3VarA, null, vungleAdSizeB, null));
        } else {
            com.vungle.ads.internal.util.s sVar4 = this.m;
            if (sVar4 != null) {
                sVar4.a((Long) 2L);
            }
            this.f2545h = new com.vungle.ads.internal.load.p(this.a, (VungleApiClient) this.g.getValue(), (com.vungle.ads.internal.executor.d) lazyA2.getValue(), (com.vungle.ads.internal.omsdk.c) lazyA.getValue(), (com.vungle.ads.internal.downloader.n) lazyA4.getValue(), (PathProvider) lazyA3.getValue(), new com.vungle.ads.internal.load.b(j3VarA, this.e, vungleAdSizeB, null));
        }
        com.vungle.ads.internal.load.i iVar = this.f2545h;
        if (iVar != null) {
            iVar.a(this.m);
        }
        com.vungle.ads.internal.load.i iVar2 = this.f2545h;
        if (iVar2 != null) {
            iVar2.a(this);
        }
    }

    public abstract boolean a(VungleAdSize vungleAdSize);

    public abstract boolean a(j3 j3Var);

    public abstract VungleAdSize b();

    public void b(com.vungle.ads.internal.model.i0 i0Var) {
        i0Var.getClass();
    }

    public final com.vungle.ads.internal.model.i0 c() {
        return this.c;
    }

    public final Context d() {
        return this.a;
    }

    public final com.vungle.ads.internal.util.s e() {
        return this.m;
    }

    public final j3 f() {
        return this.d;
    }

    public final q1 g() {
        return this.k;
    }

    public final q1 h() {
        return this.l;
    }

    public final boolean i() {
        return this.b == h.d || this.b == h.e;
    }

    public InvalidAdStateError j() {
        if (this.b == h.d) {
            return new InvalidAdStateError(Sdk.SDKError.Reason.AD_IS_PLAYING, "Current ad is playing");
        }
        if (this.b == h.e) {
            return new InvalidAdStateError(Sdk.SDKError.Reason.AD_IS_PLAYING, "Current ad is playing, impression logged");
        }
        if (this.b == h.c) {
            return null;
        }
        return new InvalidAdStateError(Sdk.SDKError.Reason.AD_NOT_LOADED, this.b + " is not READY");
    }

    public final void k() {
        List<String> listR;
        if (!this.o.compareAndSet(false, true)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdInternal", "Loss URL already sent, skipping");
            return;
        }
        com.vungle.ads.internal.model.i0 i0Var = this.c;
        if (i0Var == null || (listR = i0Var.r()) == null) {
            return;
        }
        Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new p(this.a));
        for (String str : listR) {
            if (com.vungle.ads.internal.util.n.a(str)) {
                ((com.vungle.ads.internal.network.r) lazyA.getValue()).a(new com.vungle.ads.internal.network.p(str).d().a(), false);
            } else {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("AdInternal", "Invalid loss URL skipped: " + str);
            }
        }
    }

    public final void l() {
        List<String> listW;
        if (!this.n.compareAndSet(false, true)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdInternal", "Win URL already sent, skipping");
            return;
        }
        com.vungle.ads.internal.model.i0 i0Var = this.c;
        if (i0Var == null || (listW = i0Var.w()) == null) {
            return;
        }
        Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new q(this.a));
        for (String str : listW) {
            if (com.vungle.ads.internal.util.n.a(str)) {
                ((com.vungle.ads.internal.network.r) lazyA.getValue()).a(new com.vungle.ads.internal.network.p(str).d().a(), false);
            } else {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("AdInternal", "Invalid win URL skipped: " + str);
            }
        }
    }

    @Override // com.vungle.ads.internal.load.a
    public final void onFailure(VungleError vungleError) throws Throwable {
        vungleError.getClass();
        a(h.g);
        l2 l2Var = this.j;
        if (l2Var != null) {
            l2Var.a(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS);
            l2Var.d();
            AnalyticsClient.INSTANCE.a(l2Var, this.m, vungleError.getCode() + '-' + vungleError.getCom.google.android.gms.fido.u2f.api.common.ErrorResponseData.JSON_ERROR_MESSAGE java.lang.String());
        }
        com.vungle.ads.internal.load.a aVar = this.f;
        if (aVar != null) {
            aVar.onFailure(vungleError);
        }
    }

    @Override // com.vungle.ads.internal.load.a
    public final void onSuccess(com.vungle.ads.internal.model.i0 i0Var) throws Throwable {
        i0Var.getClass();
        this.c = i0Var;
        b(i0Var);
        a(h.c);
        a(i0Var);
        com.vungle.ads.internal.load.a aVar = this.f;
        if (aVar != null) {
            aVar.onSuccess(i0Var);
        }
        l2 l2Var = this.j;
        if (l2Var != null) {
            if (!i0Var.b()) {
                l2Var.a(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_DURATION_MS);
            }
            l2Var.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, l2Var, this.m, 4);
        }
        l2 l2Var2 = this.f2546i;
        if (l2Var2 != null) {
            if (!i0Var.b()) {
                l2Var2.a(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_DURATION_MS);
            }
            l2Var2.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, l2Var2, this.m, 4);
            Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new o(this.a));
            List listA = com.vungle.ads.internal.model.i0.a(i0Var, "ad.loadDuration", String.valueOf(l2Var2.c()), 4);
            if (listA != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    ((com.vungle.ads.internal.network.r) lazyA.getValue()).a(new com.vungle.ads.internal.network.p((String) it.next()).b("ad.loadDuration").a(this.m).a(), false);
                }
            }
        }
    }

    public final void a(h hVar) {
        String strH;
        hVar.getClass();
        if (hVar.a()) {
            com.vungle.ads.internal.load.i iVar = this.f2545h;
            if (iVar != null) {
                iVar.a();
            }
            com.vungle.ads.internal.model.i0 i0Var = this.c;
            if (i0Var != null && (strH = i0Var.h()) != null) {
                ((com.vungle.ads.internal.task.r) ((com.vungle.ads.internal.task.g) kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new j(this.a)).getValue())).a(com.vungle.ads.internal.task.a.a(strH, null, 2));
            }
        }
        this.b = this.b.b(hVar);
        com.vungle.ads.internal.util.s sVar = this.m;
        if (sVar == null) {
            return;
        }
        sVar.a(this.b);
    }

    public final VungleError a(boolean z) {
        VungleError adExpiredError;
        com.vungle.ads.internal.model.i iVarK;
        VungleError vungleErrorJ = j();
        com.vungle.ads.internal.model.i0 i0Var = this.c;
        if (i0Var == null) {
            vungleErrorJ = new AdNotLoadedCantPlay("adv is null on onPlay=" + z);
        } else if (vungleErrorJ == null) {
            Integer num = null;
            if (!i0Var.x()) {
                return null;
            }
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Ad expiry: ");
            com.vungle.ads.internal.model.i0 i0Var2 = this.c;
            if (i0Var2 != null && (iVarK = i0Var2.k()) != null) {
                num = iVarK.d;
            }
            sbA.append(num);
            sbA.append(", device: ");
            sbA.append(System.currentTimeMillis());
            String string = sbA.toString();
            if (z) {
                adExpiredError = new AdExpiredOnPlayError(string);
            } else {
                adExpiredError = new AdExpiredError(string);
            }
            vungleErrorJ = adExpiredError;
        }
        if (z) {
            vungleErrorJ.setLogEntry$vungle_ads_release(this.m).logErrorNoReturnValue$vungle_ads_release();
        }
        return vungleErrorJ;
    }

    public void a(com.vungle.ads.internal.model.i0 i0Var) {
        i0Var.getClass();
    }

    public final void a() {
        com.vungle.ads.internal.model.i0 i0Var = this.c;
        if (i0Var != null && i0Var.B()) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdInternal", "Skip cancelling download for ads with partial download enabled.");
        } else {
            com.vungle.ads.internal.load.i iVar = this.f2545h;
            if (iVar != null) {
                iVar.a();
            }
        }
    }

    public final boolean a(int i2) {
        return this.b == h.c && i2 == 304;
    }
}
