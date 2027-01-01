package com.appsflyer.internal;

import android.net.TrafficStats;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ij6;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AFe1sSDK<Result> implements Comparable<AFe1sSDK<?>>, Callable<AFe1rSDK> {
    private static final AtomicInteger areAllFieldsValid = new AtomicInteger();

    @NonNull
    public final Set<AFe1mSDK> AFAdRevenueData;
    private long component1;
    private final int component2;

    @Nullable
    private Throwable component3;
    private final String component4;

    @NonNull
    public final AFe1mSDK getCurrencyIso4217Code;

    @Nullable
    public AFe1rSDK getMediationNetwork;
    public volatile int getMonetizationNetwork;

    @NonNull
    public final Set<AFe1mSDK> getRevenue;
    private boolean toString;

    public AFe1sSDK(@NonNull AFe1mSDK aFe1mSDK, @NonNull AFe1mSDK[] aFe1mSDKArr, @Nullable String str) {
        HashSet hashSet = new HashSet();
        this.getRevenue = hashSet;
        this.AFAdRevenueData = new HashSet();
        int iIncrementAndGet = areAllFieldsValid.incrementAndGet();
        this.component2 = iIncrementAndGet;
        this.toString = false;
        this.getMonetizationNetwork = 0;
        this.getCurrencyIso4217Code = aFe1mSDK;
        Collections.addAll(hashSet, aFe1mSDKArr);
        if (str != null) {
            this.component4 = str;
        } else {
            this.component4 = String.valueOf(iIncrementAndGet);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AFe1sSDK<?> aFe1sSDK) {
        int i2 = this.getCurrencyIso4217Code.unregisterClient - aFe1sSDK.getCurrencyIso4217Code.unregisterClient;
        if (i2 != 0) {
            return i2;
        }
        if (this.component4.equals(aFe1sSDK.component4)) {
            return 0;
        }
        return this.component2 - aFe1sSDK.component2;
    }

    @Nullable
    public final Throwable component1() {
        return this.component3;
    }

    public final boolean component2() {
        return this.toString;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: component4, reason: merged with bridge method [inline-methods] */
    public final AFe1rSDK call() throws Exception {
        TrafficStats.setThreadStatsTag(82339054);
        this.getMediationNetwork = null;
        this.component3 = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.getMonetizationNetwork++;
        try {
            AFe1rSDK revenue = getRevenue();
            this.getMediationNetwork = revenue;
            this.component1 = System.currentTimeMillis() - jCurrentTimeMillis;
            getMediationNetwork();
            return revenue;
        } catch (Throwable th) {
            try {
                this.component3 = th;
                this.getMediationNetwork = AFe1rSDK.FAILURE;
                getRevenue(th);
                throw th;
            } catch (Throwable th2) {
                this.component1 = System.currentTimeMillis() - jCurrentTimeMillis;
                getMediationNetwork();
                throw th2;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFe1sSDK aFe1sSDK = (AFe1sSDK) obj;
        if (this.getCurrencyIso4217Code != aFe1sSDK.getCurrencyIso4217Code) {
            return false;
        }
        return this.component4.equals(aFe1sSDK.component4);
    }

    public abstract boolean getCurrencyIso4217Code();

    public abstract long getMonetizationNetwork();

    @NonNull
    public abstract AFe1rSDK getRevenue() throws Exception;

    public final int hashCode() {
        return this.component4.hashCode() + (this.getCurrencyIso4217Code.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getCurrencyIso4217Code);
        sb.append("-");
        sb.append(this.component4);
        String string = sb.toString();
        if (String.valueOf(this.component2).equals(this.component4)) {
            return string;
        }
        StringBuilder sbS = ij6.s(string, "-");
        sbS.append(this.component2);
        return sbS.toString();
    }

    public void AFAdRevenueData() {
        this.toString = true;
    }

    public void getMediationNetwork() {
    }

    public void getRevenue(Throwable th) {
    }
}
