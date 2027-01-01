package com.appsflyer.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\u0007*\u00020\u0007H\u0017¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u000f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\r\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001b"}, d2 = {"Lcom/appsflyer/internal/AFd1mSDK;", "Lcom/appsflyer/internal/AFd1zSDK;", "Lcom/appsflyer/internal/AFc1pSDK;", "p0", "", "p1", "", "", "p2", "", "p3", "<init>", "(Lcom/appsflyer/internal/AFc1pSDK;[BLjava/util/Map;I)V", "AFAdRevenueData", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/appsflyer/internal/AFd1gSDK;", "component2", "Lcom/appsflyer/internal/AFd1gSDK;", "getMediationNetwork", "()Lcom/appsflyer/internal/AFd1gSDK;", "Lcom/appsflyer/internal/AFc1pSDK;", "getMonetizationNetwork", "", "getRevenue", "Z", "()Z", "getCurrencyIso4217Code", "()Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFd1mSDK extends AFd1zSDK {

    /* JADX INFO: renamed from: AFAdRevenueData, reason: from kotlin metadata */
    @NotNull
    public AFc1pSDK getMonetizationNetwork;

    /* JADX INFO: renamed from: component2, reason: from kotlin metadata */
    @NotNull
    private final AFd1gSDK getMediationNetwork;

    /* JADX INFO: renamed from: getRevenue, reason: from kotlin metadata */
    private final boolean getCurrencyIso4217Code;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFd1mSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull byte[] bArr) {
        this(aFc1pSDK, bArr, null, 0, 12, null);
        aFc1pSDK.getClass();
        bArr.getClass();
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    @NotNull
    public final String AFAdRevenueData(@NotNull String str) {
        str.getClass();
        return "[RD]: " + str;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    @NotNull
    /* JADX INFO: renamed from: getMediationNetwork, reason: from getter */
    public final AFd1gSDK getGetMediationNetwork() {
        return this.getMediationNetwork;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    @NotNull
    public final String getMonetizationNetwork() {
        AFj1fSDK aFj1fSDK = new AFj1fSDK(this.getMonetizationNetwork, null, 2, null);
        return aFj1fSDK.getRevenue(aFj1fSDK.getMediationNetwork.getMonetizationNetwork(AFj1fSDK.component4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AFd1mSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull byte[] bArr, @Nullable Map<String, String> map, int i2) {
        super(bArr, map, i2);
        aFc1pSDK.getClass();
        bArr.getClass();
        this.getMonetizationNetwork = aFc1pSDK;
        this.getMediationNetwork = AFd1gSDK.OCTET_STREAM;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    /* JADX INFO: renamed from: AFAdRevenueData, reason: from getter */
    public final boolean getGetCurrencyIso4217Code() {
        return this.getCurrencyIso4217Code;
    }

    public /* synthetic */ AFd1mSDK(AFc1pSDK aFc1pSDK, byte[] bArr, Map map, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFc1pSDK, bArr, (i3 & 4) != 0 ? null : map, (i3 & 8) != 0 ? 2000 : i2);
    }
}
