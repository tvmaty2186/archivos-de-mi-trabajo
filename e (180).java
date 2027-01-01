package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import defpackage.icc;
import defpackage.y8c;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.google.android.gms.internal.play_billing.zzaf {
    public final BillingConfigResponseListener a;
    public final icc b;
    public final int c;

    public /* synthetic */ e(BillingConfigResponseListener billingConfigResponseListener, y8c y8cVar, int i2) {
        this.a = billingConfigResponseListener;
        this.b = y8cVar;
        this.c = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzag
    public final void zza(Bundle bundle) {
        int i2 = this.c;
        icc iccVar = this.b;
        BillingConfigResponseListener billingConfigResponseListener = this.a;
        if (bundle == null) {
            zzjd zzjdVar = zzjd.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            BillingResult billingResult = k.f508h;
            int i3 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar, 13, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        String strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient");
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(iZzb);
        builderNewBuilder.setDebugMessage(strZzk);
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "getBillingConfig() failed. Response code: " + iZzb);
            BillingResult billingResultBuild = builderNewBuilder.build();
            zzjd zzjdVar2 = zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i4 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar2, 13, billingResultBuild, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            billingConfigResponseListener.onBillingConfigResponse(billingResultBuild, null);
            return;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            builderNewBuilder.setResponseCode(6);
            BillingResult billingResultBuild2 = builderNewBuilder.build();
            zzjd zzjdVar3 = zzjd.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
            int i5 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar3, 13, billingResultBuild2, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            billingConfigResponseListener.onBillingConfigResponse(billingResultBuild2, null);
            return;
        }
        try {
            billingConfigResponseListener.onBillingConfigResponse(builderNewBuilder.build(), new BillingConfig(bundle.getString("BILLING_CONFIG")));
        } catch (JSONException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e);
            zzjd zzjdVar4 = zzjd.ERROR_DECODING_BILLING_CONFIG_DATA;
            BillingResult billingResult2 = k.f508h;
            int i6 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar4, 13, billingResult2, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
        }
    }
}
