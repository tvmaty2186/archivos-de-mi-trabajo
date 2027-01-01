package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ExternalOfferAvailabilityListener;
import com.android.billingclient.api.k;
import com.android.billingclient.api.zzcy;
import com.google.android.gms.internal.play_billing.zzal;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gcc extends zzal {
    public final ExternalOfferAvailabilityListener a;
    public final icc b;
    public final int c;

    public /* synthetic */ gcc(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, y8c y8cVar, int i2) {
        this.a = externalOfferAvailabilityListener;
        this.b = y8cVar;
        this.c = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final void zza(Bundle bundle) {
        ExternalOfferAvailabilityListener externalOfferAvailabilityListener = this.a;
        int i2 = this.c;
        icc iccVar = this.b;
        if (bundle == null) {
            zzjd zzjdVar = zzjd.NULL_BUNDLE_FROM_IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL;
            BillingResult billingResult = k.f508h;
            int i3 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar, 23, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
            return;
        }
        int iZzb = zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = k.a(iZzb, zzc.zzk(bundle, "BillingClient"));
        if (iZzb != 0) {
            zzc.zzo("BillingClient", "isExternalOfferAvailableAsync() failed. Response code: " + iZzb);
            zzjd zzjdVar2 = zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i4 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar2, 23, billingResultA, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
        }
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResultA);
    }
}
