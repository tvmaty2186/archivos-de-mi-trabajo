package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.zzbl;
import com.google.android.gms.internal.play_billing.zziu;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjb;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjf;
import com.google.android.gms.internal.play_billing.zzji;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzkf;
import com.google.android.gms.internal.play_billing.zzkh;
import com.google.android.gms.internal.play_billing.zzkl;
import com.google.android.gms.internal.play_billing.zzkn;
import com.google.android.gms.internal.play_billing.zzkr;
import com.google.android.gms.internal.play_billing.zzks;
import com.google.android.gms.internal.play_billing.zzku;
import defpackage.eg0;
import defpackage.k5c;
import defpackage.y8c;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements ServiceConnection {
    public final BillingClientStateListener a;
    public final zzbl b;
    public final zzbl c;
    public final int d;
    public final /* synthetic */ a e;

    public /* synthetic */ c(a aVar, BillingClientStateListener billingClientStateListener, int i2) {
        this.e = aVar;
        com.google.android.gms.internal.play_billing.zzbo zzboVar = aVar.K;
        this.b = zzbl.zzc(zzboVar);
        this.c = zzbl.zzc(zzboVar);
        this.a = billingClientStateListener;
        this.d = i2;
    }

    public final Long a(boolean z) {
        a aVar = this.e;
        try {
            if (z) {
                synchronized (aVar.a) {
                    try {
                        zzbl zzblVar = this.b;
                        if (!zzblVar.zzg()) {
                            return null;
                        }
                        zzblVar.zzf();
                        return Long.valueOf(zzblVar.zza(TimeUnit.MILLISECONDS));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            synchronized (aVar.a) {
                try {
                    zzbl zzblVar2 = this.c;
                    if (!zzblVar2.zzg()) {
                        return null;
                    }
                    zzblVar2.zzf();
                    return Long.valueOf(zzblVar2.zza(TimeUnit.MILLISECONDS));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th3);
        }
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th3);
        return null;
    }

    public final void b(BillingResult billingResult, zzjd zzjdVar, String str, boolean z) {
        try {
            zzjb zzjbVarZza = zzjf.zza();
            zzjbVarZza.zzp(billingResult.getResponseCode());
            zzjbVarZza.zzb(billingResult.getDebugMessage());
            zzjbVarZza.zze(zzjdVar);
            zzjbVarZza.zzc(0);
            if (str != null) {
                zzjbVarZza.zza(str);
            }
            Long lA = a(z);
            a aVar = this.e;
            if (!z) {
                zzkl zzklVarZza = zzkn.zza();
                zzklVarZza.zza(zzjbVarZza);
                if (lA != null) {
                    zzklVarZza.zzb(lA.longValue());
                }
                aVar.f506h.g((zzkn) zzklVarZza.zzi());
                return;
            }
            zzks zzksVarZza = zzku.zza();
            int i2 = this.d;
            zzksVarZza.zza(i2 > 0);
            zzksVarZza.zzb(i2);
            zzksVarZza.zzd(0);
            if (lA != null) {
                zzksVarZza.zzc(lA.longValue());
            }
            zziu zziuVarZza = zziw.zza();
            zziuVarZza.zzb(zzjbVarZza);
            zziuVarZza.zzp(6);
            zziuVarZza.zze(zzksVarZza);
            aVar.z((zziw) zziuVarZza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(BillingResult billingResult) {
        a aVar = this.e;
        synchronized (aVar.a) {
            try {
                if (aVar.b == 3) {
                    return;
                }
                try {
                    this.a.onBillingSetupFinished(billingResult);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        boolean z2;
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing service died.");
        try {
            a aVar = this.e;
            synchronized (aVar.a) {
                z = true;
                z2 = aVar.b == 1;
            }
            y8c y8cVar = aVar.f506h;
            if (z2) {
                zziu zziuVarZza = zziw.zza();
                zziuVarZza.zzp(6);
                zzjb zzjbVarZza = zzjf.zza();
                zzjbVarZza.zze(zzjd.BINDING_DIED);
                zziuVarZza.zzb(zzjbVarZza);
                zzks zzksVarZza = zzku.zza();
                int i2 = this.d;
                if (i2 <= 0) {
                    z = false;
                }
                zzksVarZza.zza(z);
                zzksVarZza.zzb(i2);
                zziuVarZza.zze(zzksVarZza);
                y8cVar.a((zziw) zziuVarZza.zzi());
            } else {
                zzji zzjiVarZzb = zzji.zzb();
                y8cVar.getClass();
                try {
                    zzkf zzkfVarZza = zzkh.zza();
                    zzkfVarZza.zzd((zzjr) y8cVar.b);
                    zzkfVarZza.zzc(zzjiVarZzb);
                    ((eg0) y8cVar.c).B((zzkh) zzkfVarZza.zzi());
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
                }
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th2);
        }
        a aVar2 = this.e;
        synchronized (aVar2.a) {
            if (aVar2.b != 3 && aVar2.b != 0) {
                aVar2.C(0);
                aVar2.E();
                try {
                    this.a.onBillingServiceDisconnected();
                } catch (Throwable th3) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service connected.");
        a aVar = this.e;
        synchronized (aVar.a) {
            try {
                if (aVar.b == 3) {
                    return;
                }
                aVar.f507i = com.google.android.gms.internal.play_billing.zzao.zzt(iBinder);
                if (a.b(new Callable() { // from class: com.android.billingclient.api.zzbu
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleF;
                        com.google.android.gms.internal.play_billing.zzap zzapVar;
                        zzjd zzjdVar;
                        c cVar = this.zza;
                        a aVar2 = cVar.e;
                        synchronized (aVar2.a) {
                            try {
                                if (aVar2.b == 3) {
                                    return null;
                                }
                                boolean z = aVar2.b == 1;
                                if (TextUtils.isEmpty(null)) {
                                    bundleF = null;
                                } else {
                                    bundleF = k5c.f("accountName", null);
                                    com.google.android.gms.internal.play_billing.zzc.zzc(bundleF, aVar2.c, aVar2.d, aVar2.J.longValue());
                                }
                                zzjd zzjdVar2 = zzjd.REASON_UNSPECIFIED;
                                synchronized (aVar2.a) {
                                    zzapVar = aVar2.f507i;
                                }
                                a aVar3 = cVar.e;
                                if (zzapVar == null) {
                                    aVar3.C(0);
                                    int i2 = cVar.d;
                                    zzjd zzjdVar3 = zzjd.SERVICE_RESET_TO_NULL;
                                    BillingResult billingResult = k.j;
                                    aVar3.B(i2, billingResult, zzjdVar3);
                                    cVar.c(billingResult);
                                    return null;
                                }
                                String packageName = aVar3.g.getPackageName();
                                int iZzb = 3;
                                int i3 = 27;
                                while (true) {
                                    if (i3 < 3) {
                                        i3 = 0;
                                        break;
                                    }
                                    try {
                                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "trying subs apiVersion: " + i3);
                                        iZzb = bundleF == null ? zzapVar.zzb(i3, packageName, "subs") : zzapVar.zzc(i3, packageName, "subs", bundleF);
                                        if (iZzb == 0) {
                                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "highestLevelSupportedForSubs: " + i3);
                                            break;
                                        }
                                        i3--;
                                    } catch (Exception e) {
                                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        if (z2) {
                                            zzjdVar = zzjd.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
                                        } else if (e instanceof RemoteException) {
                                            zzjdVar = zzjd.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
                                        } else {
                                            zzjdVar = e instanceof SecurityException ? zzjd.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : zzjd.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
                                        }
                                        String strZza = zzjdVar.equals(zzjd.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? zzcy.zza(e) : null;
                                        cVar.e.C(0);
                                        cVar.b(z2 ? k.j : k.f508h, zzjdVar, strZza, z);
                                        cVar.c(z2 ? k.j : k.f508h);
                                    }
                                }
                                aVar3.l = i3 >= 5;
                                aVar3.k = i3 >= 3;
                                if (i3 < 3) {
                                    zzjdVar2 = zzjd.SUBSCRIPTIONS_NOT_SUPPORTED;
                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "In-app billing API does not support subscription on this device.");
                                }
                                for (int i4 = 27; i4 >= 3; i4--) {
                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "trying inapp apiVersion: " + i4);
                                    iZzb = bundleF == null ? zzapVar.zzb(i4, packageName, "inapp") : zzapVar.zzc(i4, packageName, "inapp", bundleF);
                                    if (iZzb == 0) {
                                        aVar3.m = i4;
                                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "mHighestLevelSupportedForInApp: " + i4);
                                        break;
                                    }
                                }
                                a.q(aVar3, aVar3.m);
                                if (aVar3.m < 3) {
                                    zzjdVar2 = zzjd.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                }
                                a.r(aVar3, iZzb);
                                if (iZzb != 0) {
                                    BillingResult billingResult2 = k.b;
                                    cVar.b(billingResult2, zzjdVar2, null, z);
                                    cVar.c(billingResult2);
                                    return null;
                                }
                                try {
                                    Long lA = cVar.a(z);
                                    if (z) {
                                        zziy zziyVarZza = zzja.zza();
                                        zziyVarZza.zze(6);
                                        zzks zzksVarZza = zzku.zza();
                                        int i5 = cVar.d;
                                        zzksVarZza.zza(i5 > 0);
                                        zzksVarZza.zzb(i5);
                                        zzksVarZza.zzd(0);
                                        if (lA != null) {
                                            zzksVarZza.zzc(lA.longValue());
                                        }
                                        a aVar4 = cVar.e;
                                        zziyVarZza.zzd(zzksVarZza);
                                        aVar4.A((zzja) zziyVarZza.zzi());
                                    } else {
                                        zzkl zzklVarZza = zzkn.zza();
                                        zzjb zzjbVarZza = zzjf.zza();
                                        zzjbVarZza.zzp(0);
                                        zzjbVarZza.zzc(0);
                                        zzklVarZza.zza(zzjbVarZza);
                                        if (lA != null) {
                                            zzklVarZza.zzb(lA.longValue());
                                        }
                                        cVar.e.f506h.g((zzkn) zzklVarZza.zzi());
                                    }
                                } catch (Throwable th) {
                                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
                                }
                                cVar.c(k.f509i);
                                return null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbv
                    @Override // java.lang.Runnable
                    public final void run() {
                        c cVar = this.zza;
                        a aVar2 = cVar.e;
                        aVar2.C(0);
                        zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                        BillingResult billingResult = k.k;
                        aVar2.B(cVar.d, billingResult, zzjdVar);
                        cVar.c(billingResult);
                    }
                }, aVar.s(), aVar.a()) == null) {
                    int i2 = this.d;
                    BillingResult billingResultV = aVar.v();
                    aVar.B(i2, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
                    c(billingResultV);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        boolean z2;
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing service disconnected.");
        try {
            a aVar = this.e;
            synchronized (aVar.a) {
                z = true;
                z2 = aVar.b == 1;
            }
            y8c y8cVar = aVar.f506h;
            if (z2) {
                zziu zziuVarZza = zziw.zza();
                zziuVarZza.zzp(6);
                zzjb zzjbVarZza = zzjf.zza();
                zzjbVarZza.zze(zzjd.SERVICE_DISCONNECTED);
                zziuVarZza.zzb(zzjbVarZza);
                zzks zzksVarZza = zzku.zza();
                int i2 = this.d;
                if (i2 <= 0) {
                    z = false;
                }
                zzksVarZza.zza(z);
                zzksVarZza.zzb(i2);
                zziuVarZza.zze(zzksVarZza);
                y8cVar.a((zziw) zziuVarZza.zzi());
            } else {
                zzkr zzkrVarZzb = zzkr.zzb();
                y8cVar.getClass();
                if (zzkrVarZzb != null) {
                    try {
                        zzkf zzkfVarZza = zzkh.zza();
                        zzkfVarZza.zzd((zzjr) y8cVar.b);
                        zzkfVarZza.zzp(zzkrVarZzb);
                        ((eg0) y8cVar.c).B((zzkh) zzkfVarZza.zzi());
                    } catch (Throwable th) {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
                    }
                }
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th2);
        }
        a aVar2 = this.e;
        synchronized (aVar2.a) {
            try {
                zzbl zzblVar = this.c;
                zzblVar.zzd();
                zzblVar.zze();
                if (aVar2.b == 3) {
                    return;
                }
                aVar2.C(0);
                try {
                    this.a.onBillingServiceDisconnected();
                } catch (Throwable th3) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
