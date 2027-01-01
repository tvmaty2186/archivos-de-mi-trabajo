package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.cloudmessaging.zze;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.tiktok.util.TTConst;
import java.lang.ref.SoftReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class xdc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xdc(CloudMessagingReceiver cloudMessagingReceiver, Intent intent, Context context, boolean z, BroadcastReceiver.PendingResult pendingResult) {
        this.a = 0;
        this.c = cloudMessagingReceiver;
        this.d = intent;
        this.e = context;
        this.b = z;
        this.f = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executorUnconfigurableExecutorService;
        int iC;
        bfc bfcVar;
        Bundle bundleR;
        Bundle bundleR2;
        switch (this.a) {
            case 0:
                CloudMessagingReceiver cloudMessagingReceiver = (CloudMessagingReceiver) this.c;
                Intent intent = (Intent) this.d;
                Context context = (Context) this.e;
                boolean z = this.b;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f;
                try {
                    Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
                    Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent2 == null) {
                        if (intent.getExtras() == null) {
                            iC = 500;
                        } else {
                            CloudMessage cloudMessage = new CloudMessage(intent);
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            synchronized (CloudMessagingReceiver.class) {
                                try {
                                    SoftReference softReference = CloudMessagingReceiver.b;
                                    executorUnconfigurableExecutorService = softReference != null ? (Executor) softReference.get() : null;
                                    if (executorUnconfigurableExecutorService == null) {
                                        zze.zza();
                                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("pscm-ack-executor"));
                                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                                        executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                        CloudMessagingReceiver.b = new SoftReference(executorUnconfigurableExecutorService);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                                break;
                            }
                            executorUnconfigurableExecutorService.execute(new ky0(context, 17, cloudMessage, countDownLatch));
                            int iA = cloudMessagingReceiver.a(context, cloudMessage);
                            try {
                                countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                            } catch (InterruptedException e) {
                                "Message ack failed: ".concat(e.toString());
                            }
                            iC = iA;
                        }
                        break;
                    } else {
                        iC = cloudMessagingReceiver.c(context, intent2);
                    }
                    if (z && pendingResult != null) {
                        pendingResult.setResultCode(iC);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th2;
                }
            case 1:
                xfc xfcVarN = ((AppMeasurementDynamiteService) this.f).a.n();
                zzdq zzdqVar = (zzdq) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                boolean z2 = this.b;
                xfcVarN.I();
                xfcVarN.N();
                xfcVarN.S(new bgc(xfcVarN, str, str2, xfcVarN.a0(false), z2, zzdqVar));
                return;
            case 2:
                xfc xfcVarN2 = ((oec) ((bfc) this.f).b).n();
                AtomicReference atomicReference = (AtomicReference) this.c;
                String str3 = (String) this.d;
                String str4 = (String) this.e;
                boolean z3 = this.b;
                xfcVarN2.I();
                xfcVarN2.N();
                xfcVarN2.S(new bgc(xfcVarN2, atomicReference, str3, str4, xfcVarN2.a0(false), z3));
                return;
            default:
                mfc mfcVar = (mfc) this.f;
                boolean z4 = this.b;
                Uri uri = (Uri) this.c;
                String str5 = (String) this.d;
                String str6 = (String) this.e;
                bfc bfcVar2 = mfcVar.a;
                oec oecVar = (oec) bfcVar2.b;
                bfcVar2.I();
                try {
                    hhc hhcVarH = bfcVar2.H();
                    cfc cfcVar = bfcVar2.s;
                    if (TextUtils.isEmpty(str6)) {
                        bundleR = null;
                    } else if (str6.contains("gclid") || str6.contains("gbraid") || str6.contains("utm_campaign") || str6.contains("utm_source") || str6.contains("utm_medium") || str6.contains("utm_id") || str6.contains("dclid") || str6.contains("srsltid") || str6.contains("sfmc_id")) {
                        bundleR = hhcVarH.R(Uri.parse("https://google.com/search?".concat(str6)));
                        if (bundleR != null) {
                            bundleR.putString("_cis", "referrer");
                        }
                    } else {
                        hhcVarH.zzj().n.a("Activity created with data 'referrer' without required params");
                        bundleR = null;
                    }
                    if (z4 && (bundleR2 = bfcVar2.H().R(uri)) != null) {
                        bundleR2.putString("_cis", "intent");
                        if (!bundleR2.containsKey("gclid") && bundleR != null && bundleR.containsKey("gclid")) {
                            bundleR2.putString("_cer", "gclid=" + bundleR.getString("gclid"));
                        }
                        bfcVar2.l0(bundleR2, str5, "_cmp");
                        cfcVar.a(str5, bundleR2);
                    }
                    if (TextUtils.isEmpty(str6)) {
                        return;
                    }
                    bfcVar2.zzj().n.b("Activity created with referrer", str6);
                    if (oecVar.g.R(null, vbc.A0)) {
                        if (bundleR != null) {
                            bfcVar2.l0(bundleR, str5, "_cmp");
                            cfcVar.a(str5, bundleR);
                        } else {
                            bfcVar2.zzj().n.b("Referrer does not contain valid parameters", str6);
                        }
                        try {
                            bfcVar2.X(TTConst.TRACK_TYPE_AUTO, "_ldl", null, true, oecVar.n.currentTimeMillis());
                            return;
                        } catch (RuntimeException e2) {
                            e = e2;
                            bfcVar = bfcVar2;
                        }
                    } else {
                        bfcVar = bfcVar2;
                        try {
                            if (!str6.contains("gclid") || (!str6.contains("utm_campaign") && !str6.contains("utm_source") && !str6.contains("utm_medium") && !str6.contains("utm_term") && !str6.contains("utm_content"))) {
                                bfcVar.zzj().n.a("Activity created with data 'referrer' without required params");
                                return;
                            }
                            if (TextUtils.isEmpty(str6)) {
                                return;
                            }
                            bfcVar.X(TTConst.TRACK_TYPE_AUTO, "_ldl", str6, true, oecVar.n.currentTimeMillis());
                            return;
                        } catch (RuntimeException e3) {
                            e = e3;
                        }
                    }
                } catch (RuntimeException e4) {
                    e = e4;
                    bfcVar = bfcVar2;
                }
                bfcVar.zzj().g.b("Throwable caught in handleReferrerForOnActivityCreated", e);
                return;
        }
    }

    public /* synthetic */ xdc(Object obj, Object obj2, String str, String str2, boolean z, int i2) {
        this.a = i2;
        this.c = obj2;
        this.d = str;
        this.e = str2;
        this.b = z;
        this.f = obj;
    }

    public xdc(mfc mfcVar, boolean z, Uri uri, String str, String str2) {
        this.a = 3;
        this.b = z;
        this.c = uri;
        this.d = str;
        this.e = str2;
        this.f = mfcVar;
    }
}
