package com.appsflyer.internal;

import com.appsflyer.AFInAppEventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFi1zSDK extends AFh1hSDK {
    public AFi1zSDK() {
        super(AFInAppEventType.PURCHASE, Boolean.TRUE);
    }

    @Override // com.appsflyer.internal.AFh1rSDK
    public final AFe1mSDK getMonetizationNetwork() {
        return AFe1mSDK.PURCHASE_VALIDATE;
    }
}
