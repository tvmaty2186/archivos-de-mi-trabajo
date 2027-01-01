package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import defpackage.px8;
import defpackage.y02;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u000e\u001a\u00020\u000b8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\f\u001a\u00020\u000b8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013"}, d2 = {"Lcom/appsflyer/internal/AFf1iSDK;", "", "Lcom/appsflyer/internal/AFc1pSDK;", "p0", "Lcom/appsflyer/internal/AFf1lSDK;", "p1", "<init>", "(Lcom/appsflyer/internal/AFc1pSDK;Lcom/appsflyer/internal/AFf1lSDK;)V", "", "getMonetizationNetwork", "()J", "", "getRevenue", "()Z", "getCurrencyIso4217Code", "Lcom/appsflyer/internal/AFc1pSDK;", "AFAdRevenueData", "Lkotlin/Lazy;", "getMediationNetwork", "Lcom/appsflyer/internal/AFf1lSDK;", "AFa1tSDK"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFf1iSDK {
    private static final long getMonetizationNetwork = 86400;

    /* JADX INFO: renamed from: AFAdRevenueData, reason: from kotlin metadata */
    @NotNull
    private final Lazy getCurrencyIso4217Code;

    /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: from kotlin metadata */
    @NotNull
    private final AFc1pSDK getMonetizationNetwork;

    /* JADX INFO: renamed from: getMediationNetwork, reason: from kotlin metadata */
    @NotNull
    private final Lazy getRevenue;

    /* JADX INFO: renamed from: getRevenue, reason: from kotlin metadata */
    @NotNull
    private final AFf1lSDK getMediationNetwork;

    public AFf1iSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFf1lSDK aFf1lSDK) {
        aFc1pSDK.getClass();
        aFf1lSDK.getClass();
        this.getMonetizationNetwork = aFc1pSDK;
        this.getMediationNetwork = aFf1lSDK;
        this.getCurrencyIso4217Code = kotlin.a.b(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFf1iSDK.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(Boolean.parseBoolean(AFf1iSDK.this.getMonetizationNetwork.AFAdRevenueData("com.appsflyer.rc.sandbox")));
            }
        });
        this.getRevenue = kotlin.a.b(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFf1iSDK.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(Boolean.parseBoolean(AFf1iSDK.this.getMonetizationNetwork.AFAdRevenueData("com.appsflyer.rc.staging")));
            }
        });
    }

    public final boolean AFAdRevenueData() {
        return ((Boolean) this.getCurrencyIso4217Code.getValue()).booleanValue();
    }

    public final boolean getMediationNetwork() {
        return ((Boolean) this.getRevenue.getValue()).booleanValue();
    }

    public final long getMonetizationNetwork() {
        Object objH;
        String strAFAdRevenueData = this.getMonetizationNetwork.AFAdRevenueData("com.appsflyer.rc.cache.max-age-fallback");
        if (strAFAdRevenueData == null) {
            return getMonetizationNetwork;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Long.valueOf(Long.parseLong(strAFAdRevenueData)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            AFLogger.afErrorLog("Can't read maxAgeFallback from Manifest: " + thM809exceptionOrNullimpl.getMessage(), thM809exceptionOrNullimpl);
            objH = Long.valueOf(getMonetizationNetwork);
        }
        return ((Number) objH).longValue();
    }

    public final boolean getRevenue() {
        AFi1xSDK aFi1xSDK;
        AFi1wSDK aFi1wSDK = this.getMediationNetwork.getMonetizationNetwork;
        if (aFi1wSDK == null) {
            AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.REMOTE_CONTROL, "active config is missing - fetching from CDN", false, 4, null);
            return true;
        }
        AFh1cSDK aFh1cSDK = aFi1wSDK.getMonetizationNetwork;
        boolean monetizationNetwork = (aFh1cSDK == null || (aFi1xSDK = aFh1cSDK.getMediationNetwork) == null) ? false : aFi1xSDK.getMonetizationNetwork();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AFf1lSDK aFf1lSDK = this.getMediationNetwork;
        return monetizationNetwork || jCurrentTimeMillis - aFf1lSDK.getRevenue > TimeUnit.SECONDS.toMillis(aFf1lSDK.getCurrencyIso4217Code);
    }
}
