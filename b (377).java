package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzab;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import defpackage.icc;
import defpackage.jna;
import defpackage.y8c;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends zzab {
    public final /* synthetic */ int a = 1;
    public final int b;
    public final int c;
    public final ExecutorService d;
    public final icc e;
    public final Object f;

    public b(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i2, y8c y8cVar, int i3, ExecutorService executorService) {
        billingProgramAvailabilityListener.getClass();
        this.f = billingProgramAvailabilityListener;
        this.b = i2;
        this.e = y8cVar;
        this.c = i3;
        this.d = executorService;
    }

    @Override // com.google.android.gms.internal.play_billing.zzac
    public final void onDelegateToBackendResponse(Bundle bundle) {
        int i2 = this.a;
        int i3 = this.b;
        icc iccVar = this.e;
        int i4 = this.c;
        Object obj = this.f;
        switch (i2) {
            case 0:
                BillingProgramReportingDetailsListener billingProgramReportingDetailsListener = (BillingProgramReportingDetailsListener) obj;
                if (bundle == null) {
                    zzjd zzjdVar = zzjd.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
                    BillingResult billingResult = k.f508h;
                    jna.g0(zzjdVar, billingResult, iccVar, zzdf.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC.zzb(), i4);
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
                    return;
                }
                zzdf zzdfVar = zzdf.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC;
                BillingResult billingResultA = l.a(bundle, "CreateBillingProgramReportingDetailsDelegateToBackendCallback", zzdfVar.zzb(), iccVar, i4);
                if (billingProgramReportingDetailsListener == null) {
                    jna.g0(zzjd.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResultA, iccVar, zzdfVar.zzb(), i4);
                    return;
                }
                if (billingResultA.getResponseCode() != 0) {
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResultA, null);
                    return;
                }
                try {
                    byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
                    if (byteArray == null) {
                        throw new Exception("Response data is null");
                    }
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResultA, new BillingProgramReportingDetails(com.google.android.gms.internal.play_billing.zzdm.zzb(byteArray).zzc().zzc(), i3));
                    return;
                } catch (Exception e) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("CreateBillingProgramReportingDetailsDelegateToBackendCallback", "Got a JSON exception trying to decode billing program reporting details.");
                    zzjd zzjdVar2 = zzjd.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA;
                    BillingResult billingResult2 = k.f508h;
                    ((y8c) iccVar).b(zzcy.zzb(zzjdVar2, zzdf.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC.zzb(), billingResult2, zzcy.zza(e), zzjk.BROADCAST_ACTION_UNSPECIFIED), i4);
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult2, null);
                    return;
                }
            default:
                BillingProgramAvailabilityListener billingProgramAvailabilityListener = (BillingProgramAvailabilityListener) obj;
                BillingProgramAvailabilityDetails billingProgramAvailabilityDetails = new BillingProgramAvailabilityDetails(i3);
                if (bundle == null) {
                    zzjd zzjdVar3 = zzjd.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
                    BillingResult billingResult3 = k.f508h;
                    jna.g0(zzjdVar3, billingResult3, iccVar, zzdf.IS_BILLING_PROGRAM_AVAILABLE_ASYNC.zzb(), i4);
                    billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResult3, billingProgramAvailabilityDetails);
                    return;
                }
                zzdf zzdfVar2 = zzdf.IS_BILLING_PROGRAM_AVAILABLE_ASYNC;
                BillingResult billingResultA2 = l.a(bundle, "IsBillingProgramAvailableDelegateToBackendCallback", zzdfVar2.zzb(), iccVar, i4);
                if (billingProgramAvailabilityListener == null) {
                    jna.g0(zzjd.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResultA2, iccVar, zzdfVar2.zzb(), i4);
                    return;
                } else {
                    billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResultA2, billingProgramAvailabilityDetails);
                    return;
                }
        }
    }

    public b(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, int i2, y8c y8cVar, int i3, ExecutorService executorService) {
        billingProgramReportingDetailsListener.getClass();
        this.f = billingProgramReportingDetailsListener;
        this.b = i2;
        this.e = y8cVar;
        this.c = i3;
        this.d = executorService;
    }
}
