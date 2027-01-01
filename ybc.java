package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetails;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.k;
import com.android.billingclient.api.zzcy;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzw;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ybc extends zzw {
    public final AlternativeBillingOnlyReportingDetailsListener a;
    public final icc b;
    public final int c;

    public /* synthetic */ ybc(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, y8c y8cVar, int i2) {
        this.a = alternativeBillingOnlyReportingDetailsListener;
        this.b = y8cVar;
        this.c = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzx
    public final void zza(Bundle bundle) {
        int i2 = this.c;
        icc iccVar = this.b;
        AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener = this.a;
        if (bundle == null) {
            zzjd zzjdVar = zzjd.NULL_BUNDLE_FROM_CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL;
            BillingResult billingResult = k.f508h;
            int i3 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar, 15, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
            return;
        }
        int iZzb = zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = k.a(iZzb, zzc.zzk(bundle, "BillingClient"));
        if (iZzb != 0) {
            zzc.zzo("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iZzb);
            zzjd zzjdVar2 = zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i4 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar2, 15, billingResultA, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResultA, null);
            return;
        }
        try {
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResultA, new AlternativeBillingOnlyReportingDetails(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")));
        } catch (JSONException e) {
            zzc.zzp("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e);
            zzjd zzjdVar3 = zzjd.ERROR_DECODING_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS;
            BillingResult billingResult2 = k.f508h;
            int i5 = zzcy.zza;
            ((y8c) iccVar).b(zzcy.zzb(zzjdVar3, 15, billingResult2, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), i2);
            alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult2, null);
        }
    }
}
