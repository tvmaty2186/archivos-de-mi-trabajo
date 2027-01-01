package com.appsflyer.internal;

import com.appsflyer.AppsFlyerLib;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0005H\u0017¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/appsflyer/internal/AFd1wSDK;", "Lcom/appsflyer/internal/AFd1zSDK;", "", "p0", "", "", "p1", "", "p2", "<init>", "([BLjava/util/Map;I)V", "AFAdRevenueData", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/appsflyer/internal/AFd1gSDK;", "getRevenue", "Lcom/appsflyer/internal/AFd1gSDK;", "getMediationNetwork", "()Lcom/appsflyer/internal/AFd1gSDK;", "getMonetizationNetwork", "()Ljava/lang/String;", "getCurrencyIso4217Code", "AFa1tSDK"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFd1wSDK extends AFd1zSDK {

    @NotNull
    private final AFd1gSDK getRevenue;

    @NotNull
    public static String AFAdRevenueData = "https://%smonitorsdk.%s/remote-debug/exception-manager";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFd1wSDK(@NotNull byte[] bArr, @Nullable Map<String, String> map, int i2) {
        super(bArr, map, i2);
        bArr.getClass();
        this.getRevenue = AFd1gSDK.JSON;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    @NotNull
    public final String AFAdRevenueData(@NotNull String str) {
        str.getClass();
        return AFd1rSDK.getMonetizationNetwork(str);
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    @NotNull
    /* JADX INFO: renamed from: getMediationNetwork, reason: from getter */
    public final AFd1gSDK getGetRevenue() {
        return this.getRevenue;
    }

    @Override // com.appsflyer.internal.AFd1zSDK
    @NotNull
    public final String getMonetizationNetwork() {
        return String.format(AFAdRevenueData, AppsFlyerLib.getInstance().getHostPrefix(), AFa1tSDK.getRevenue().getHostName());
    }
}
