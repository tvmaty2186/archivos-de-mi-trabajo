package com.appsflyer.internal;

import defpackage.dv9;
import defpackage.js1;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u0014\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\u0014\u0010 \u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f"}, d2 = {"Lcom/appsflyer/internal/AFi1xSDK;", "", "", "p0", "", "p1", "", "", "p2", "", "p3", "p4", "p5", "<init>", "(JFLjava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "getMonetizationNetwork", "()Z", "getRevenue", "getCurrencyIso4217Code", "Ljava/lang/String;", "AFAdRevenueData", "I", "getMediationNetwork", "F", "areAllFieldsValid", "Ljava/util/List;", "J", "component3"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFi1xSDK {

    /* JADX INFO: renamed from: AFAdRevenueData, reason: from kotlin metadata */
    public final int getMediationNetwork;

    /* JADX INFO: renamed from: areAllFieldsValid, reason: from kotlin metadata */
    @NotNull
    public final String getMonetizationNetwork;

    /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: from kotlin metadata */
    @NotNull
    public final String AFAdRevenueData;

    /* JADX INFO: renamed from: getMediationNetwork, reason: from kotlin metadata */
    @NotNull
    public List<String> areAllFieldsValid;

    /* JADX INFO: renamed from: getMonetizationNetwork, reason: from kotlin metadata */
    public long component3;

    /* JADX INFO: renamed from: getRevenue, reason: from kotlin metadata */
    public final float getCurrencyIso4217Code;

    public AFi1xSDK(long j, float f, @NotNull List<String> list, int i2, @NotNull String str, @NotNull String str2) {
        list.getClass();
        str.getClass();
        str2.getClass();
        this.component3 = j;
        this.getCurrencyIso4217Code = f;
        this.areAllFieldsValid = list;
        this.getMediationNetwork = i2;
        this.AFAdRevenueData = str;
        this.getMonetizationNetwork = str2;
    }

    public final boolean equals(@Nullable Object p0) {
        if (this == p0) {
            return true;
        }
        if (!AFi1xSDK.class.equals(p0 != null ? p0.getClass() : null)) {
            return false;
        }
        p0.getClass();
        AFi1xSDK aFi1xSDK = (AFi1xSDK) p0;
        return this.component3 == aFi1xSDK.component3 && this.getCurrencyIso4217Code == aFi1xSDK.getCurrencyIso4217Code && Intrinsics.b(this.areAllFieldsValid, aFi1xSDK.areAllFieldsValid) && this.getMediationNetwork == aFi1xSDK.getMediationNetwork && Intrinsics.b(this.AFAdRevenueData, aFi1xSDK.AFAdRevenueData) && Intrinsics.b(this.getMonetizationNetwork, aFi1xSDK.getMonetizationNetwork);
    }

    public final boolean getMonetizationNetwork() {
        long millis = TimeUnit.SECONDS.toMillis(this.component3);
        AFa1tSDK revenue = AFa1tSDK.getRevenue();
        return millis > ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue}, 2094756742, -2094756729, System.identityHashCode(revenue))).component2().getRevenue();
    }

    public final int hashCode() {
        return this.getMonetizationNetwork.hashCode() + ((this.AFAdRevenueData.hashCode() + ((dv9.a(js1.a(this.getCurrencyIso4217Code, Long.hashCode(this.component3) * 31, 31), 31, this.areAllFieldsValid) + this.getMediationNetwork) * 31)) * 31);
    }
}
