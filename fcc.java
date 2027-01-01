package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.AlternativeBillingOnlyAvailabilityListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.k;
import com.android.billingclient.api.zzcy;
import com.google.android.gms.internal.play_billing.zzaj;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fcc extends zzaj {
    public final AlternativeBillingOnlyAvailabilityListener a;
    public final icc b;
    public final int c;

    public /* synthetic */ fcc(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, y8c y8cVar, int i2) {
        this.a = alternativeBillingOnlyAvailabilityListener;
        this.b = y8cVar;
        this.c = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzak
    public final void zza(Bundle bundle) {
        AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener = this.a;
        int i2 = this.c;
        icc iccVar = this.b;
        if (bundle == null) {
            zzjd zzjdVar = zzjd.NULL_BUNDLE_FROM_IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL;
            BillingResult billingResult = k.f508h;
            int i3 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar, 14, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
            return;
        }
        int iZzb = zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = k.a(iZzb, zzc.zzk(bundle, "BillingClient"));
        if (iZzb != 0) {
            zzc.zzo("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iZzb);
            zzjd zzjdVar2 = zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i4 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar2, 14, billingResultA, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
        }
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResultA);
    }
}
