package com.android.billingclient.api;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.internal.play_billing.zzbl;
import com.google.android.gms.internal.play_billing.zzbm;
import com.google.android.gms.internal.play_billing.zzbw;
import com.google.android.gms.internal.play_billing.zzcb;
import com.google.android.gms.internal.play_billing.zzdc;
import com.google.android.gms.internal.play_billing.zzdy;
import com.google.android.gms.internal.play_billing.zzhu;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzio;
import com.google.android.gms.internal.play_billing.zziq;
import com.google.android.gms.internal.play_billing.zziu;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjb;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjf;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzjv;
import com.google.android.gms.internal.play_billing.zzjy;
import com.google.android.gms.internal.play_billing.zzks;
import com.google.android.gms.internal.play_billing.zzku;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.b17;
import defpackage.bxb;
import defpackage.dv9;
import defpackage.fcc;
import defpackage.gcc;
import defpackage.ot0;
import defpackage.ubc;
import defpackage.xbc;
import defpackage.y8c;
import defpackage.y9c;
import defpackage.ybc;
import defpackage.yh2;
import defpackage.z68;
import defpackage.zbc;
import defpackage.zg0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class a extends BillingClient {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final PendingPurchasesParams E;
    public final boolean F;
    public final boolean G;
    public volatile BillingClientStateListener H;
    public ExecutorService I;
    public final Long J;
    public final com.google.android.gms.internal.play_billing.zzbo K;
    public final String c;
    public final String d;
    public volatile yh2 f;
    public final Context g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y8c f506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.zzap f507i;
    public volatile c j;
    public boolean k;
    public boolean l;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object a = new Object();
    public volatile int b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int m = 0;

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = com.google.android.gms.internal.play_billing.zzbd.zza();
        this.c = ot0.a;
        String strD = d();
        this.d = strD;
        this.g = context.getApplicationContext();
        zzjp zzjpVarZza = zzjr.zza();
        zzjpVarZza.zzx(ot0.a);
        if (strD != null) {
            zzjpVarZza.zzy(strD);
        }
        zzjpVarZza.zzq(this.g.getPackageName());
        zzjpVarZza.zzd(jNextLong);
        zzjpVarZza.zzw(builder.k);
        zzjpVarZza.zza(Build.VERSION.SDK_INT);
        zzjpVarZza.zzp(846465066L);
        I(zzjpVarZza, context);
        try {
            zzjpVarZza.zzb(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.f506h = new y8c(this.g, (zzjr) zzjpVarZza.zzi());
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new yh2(this.g, purchasesUpdatedListener, userChoiceBillingListener, developerProvidedBillingListener, this.f506h);
        this.E = pendingPurchasesParams;
        this.G = userChoiceBillingListener != null;
        this.F = builder.k;
    }

    public static final void I(zzjp zzjpVar, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                zzjpVar.zzv((int) (memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
                zzjpVar.zzr(Build.BRAND);
                zzjpVar.zzu(Build.MODEL);
                zzjpVar.zzt(Build.MANUFACTURER);
                zzjpVar.zzs(Build.FINGERPRINT);
            }
        } catch (RuntimeException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    public static Future b(Callable callable, long j, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzaz
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static String d() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void q(a aVar, int i2) {
        aVar.m = i2;
        aVar.D = i2 >= 27;
        aVar.C = i2 >= 26;
        aVar.B = i2 >= 24;
        aVar.A = i2 >= 23;
        aVar.z = i2 >= 22;
        aVar.y = i2 >= 21;
        aVar.x = i2 >= 20;
        aVar.w = i2 >= 19;
        aVar.v = i2 >= 18;
        aVar.u = i2 >= 17;
        aVar.t = i2 >= 16;
        aVar.s = i2 >= 15;
        aVar.r = i2 >= 14;
        aVar.q = i2 >= 12;
        aVar.p = i2 >= 9;
        aVar.o = i2 >= 8;
        aVar.n = i2 >= 6;
    }

    public static void r(a aVar, int i2) {
        if (i2 != 0) {
            aVar.C(0);
            return;
        }
        synchronized (aVar.a) {
            try {
                if (aVar.b == 3) {
                    return;
                }
                aVar.C(2);
                yh2 yh2Var = aVar.f != null ? aVar.f : null;
                if (yh2Var != null) {
                    boolean z = aVar.y;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    yh2Var.a = z;
                    y9c y9cVar = (y9c) yh2Var.f4631h;
                    Context context = (Context) yh2Var.b;
                    y9cVar.a(context, intentFilter2);
                    boolean z2 = yh2Var.a;
                    y9c y9cVar2 = (y9c) yh2Var.g;
                    if (z2) {
                        y9cVar2.b(context, intentFilter);
                    } else {
                        y9cVar2.a(context, intentFilter);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(zzja zzjaVar) {
        try {
            y8c y8cVar = this.f506h;
            int i2 = this.m;
            y8cVar.getClass();
            try {
                zzjp zzjpVar = (zzjp) ((zzjr) y8cVar.b).zzq();
                zzjpVar.zzc(i2);
                zzjr zzjrVar = (zzjr) zzjpVar.zzi();
                y8cVar.b = zzjrVar;
                try {
                    y8cVar.i(zzjaVar, zzjrVar);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th3);
        }
    }

    public final void B(int i2, BillingResult billingResult, zzjd zzjdVar) {
        try {
            int i3 = zzcy.zza;
            zziu zziuVar = (zziu) zzcy.zzb(zzjdVar, 6, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED).zzq();
            zzks zzksVarZza = zzku.zza();
            zzksVarZza.zza(i2 > 0);
            zzksVarZza.zzb(i2);
            zziuVar.zze(zzksVarZza);
            z((zziw) zziuVar.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i2) {
        String str;
        String str2;
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return;
                }
                int i3 = this.b;
                if (i3 == 0) {
                    str = "DISCONNECTED";
                } else if (i3 != 1) {
                    str = i3 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str = "CONNECTING";
                }
                if (i2 == 0) {
                    str2 = "DISCONNECTED";
                } else if (i2 != 1) {
                    str2 = i2 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str2 = "CONNECTING";
                }
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.b = i2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(BillingClientStateListener billingClientStateListener, int i2) {
        zzjd zzjdVar;
        BillingResult billingResultU;
        BillingResult billingResult;
        synchronized (this.a) {
            try {
                if (H()) {
                    billingResultU = u(i2);
                } else {
                    if (this.b == 1) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client is already in the process of connecting to billing service.");
                        zzjd zzjdVar2 = zzjd.BILLING_CLIENT_CONNECTING;
                        billingResult = k.d;
                        B(i2, billingResult, zzjdVar2);
                    } else if (this.b == 3) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        zzjd zzjdVar3 = zzjd.BILLING_CLIENT_CLOSED;
                        billingResult = k.j;
                        B(i2, billingResult, zzjdVar3);
                    } else {
                        C(1);
                        if (i2 == 0) {
                            this.H = billingClientStateListener;
                            i2 = 0;
                        }
                        E();
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Starting in-app billing setup.");
                        this.j = new c(this, billingClientStateListener, i2);
                        c cVar = this.j;
                        synchronized (cVar.e.a) {
                            zzbl zzblVar = cVar.b;
                            zzblVar.zzd();
                            zzblVar.zze();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            zzjdVar = zzjd.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    zzjdVar = zzjd.INVALID_PHONESKY_PACKAGE;
                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.a) {
                                        try {
                                            if (this.b == 2) {
                                                billingResultU = u(i2);
                                            } else if (this.b != 1) {
                                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                zzjd zzjdVar4 = zzjd.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                billingResult = k.j;
                                                B(i2, billingResult, zzjdVar4);
                                            } else {
                                                c cVar2 = this.j;
                                                if ((i2 <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, cVar2, 1) : this.g.bindService(intent2, 1, a(), cVar2)) {
                                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service was bonded successfully.");
                                                    billingResultU = null;
                                                } else {
                                                    zzjdVar = zzjd.BILLING_SERVICE_BLOCKED;
                                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                zzjdVar = zzjd.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        C(0);
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service unavailable on device.");
                        BillingResult billingResult2 = k.b;
                        B(i2, billingResult2, zzjdVar);
                        billingResultU = billingResult2;
                    }
                    billingResultU = billingResult;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (billingResultU != null) {
            billingClientStateListener.onBillingSetupFinished(billingResultU);
        }
    }

    public final void E() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                    this.f507i = null;
                    this.j = null;
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while unbinding service!", th);
                        this.f507i = null;
                        this.j = null;
                    } catch (Throwable th2) {
                        this.f507i = null;
                        this.j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F() {
        try {
            BillingResult billingResult = (BillingResult) w(1).get(Build.VERSION.SDK_INT < 29 ? 0L : 3000L, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error during reconnection attempt: ", e);
        }
        return H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean G() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        zzbl zzblVarZzb = zzbl.zzb(this.K);
        long jZza = 30000;
        for (int i2 = 1; i2 <= 3; i2++) {
            try {
                long jMax = Math.max(0L, jZza);
                if (jMax <= 0) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "No time remaining for reconnection attempt.");
                    return H();
                }
                BillingResult billingResult = (BillingResult) w(i2).get(jMax, timeUnit);
                if (billingResult.getResponseCode() == 0) {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
                    return H();
                }
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
                jZza = 30000 - zzblVarZzb.zza(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i2 - 1)) * 1000;
                if (jZza < jPow) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return H();
                }
                if (i2 < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jZza = 30000 - zzblVarZzb.zza(timeUnit);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error sleeping during reconnection attempt: ", e);
                    }
                }
            } catch (Exception e2) {
                if (e2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error during reconnection attempt: ", e2);
            }
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Max retries reached.");
        return H();
    }

    public final boolean H() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.b == 2 && this.f507i != null && this.j != null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final zzdz J(BillingResult billingResult, zzjd zzjdVar, String str, Exception exc) {
        N(zzjdVar, 9, billingResult, zzcy.zza(exc));
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str, exc);
        return new zzdz(billingResult, null);
    }

    public final void K(int i2, BillingResult billingResult, zzjd zzjdVar) {
        zzja zzjaVar = null;
        zziw zziwVar = null;
        if (billingResult.getResponseCode() == 0) {
            int i3 = zzcy.zza;
            try {
                zziy zziyVarZza = zzja.zza();
                zziyVarZza.zze(5);
                zzjv zzjvVarZza = zzjy.zza();
                zzjvVarZza.zza(i2);
                zziyVarZza.zzb((zzjy) zzjvVarZza.zzi());
                zzjaVar = (zzja) zziyVarZza.zzi();
            } catch (Exception e) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e);
            }
            A(zzjaVar);
            return;
        }
        int i4 = zzcy.zza;
        try {
            zziu zziuVarZza = zziw.zza();
            zzjb zzjbVarZza = zzjf.zza();
            zzjbVarZza.zzp(billingResult.getResponseCode());
            zzjbVarZza.zzb(billingResult.getDebugMessage());
            zzjbVarZza.zze(zzjdVar);
            zziuVarZza.zzb(zzjbVarZza);
            zziuVarZza.zzp(5);
            zzjv zzjvVarZza2 = zzjy.zza();
            zzjvVarZza2.zza(i2);
            zziuVarZza.zzc((zzjy) zzjvVarZza2.zzi());
            zziwVar = (zziw) zziuVarZza.zzi();
        } catch (Exception e2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e2);
        }
        z(zziwVar);
    }

    public final void L(int i2, BillingResult billingResult, zzjd zzjdVar) {
        try {
            int i3 = zzcy.zza;
            z(zzcy.zzb(zzjdVar, i2, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void M(zzjd zzjdVar, BillingResult billingResult, long j) {
        try {
            int i2 = zzcy.zza;
            try {
                this.f506h.c(zzcy.zzb(zzjdVar, 2, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), this.m, j);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public final void N(zzjd zzjdVar, int i2, BillingResult billingResult, String str) {
        try {
            int i3 = zzcy.zza;
            z(zzcy.zzb(zzjdVar, i2, billingResult, str, zzjk.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void O(zzjd zzjdVar, BillingResult billingResult, long j, boolean z) {
        try {
            int i2 = zzcy.zza;
            try {
                this.f506h.e(zzcy.zzb(zzjdVar, 2, billingResult, null, zzjk.BROADCAST_ACTION_UNSPECIFIED), this.m, j, z);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public final void P(zzjd zzjdVar, BillingResult billingResult, String str, long j, boolean z) {
        try {
            int i2 = zzcy.zza;
            try {
                this.f506h.e(zzcy.zzb(zzjdVar, 2, billingResult, str, zzjk.BROADCAST_ACTION_UNSPECIFIED), this.m, j, z);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    public final void Q(final BillingResult billingResult) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new Runnable() { // from class: com.android.billingclient.api.zzan
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                BillingResult billingResult2 = billingResult;
                PurchasesUpdatedListener purchasesUpdatedListener = (PurchasesUpdatedListener) aVar.f.c;
                yh2 yh2Var = aVar.f;
                if (purchasesUpdatedListener != null) {
                    ((PurchasesUpdatedListener) yh2Var.c).onPurchasesUpdated(billingResult2, null);
                } else {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "No valid listener is set in BroadcastManager");
                }
            }
        });
    }

    public final synchronized ExecutorService a() {
        try {
            if (this.I == null) {
                this.I = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.zzc.zza, new z68(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.I;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzaj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener2 = acknowledgePurchaseResponseListener;
                AcknowledgePurchaseParams acknowledgePurchaseParams2 = acknowledgePurchaseParams;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
                        BillingResult billingResult = k.j;
                        aVar.L(3, billingResult, zzjdVar);
                        acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult);
                        return null;
                    }
                    if (TextUtils.isEmpty(acknowledgePurchaseParams2.getPurchaseToken())) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Please provide a valid purchase token.");
                        zzjd zzjdVar2 = zzjd.EMPTY_PURCHASE_TOKEN;
                        BillingResult billingResult2 = k.g;
                        aVar.L(3, billingResult2, zzjdVar2);
                        acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult2);
                        return null;
                    }
                    if (!aVar.p) {
                        zzjd zzjdVar3 = zzjd.API_VERSION_NOT_V9;
                        BillingResult billingResult3 = k.a;
                        aVar.L(3, billingResult3, zzjdVar3);
                        acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult3);
                        return null;
                    }
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.f(acknowledgePurchaseResponseListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.g.getPackageName();
                    String purchaseToken = acknowledgePurchaseParams2.getPurchaseToken();
                    String str = aVar.c;
                    String str2 = aVar.d;
                    long jLongValue = aVar.J.longValue();
                    int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    Bundle bundleZzd = zzapVar.zzd(9, packageName, purchaseToken, bundle);
                    acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(k.a(com.google.android.gms.internal.play_billing.zzc.zzb(bundleZzd, "BillingClient"), com.google.android.gms.internal.play_billing.zzc.zzk(bundleZzd, "BillingClient")));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.f(acknowledgePurchaseResponseListener2, k.j, zzjd.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.f(acknowledgePurchaseResponseListener2, k.f508h, zzjd.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzak
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener2 = acknowledgePurchaseResponseListener;
                zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                BillingResult billingResult = k.k;
                aVar.L(3, billingResult, zzjdVar);
                acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult);
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(3, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResultV);
        }
    }

    public final void c() {
        if (TextUtils.isEmpty(null)) {
            this.g.getPackageName();
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzba
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                Object obj;
                Exception exc;
                Exception exc2;
                String str2;
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                int iZza;
                String strZzk;
                a aVar = this.zza;
                ConsumeResponseListener consumeResponseListener2 = consumeResponseListener;
                ConsumeParams consumeParams2 = consumeParams;
                if (!aVar.G()) {
                    zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
                    BillingResult billingResult = k.j;
                    aVar.L(4, billingResult, zzjdVar);
                    consumeResponseListener2.onConsumeResponse(billingResult, consumeParams2.getPurchaseToken());
                    return null;
                }
                String purchaseToken = consumeParams2.getPurchaseToken();
                try {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Consuming purchase with token: " + purchaseToken);
                    Object obj2 = aVar.a;
                    synchronized (obj2) {
                        try {
                            zzapVar = aVar.f507i;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        if (zzapVar == null) {
                            try {
                                aVar.i(consumeResponseListener2, purchaseToken, k.j, zzjd.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                                return null;
                            } catch (DeadObjectException e) {
                                e = e;
                                obj2 = purchaseToken;
                                exc2 = e;
                                str2 = obj2;
                                aVar.i(consumeResponseListener2, str2, k.j, zzjd.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", exc2);
                                return null;
                            } catch (Exception e2) {
                                e = e2;
                                obj2 = purchaseToken;
                                exc = e;
                                obj = obj2;
                                aVar.i(consumeResponseListener2, obj, k.f508h, zzjd.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", exc);
                                return null;
                            }
                        }
                        String str3 = purchaseToken;
                        try {
                            boolean z = aVar.p;
                            Context context = aVar.g;
                            if (z) {
                                String packageName = context.getPackageName();
                                boolean z2 = aVar.p;
                                String str4 = aVar.c;
                                String str5 = aVar.d;
                                long jLongValue = aVar.J.longValue();
                                Bundle bundle = new Bundle();
                                if (z2) {
                                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str4, str5, jLongValue);
                                }
                                Bundle bundleZze = zzapVar.zze(9, packageName, str3, bundle);
                                iZza = bundleZze.getInt("RESPONSE_CODE");
                                strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundleZze, "BillingClient");
                            } else {
                                iZza = zzapVar.zza(3, context.getPackageName(), str3);
                                strZzk = "";
                            }
                            BillingResult billingResultA = k.a(iZza, strZzk);
                            if (iZza == 0) {
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Successfully consumed purchase.");
                                consumeResponseListener2.onConsumeResponse(billingResultA, str3);
                                return null;
                            }
                            aVar.i(consumeResponseListener2, str3, billingResultA, zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "Error consuming purchase with token. Response code: " + iZza, null);
                            return null;
                        } catch (DeadObjectException e3) {
                            e = e3;
                            str = str3;
                            exc2 = e;
                            str2 = str;
                            aVar.i(consumeResponseListener2, str2, k.j, zzjd.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", exc2);
                            return null;
                        } catch (Exception e4) {
                            e = e4;
                            purchaseToken = str3;
                            exc = e;
                            obj = purchaseToken;
                            aVar.i(consumeResponseListener2, obj, k.f508h, zzjd.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", exc);
                            return null;
                        }
                    } catch (DeadObjectException e5) {
                        e = e5;
                    } catch (Exception e6) {
                        e = e6;
                    }
                } catch (DeadObjectException e7) {
                    e = e7;
                    str = purchaseToken;
                } catch (Exception e8) {
                    e = e8;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbb
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ConsumeResponseListener consumeResponseListener2 = consumeResponseListener;
                ConsumeParams consumeParams2 = consumeParams;
                zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                BillingResult billingResult = k.k;
                aVar.L(4, billingResult, zzjdVar);
                consumeResponseListener2.onConsumeResponse(billingResult, consumeParams2.getPurchaseToken());
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(4, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            consumeResponseListener.onConsumeResponse(billingResultV, consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createAlternativeBillingOnlyReportingDetailsAsync(final AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzau
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener2 = alternativeBillingOnlyReportingDetailsListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.j(alternativeBillingOnlyReportingDetailsListener2, k.j, zzjd.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.y) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support alternative billing only.");
                        aVar.j(alternativeBillingOnlyReportingDetailsListener2, k.C, zzjd.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.j(alternativeBillingOnlyReportingDetailsListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    zzapVar.zzk(21, aVar.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(aVar.c, aVar.d, aVar.J.longValue()), new ybc(alternativeBillingOnlyReportingDetailsListener2, aVar.f506h, aVar.m));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.j(alternativeBillingOnlyReportingDetailsListener2, k.j, zzjd.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.j(alternativeBillingOnlyReportingDetailsListener2, k.f508h, zzjd.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzav
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.j(alternativeBillingOnlyReportingDetailsListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            j(alternativeBillingOnlyReportingDetailsListener, v(), zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createBillingProgramReportingDetailsAsync(final BillingProgramReportingDetailsParams billingProgramReportingDetailsParams, final BillingProgramReportingDetailsListener billingProgramReportingDetailsListener) {
        try {
            e(new Callable() { // from class: com.android.billingclient.api.zzao
                @Override // java.util.concurrent.Callable
                public final Object call() throws RemoteException {
                    com.google.android.gms.internal.play_billing.zzap zzapVar;
                    a aVar = this.zza;
                    BillingProgramReportingDetailsListener billingProgramReportingDetailsListener2 = billingProgramReportingDetailsListener;
                    BillingProgramReportingDetailsParams billingProgramReportingDetailsParams2 = billingProgramReportingDetailsParams;
                    aVar.getClass();
                    try {
                        if (!aVar.G()) {
                            aVar.k(billingProgramReportingDetailsListener2, k.j, zzjd.SERVICE_CONNECTION_NOT_READY, null);
                            return null;
                        }
                        if (!aVar.D) {
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support the provided billing program.");
                            aVar.k(billingProgramReportingDetailsListener2, k.F, zzjd.BILLING_PROGRAM_NOT_SUPPORTED, null);
                            return null;
                        }
                        synchronized (aVar.a) {
                            zzapVar = aVar.f507i;
                        }
                        if (zzapVar == null) {
                            aVar.k(billingProgramReportingDetailsListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                            return null;
                        }
                        String str = aVar.c;
                        zzdy zzdyVarR = bxb.R(aVar.g, str, zzdf.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC.zza());
                        zzhu zzhuVarZza = zzhx.zza();
                        zzio zzioVarZza = zziq.zza();
                        zzioVarZza.zza(str);
                        zzhuVarZza.zza("PLAY_BILLING_LIBRARY_VERSION", (zziq) zzioVarZza.zzi());
                        zzio zzioVarZza2 = zziq.zza();
                        zzioVarZza2.zza(aVar.g.getPackageName());
                        zzhuVarZza.zza("CALLING_PACKAGE", (zziq) zzioVarZza2.zzi());
                        zzio zzioVarZza3 = zziq.zza();
                        zzioVarZza3.zza(String.valueOf(billingProgramReportingDetailsParams2.getBillingProgram()));
                        zzhuVarZza.zza("BILLING_PROGRAM", (zziq) zzioVarZza3.zzi());
                        zzio zzioVarZza4 = zziq.zza();
                        zzioVarZza4.zza("RESPONSE_FORMAT_PROTO");
                        zzhuVarZza.zza("RESPONSE_FORMAT", (zziq) zzioVarZza4.zzi());
                        if (billingProgramReportingDetailsParams2.getBillingProgram() == 3) {
                            zzio zzioVarZza5 = zziq.zza();
                            zzioVarZza5.zza(String.valueOf(aVar.g.getPackageManager().getPackageInfo(aVar.g.getPackageName(), 0).firstInstallTime));
                            zzhuVarZza.zza("APP_INSTALL_TIME_MILLIS", (zziq) zzioVarZza5.zzi());
                        }
                        zzhx zzhxVar = (zzhx) zzhuVarZza.zzi();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("REQUEST_METADATA", zzdyVarR.zzQ());
                        bundle.putByteArray("REQUEST_PARAMS", zzhxVar.zzQ());
                        int billingProgram = billingProgramReportingDetailsParams2.getBillingProgram();
                        y8c y8cVar = aVar.f506h;
                        int i2 = aVar.m;
                        aVar.s();
                        zzapVar.zzm(bundle, new b(billingProgramReportingDetailsListener2, billingProgram, y8cVar, i2, aVar.a()));
                        return null;
                    } catch (DeadObjectException e) {
                        aVar.k(billingProgramReportingDetailsListener2, k.j, zzjd.SERVICE_CALL_EXCEPTION, e);
                        return null;
                    } catch (RuntimeException e2) {
                        aVar.k(billingProgramReportingDetailsListener2, k.f508h, zzjd.SERVICE_CALL_EXCEPTION, e2);
                        return null;
                    }
                }
            }, new Runnable() { // from class: com.android.billingclient.api.zzap
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.k(billingProgramReportingDetailsListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, s());
        } catch (Exception e) {
            k(billingProgramReportingDetailsListener, v(), zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, e);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createExternalOfferReportingDetailsAsync(final ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzaw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener2 = externalOfferReportingDetailsListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.l(externalOfferReportingDetailsListener2, k.j, zzjd.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.z) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support external offer.");
                        aVar.l(externalOfferReportingDetailsListener2, k.t, zzjd.EXTERNAL_OFFER_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.l(externalOfferReportingDetailsListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.g.getPackageName();
                    long j = aVar.g.getPackageManager().getPackageInfo(aVar.g.getPackageName(), 0).firstInstallTime;
                    String str = aVar.c;
                    String str2 = aVar.d;
                    long jLongValue = aVar.J.longValue();
                    int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    bundle.putLong("appInstallTimeMillis", j);
                    zzapVar.zzl(22, packageName, bundle, new zbc(externalOfferReportingDetailsListener2, aVar.f506h, aVar.m));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.l(externalOfferReportingDetailsListener2, k.j, zzjd.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.l(externalOfferReportingDetailsListener2, k.f508h, zzjd.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbe
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.l(externalOfferReportingDetailsListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            l(externalOfferReportingDetailsListener, v(), zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    public final void e(Callable callable, final Runnable runnable, Handler handler) throws Exception {
        try {
            final Future futureSubmit = a().submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzbi
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Async task is taking too long, cancel it!");
                    runnable2.run();
                }
            }, 28500L);
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Async task throws exception!", e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #5 {, blocks: (B:20:0x0050, B:22:0x0054), top: B:50:0x0050, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.android.billingclient.api.BillingClient
    public void endConnection() {
        ExecutorService executorService;
        try {
            int i2 = zzcy.zza;
            A(zzcy.zzc(12, zzjk.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
        synchronized (this.a) {
            try {
                if (this.f != null) {
                    yh2 yh2Var = this.f;
                    y9c y9cVar = (y9c) yh2Var.g;
                    Context context = (Context) yh2Var.b;
                    y9cVar.c(context);
                    ((y9c) yh2Var.f4631h).c(context);
                    try {
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Unbinding from service.");
                        E();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while unbinding from the service while ending connection!", th2);
                    }
                    try {
                        synchronized (this) {
                            executorService = this.I;
                            if (executorService != null) {
                                executorService.shutdownNow();
                                this.I = null;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th3);
                        } catch (Throwable th4) {
                            C(3);
                            this.H = null;
                            throw th4;
                        }
                    }
                    C(3);
                    this.H = null;
                } else {
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Unbinding from service.");
                    E();
                    synchronized (this) {
                        executorService = this.I;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.I = null;
                        }
                        C(3);
                        this.H = null;
                    }
                }
            } catch (Throwable th5) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th5);
            }
            throw th;
        }
    }

    public final void f(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error in acknowledge purchase!", exc);
        N(zzjdVar, 3, billingResult, zzcy.zza(exc));
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public final void g(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 14, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, final BillingConfigResponseListener billingConfigResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzaq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                BillingConfigResponseListener billingConfigResponseListener2 = billingConfigResponseListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Service disconnected.");
                        zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
                        BillingResult billingResult = k.j;
                        aVar.L(13, billingResult, zzjdVar);
                        billingConfigResponseListener2.onBillingConfigResponse(billingResult, null);
                        return null;
                    }
                    if (!aVar.v) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support get billing config.");
                        zzjd zzjdVar2 = zzjd.GET_BILLING_CONFIG_NOT_SUPPORTED;
                        BillingResult billingResult2 = k.y;
                        aVar.L(13, billingResult2, zzjdVar2);
                        billingConfigResponseListener2.onBillingConfigResponse(billingResult2, null);
                        return null;
                    }
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.o(billingConfigResponseListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.g.getPackageName();
                    String str = aVar.c;
                    String str2 = aVar.d;
                    long jLongValue = aVar.J.longValue();
                    int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    zzapVar.zzo(18, packageName, bundle, new e(billingConfigResponseListener2, aVar.f506h, aVar.m));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.o(billingConfigResponseListener2, k.j, zzjd.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.o(billingConfigResponseListener2, k.f508h, zzjd.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzar
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                BillingConfigResponseListener billingConfigResponseListener2 = billingConfigResponseListener;
                zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                BillingResult billingResult = k.k;
                aVar.L(13, billingResult, zzjdVar);
                billingConfigResponseListener2.onBillingConfigResponse(billingResult, null);
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(13, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            billingConfigResponseListener.onBillingConfigResponse(billingResultV, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final int getConnectionState() {
        int i2;
        synchronized (this.a) {
            i2 = this.b;
        }
        return i2;
    }

    public final void h(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i2, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 33, billingResult, zzcy.zza(exc));
        billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResult, new BillingProgramAvailabilityDetails(i2));
    }

    public final void i(ConsumeResponseListener consumeResponseListener, String str, BillingResult billingResult, zzjd zzjdVar, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str2, exc);
        N(zzjdVar, 4, billingResult, zzcy.zza(exc));
        consumeResponseListener.onConsumeResponse(billingResult, str);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isAlternativeBillingOnlyAvailableAsync(final AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzax
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener2 = alternativeBillingOnlyAvailabilityListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.g(alternativeBillingOnlyAvailabilityListener2, k.j, zzjd.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.y) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support alternative billing only.");
                        aVar.g(alternativeBillingOnlyAvailabilityListener2, k.C, zzjd.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.g(alternativeBillingOnlyAvailabilityListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    zzapVar.zzq(21, aVar.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(aVar.c, aVar.d, aVar.J.longValue()), new fcc(alternativeBillingOnlyAvailabilityListener2, aVar.f506h, aVar.m));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.g(alternativeBillingOnlyAvailabilityListener2, k.j, zzjd.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.g(alternativeBillingOnlyAvailabilityListener2, k.f508h, zzjd.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzay
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.g(alternativeBillingOnlyAvailabilityListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            g(alternativeBillingOnlyAvailabilityListener, v(), zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isBillingProgramAvailableAsync(final int i2, final BillingProgramAvailabilityListener billingProgramAvailabilityListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzal
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                BillingProgramAvailabilityListener billingProgramAvailabilityListener2 = billingProgramAvailabilityListener;
                int i3 = i2;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.h(billingProgramAvailabilityListener2, i3, k.j, zzjd.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.D) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support the provided billing program.");
                        aVar.h(billingProgramAvailabilityListener2, i3, k.F, zzjd.BILLING_PROGRAM_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.h(billingProgramAvailabilityListener2, i3, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String str = aVar.c;
                    zzdy zzdyVarR = bxb.R(aVar.g, str, zzdf.IS_BILLING_PROGRAM_AVAILABLE_ASYNC.zza());
                    zzhu zzhuVarZza = zzhx.zza();
                    zzio zzioVarZza = zziq.zza();
                    zzioVarZza.zza(str);
                    zzhuVarZza.zza("PLAY_BILLING_LIBRARY_VERSION", (zziq) zzioVarZza.zzi());
                    zzio zzioVarZza2 = zziq.zza();
                    zzioVarZza2.zza(aVar.g.getPackageName());
                    zzhuVarZza.zza("CALLING_PACKAGE", (zziq) zzioVarZza2.zzi());
                    zzio zzioVarZza3 = zziq.zza();
                    zzioVarZza3.zza(String.valueOf(i3));
                    zzhuVarZza.zza("BILLING_PROGRAM", (zziq) zzioVarZza3.zzi());
                    zzhx zzhxVar = (zzhx) zzhuVarZza.zzi();
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("REQUEST_METADATA", zzdyVarR.zzQ());
                        bundle.putByteArray("REQUEST_PARAMS", zzhxVar.zzQ());
                        try {
                            y8c y8cVar = aVar.f506h;
                            int i4 = aVar.m;
                            aVar.s();
                            zzapVar.zzm(bundle, new b(billingProgramAvailabilityListener2, i3, y8cVar, i4, aVar.a()));
                            return null;
                        } catch (DeadObjectException e) {
                            e = e;
                            billingProgramAvailabilityListener2 = billingProgramAvailabilityListener2;
                            i3 = i3;
                            aVar.h(billingProgramAvailabilityListener2, i3, k.j, zzjd.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
                            return null;
                        } catch (Exception e2) {
                            e = e2;
                            billingProgramAvailabilityListener2 = billingProgramAvailabilityListener2;
                            i3 = i3;
                            aVar.h(billingProgramAvailabilityListener2, i3, k.f508h, zzjd.SERVICE_CALL_EXCEPTION, e);
                            return null;
                        }
                    } catch (DeadObjectException e3) {
                        e = e3;
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (DeadObjectException e5) {
                    e = e5;
                } catch (Exception e6) {
                    e = e6;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzam
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.h(billingProgramAvailabilityListener, i2, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            h(billingProgramAvailabilityListener, i2, v(), zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isExternalOfferAvailableAsync(final ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzbk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                ExternalOfferAvailabilityListener externalOfferAvailabilityListener2 = externalOfferAvailabilityListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.m(externalOfferAvailabilityListener2, k.j, zzjd.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.B) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support external offer.");
                        aVar.m(externalOfferAvailabilityListener2, k.t, zzjd.EXTERNAL_OFFER_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.m(externalOfferAvailabilityListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    zzapVar.zzr(24, aVar.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(aVar.c, aVar.d, aVar.J.longValue()), new gcc(externalOfferAvailabilityListener2, aVar.f506h, aVar.m));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.m(externalOfferAvailabilityListener2, k.j, zzjd.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.m(externalOfferAvailabilityListener2, k.f508h, zzjd.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzae
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.m(externalOfferAvailabilityListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            m(externalOfferAvailabilityListener, v(), zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult isFeatureSupported(String str) {
        if (!F()) {
            BillingResult billingResult = k.j;
            zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
            if (billingResult.getResponseCode() != 0) {
                L(5, billingResult, zzjdVar);
                return billingResult;
            }
            try {
                int i2 = zzcy.zza;
                A(zzcy.zzc(5, zzjk.BROADCAST_ACTION_UNSPECIFIED));
                return billingResult;
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
                return billingResult;
            }
        }
        BillingResult billingResult2 = k.a;
        switch (str.hashCode()) {
            case -422092961:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS_UPDATE)) {
                    BillingResult billingResult3 = this.l ? k.f509i : k.m;
                    K(3, billingResult3, zzjd.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED);
                    return billingResult3;
                }
                break;
            case 96321:
                if (str.equals("aaa")) {
                    BillingResult billingResult4 = this.s ? k.f509i : k.o;
                    K(6, billingResult4, zzjd.CROSS_APP_NOT_SUPPORTED);
                    return billingResult4;
                }
                break;
            case 97314:
                if (str.equals(BillingClient.FeatureType.IN_APP_MESSAGING)) {
                    BillingResult billingResult5 = this.q ? k.f509i : k.s;
                    K(5, billingResult5, zzjd.IN_APP_MESSAGE_NOT_SUPPORTED);
                    return billingResult5;
                }
                break;
            case 98307:
                if (str.equals("ccc")) {
                    BillingResult billingResult6 = this.t ? k.f509i : k.p;
                    K(8, billingResult6, zzjd.MULTI_ITEM_NOT_SUPPORTED);
                    return billingResult6;
                }
                break;
            case 99300:
                if (str.equals("ddd")) {
                    BillingResult billingResult7 = this.r ? k.f509i : k.q;
                    K(7, billingResult7, zzjd.OFFER_ID_TOKEN_NOT_SUPPORTED);
                    return billingResult7;
                }
                break;
            case 100293:
                if (str.equals("eee")) {
                    BillingResult billingResult8 = this.t ? k.f509i : k.p;
                    K(9, billingResult8, zzjd.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED);
                    return billingResult8;
                }
                break;
            case 101286:
                if (str.equals(BillingClient.FeatureType.PRODUCT_DETAILS)) {
                    BillingResult billingResult9 = this.u ? k.f509i : k.r;
                    K(10, billingResult9, zzjd.PRODUCT_DETAILS_NOT_SUPPORTED);
                    return billingResult9;
                }
                break;
            case 102279:
                if (str.equals(BillingClient.FeatureType.BILLING_CONFIG)) {
                    BillingResult billingResult10 = this.v ? k.f509i : k.y;
                    K(11, billingResult10, zzjd.GET_BILLING_CONFIG_NOT_SUPPORTED);
                    return billingResult10;
                }
                break;
            case 103272:
                if (str.equals("hhh")) {
                    BillingResult billingResult11 = this.v ? k.f509i : k.z;
                    K(12, billingResult11, zzjd.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED);
                    return billingResult11;
                }
                break;
            case 104265:
                if (str.equals("iii")) {
                    BillingResult billingResult12 = this.x ? k.f509i : k.B;
                    K(13, billingResult12, zzjd.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED);
                    return billingResult12;
                }
                break;
            case 105258:
                if (str.equals(BillingClient.FeatureType.ALTERNATIVE_BILLING_ONLY)) {
                    BillingResult billingResult13 = this.y ? k.f509i : k.C;
                    K(14, billingResult13, zzjd.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED);
                    return billingResult13;
                }
                break;
            case 106251:
                if (str.equals(BillingClient.FeatureType.EXTERNAL_OFFER)) {
                    BillingResult billingResult14 = this.B ? k.f509i : k.t;
                    K(18, billingResult14, zzjd.EXTERNAL_OFFER_NOT_SUPPORTED);
                    return billingResult14;
                }
                break;
            case 107244:
                if (str.equals("lll")) {
                    BillingResult billingResult15 = this.A ? k.f509i : k.u;
                    K(19, billingResult15, zzjd.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED);
                    return billingResult15;
                }
                break;
            case 108237:
                if (str.equals("mmm")) {
                    BillingResult billingResult16 = this.B ? k.f509i : k.v;
                    K(20, billingResult16, zzjd.AUTO_PAY_NOT_SUPPORTED);
                    return billingResult16;
                }
                break;
            case 109230:
                if (str.equals(BillingClient.FeatureType.INCLUDE_SUSPENDED_SUBSCRIPTIONS)) {
                    BillingResult billingResult17 = this.C ? k.f509i : k.w;
                    K(21, billingResult17, zzjd.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED);
                    return billingResult17;
                }
                break;
            case 207616302:
                if (str.equals(BillingClient.FeatureType.PRICE_CHANGE_CONFIRMATION)) {
                    BillingResult billingResult18 = this.o ? k.f509i : k.n;
                    K(4, billingResult18, zzjd.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED);
                    return billingResult18;
                }
                break;
            case 1987365622:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS)) {
                    BillingResult billingResult19 = this.k ? k.f509i : k.l;
                    K(2, billingResult19, zzjd.SUBSCRIPTIONS_NOT_SUPPORTED);
                    return billingResult19;
                }
                break;
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unsupported feature: ".concat(str));
        BillingResult billingResult20 = k.x;
        K(1, billingResult20, zzjd.UNKNOWN_FEATURE);
        return billingResult20;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean isReady() {
        if (this.F) {
            return true;
        }
        return H();
    }

    public final void j(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 15, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
    }

    public final void k(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 35, billingResult, zzcy.zza(exc));
        billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
    }

    public final void l(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 24, billingResult, zzcy.zza(exc));
        externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0435 A[EDGE_INSN: B:179:0x0435->B:130:0x02f0 BREAK  A[LOOP:7: B:151:0x03a7->B:436:0x03a7]] */
    /* JADX WARN: Code duplicated, block: B:182:0x043d  */
    /* JADX WARN: Code duplicated, block: B:184:0x044c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0454  */
    /* JADX WARN: Code duplicated, block: B:188:0x048b  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:192:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:195:0x0509  */
    /* JADX WARN: Code duplicated, block: B:196:0x050c  */
    /* JADX WARN: Code duplicated, block: B:200:0x052b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0532  */
    /* JADX WARN: Code duplicated, block: B:204:0x0539  */
    /* JADX WARN: Code duplicated, block: B:206:0x0540  */
    /* JADX WARN: Code duplicated, block: B:208:0x0547  */
    /* JADX WARN: Code duplicated, block: B:211:0x0554  */
    /* JADX WARN: Code duplicated, block: B:214:0x0571 A[LOOP:2: B:212:0x056b->B:214:0x0571, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x059c  */
    /* JADX WARN: Code duplicated, block: B:220:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:222:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:237:0x062f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0639  */
    /* JADX WARN: Code duplicated, block: B:243:0x063e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0674  */
    /* JADX WARN: Code duplicated, block: B:250:0x067f  */
    /* JADX WARN: Code duplicated, block: B:253:0x068a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0695  */
    /* JADX WARN: Code duplicated, block: B:268:0x06d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:275:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:276:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:279:0x0706  */
    /* JADX WARN: Code duplicated, block: B:280:0x070e  */
    /* JADX WARN: Code duplicated, block: B:282:0x071a  */
    /* JADX WARN: Code duplicated, block: B:288:0x0743  */
    /* JADX WARN: Code duplicated, block: B:291:0x074c  */
    /* JADX WARN: Code duplicated, block: B:293:0x0750 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:295:0x0755  */
    /* JADX WARN: Code duplicated, block: B:297:0x0759  */
    /* JADX WARN: Code duplicated, block: B:298:0x075c  */
    /* JADX WARN: Code duplicated, block: B:300:0x077f  */
    /* JADX WARN: Code duplicated, block: B:326:0x07ce A[Catch: Exception -> 0x07ac, CancellationException -> 0x07b1, TimeoutException -> 0x07b4, TRY_LEAVE, TryCatch #1 {Exception -> 0x07ac, blocks: (B:306:0x07a8, B:326:0x07ce, B:328:0x07d4, B:330:0x07e9, B:344:0x0858, B:346:0x085c, B:355:0x0875, B:343:0x0845), top: B:385:0x0799 }] */
    /* JADX WARN: Code duplicated, block: B:330:0x07e9 A[Catch: Exception -> 0x07ac, CancellationException -> 0x089d, TimeoutException -> 0x08a1, TRY_LEAVE, TryCatch #1 {Exception -> 0x07ac, blocks: (B:306:0x07a8, B:326:0x07ce, B:328:0x07d4, B:330:0x07e9, B:344:0x0858, B:346:0x085c, B:355:0x0875, B:343:0x0845), top: B:385:0x0799 }] */
    /* JADX WARN: Code duplicated, block: B:340:0x081b A[Catch: all -> 0x080a, TryCatch #8 {all -> 0x080a, blocks: (B:332:0x0807, B:335:0x080c, B:337:0x0814, B:338:0x0817, B:340:0x081b, B:341:0x0826), top: B:389:0x0805 }] */
    /* JADX WARN: Code duplicated, block: B:341:0x0826 A[Catch: all -> 0x080a, TRY_LEAVE, TryCatch #8 {all -> 0x080a, blocks: (B:332:0x0807, B:335:0x080c, B:337:0x0814, B:338:0x0817, B:340:0x081b, B:341:0x0826), top: B:389:0x0805 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x085c A[Catch: Exception -> 0x07ac, CancellationException -> 0x07b1, TimeoutException -> 0x07b4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x07ac, blocks: (B:306:0x07a8, B:326:0x07ce, B:328:0x07d4, B:330:0x07e9, B:344:0x0858, B:346:0x085c, B:355:0x0875, B:343:0x0845), top: B:385:0x0799 }] */
    /* JADX WARN: Code duplicated, block: B:350:0x0863  */
    /* JADX WARN: Code duplicated, block: B:373:0x08a3 A[Catch: CancellationException -> 0x07bc, TimeoutException -> 0x07c1, Exception -> 0x0890, TRY_LEAVE, TryCatch #0 {Exception -> 0x0890, blocks: (B:359:0x088c, B:373:0x08a3), top: B:384:0x07e7 }] */
    /* JADX WARN: Code duplicated, block: B:393:0x086a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x079b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x0660 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f0  */
    /* JADX WARN: Instruction removed from duplicated block: B:330:0x07e9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:341:0x0826, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.android.billingclient.api.a] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2, types: [long] */
    /* JADX WARN: Type inference failed for: r5v3, types: [long] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    @Override // com.android.billingclient.api.BillingClient
    public BillingResult launchBillingFlow(Activity activity, final BillingFlowParams billingFlowParams) {
        boolean z;
        int i2;
        String productId;
        String productType;
        boolean z2;
        List list;
        String str;
        char c;
        BillingResult billingResultA;
        ProductDetails.OneTimePurchaseOfferDetails next;
        BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams;
        BillingResult billingResult;
        BillingResult billingResultA2;
        BillingResult billingResultA3;
        boolean z3;
        boolean z4;
        String str2;
        Future futureB;
        ?? r6;
        ?? r4;
        ?? r5;
        ?? r7;
        ?? r19;
        ?? r8;
        boolean z5;
        long j;
        boolean z6;
        Bundle bundle;
        int iZzb;
        String strZzk;
        zzjd zzjdVarZzb;
        String string;
        Object obj;
        List list2;
        int i3;
        String str3;
        Bundle bundleZzf;
        String str4;
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayList<String> arrayList5;
        ArrayList<Integer> arrayList6;
        int i4;
        boolean z7;
        boolean z8;
        ProductDetails productDetailsZza;
        String strZzb;
        boolean z9;
        String str5;
        boolean z10;
        ArrayList arrayList7;
        boolean z11;
        boolean z12;
        String str6;
        Intent intent;
        int i5;
        ArrayList<String> arrayList8;
        ArrayList<String> arrayList9;
        ArrayList<String> arrayList10;
        ArrayList<Integer> arrayList11;
        ArrayList<String> arrayList12;
        int size;
        int i6;
        boolean z13;
        boolean z14;
        int i7;
        boolean z15;
        int i8;
        ArrayList<String> arrayList13;
        ArrayList<String> arrayList14;
        int i9;
        SkuDetails skuDetails;
        int i10;
        int iZza;
        int i11;
        long jNextLong = new Random().nextLong();
        if (this.f == null || ((PurchasesUpdatedListener) this.f.c) == null) {
            zzjd zzjdVar = zzjd.MISSING_LISTENER;
            BillingResult billingResult2 = k.D;
            M(zzjdVar, billingResult2, jNextLong);
            return billingResult2;
        }
        if (billingFlowParams.getDeveloperBillingOptionParams() != null && ((DeveloperProvidedBillingListener) this.f.e) == null) {
            zzjd zzjdVar2 = zzjd.MISSING_DEVELOPER_PROVIDED_BILLING_LISTENER;
            BillingResult billingResult3 = k.H;
            M(zzjdVar2, billingResult3, jNextLong);
            return billingResult3;
        }
        if (!F()) {
            zzjd zzjdVar3 = zzjd.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult4 = k.j;
            M(zzjdVar3, billingResult4, jNextLong);
            Q(billingResult4);
            return billingResult4;
        }
        synchronized (this.a) {
            try {
                z = false;
                if (this.j != null) {
                    z = this.j.d > 0;
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayListZzj = billingFlowParams.zzj();
        List listZzk = billingFlowParams.zzk();
        SkuDetails skuDetails2 = (SkuDetails) zzcb.zza(arrayListZzj, null);
        BillingFlowParams.ProductDetailsParams productDetailsParams = (BillingFlowParams.ProductDetailsParams) zzcb.zza(listZzk, null);
        if (skuDetails2 != null) {
            productId = skuDetails2.getSku();
            productType = skuDetails2.getType();
        } else {
            productId = productDetailsParams.zza().getProductId();
            productType = productDetailsParams.zza().getProductType();
        }
        final String str7 = productId;
        String str8 = productType;
        if (str8.equals("subs") && !this.k) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support subscriptions.");
            zzjd zzjdVar4 = zzjd.SUBSCRIPTIONS_NOT_SUPPORTED;
            BillingResult billingResult5 = k.l;
            O(zzjdVar4, billingResult5, jNextLong, z);
            Q(billingResult5);
            return billingResult5;
        }
        long j2 = jNextLong;
        if (billingFlowParams.b == null && billingFlowParams.c == null) {
            BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParams = billingFlowParams.d;
            if (subscriptionUpdateParams.b == null && subscriptionUpdateParams.c == 0 && !billingFlowParams.a && !billingFlowParams.g) {
                zzbw zzbwVar = billingFlowParams.e;
                if (zzbwVar != null) {
                    int size2 = zzbwVar.size();
                    int i12 = i2;
                    while (true) {
                        if (i12 < size2) {
                            BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams2 = ((BillingFlowParams.ProductDetailsParams) zzbwVar.get(i12)).getSubscriptionProductReplacementParams();
                            i12++;
                            if (subscriptionProductReplacementParams2 != null) {
                                if (!this.n) {
                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support extra params for buy intent.");
                                    zzjd zzjdVar5 = zzjd.EXTRA_PARAMS_NOT_SUPPORTED;
                                    BillingResult billingResult6 = k.f;
                                    O(zzjdVar5, billingResult6, j2, z);
                                    Q(billingResult6);
                                    return billingResult6;
                                }
                            }
                        }
                    }
                }
            } else if (!this.n) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support extra params for buy intent.");
                zzjd zzjdVar6 = zzjd.EXTRA_PARAMS_NOT_SUPPORTED;
                BillingResult billingResult7 = k.f;
                O(zzjdVar6, billingResult7, j2, z);
                Q(billingResult7);
                return billingResult7;
            }
        } else if (!this.n) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support extra params for buy intent.");
            zzjd zzjdVar7 = zzjd.EXTRA_PARAMS_NOT_SUPPORTED;
            BillingResult billingResult8 = k.f;
            O(zzjdVar7, billingResult8, j2, z);
            Q(billingResult8);
            return billingResult8;
        }
        if (arrayListZzj.size() > 1 && !this.t) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support multi-item purchases.");
            zzjd zzjdVar8 = zzjd.MULTI_ITEM_NOT_SUPPORTED;
            BillingResult billingResult9 = k.p;
            O(zzjdVar8, billingResult9, j2, z);
            Q(billingResult9);
            return billingResult9;
        }
        if (!listZzk.isEmpty() && !this.u) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            zzjd zzjdVar9 = zzjd.PRODUCT_DETAILS_NOT_SUPPORTED;
            BillingResult billingResult10 = k.r;
            O(zzjdVar9, billingResult10, j2, z);
            Q(billingResult10);
            return billingResult10;
        }
        if (!billingFlowParams.e.isEmpty()) {
            BillingFlowParams.ProductDetailsParams productDetailsParams2 = (BillingFlowParams.ProductDetailsParams) billingFlowParams.e.get(i2);
            int i13 = 1;
            while (true) {
                if (i13 < billingFlowParams.e.size()) {
                    BillingFlowParams.ProductDetailsParams productDetailsParams3 = (BillingFlowParams.ProductDetailsParams) billingFlowParams.e.get(i13);
                    if (productDetailsParams3.zza().getProductType().equals(productDetailsParams2.zza().getProductType()) || productDetailsParams3.zza().getProductType().equals("play_pass_subs")) {
                        i13++;
                    } else {
                        billingResultA3 = k.a(5, "All products should have same ProductType.");
                    }
                } else {
                    String strZza = productDetailsParams2.zza().zza();
                    HashMap map = new HashMap();
                    HashSet hashSet = new HashSet();
                    zzbw zzbwVar2 = billingFlowParams.e;
                    int size3 = zzbwVar2.size();
                    int i14 = 0;
                    boolean z16 = false;
                    while (true) {
                        if (i14 >= size3) {
                            z2 = z;
                            list = listZzk;
                            str = str8;
                            c = 6;
                            Iterator it = hashSet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (z16 && billingFlowParams.d.c != 0) {
                                        billingResultA = k.a(5, "SubscriptionUpdateParams.setSubscriptionReplaceMode and  ProductDetailsParams.setSubscriptionProductReplacementParams cannot be called at the same time.");
                                        break;
                                    }
                                    List<ProductDetails.OneTimePurchaseOfferDetails> oneTimePurchaseOfferDetailsList = productDetailsParams2.zza().getOneTimePurchaseOfferDetailsList();
                                    String strZzb2 = productDetailsParams2.zzb();
                                    if (strZzb2 != null && oneTimePurchaseOfferDetailsList != null) {
                                        Iterator<ProductDetails.OneTimePurchaseOfferDetails> it2 = oneTimePurchaseOfferDetailsList.iterator();
                                        do {
                                            if (!it2.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it2.next();
                                        } while (!strZzb2.equals(next.getOfferToken()));
                                        if (next != null && next.zza() != null) {
                                            billingResultA = k.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                            break;
                                        }
                                        billingResultA = k.f509i;
                                        break;
                                    }
                                    billingResultA = k.f509i;
                                    break;
                                }
                                String str9 = (String) it.next();
                                if (map.containsKey(str9) && ((subscriptionProductReplacementParams = ((BillingFlowParams.ProductDetailsParams) map.get(str9)).getSubscriptionProductReplacementParams()) == null || !subscriptionProductReplacementParams.getOldProductId().equals(str9))) {
                                    billingResultA = k.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str9 + ".");
                                    break;
                                }
                            }
                        } else {
                            BillingFlowParams.ProductDetailsParams productDetailsParams4 = (BillingFlowParams.ProductDetailsParams) zzbwVar2.get(i14);
                            z2 = z;
                            BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams3 = productDetailsParams4.getSubscriptionProductReplacementParams();
                            if (subscriptionProductReplacementParams3 != null) {
                                list = listZzk;
                                if (productDetailsParams4.zza().getProductType().equals("subs")) {
                                    str = str8;
                                    if (subscriptionProductReplacementParams3.getReplacementMode() <= 0) {
                                        billingResultA2 = k.a(5, "replacementMode is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: " + productDetailsParams4.zza().getProductId());
                                    } else if (zzbm.zzd(subscriptionProductReplacementParams3.a)) {
                                        billingResultA2 = k.a(5, "oldProductId is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: " + productDetailsParams4.zza().getProductId());
                                    } else {
                                        billingResultA2 = k.f509i;
                                    }
                                } else {
                                    str = str8;
                                    billingResultA2 = k.a(5, "Non-subscription product cannot have SubscriptionProductReplacementParams. Invalid product id: " + productDetailsParams4.zza().getProductId());
                                }
                                if (billingResultA2 != k.f509i) {
                                }
                                billingResult = billingResultA2;
                                c = 6;
                            } else {
                                list = listZzk;
                                str = str8;
                            }
                            if (subscriptionProductReplacementParams3 != null && subscriptionProductReplacementParams3.getReplacementMode() == 6) {
                                if (productDetailsParams4.zzb() != null) {
                                    billingResultA2 = k.a(5, "When using KEEP_EXISTING mode, offerToken in ProductDetailsParams should not be set. Offer token is set for product id: " + productDetailsParams4.zza().getProductId());
                                } else if (subscriptionProductReplacementParams3.getOldProductId().equals(productDetailsParams4.zza().getProductId())) {
                                    billingResultA2 = k.f509i;
                                } else {
                                    billingResultA2 = k.a(5, "When using KEEP_EXISTING mode, oldProductId in SubscriptionProductReplacementParams should be the same as the product id in ProductDetails. Value is invalid for product id: " + productDetailsParams4.zza().getProductId());
                                }
                                if (billingResultA2 != k.f509i) {
                                    billingResult = billingResultA2;
                                    c = 6;
                                }
                            }
                            if (productDetailsParams4.zza().getSubscriptionOfferDetails() == null || productDetailsParams4.zzb() != null) {
                                c = 6;
                            } else {
                                if (subscriptionProductReplacementParams3 != null) {
                                    c = 6;
                                    if (subscriptionProductReplacementParams3.getReplacementMode() != 6) {
                                    }
                                } else {
                                    c = 6;
                                }
                                billingResultA = k.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + productDetailsParams4.zza().getProductId());
                            }
                            if (map.containsKey(productDetailsParams4.zza().getProductId())) {
                                billingResultA = k.a(5, "ProductId can not be duplicated. Invalid product id: " + productDetailsParams4.zza().getProductId() + ".");
                            } else {
                                map.put(productDetailsParams4.zza().getProductId(), productDetailsParams4);
                                if (subscriptionProductReplacementParams3 == null) {
                                    if (!productDetailsParams2.zza().getProductType().equals("play_pass_subs") || productDetailsParams4.zza().getProductType().equals("play_pass_subs") || strZza.equals(productDetailsParams4.zza().zza())) {
                                        i14++;
                                        z = z2;
                                        listZzk = list;
                                        str8 = str;
                                    } else {
                                        billingResultA = k.a(5, "All products must have the same package name.");
                                    }
                                } else if (hashSet.contains(subscriptionProductReplacementParams3.getOldProductId())) {
                                    billingResultA = k.a(5, "OldProductId can not be duplicated. Invalid old product id: " + subscriptionProductReplacementParams3.getOldProductId() + ".");
                                } else {
                                    hashSet.add(subscriptionProductReplacementParams3.getOldProductId());
                                    z16 = true;
                                    if (productDetailsParams2.zza().getProductType().equals("play_pass_subs")) {
                                    }
                                    i14++;
                                    z = z2;
                                    listZzk = list;
                                    str8 = str;
                                }
                            }
                        }
                        billingResult = billingResultA;
                    }
                }
                if (billingResult != k.f509i) {
                    O(zzjd.INVALID_BILLING_FLOW_PARAMS, billingResult, j2, z2);
                    Q(billingResult);
                    return billingResult;
                }
                z3 = z2;
                if (this.n) {
                    boolean z17 = this.p;
                    boolean z18 = this.w;
                    PendingPurchasesParams pendingPurchasesParams = this.E;
                    pendingPurchasesParams.getClass();
                    list2 = list;
                    i3 = 1;
                    str3 = null;
                    bundleZzf = com.google.android.gms.internal.play_billing.zzc.zzf(billingFlowParams, z17, z18, true, pendingPurchasesParams.a, this.G, this.c, this.d, this.J.longValue(), this.g.getPackageName(), j2);
                    if (arrayListZzj.isEmpty()) {
                        str4 = null;
                        arrayList = new ArrayList<>(list2.size() - 1);
                        arrayList2 = new ArrayList<>(list2.size() - 1);
                        arrayList3 = new ArrayList<>();
                        arrayList4 = new ArrayList<>();
                        arrayList5 = new ArrayList<>();
                        arrayList6 = new ArrayList<>();
                        i4 = 0;
                        z7 = z3;
                        while (i4 < list2.size()) {
                            BillingFlowParams.ProductDetailsParams productDetailsParams5 = (BillingFlowParams.ProductDetailsParams) list2.get(i4);
                            productDetailsZza = productDetailsParams5.zza();
                            if (!productDetailsZza.f502h.isEmpty()) {
                                arrayList3.add(productDetailsZza.f502h);
                            }
                            strZzb = productDetailsParams5.zzb();
                            arrayList4.add(strZzb);
                            if (!!TextUtils.isEmpty(strZzb) || (arrayList7 = productDetailsZza.k) == null || arrayList7.isEmpty()) {
                                z9 = z7;
                            } else {
                                int size4 = arrayList7.size();
                                z9 = z7;
                                int i15 = 0;
                                while (true) {
                                    if (i15 < size4) {
                                        Object obj2 = arrayList7.get(i15);
                                        int i16 = i15 + 1;
                                        int i17 = size4;
                                        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = (ProductDetails.OneTimePurchaseOfferDetails) obj2;
                                        if (!TextUtils.isEmpty(oneTimePurchaseOfferDetails.l) && Objects.equals(oneTimePurchaseOfferDetails.getOfferToken(), strZzb)) {
                                            str5 = oneTimePurchaseOfferDetails.l;
                                            z10 = z9;
                                            break;
                                        }
                                        i15 = i16;
                                        size4 = i17;
                                    }
                                }
                                if (!TextUtils.isEmpty(str5)) {
                                    arrayList5.add(str5);
                                }
                                if (i4 > 0) {
                                    arrayList.add(((BillingFlowParams.ProductDetailsParams) list2.get(i4)).zza().getProductId());
                                    arrayList2.add(((BillingFlowParams.ProductDetailsParams) list2.get(i4)).zza().getProductType());
                                }
                                i4++;
                                z7 = z10;
                            }
                            str5 = productDetailsZza.f503i;
                            z10 = z9;
                            if (!TextUtils.isEmpty(str5)) {
                                arrayList5.add(str5);
                            }
                            if (i4 > 0) {
                                arrayList.add(((BillingFlowParams.ProductDetailsParams) list2.get(i4)).zza().getProductId());
                                arrayList2.add(((BillingFlowParams.ProductDetailsParams) list2.get(i4)).zza().getProductType());
                            }
                            i4++;
                            z7 = z10;
                        }
                        z8 = z7;
                        bundleZzf.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                        if (!arrayList6.isEmpty()) {
                            bundleZzf.putIntegerArrayList("autoPayBalanceThresholdList", arrayList6);
                        }
                        if (!arrayList3.isEmpty()) {
                            bundleZzf.putStringArrayList("skuDetailsTokens", arrayList3);
                        }
                        if (!arrayList5.isEmpty()) {
                            bundleZzf.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                        }
                        z11 = z8;
                        if (!arrayList.isEmpty()) {
                            bundleZzf.putStringArrayList("additionalSkus", arrayList);
                            bundleZzf.putStringArrayList("additionalSkuTypes", arrayList2);
                            z11 = z8;
                        }
                    } else {
                        arrayList8 = new ArrayList<>();
                        arrayList9 = new ArrayList<>();
                        arrayList10 = new ArrayList<>();
                        arrayList11 = new ArrayList<>();
                        arrayList12 = new ArrayList<>();
                        size = arrayListZzj.size();
                        i6 = 0;
                        z13 = false;
                        z14 = false;
                        i7 = 0;
                        z15 = false;
                        while (i6 < size) {
                            Object obj3 = arrayListZzj.get(i6);
                            int i18 = i6 + 1;
                            String str10 = str3;
                            skuDetails = (SkuDetails) obj3;
                            i10 = i3;
                            if (!skuDetails.b.optString("skuDetailsToken").isEmpty()) {
                                arrayList8.add(skuDetails.b.optString("skuDetailsToken"));
                            }
                            String strZzc = skuDetails.zzc();
                            String strZzb3 = skuDetails.zzb();
                            iZza = skuDetails.zza();
                            String strZze = skuDetails.zze();
                            arrayList9.add(strZzc);
                            z13 |= !TextUtils.isEmpty(strZzc);
                            arrayList10.add(strZzb3);
                            z14 |= !TextUtils.isEmpty(strZzb3);
                            arrayList11.add(Integer.valueOf(iZza));
                            if (iZza != 0) {
                                i11 = i10;
                            } else {
                                i11 = 0;
                            }
                            i7 |= i11;
                            z15 |= !TextUtils.isEmpty(strZze);
                            arrayList12.add(strZze);
                            i3 = i10;
                            str3 = str10;
                            i6 = i18;
                        }
                        i8 = i3;
                        str4 = str3;
                        if (!arrayList8.isEmpty()) {
                            bundleZzf.putStringArrayList("skuDetailsTokens", arrayList8);
                        }
                        if (z13) {
                            bundleZzf.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList9);
                        }
                        if (z14) {
                            bundleZzf.putStringArrayList("SKU_OFFER_ID_LIST", arrayList10);
                        }
                        if (i7 != 0) {
                            bundleZzf.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList11);
                        }
                        if (z15) {
                            bundleZzf.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList12);
                        }
                        if (arrayListZzj.size() > i8) {
                            arrayList13 = new ArrayList<>(arrayListZzj.size() - 1);
                            arrayList14 = new ArrayList<>(arrayListZzj.size() - 1);
                            for (i9 = i8; i9 < arrayListZzj.size(); i9++) {
                                arrayList13.add(((SkuDetails) arrayListZzj.get(i9)).getSku());
                                arrayList14.add(((SkuDetails) arrayListZzj.get(i9)).getType());
                            }
                            bundleZzf.putStringArrayList("additionalSkus", arrayList13);
                            bundleZzf.putStringArrayList("additionalSkuTypes", arrayList14);
                        }
                        z11 = z3;
                    }
                    if (!bundleZzf.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.r) {
                        zzjd zzjdVar10 = zzjd.OFFER_ID_TOKEN_NOT_SUPPORTED;
                        BillingResult billingResult11 = k.q;
                        O(zzjdVar10, billingResult11, j2, z11 ? 1 : 0);
                        Q(billingResult11);
                        return billingResult11;
                    }
                    if (skuDetails2 != null || TextUtils.isEmpty(skuDetails2.zzd())) {
                        if (productDetailsParams != null || TextUtils.isEmpty(productDetailsParams.zza().zza())) {
                            z12 = false;
                        } else {
                            bundleZzf.putString("skuPackageName", productDetailsParams.zza().zza());
                        }
                        if (TextUtils.isEmpty(str4)) {
                            str6 = str4;
                        } else {
                            str6 = str4;
                            bundleZzf.putString("accountName", str6);
                        }
                        intent = activity.getIntent();
                        if (intent == null) {
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundleZzf.putString("proxyPackage", stringExtra);
                            try {
                                bundleZzf.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundleZzf.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        if (!this.u && !list2.isEmpty()) {
                            i5 = 17;
                        } else if (!this.s && z12) {
                            i5 = 15;
                        } else if (this.p) {
                            i5 = 9;
                        } else {
                            i5 = 6;
                        }
                        str2 = str6;
                        final Bundle bundle2 = bundleZzf;
                        final int i19 = i5;
                        final String str11 = str;
                        futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                com.google.android.gms.internal.play_billing.zzap zzapVar;
                                a aVar = this.zza;
                                int i20 = i19;
                                String str12 = str7;
                                String str13 = str11;
                                Bundle bundle3 = bundle2;
                                aVar.getClass();
                                try {
                                    synchronized (aVar.a) {
                                        zzapVar = aVar.f507i;
                                    }
                                    return zzapVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(k.j, zzjd.SERVICE_RESET_TO_NULL) : zzapVar.zzg(i20, aVar.g.getPackageName(), str12, str13, null, bundle3);
                                } catch (DeadObjectException e) {
                                    return com.google.android.gms.internal.play_billing.zzc.zze(k.j, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e));
                                } catch (Exception e2) {
                                    return com.google.android.gms.internal.play_billing.zzc.zze(k.f508h, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e2));
                                }
                            }
                        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, a());
                        r4 = str11;
                        r6 = bundle2;
                        z4 = z11;
                    } else {
                        bundleZzf.putString("skuPackageName", skuDetails2.zzd());
                    }
                    z12 = true;
                    if (TextUtils.isEmpty(str4)) {
                        str6 = str4;
                        bundleZzf.putString("accountName", str6);
                    } else {
                        str6 = str4;
                    }
                    intent = activity.getIntent();
                    if (intent == null) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra2 = intent.getStringExtra("PROXY_PACKAGE");
                        bundleZzf.putString("proxyPackage", stringExtra2);
                        bundleZzf.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra2, 0).versionName);
                    }
                    if (!this.u) {
                        if (!this.s) {
                            if (this.p) {
                                i5 = 9;
                            } else {
                                i5 = 6;
                            }
                        } else if (this.p) {
                            i5 = 9;
                        } else {
                            i5 = 6;
                        }
                    } else if (!this.s) {
                        if (this.p) {
                            i5 = 9;
                        } else {
                            i5 = 6;
                        }
                    } else if (this.p) {
                        i5 = 9;
                    } else {
                        i5 = 6;
                    }
                    str2 = str6;
                    final Bundle bundle3 = bundleZzf;
                    final int i110 = i5;
                    final String str12 = str;
                    futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            com.google.android.gms.internal.play_billing.zzap zzapVar;
                            a aVar = this.zza;
                            int i20 = i110;
                            String str13 = str7;
                            String str14 = str12;
                            Bundle bundle4 = bundle3;
                            aVar.getClass();
                            try {
                                synchronized (aVar.a) {
                                    zzapVar = aVar.f507i;
                                }
                                return zzapVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(k.j, zzjd.SERVICE_RESET_TO_NULL) : zzapVar.zzg(i20, aVar.g.getPackageName(), str13, str14, null, bundle4);
                            } catch (DeadObjectException e) {
                                return com.google.android.gms.internal.play_billing.zzc.zze(k.j, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e));
                            } catch (Exception e2) {
                                return com.google.android.gms.internal.play_billing.zzc.zze(k.f508h, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e2));
                            }
                        }
                    }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, a());
                    r4 = str12;
                    r6 = bundle3;
                    z4 = z11;
                } else {
                    z4 = z3;
                    final String str13 = str;
                    str2 = null;
                    futureB = b(new Callable() { // from class: com.android.billingclient.api.zzag
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            com.google.android.gms.internal.play_billing.zzap zzapVar;
                            a aVar = this.zza;
                            String str14 = str7;
                            String str15 = str13;
                            aVar.getClass();
                            try {
                                synchronized (aVar.a) {
                                    zzapVar = aVar.f507i;
                                }
                                return zzapVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(k.j, zzjd.SERVICE_RESET_TO_NULL) : zzapVar.zzf(3, aVar.g.getPackageName(), str14, str15, null);
                            } catch (DeadObjectException e) {
                                return com.google.android.gms.internal.play_billing.zzc.zze(k.j, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e));
                            } catch (Exception e2) {
                                return com.google.android.gms.internal.play_billing.zzc.zze(k.f508h, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e2));
                            }
                        }
                    }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, a());
                    r4 = str13;
                    r6 = z3;
                }
                try {
                    try {
                        try {
                            if (futureB == null) {
                                try {
                                    zzjd zzjdVar11 = zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                                    BillingResult billingResult12 = k.c;
                                    z5 = z4;
                                    j = j2;
                                    try {
                                        O(zzjdVar11, billingResult12, j, z5);
                                        Q(billingResult12);
                                        return billingResult12;
                                    } catch (Exception e) {
                                        e = e;
                                        r5 = j;
                                        r7 = z5;
                                    }
                                } catch (CancellationException e2) {
                                    e = e2;
                                    r8 = z4;
                                    r19 = j2;
                                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                    zzjd zzjdVar12 = zzjd.LAUNCH_BILLING_FLOW_TIMEOUT;
                                    BillingResult billingResult13 = k.k;
                                    P(zzjdVar12, billingResult13, zzcy.zza(e), r19, r8);
                                    Q(billingResult13);
                                    return billingResult13;
                                } catch (TimeoutException e3) {
                                    e = e3;
                                    r8 = z4;
                                    r19 = j2;
                                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                    zzjd zzjdVar13 = zzjd.LAUNCH_BILLING_FLOW_TIMEOUT;
                                    BillingResult billingResult14 = k.k;
                                    P(zzjdVar13, billingResult14, zzcy.zza(e), r19, r8);
                                    Q(billingResult14);
                                    return billingResult14;
                                } catch (Exception e4) {
                                    e = e4;
                                    r6 = z4;
                                    r5 = j2;
                                    r7 = r6;
                                }
                            } else {
                                z6 = z4;
                                try {
                                    bundle = (Bundle) futureB.get(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
                                    iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
                                    strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient");
                                    try {
                                        if (iZzb != 0) {
                                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                                            intent2.putExtra("billingClientTransactionId", j2);
                                            intent2.putExtra("wasServiceAutoReconnected", z6);
                                            activity.startActivity(intent2);
                                            return k.f509i;
                                        }
                                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to buy item, Error response code: " + iZzb);
                                        BillingResult billingResultA4 = k.a(iZzb, strZzk);
                                        try {
                                            if (bundle != null || (obj = bundle.get("LOG_REASON")) == null) {
                                                zzjdVarZzb = zzjd.REASON_UNSPECIFIED;
                                            } else if (obj instanceof Integer) {
                                                zzjdVarZzb = zzjd.zzb(((Integer) obj).intValue());
                                            } else {
                                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                                zzjdVarZzb = zzjd.REASON_UNSPECIFIED;
                                            }
                                        } catch (Throwable th2) {
                                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                                            zzjdVarZzb = zzjd.REASON_UNSPECIFIED;
                                        }
                                        if (zzjdVarZzb == zzjd.REASON_UNSPECIFIED) {
                                            zzjdVarZzb = zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                                        }
                                        zzjd zzjdVar14 = zzjdVarZzb;
                                        if (bundle == null) {
                                            string = str2;
                                        } else {
                                            try {
                                                string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                                            } catch (Throwable th3) {
                                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                                                string = str2;
                                            }
                                        }
                                        try {
                                            P(zzjdVar14, billingResultA4, string, j2, z6 ? 1 : 0);
                                            Q(billingResultA4);
                                            return billingResultA4;
                                        } catch (CancellationException e5) {
                                            e = e5;
                                            r4 = j2;
                                            r6 = z6 ? 1 : 0;
                                            r19 = r4;
                                            r8 = r6;
                                            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                            zzjd zzjdVar15 = zzjd.LAUNCH_BILLING_FLOW_TIMEOUT;
                                            BillingResult billingResult15 = k.k;
                                            P(zzjdVar15, billingResult15, zzcy.zza(e), r19, r8);
                                            Q(billingResult15);
                                            return billingResult15;
                                        } catch (TimeoutException e6) {
                                            e = e6;
                                            r4 = j2;
                                            r6 = z6 ? 1 : 0;
                                            r19 = r4;
                                            r8 = r6;
                                            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                            zzjd zzjdVar16 = zzjd.LAUNCH_BILLING_FLOW_TIMEOUT;
                                            BillingResult billingResult16 = k.k;
                                            P(zzjdVar16, billingResult16, zzcy.zza(e), r19, r8);
                                            Q(billingResult16);
                                            return billingResult16;
                                        } catch (Exception e7) {
                                            e = e7;
                                            r5 = j2;
                                            r7 = z6 ? 1 : 0;
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        r5 = r4;
                                        r7 = z6;
                                    }
                                } catch (CancellationException e9) {
                                    e = e9;
                                    r8 = z6;
                                    r19 = j2;
                                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                    zzjd zzjdVar17 = zzjd.LAUNCH_BILLING_FLOW_TIMEOUT;
                                    BillingResult billingResult17 = k.k;
                                    P(zzjdVar17, billingResult17, zzcy.zza(e), r19, r8);
                                    Q(billingResult17);
                                    return billingResult17;
                                } catch (TimeoutException e10) {
                                    e = e10;
                                    r8 = z6;
                                    r19 = j2;
                                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                    zzjd zzjdVar18 = zzjd.LAUNCH_BILLING_FLOW_TIMEOUT;
                                    BillingResult billingResult18 = k.k;
                                    P(zzjdVar18, billingResult18, zzcy.zza(e), r19, r8);
                                    Q(billingResult18);
                                    return billingResult18;
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                    } catch (CancellationException e12) {
                        e = e12;
                    } catch (TimeoutException e13) {
                        e = e13;
                    }
                } catch (CancellationException e14) {
                    e = e14;
                    r8 = r6;
                    r19 = j2;
                } catch (TimeoutException e15) {
                    e = e15;
                    r8 = r6;
                    r19 = j2;
                }
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                zzjd zzjdVar19 = zzjd.LAUNCH_BILLING_FLOW_EXCEPTION;
                BillingResult billingResult19 = k.j;
                P(zzjdVar19, billingResult19, zzcy.zza(e), r5, r7);
                Q(billingResult19);
                return billingResult19;
            }
        }
        billingResultA3 = k.f509i;
        billingResult = billingResultA3;
        z2 = z;
        list = listZzk;
        str = str8;
        c = 6;
        if (billingResult != k.f509i) {
            O(zzjd.INVALID_BILLING_FLOW_PARAMS, billingResult, j2, z2);
            Q(billingResult);
            return billingResult;
        }
        z3 = z2;
        if (this.n) {
            boolean z19 = this.p;
            boolean z110 = this.w;
            PendingPurchasesParams pendingPurchasesParams2 = this.E;
            pendingPurchasesParams2.getClass();
            list2 = list;
            i3 = 1;
            str3 = null;
            bundleZzf = com.google.android.gms.internal.play_billing.zzc.zzf(billingFlowParams, z19, z110, true, pendingPurchasesParams2.a, this.G, this.c, this.d, this.J.longValue(), this.g.getPackageName(), j2);
            if (arrayListZzj.isEmpty()) {
                arrayList8 = new ArrayList<>();
                arrayList9 = new ArrayList<>();
                arrayList10 = new ArrayList<>();
                arrayList11 = new ArrayList<>();
                arrayList12 = new ArrayList<>();
                size = arrayListZzj.size();
                i6 = 0;
                z13 = false;
                z14 = false;
                i7 = 0;
                z15 = false;
                while (i6 < size) {
                    Object obj4 = arrayListZzj.get(i6);
                    int i111 = i6 + 1;
                    String str14 = str3;
                    skuDetails = (SkuDetails) obj4;
                    i10 = i3;
                    if (!skuDetails.b.optString("skuDetailsToken").isEmpty()) {
                        arrayList8.add(skuDetails.b.optString("skuDetailsToken"));
                    }
                    String strZzc2 = skuDetails.zzc();
                    String strZzb4 = skuDetails.zzb();
                    iZza = skuDetails.zza();
                    String strZze2 = skuDetails.zze();
                    arrayList9.add(strZzc2);
                    z13 |= !TextUtils.isEmpty(strZzc2);
                    arrayList10.add(strZzb4);
                    z14 |= !TextUtils.isEmpty(strZzb4);
                    arrayList11.add(Integer.valueOf(iZza));
                    if (iZza != 0) {
                        i11 = i10;
                    } else {
                        i11 = 0;
                    }
                    i7 |= i11;
                    z15 |= !TextUtils.isEmpty(strZze2);
                    arrayList12.add(strZze2);
                    i3 = i10;
                    str3 = str14;
                    i6 = i111;
                }
                i8 = i3;
                str4 = str3;
                if (!arrayList8.isEmpty()) {
                    bundleZzf.putStringArrayList("skuDetailsTokens", arrayList8);
                }
                if (z13) {
                    bundleZzf.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList9);
                }
                if (z14) {
                    bundleZzf.putStringArrayList("SKU_OFFER_ID_LIST", arrayList10);
                }
                if (i7 != 0) {
                    bundleZzf.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList11);
                }
                if (z15) {
                    bundleZzf.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList12);
                }
                if (arrayListZzj.size() > i8) {
                    arrayList13 = new ArrayList<>(arrayListZzj.size() - 1);
                    arrayList14 = new ArrayList<>(arrayListZzj.size() - 1);
                    while (i9 < arrayListZzj.size()) {
                        arrayList13.add(((SkuDetails) arrayListZzj.get(i9)).getSku());
                        arrayList14.add(((SkuDetails) arrayListZzj.get(i9)).getType());
                    }
                    bundleZzf.putStringArrayList("additionalSkus", arrayList13);
                    bundleZzf.putStringArrayList("additionalSkuTypes", arrayList14);
                }
                z11 = z3;
            } else {
                str4 = null;
                arrayList = new ArrayList<>(list2.size() - 1);
                arrayList2 = new ArrayList<>(list2.size() - 1);
                arrayList3 = new ArrayList<>();
                arrayList4 = new ArrayList<>();
                arrayList5 = new ArrayList<>();
                arrayList6 = new ArrayList<>();
                i4 = 0;
                z7 = z3;
                while (i4 < list2.size()) {
                    BillingFlowParams.ProductDetailsParams productDetailsParams6 = (BillingFlowParams.ProductDetailsParams) list2.get(i4);
                    productDetailsZza = productDetailsParams6.zza();
                    if (!productDetailsZza.f502h.isEmpty()) {
                        arrayList3.add(productDetailsZza.f502h);
                    }
                    strZzb = productDetailsParams6.zzb();
                    arrayList4.add(strZzb);
                    if (!TextUtils.isEmpty(strZzb)) {
                        z9 = z7;
                        str5 = productDetailsZza.f503i;
                        z10 = z9;
                        break;
                    }
                    z9 = z7;
                    str5 = productDetailsZza.f503i;
                    z10 = z9;
                    break;
                    if (!TextUtils.isEmpty(str5)) {
                        arrayList5.add(str5);
                    }
                    if (i4 > 0) {
                        arrayList.add(((BillingFlowParams.ProductDetailsParams) list2.get(i4)).zza().getProductId());
                        arrayList2.add(((BillingFlowParams.ProductDetailsParams) list2.get(i4)).zza().getProductType());
                    }
                    i4++;
                    z7 = z10;
                }
                z8 = z7;
                bundleZzf.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                if (!arrayList6.isEmpty()) {
                    bundleZzf.putIntegerArrayList("autoPayBalanceThresholdList", arrayList6);
                }
                if (!arrayList3.isEmpty()) {
                    bundleZzf.putStringArrayList("skuDetailsTokens", arrayList3);
                }
                if (!arrayList5.isEmpty()) {
                    bundleZzf.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                }
                z11 = z8;
                if (!arrayList.isEmpty()) {
                    bundleZzf.putStringArrayList("additionalSkus", arrayList);
                    bundleZzf.putStringArrayList("additionalSkuTypes", arrayList2);
                    z11 = z8;
                }
            }
            if (!bundleZzf.containsKey("SKU_OFFER_ID_TOKEN_LIST")) {
            }
            if (skuDetails2 != null) {
                if (productDetailsParams != null) {
                }
                z12 = false;
            } else {
                if (productDetailsParams != null) {
                }
                z12 = false;
            }
            if (TextUtils.isEmpty(str4)) {
                str6 = str4;
                bundleZzf.putString("accountName", str6);
            } else {
                str6 = str4;
            }
            intent = activity.getIntent();
            if (intent == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra3 = intent.getStringExtra("PROXY_PACKAGE");
                bundleZzf.putString("proxyPackage", stringExtra3);
                bundleZzf.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra3, 0).versionName);
            }
            if (!this.u) {
                if (!this.s) {
                    if (this.p) {
                        i5 = 9;
                    } else {
                        i5 = 6;
                    }
                } else if (this.p) {
                    i5 = 9;
                } else {
                    i5 = 6;
                }
            } else if (!this.s) {
                if (this.p) {
                    i5 = 9;
                } else {
                    i5 = 6;
                }
            } else if (this.p) {
                i5 = 9;
            } else {
                i5 = 6;
            }
            str2 = str6;
            final Bundle bundle4 = bundleZzf;
            final int i112 = i5;
            final String str15 = str;
            futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    com.google.android.gms.internal.play_billing.zzap zzapVar;
                    a aVar = this.zza;
                    int i20 = i112;
                    String str16 = str7;
                    String str17 = str15;
                    Bundle bundle5 = bundle4;
                    aVar.getClass();
                    try {
                        synchronized (aVar.a) {
                            zzapVar = aVar.f507i;
                        }
                        return zzapVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(k.j, zzjd.SERVICE_RESET_TO_NULL) : zzapVar.zzg(i20, aVar.g.getPackageName(), str16, str17, null, bundle5);
                    } catch (DeadObjectException e16) {
                        return com.google.android.gms.internal.play_billing.zzc.zze(k.j, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e16));
                    } catch (Exception e17) {
                        return com.google.android.gms.internal.play_billing.zzc.zze(k.f508h, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e17));
                    }
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, a());
            r4 = str15;
            r6 = bundle4;
            z4 = z11;
        } else {
            z4 = z3;
            final String str16 = str;
            str2 = null;
            futureB = b(new Callable() { // from class: com.android.billingclient.api.zzag
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    com.google.android.gms.internal.play_billing.zzap zzapVar;
                    a aVar = this.zza;
                    String str17 = str7;
                    String str18 = str16;
                    aVar.getClass();
                    try {
                        synchronized (aVar.a) {
                            zzapVar = aVar.f507i;
                        }
                        return zzapVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(k.j, zzjd.SERVICE_RESET_TO_NULL) : zzapVar.zzf(3, aVar.g.getPackageName(), str17, str18, null);
                    } catch (DeadObjectException e16) {
                        return com.google.android.gms.internal.play_billing.zzc.zze(k.j, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e16));
                    } catch (Exception e17) {
                        return com.google.android.gms.internal.play_billing.zzc.zze(k.f508h, zzjd.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e17));
                    }
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, this.e, a());
            r4 = str16;
            r6 = z3;
        }
        if (futureB == null) {
            zzjd zzjdVar110 = zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC;
            BillingResult billingResult110 = k.c;
            z5 = z4;
            j = j2;
            O(zzjdVar110, billingResult110, j, z5);
            Q(billingResult110);
            return billingResult110;
        }
        z6 = z4;
        bundle = (Bundle) futureB.get(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
        iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient");
        if (iZzb != 0) {
            Intent intent3 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent3.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
            intent3.putExtra("billingClientTransactionId", j2);
            intent3.putExtra("wasServiceAutoReconnected", z6);
            activity.startActivity(intent3);
            return k.f509i;
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to buy item, Error response code: " + iZzb);
        BillingResult billingResultA5 = k.a(iZzb, strZzk);
        if (bundle != null) {
            zzjdVarZzb = zzjd.REASON_UNSPECIFIED;
        } else if (obj instanceof Integer) {
            zzjdVarZzb = zzjd.zzb(((Integer) obj).intValue());
        } else {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
            zzjdVarZzb = zzjd.REASON_UNSPECIFIED;
        }
        if (zzjdVarZzb == zzjd.REASON_UNSPECIFIED) {
            zzjdVarZzb = zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
        }
        zzjd zzjdVar111 = zzjdVarZzb;
        if (bundle == null) {
            string = str2;
        } else {
            string = bundle.getString("ADDITIONAL_LOG_DETAILS");
        }
        P(zzjdVar111, billingResultA5, string, j2, z6 ? 1 : 0);
        Q(billingResultA5);
        return billingResultA5;
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
        zzjd zzjdVar112 = zzjd.LAUNCH_BILLING_FLOW_EXCEPTION;
        BillingResult billingResult111 = k.j;
        P(zzjdVar112, billingResult111, zzcy.zza(e), r5, r7);
        Q(billingResult111);
        return billingResult111;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void launchExternalLink(final Activity activity, final LaunchExternalLinkParams launchExternalLinkParams, final LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        if (activity == null) {
            zg0.p("Please provide a valid activity.");
            return;
        }
        try {
            e(new Callable() { // from class: com.android.billingclient.api.zzas
                @Override // java.util.concurrent.Callable
                public final Object call() throws RemoteException {
                    com.google.android.gms.internal.play_billing.zzap zzapVar;
                    a aVar = this.zza;
                    LaunchExternalLinkResponseListener launchExternalLinkResponseListener2 = launchExternalLinkResponseListener;
                    LaunchExternalLinkParams launchExternalLinkParams2 = launchExternalLinkParams;
                    Activity activity2 = activity;
                    try {
                        if (!aVar.G()) {
                            aVar.p(launchExternalLinkResponseListener2, k.j, zzjd.SERVICE_CONNECTION_NOT_READY, null);
                            return null;
                        }
                        if (!aVar.D) {
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support launch external link.");
                            aVar.p(launchExternalLinkResponseListener2, k.G, zzjd.LAUNCH_EXTERNAL_LINK_NOT_SUPPORTED, null);
                            return null;
                        }
                        synchronized (aVar.a) {
                            zzapVar = aVar.f507i;
                        }
                        if (zzapVar == null) {
                            aVar.p(launchExternalLinkResponseListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                            return null;
                        }
                        String packageName = aVar.g.getPackageName();
                        String str = aVar.c;
                        String str2 = aVar.d;
                        long jLongValue = aVar.J.longValue();
                        int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
                        Bundle bundle = new Bundle();
                        com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                        zzhu zzhuVarZza = zzhx.zza();
                        zzio zzioVarZza = zziq.zza();
                        zzioVarZza.zza(launchExternalLinkParams2.getLinkUri().toString());
                        zzhuVarZza.zza("externalOfferUri", (zziq) zzioVarZza.zzi());
                        zzio zzioVarZza2 = zziq.zza();
                        zzioVarZza2.zza(String.valueOf(launchExternalLinkParams2.getLaunchMode()));
                        zzhuVarZza.zza("externalOfferLaunchMode", (zziq) zzioVarZza2.zzi());
                        zzio zzioVarZza3 = zziq.zza();
                        zzioVarZza3.zza(String.valueOf(launchExternalLinkParams2.getLinkType()));
                        zzhuVarZza.zza("externalOfferLinkType", (zziq) zzioVarZza3.zzi());
                        zzio zzioVarZza4 = zziq.zza();
                        zzioVarZza4.zza(String.valueOf(launchExternalLinkParams2.getBillingProgram()));
                        zzhuVarZza.zza("externalOfferBillingProgram", (zziq) zzioVarZza4.zzi());
                        bundle.putByteArray("REQUEST_PARAMS", ((zzhx) zzhuVarZza.zzi()).zzQ());
                        zzapVar.zzp(27, packageName, bundle, new g(aVar, new WeakReference(activity2), launchExternalLinkResponseListener2));
                        return null;
                    } catch (RuntimeException e) {
                        aVar.p(launchExternalLinkResponseListener2, k.f508h, zzjd.SERVICE_CALL_EXCEPTION, e);
                        return null;
                    }
                }
            }, new Runnable() { // from class: com.android.billingclient.api.zzat
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.p(launchExternalLinkResponseListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, s());
        } catch (Exception e) {
            p(launchExternalLinkResponseListener, v(), zzjd.SERVICE_CALL_EXCEPTION, e);
        }
    }

    public final void m(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 23, billingResult, zzcy.zza(exc));
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
    }

    public final void n(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 25, billingResult, zzcy.zza(exc));
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(billingResult);
    }

    public final void o(BillingConfigResponseListener billingConfigResponseListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "getBillingConfig got an exception.", exc);
        N(zzjdVar, 13, billingResult, zzcy.zza(exc));
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public final void p(LaunchExternalLinkResponseListener launchExternalLinkResponseListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 37, billingResult, zzcy.zza(exc));
        launchExternalLinkResponseListener.onLaunchExternalLinkResponse(billingResult);
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzbf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                b17 b17Var;
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                int i2;
                int i3;
                a aVar = this.zza;
                ProductDetailsResponseListener productDetailsResponseListener2 = productDetailsResponseListener;
                QueryProductDetailsParams queryProductDetailsParams2 = queryProductDetailsParams;
                Exception exc = null;
                if (!aVar.G()) {
                    zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
                    BillingResult billingResult = k.j;
                    aVar.L(7, billingResult, zzjdVar);
                    productDetailsResponseListener2.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(zzbw.zzk(), zzbw.zzk()));
                    return null;
                }
                if (!aVar.u) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Querying product details is not supported.");
                    zzjd zzjdVar2 = zzjd.PRODUCT_DETAILS_NOT_SUPPORTED;
                    BillingResult billingResult2 = k.r;
                    aVar.L(7, billingResult2, zzjdVar2);
                    productDetailsResponseListener2.onProductDetailsResponse(billingResult2, new QueryProductDetailsResult(zzbw.zzk(), zzbw.zzk()));
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String strZzb = queryProductDetailsParams2.zzb();
                zzbw zzbwVarZza = queryProductDetailsParams2.zza();
                int size = zzbwVarZza.size();
                int i4 = 0;
                while (i4 < size) {
                    int i5 = i4 + 20;
                    ArrayList arrayList3 = new ArrayList(zzbwVarZza.subList(i4, i5 > size ? size : i5));
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        arrayList4.add(((QueryProductDetailsParams.Product) arrayList3.get(i6)).zza());
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
                    String str = aVar.c;
                    bundle.putString("playBillingLibraryVersion", str);
                    try {
                        synchronized (aVar.a) {
                            zzapVar = aVar.f507i;
                        }
                        if (zzapVar == null) {
                            b17Var = aVar.t(k.j, zzjd.SERVICE_RESET_TO_NULL, "Service has been reset to null.", exc);
                        } else {
                            boolean z = aVar.w && aVar.E.a;
                            aVar.c();
                            aVar.c();
                            aVar.c();
                            aVar.c();
                            Bundle bundleZzj = zzapVar.zzj(true != aVar.x ? 17 : 20, aVar.g.getPackageName(), strZzb, bundle, com.google.android.gms.internal.play_billing.zzc.zzg(str, aVar.d, arrayList3, null, null, com.google.android.gms.internal.play_billing.zza.zza(z, true, true, true, false, true), aVar.J.longValue()));
                            if (bundleZzj == null) {
                                b17Var = aVar.t(k.A, zzjd.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                            } else if (bundleZzj.containsKey("DETAILS_LIST")) {
                                ArrayList<String> stringArrayList = bundleZzj.getStringArrayList("DETAILS_LIST");
                                if (stringArrayList == null) {
                                    b17Var = aVar.t(k.A, zzjd.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    int size3 = stringArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size3) {
                                        try {
                                            ProductDetails productDetails = new ProductDetails(stringArrayList.get(i7));
                                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Got product details: ".concat(productDetails.toString()));
                                            arrayList5.add(productDetails);
                                            i7++;
                                            zzbwVarZza = zzbwVarZza;
                                        } catch (JSONException e) {
                                            b17Var = aVar.t(k.a(6, "Error trying to decode SkuDetails."), zzjd.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                                        }
                                    }
                                    zzbw zzbwVar = zzbwVarZza;
                                    ArrayList<String> stringArrayList2 = bundleZzj.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                    new ArrayList();
                                    try {
                                        ArrayList arrayList6 = new ArrayList();
                                        if (stringArrayList2 != null) {
                                            int size4 = stringArrayList2.size();
                                            int i8 = 0;
                                            while (i8 < size4) {
                                                String str2 = stringArrayList2.get(i8);
                                                i8++;
                                                UnfetchedProduct unfetchedProduct = new UnfetchedProduct(str2);
                                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Got unfetchedProduct: ".concat(unfetchedProduct.toString()));
                                                arrayList6.add(unfetchedProduct);
                                            }
                                        } else {
                                            int size5 = arrayList3.size();
                                            int i9 = 0;
                                            while (i9 < size5) {
                                                Object obj = arrayList3.get(i9);
                                                int i10 = i9 + 1;
                                                QueryProductDetailsParams.Product product = (QueryProductDetailsParams.Product) obj;
                                                int size6 = arrayList5.size();
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size6) {
                                                        i2 = size5;
                                                        i3 = i10;
                                                        arrayList6.add(new UnfetchedProduct(new JSONObject().put(InAppPurchaseMetaData.KEY_PRODUCT_ID, product.zza()).put("type", product.zzb()).put("statusCode", 0).toString()));
                                                        break;
                                                    }
                                                    Object obj2 = arrayList5.get(i11);
                                                    i11++;
                                                    ProductDetails productDetails2 = (ProductDetails) obj2;
                                                    i2 = size5;
                                                    i3 = i10;
                                                    if (product.zza().equals(productDetails2.getProductId()) && product.zzb().equals(productDetails2.getProductType())) {
                                                        break;
                                                    }
                                                    size5 = i2;
                                                    i10 = i3;
                                                }
                                                size5 = i2;
                                                i9 = i3;
                                            }
                                        }
                                        arrayList.addAll(arrayList5);
                                        arrayList2.addAll(arrayList6);
                                        i4 = i5;
                                        zzbwVarZza = zzbwVar;
                                        exc = null;
                                    } catch (JSONException e2) {
                                        b17Var = aVar.t(k.a(6, "Error trying to decode SkuDetails."), zzjd.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                                    }
                                }
                            } else {
                                int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundleZzj, "BillingClient");
                                String strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundleZzj, "BillingClient");
                                b17Var = iZzb != 0 ? aVar.t(k.a(iZzb, strZzk), zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY, dv9.h("getSkuDetails() failed for queryProductDetailsAsync. Response code: ", iZzb), null) : aVar.t(k.a(6, strZzk), zzjd.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                            }
                        }
                    } catch (DeadObjectException e3) {
                        b17Var = aVar.t(k.j, zzjd.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e3);
                    } catch (Exception e4) {
                        b17Var = aVar.t(k.f508h, zzjd.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e4);
                    }
                    productDetailsResponseListener2.onProductDetailsResponse(k.a(b17Var.b, (String) b17Var.e), new QueryProductDetailsResult((ArrayList) b17Var.c, (ArrayList) b17Var.d));
                    return null;
                }
                b17Var = new b17(0, "", arrayList, arrayList2);
                productDetailsResponseListener2.onProductDetailsResponse(k.a(b17Var.b, (String) b17Var.e), new QueryProductDetailsResult((ArrayList) b17Var.c, (ArrayList) b17Var.d));
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ProductDetailsResponseListener productDetailsResponseListener2 = productDetailsResponseListener;
                zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                BillingResult billingResult = k.k;
                aVar.L(7, billingResult, zzjdVar);
                productDetailsResponseListener2.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(zzbw.zzk(), zzbw.zzk()));
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(7, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            productDetailsResponseListener.onProductDetailsResponse(billingResultV, new QueryProductDetailsResult(zzbw.zzk(), zzbw.zzk()));
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, final PurchasesResponseListener purchasesResponseListener) {
        if (b(new ubc(this, purchasesResponseListener, queryPurchasesParams.zza(), queryPurchasesParams.getIncludeSuspendedSubscriptions()), 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbj
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                PurchasesResponseListener purchasesResponseListener2 = purchasesResponseListener;
                zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                BillingResult billingResult = k.k;
                aVar.L(9, billingResult, zzjdVar);
                purchasesResponseListener2.onQueryPurchasesResponse(billingResult, zzbw.zzk());
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(9, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            purchasesResponseListener.onQueryPurchasesResponse(billingResultV, zzbw.zzk());
        }
    }

    public final Handler s() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showAlternativeBillingOnlyInformationDialog(final Activity activity, final AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        if (activity == null) {
            zg0.p("Please provide a valid activity.");
            return null;
        }
        if (!F()) {
            zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = k.j;
            L(16, billingResult, zzjdVar);
            return billingResult;
        }
        if (!this.y) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            zzjd zzjdVar2 = zzjd.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED;
            BillingResult billingResult2 = k.C;
            L(16, billingResult2, zzjdVar2);
            return billingResult2;
        }
        Handler handler = this.e;
        final zzbo zzboVar = new zzbo(this, handler, alternativeBillingOnlyInformationDialogListener);
        if (b(new Callable() { // from class: com.android.billingclient.api.zzah
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener2 = alternativeBillingOnlyInformationDialogListener;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = zzboVar;
                aVar.getClass();
                try {
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.x(alternativeBillingOnlyInformationDialogListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    zzapVar.zzn(21, aVar.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(aVar.c, aVar.d, aVar.J.longValue()), new d(new WeakReference(activity2), resultReceiver));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.x(alternativeBillingOnlyInformationDialogListener2, k.j, zzjd.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.x(alternativeBillingOnlyInformationDialogListener2, k.f508h, zzjd.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzai
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.x(alternativeBillingOnlyInformationDialogListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, a()) != null) {
            return k.f509i;
        }
        BillingResult billingResultV = v();
        L(16, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
        return billingResultV;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showExternalOfferInformationDialog(final Activity activity, final ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        if (activity == null) {
            zg0.p("Please provide a valid activity.");
            return null;
        }
        if (!F()) {
            zzjd zzjdVar = zzjd.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = k.j;
            L(25, billingResult, zzjdVar);
            return billingResult;
        }
        if (!this.z) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current Play Store version doesn't support external offer.");
            zzjd zzjdVar2 = zzjd.EXTERNAL_OFFER_NOT_SUPPORTED;
            BillingResult billingResult2 = k.t;
            L(25, billingResult2, zzjdVar2);
            return billingResult2;
        }
        Handler handler = this.e;
        final zzbp zzbpVar = new zzbp(this, handler, externalOfferInformationDialogListener);
        if (b(new Callable() { // from class: com.android.billingclient.api.zzbc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                ExternalOfferInformationDialogListener externalOfferInformationDialogListener2 = externalOfferInformationDialogListener;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = zzbpVar;
                aVar.getClass();
                try {
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.n(externalOfferInformationDialogListener2, k.j, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    zzapVar.zzp(22, aVar.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(aVar.c, aVar.d, aVar.J.longValue()), new f(new WeakReference(activity2), resultReceiver));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.n(externalOfferInformationDialogListener2, k.j, zzjd.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.n(externalOfferInformationDialogListener2, k.f508h, zzjd.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbd
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.n(externalOfferInformationDialogListener, k.k, zzjd.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, a()) != null) {
            return k.f509i;
        }
        BillingResult billingResultV = v();
        L(25, billingResultV, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC);
        return billingResultV;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showInAppMessages(final Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener) {
        if (!F()) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Service disconnected.");
            return k.j;
        }
        if (!this.q) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support showing in-app messages.");
            return k.s;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        bundle.putBinder("KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.c);
        String str = this.d;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.a);
        Handler handler = this.e;
        final zzbn zzbnVar = new zzbn(this, handler, inAppMessageResponseListener);
        b(new Callable() { // from class: com.android.billingclient.api.zzbh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.zzap zzapVar;
                a aVar = this.zza;
                Bundle bundle2 = bundle;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = zzbnVar;
                aVar.getClass();
                try {
                    synchronized (aVar.a) {
                        zzapVar = aVar.f507i;
                    }
                    if (zzapVar == null) {
                        aVar.y(-1, zzjd.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    zzapVar.zzs(12, aVar.g.getPackageName(), bundle2, new h(new WeakReference(activity2), resultReceiver));
                    return null;
                } catch (DeadObjectException e) {
                    aVar.y(-1, zzjd.SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    aVar.y(6, zzjd.SERVICE_CALL_EXCEPTION, e2);
                    return null;
                }
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, null, handler, a());
        return k.f509i;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        D(billingClientStateListener, 0);
    }

    public final b17 t(BillingResult billingResult, zzjd zzjdVar, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str, exc);
        N(zzjdVar, 7, billingResult, zzcy.zza(exc));
        return new b17(billingResult.getResponseCode(), billingResult.getDebugMessage(), new ArrayList(), new ArrayList());
    }

    public final BillingResult u(int i2) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service connection is valid. No need to re-initialize.");
        zziy zziyVarZza = zzja.zza();
        zziyVarZza.zze(6);
        zzks zzksVarZza = zzku.zza();
        zzksVarZza.zze(true);
        zzksVarZza.zza(i2 > 0);
        zzksVarZza.zzb(i2);
        zziyVarZza.zzd(zzksVarZza);
        A((zzja) zziyVarZza.zzi());
        return k.f509i;
    }

    public final BillingResult v() {
        int i2 = 0;
        int[] iArr = {0, 3};
        synchronized (this.a) {
            while (true) {
                if (i2 >= 2) {
                    return k.f508h;
                }
                if (this.b == iArr[i2]) {
                    return k.j;
                }
                i2++;
            }
        }
    }

    public final zzdc w(final int i2) {
        if (this.F && !H()) {
            return com.google.android.gms.internal.play_billing.zzu.zza(new com.google.android.gms.internal.play_billing.zzr() { // from class: com.android.billingclient.api.zzad
                @Override // com.google.android.gms.internal.play_billing.zzr
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    a aVar = this.zza;
                    aVar.D(new xbc(aVar, zzpVar), i2);
                    return "reconnectIfNeeded";
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Already connected or not opted into auto reconnection.");
        return com.google.android.gms.internal.play_billing.zzcx.zza(k.f509i);
    }

    public final void x(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, BillingResult billingResult, zzjd zzjdVar, Exception exc) {
        N(zzjdVar, 16, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyInformationDialogListener.onAlternativeBillingOnlyInformationDialogResponse(billingResult);
    }

    public final void y(int i2, zzjd zzjdVar, Exception exc) {
        zziw zziwVar;
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "showInAppMessages error.", exc);
        String strZza = zzcy.zza(exc);
        try {
            zzjb zzjbVarZza = zzjf.zza();
            zzjbVarZza.zzp(i2);
            if (zzjdVar != null) {
                zzjbVarZza.zze(zzjdVar);
            }
            if (strZza != null) {
                zzjbVarZza.zza(strZza);
            }
            zziu zziuVarZza = zziw.zza();
            zziuVarZza.zzb(zzjbVarZza);
            zziuVarZza.zzp(30);
            zziwVar = (zziw) zziuVarZza.zzi();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", th);
            zziwVar = null;
        }
        this.f506h.a(zziwVar);
    }

    public final void z(zziw zziwVar) {
        try {
            this.f506h.b(zziwVar, this.m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public a(Context context, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = com.google.android.gms.internal.play_billing.zzbd.zza();
        this.c = ot0.a;
        String strD = d();
        this.d = strD;
        this.g = context.getApplicationContext();
        zzjp zzjpVarZza = zzjr.zza();
        zzjpVarZza.zzx(ot0.a);
        if (strD != null) {
            zzjpVarZza.zzy(strD);
        }
        zzjpVarZza.zzq(this.g.getPackageName());
        zzjpVarZza.zzd(jNextLong);
        zzjpVarZza.zzw(builder.k);
        zzjpVarZza.zza(Build.VERSION.SDK_INT);
        zzjpVarZza.zzp(846465066L);
        I(zzjpVarZza, context);
        try {
            zzjpVarZza.zzb(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.f506h = new y8c(this.g, (zzjr) zzjpVarZza.zzi());
        this.g.getPackageName();
        this.F = builder.k;
    }

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = com.google.android.gms.internal.play_billing.zzbd.zza();
        this.c = ot0.a;
        String strD = d();
        this.d = strD;
        this.g = context.getApplicationContext();
        zzjp zzjpVarZza = zzjr.zza();
        zzjpVarZza.zzx(ot0.a);
        if (strD != null) {
            zzjpVarZza.zzy(strD);
        }
        zzjpVarZza.zzq(this.g.getPackageName());
        zzjpVarZza.zzd(jNextLong);
        zzjpVarZza.zzw(builder.k);
        zzjpVarZza.zza(Build.VERSION.SDK_INT);
        zzjpVarZza.zzp(846465066L);
        I(zzjpVarZza, context);
        try {
            zzjpVarZza.zzb(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.f506h = new y8c(this.g, (zzjr) zzjpVarZza.zzi());
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new yh2(this.g, (PurchasesUpdatedListener) null, (UserChoiceBillingListener) null, (DeveloperProvidedBillingListener) null, this.f506h);
        this.E = pendingPurchasesParams;
        this.g.getPackageName();
        this.F = builder.k;
    }

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = com.google.android.gms.internal.play_billing.zzbd.zza();
        this.c = ot0.a;
        String strD = d();
        this.d = strD;
        this.g = context.getApplicationContext();
        zzjp zzjpVarZza = zzjr.zza();
        zzjpVarZza.zzx(ot0.a);
        if (strD != null) {
            zzjpVarZza.zzy(strD);
        }
        zzjpVarZza.zzq(this.g.getPackageName());
        zzjpVarZza.zzd(jNextLong);
        zzjpVarZza.zzw(builder.k);
        zzjpVarZza.zza(Build.VERSION.SDK_INT);
        zzjpVarZza.zzp(846465066L);
        I(zzjpVarZza, context);
        try {
            zzjpVarZza.zzb(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.f506h = new y8c(this.g, (zzjr) zzjpVarZza.zzi());
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new yh2(this.g, purchasesUpdatedListener, (UserChoiceBillingListener) null, (DeveloperProvidedBillingListener) null, this.f506h);
        this.E = pendingPurchasesParams;
        this.G = false;
        this.g.getPackageName();
        this.F = builder.k;
    }
}
