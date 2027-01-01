package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFb1cSDK implements AFb1hSDK {

    @NotNull
    private final AFc1kSDK AFAdRevenueData;

    @NotNull
    private final AFc1iSDK getMediationNetwork;

    @NotNull
    private final AFf1gSDK getRevenue;

    public AFb1cSDK(@NotNull AFc1kSDK aFc1kSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFf1gSDK aFf1gSDK) {
        aFc1kSDK.getClass();
        aFc1iSDK.getClass();
        aFf1gSDK.getClass();
        this.AFAdRevenueData = aFc1kSDK;
        this.getMediationNetwork = aFc1iSDK;
        this.getRevenue = aFf1gSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFb1cSDK aFb1cSDK, AppSetIdInfo appSetIdInfo) {
        aFb1cSDK.getClass();
        AFc1kSDK aFc1kSDK = aFb1cSDK.AFAdRevenueData;
        int scope = appSetIdInfo.getScope();
        String id = appSetIdInfo.getId();
        id.getClass();
        aFc1kSDK.copy = new AFb1gSDK(scope, id);
    }

    @Override // com.appsflyer.internal.AFb1hSDK
    public final boolean getMonetizationNetwork() {
        return !this.getRevenue.getRevenue() && !this.AFAdRevenueData.getMediationNetwork() && AFj1iSDK.AFAdRevenueData(this.getMediationNetwork.getRevenue) && AFj1iSDK.getMediationNetwork(this.getMediationNetwork.getRevenue);
    }

    @Override // com.appsflyer.internal.AFb1hSDK
    public final void getRevenue() {
        Context context = this.getMediationNetwork.getRevenue;
        if (context != null) {
            try {
                AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new c(this)).getClass();
            } catch (Throwable th) {
                AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "Error while trying to  fetch App set ID", th, false, false, false, false, 120, null);
                Unit unit = Unit.a;
            }
        }
    }
}
