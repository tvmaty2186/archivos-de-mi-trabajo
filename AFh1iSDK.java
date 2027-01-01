package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFh1iSDK extends AFh1rSDK {
    @Override // com.appsflyer.internal.AFh1rSDK
    public final boolean areAllFieldsValid() {
        return true;
    }

    @Override // com.appsflyer.internal.AFh1rSDK
    public final AFe1mSDK getMonetizationNetwork() {
        return this.component2 == 1 ? AFe1mSDK.CONVERSION : AFe1mSDK.LAUNCH;
    }
}
