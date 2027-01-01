package com.tiktok.iap.billing.client;

import com.tiktok.iap.billing.GPBillVersions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TTBillingFactory {
    public static IBillingProxy createBillingProxy() {
        return GPBillVersions.getMajorVersion() == GPBillVersions.GPBillingVer.V5_V8 ? new V5_V8BillingProxy() : new EmptyBillingProxy();
    }
}
