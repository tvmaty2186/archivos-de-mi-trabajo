package com.appsflyer.internal;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements AFd1vSDK.AFa1ySDK, AFf1mSDK, OnSuccessListener {
    public final /* synthetic */ Object a;

    public /* synthetic */ c(Object obj) {
        this.a = obj;
    }

    @Override // com.appsflyer.internal.AFd1vSDK.AFa1ySDK
    public void onConfigurationChanged(boolean z) {
        ((AFa1tSDK) this.a).getCurrencyIso4217Code(z);
    }

    @Override // com.appsflyer.internal.AFf1mSDK
    public void onRemoteConfigUpdateFinished(AFf1nSDK aFf1nSDK) {
        ((AFa1tSDK) this.a).getRevenue(aFf1nSDK);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        AFb1cSDK.AFAdRevenueData((AFb1cSDK) this.a, (AppSetIdInfo) obj);
    }
}
