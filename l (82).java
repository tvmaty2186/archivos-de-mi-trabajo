package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import defpackage.icc;
import defpackage.jna;
import defpackage.y8c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l {
    public static BillingResult a(Bundle bundle, String str, int i2, icc iccVar, int i3) {
        if (!bundle.containsKey("BILLING_RESULT")) {
            com.google.android.gms.internal.play_billing.zzc.zzo(str, "delegateToBackendAsync does not contain a billing result in the response");
            zzjd zzjdVar = zzjd.MISSING_BILLING_RESULT_IN_DELEGATE_TO_BACKEND_RESPONSE;
            BillingResult billingResult = k.f508h;
            jna.g0(zzjdVar, billingResult, iccVar, i2, i3);
            return billingResult;
        }
        try {
            byte[] byteArray = bundle.getByteArray("BILLING_RESULT");
            if (byteArray == null) {
                throw new Exception("Billing result is null");
            }
            com.google.android.gms.internal.play_billing.zzdw zzdwVarZzc = com.google.android.gms.internal.play_billing.zzdw.zzc(byteArray);
            BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
            builderNewBuilder.setResponseCode(zzdwVarZzc.zza());
            builderNewBuilder.setDebugMessage(zzdwVarZzc.zze());
            BillingResult billingResultBuild = builderNewBuilder.build();
            if (billingResultBuild.getResponseCode() != 0) {
                jna.g0(zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY, billingResultBuild, iccVar, i2, i3);
                return billingResultBuild;
            }
            if (bundle.containsKey("RESPONSE_DATA")) {
                return billingResultBuild;
            }
            com.google.android.gms.internal.play_billing.zzc.zzo(str, "delegateToBackendAsync returned a bundle with neither an error nor response data");
            zzjd zzjdVar2 = zzjd.MISSING_RESPONSE_DATA_IN_DELEGATE_TO_BACKEND_RESPONSE;
            BillingResult billingResult2 = k.f508h;
            jna.g0(zzjdVar2, billingResult2, iccVar, i2, i3);
            return billingResult2;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp(str, "Failed parsing BillingResult.", e);
            zzjd zzjdVar3 = zzjd.ERROR_DECODING_DELEGATE_TO_BACKEND_BILLING_RESULT;
            BillingResult billingResult3 = k.f508h;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar3, i2, billingResult3, zzcy.zza(e), zzjk.BROADCAST_ACTION_UNSPECIFIED), i3);
            return billingResult3;
        }
    }
}
