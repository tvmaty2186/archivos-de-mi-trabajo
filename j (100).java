package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.google.android.gms.internal.play_billing.zzdc;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjr;
import defpackage.ap1;
import defpackage.b17;
import defpackage.hcc;
import defpackage.y8c;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends a {
    public final Context L;
    public volatile int M;
    public volatile com.google.android.gms.internal.play_billing.zzay N;
    public volatile i O;
    public volatile ScheduledExecutorService P;

    public j(Context context, BillingClient.Builder builder) {
        super(context, builder);
        this.M = 0;
        this.L = context;
    }

    public final synchronized boolean R() {
        return (this.M != 2 || this.N == null || this.O == null) ? false : true;
    }

    public final zzdc S(final int i2) {
        if (R()) {
            return com.google.android.gms.internal.play_billing.zzu.zza(new com.google.android.gms.internal.play_billing.zzr() { // from class: com.android.billingclient.api.zzcn
                @Override // com.google.android.gms.internal.play_billing.zzr
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    String str;
                    j jVar = this.zza;
                    int i3 = i2;
                    try {
                        if (jVar.N == null) {
                            throw null;
                        }
                        com.google.android.gms.internal.play_billing.zzay zzayVar = jVar.N;
                        String packageName = jVar.L.getPackageName();
                        if (i3 == 2) {
                            str = "LAUNCH_BILLING_FLOW";
                        } else if (i3 == 3) {
                            str = "ACKNOWLEDGE_PURCHASE";
                        } else if (i3 == 4) {
                            str = "CONSUME_ASYNC";
                        } else if (i3 != 5) {
                            str = i3 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
                        } else {
                            str = "IS_FEATURE_SUPPORTED";
                        }
                        zzayVar.zza(packageName, str, new hcc(zzpVar));
                        return "billingOverrideService.getBillingOverride";
                    } catch (Exception e) {
                        jVar.T(28, k.E, zzjd.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", e);
                        zzpVar.zzb(0);
                        return "billingOverrideService.getBillingOverride";
                    }
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Billing Override Service is not ready.");
        T(28, k.a(-1, "Billing Override Service connection is disconnected."), zzjd.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY);
        return com.google.android.gms.internal.play_billing.zzcx.zza(0);
    }

    public final void T(int i2, BillingResult billingResult, zzjd zzjdVar) {
        int i3 = zzcy.zza;
        zziw zziwVarZzb = zzcy.zzb(zzjdVar, i2, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(zziwVarZzb, "ApiFailure should not be null");
        this.f506h.a(zziwVarZzb);
    }

    public final void U(int i2) {
        int i3 = zzcy.zza;
        zzja zzjaVarZzc = zzcy.zzc(i2, zzjk.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(zzjaVarZzc, "ApiSuccess should not be null");
        y8c y8cVar = this.f506h;
        y8cVar.getClass();
        try {
            y8cVar.i(zzjaVarZzc, (zzjr) y8cVar.b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public final void V(int i2, ap1 ap1Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        zzdc zzdcVarS = S(i2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.P == null) {
                    this.P = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.P;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.internal.play_billing.zzcx.zzc(com.google.android.gms.internal.play_billing.zzcx.zzb(zzdcVarS, 28500L, timeUnit, scheduledExecutorService), new b17(this, i2, ap1Var, runnable), a());
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        Objects.requireNonNull(acknowledgePurchaseResponseListener);
        V(3, new ap1() { // from class: com.android.billingclient.api.zzco
            @Override // defpackage.ap1
            public final void accept(Object obj) {
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse((BillingResult) obj);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzcp
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.acknowledgePurchase(acknowledgePurchaseParams, acknowledgePurchaseResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        V(4, new ap1() { // from class: com.android.billingclient.api.zzcl
            @Override // defpackage.ap1
            public final void accept(Object obj) {
                consumeResponseListener.onConsumeResponse((BillingResult) obj, consumeParams.getPurchaseToken());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzcm
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.consumeAsync(consumeParams, consumeResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void endConnection() {
        synchronized (this) {
            U(27);
            try {
                try {
                    if (this.O != null && this.N != null) {
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.L.unbindService(this.O);
                        this.O = new i(this);
                    }
                    this.N = null;
                    if (this.P != null) {
                        this.P.shutdownNow();
                        this.P = null;
                    }
                } catch (RuntimeException e) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
                }
                this.M = 3;
            } catch (Throwable th) {
                this.M = 3;
                throw th;
            }
        }
        super.endConnection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final BillingResult launchBillingFlow(final Activity activity, final BillingFlowParams billingFlowParams) {
        ap1 ap1Var = new ap1() { // from class: com.android.billingclient.api.zzcq
            @Override // defpackage.ap1
            public final void accept(Object obj) {
                this.zza.Q((BillingResult) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.zzcr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.a*/.launchBillingFlow(activity, billingFlowParams);
            }
        };
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) S(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            T(28, k.E, zzjd.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            T(28, k.E, zzjd.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (iIntValue > 0) {
            BillingResult billingResultA = k.a(iIntValue, "Billing override value was set by a license tester.");
            T(2, billingResultA, zzjd.LICENSE_TESTER_BILLING_OVERRIDE);
            ap1Var.accept(billingResultA);
            return billingResultA;
        }
        try {
            return (BillingResult) callable.call();
        } catch (Exception e3) {
            zzjd zzjdVar = zzjd.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            BillingResult billingResult = k.f508h;
            T(2, billingResult, zzjdVar);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An internal error occurred.", e3);
            return billingResult;
        }
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        V(7, new ap1() { // from class: com.android.billingclient.api.zzcj
            @Override // defpackage.ap1
            public final void accept(Object obj) {
                QueryProductDetailsResult queryProductDetailsResult = new QueryProductDetailsResult(new ArrayList(), new ArrayList());
                productDetailsResponseListener.onProductDetailsResponse((BillingResult) obj, queryProductDetailsResult);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzck
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.queryProductDetailsAsync(queryProductDetailsParams, productDetailsResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void startConnection(BillingClientStateListener billingClientStateListener) {
        synchronized (this) {
            if (R()) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                U(26);
            } else if (this.M == 1) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            } else if (this.M == 3) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                T(26, k.a(-1, "Billing Override Service connection is disconnected."), zzjd.BILLING_CLIENT_CLOSED);
            } else {
                this.M = 1;
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Starting Billing Override Service setup.");
                this.O = new i(this);
                Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                Context context = this.L;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                zzjd zzjdVar = zzjd.REASON_UNSPECIFIED;
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    zzjdVar = zzjd.INTENT_SERVICE_NOT_FOUND;
                } else {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                    if (serviceInfo != null) {
                        String str = serviceInfo.packageName;
                        String str2 = serviceInfo.name;
                        if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                            zzjdVar = zzjd.BILLING_SERVICE_BLOCKED;
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                        } else {
                            ComponentName componentName = new ComponentName(str, str2);
                            Intent intent2 = new Intent(intent);
                            intent2.setComponent(componentName);
                            if (context.bindService(intent2, this.O, 1)) {
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service was bonded successfully.");
                            } else {
                                zzjdVar = zzjd.BILLING_SERVICE_BLOCKED;
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                            }
                        }
                    }
                }
                this.M = 0;
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service unavailable on device.");
                T(26, k.a(2, "Billing Override Service unavailable on device."), zzjdVar);
            }
        }
        D(billingClientStateListener, 0);
    }

    public j(PendingPurchasesParams pendingPurchasesParams, Context context, BillingClient.Builder builder) {
        super(pendingPurchasesParams, context, builder);
        this.M = 0;
        this.L = context;
    }

    public j(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, BillingClient.Builder builder) {
        super(pendingPurchasesParams, context, purchasesUpdatedListener, builder);
        this.M = 0;
        this.L = context;
    }

    public j(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, BillingClient.Builder builder) {
        super(pendingPurchasesParams, context, purchasesUpdatedListener, userChoiceBillingListener, developerProvidedBillingListener, builder);
        this.M = 0;
        this.L = context;
    }
}
