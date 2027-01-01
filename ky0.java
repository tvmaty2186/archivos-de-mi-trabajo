package defpackage;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.alibaba.netspeed.network.Log;
import com.alibaba.netspeed.network.Policy;
import com.android.volley.VolleyError;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzad;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzbg;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzlu;
import com.google.android.gms.measurement.internal.zzlv;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzpm;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.hsdp.protocol.PrewarmRequest;
import com.iab.omid.library.appodeal.adsession.ErrorType;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.opensource.svgaplayer.SVGACache$Type;
import com.opensource.svgaplayer.c;
import com.opensource.svgaplayer.d;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.internal.q;
import io.bidmachine.internal.r;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ky0 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ ky0(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        int i2;
        Task taskB;
        CloudMessage cloudMessage = (CloudMessage) this.c;
        if (TextUtils.isEmpty(cloudMessage.getMessageId())) {
            taskB = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("google.message_id", cloudMessage.getMessageId());
            Integer numM = cloudMessage.m();
            if (numM != null) {
                bundle.putInt("google.product_id", numM.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            vhc vhcVarA = vhc.a(context);
            synchronized (vhcVarA) {
                i2 = vhcVarA.d;
                vhcVarA.d = i2 + 1;
            }
            taskB = vhcVarA.b(new nhc(i2, 2, bundle));
        }
        taskB.addOnCompleteListener(pcc.b, new z54((CountDownLatch) this.d));
    }

    private final void c() {
        zzgc.zzd zzdVar;
        boolean zZza;
        zzbg zzbgVar;
        pec pecVar = (pec) this.d;
        b bVar = pecVar.a;
        zzbl zzblVar = (zzbl) this.b;
        if ("_cmp".equals(zzblVar.zza) && (zzbgVar = zzblVar.zzb) != null && zzbgVar.zza() != 0) {
            String strR = zzblVar.zzb.r("_cis");
            if ("referrer broadcast".equals(strR) || "referrer API".equals(strR)) {
                bVar.zzj().m.b("Event has been filtered ", zzblVar.toString());
                zzblVar = new zzbl("_cmpx", zzblVar.zzb, zzblVar.zzc, zzblVar.zzd);
            }
        }
        zzp zzpVar = (zzp) this.c;
        cec cecVar = bVar.a;
        ghc ghcVar = bVar.g;
        b.w(cecVar);
        String str = zzpVar.zza;
        if (TextUtils.isEmpty(str) || (zzdVar = (zzgc.zzd) cecVar.f431i.get(str)) == null || zzdVar.zza() == 0) {
            pecVar.J(zzblVar, zzpVar);
            return;
        }
        bVar.zzj().o.b("EES config found for", zzpVar.zza);
        cec cecVar2 = bVar.a;
        b.w(cecVar2);
        String str2 = zzpVar.zza;
        zzb zzbVar = TextUtils.isEmpty(str2) ? null : (zzb) cecVar2.k.get(str2);
        if (zzbVar == null) {
            bVar.zzj().o.b("EES not loaded for", zzpVar.zza);
            pecVar.J(zzblVar, zzpVar);
            return;
        }
        try {
            b.w(ghcVar);
            HashMap mapC0 = ghc.c0(zzblVar.zzb.zzb(), true);
            String strL = c94.L(zzblVar.zza);
            if (strL == null) {
                strL = zzblVar.zza;
            }
            zZza = zzbVar.zza(new zzad(strL, zzblVar.zzd, mapC0));
        } catch (zzc unused) {
            bVar.zzj().g.c("EES error. appId, eventName", zzpVar.zzb, zzblVar.zza);
            zZza = false;
        }
        if (!zZza) {
            bVar.zzj().o.b("EES was not applied to event", zzblVar.zza);
            pecVar.J(zzblVar, zzpVar);
            return;
        }
        if (zzbVar.zzc()) {
            bVar.zzj().o.b("EES edited event", zzblVar.zza);
            b.w(ghcVar);
            pecVar.J(ghc.X(zzbVar.zza().zzb()), zzpVar);
        } else {
            pecVar.J(zzblVar, zzpVar);
        }
        if (zzbVar.zzb()) {
            for (zzad zzadVar : zzbVar.zza().zzc()) {
                bVar.zzj().o.b("EES logging created event", zzadVar.zzb());
                b.w(ghcVar);
                pecVar.J(ghc.X(zzadVar), zzpVar);
            }
        }
    }

    private final void d() {
        synchronized (((AtomicReference) this.b)) {
            try {
                try {
                    boolean zI = ((xfc) this.d).G().R().i(zzjj$zza.ANALYTICS_STORAGE);
                    xfc xfcVar = (xfc) this.d;
                    if (!zI) {
                        xfcVar.zzj().l.a("Analytics storage consent denied; will not get app instance id");
                        ((xfc) this.d).J().k0(null);
                        ((xfc) this.d).G().f4623i.k(null);
                        ((AtomicReference) this.b).set(null);
                        ((AtomicReference) this.b).notify();
                        return;
                    }
                    adc adcVar = xfcVar.e;
                    if (adcVar == null) {
                        xfcVar.zzj().g.a("Failed to get app instance id");
                        ((AtomicReference) this.b).notify();
                        return;
                    }
                    Preconditions.checkNotNull((zzp) this.c);
                    ((AtomicReference) this.b).set(adcVar.x((zzp) this.c));
                    String str = (String) ((AtomicReference) this.b).get();
                    if (str != null) {
                        ((xfc) this.d).J().k0(str);
                        ((xfc) this.d).G().f4623i.k(str);
                    }
                    ((xfc) this.d).Z();
                    ((AtomicReference) this.b).notify();
                } catch (RemoteException e) {
                    ((xfc) this.d).zzj().g.b("Failed to get app instance id", e);
                    ((AtomicReference) this.b).notify();
                }
            } catch (Throwable th) {
                ((AtomicReference) this.b).notify();
                throw th;
            }
        }
    }

    private final void e() {
        zzp zzpVar = (zzp) this.b;
        zzdq zzdqVar = (zzdq) this.c;
        xfc xfcVar = (xfc) this.d;
        try {
            try {
                if (!xfcVar.G().R().i(zzjj$zza.ANALYTICS_STORAGE)) {
                    xfcVar.zzj().l.a("Analytics storage consent denied; will not get app instance id");
                    xfcVar.J().k0(null);
                    xfcVar.G().f4623i.k(null);
                    xfcVar.H().i0(null, zzdqVar);
                    return;
                }
                adc adcVar = xfcVar.e;
                if (adcVar == null) {
                    xfcVar.zzj().g.a("Failed to get app instance id");
                    xfcVar.H().i0(null, zzdqVar);
                    return;
                }
                Preconditions.checkNotNull(zzpVar);
                String strX = adcVar.x(zzpVar);
                if (strX != null) {
                    xfcVar.J().k0(strX);
                    xfcVar.G().f4623i.k(strX);
                }
                xfcVar.Z();
                xfcVar.H().i0(strX, zzdqVar);
            } catch (RemoteException e) {
                xfcVar.zzj().g.b("Failed to get app instance id", e);
                xfcVar.H().i0(null, zzdqVar);
            }
        } catch (Throwable th) {
            xfcVar.H().i0(null, zzdqVar);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0335  */
    /* JADX WARN: Code duplicated, block: B:258:0x0688  */
    /* JADX WARN: Code duplicated, block: B:316:0x0727  */
    /* JADX WARN: Code duplicated, block: B:341:0x0683 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r1v14, types: [android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView, java.lang.Object, n60] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        cv8 cv8Var;
        cv8 cv8Var2;
        HttpURLConnection httpURLConnectionX;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        ?? OptJSONArray;
        AssetManager assets;
        InputStream inputStreamOpen;
        Cursor cursorQuery;
        fhc fhcVarC0;
        ?? r3 = 5;
        char c = 2;
        ?? r6 = 0;
        Object objCall = null;
        Cursor cursor = null;
        inputStream = null;
        inputStream = null;
        InputStream inputStream = null;
        boolean z2 = false;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((pz2) this.b).o.c((pz2) this.b, (EndCause) this.c, (Exception) this.d);
                return;
            case 1:
                ((pz2) this.b).o.g((pz2) this.b, (vr0) this.c, (ResumeFailedCause) this.d);
                return;
            case 2:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.d;
                Context context = (Context) this.c;
                Intent intent = (Intent) this.b;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    vy5 vy5VarC = vy5.c();
                    int i3 = ConstraintProxyUpdateReceiver.a;
                    vy5VarC.getClass();
                    ui7.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    ui7.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    ui7.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    ui7.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 3:
                ?? r1 = (AppCompatTextView) this.d;
                int[] iArr = (int[]) this.c;
                if (iArr == null) {
                    z = false;
                } else {
                    r6 = iArr.length != 0 ? iArr : 0;
                    if (r6 == 0) {
                        z = false;
                    } else if (Build.VERSION.SDK_INT >= 27) {
                        z = false;
                        gba.g(r1, r6, 0);
                    } else {
                        z = false;
                        if (r1 != 0) {
                            r1.setAutoSizeTextTypeUniformWithPresetSizes(r6, 0);
                        }
                    }
                }
                gf7.a(r1, new s5(r1, 16, r1, z));
                return;
            case 4:
                if (((jz0) this.b).e()) {
                    ((jz0) this.b).b("canceled-at-delivery");
                    return;
                }
                h20 h20Var = (h20) this.c;
                VolleyError volleyError = (VolleyError) h20Var.d;
                jz0 jz0Var = (jz0) this.b;
                if (volleyError == null) {
                    String str = (String) h20Var.b;
                    jz0Var.getClass();
                    synchronized (jz0Var.o) {
                        cv8Var2 = jz0Var.p;
                        break;
                    }
                    if (cv8Var2 != null) {
                        synchronized (cv8Var2) {
                            cv8Var2.a = true;
                            cv8Var2.b = str;
                            cv8Var2.notifyAll();
                        }
                    }
                } else {
                    synchronized (jz0Var.e) {
                        cv8Var = jz0Var.f;
                        break;
                    }
                    if (cv8Var != null) {
                        synchronized (cv8Var) {
                            cv8Var.c = volleyError;
                            cv8Var.notifyAll();
                        }
                    }
                }
                boolean z3 = ((h20) this.c).a;
                jz0 jz0Var2 = (jz0) this.b;
                if (z3) {
                    jz0Var2.a("intermediate-response");
                } else {
                    jz0Var2.b("done");
                }
                Runnable runnable = (Runnable) this.d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                ym4 ym4Var = (ym4) this.d;
                xm4 xm4Var = (xm4) this.b;
                ee6 ee6Var = (ee6) this.c;
                try {
                    try {
                        httpURLConnectionX = ym4Var.X(xm4Var.b.a.b, 5);
                        try {
                            xm4Var.g = ym4Var.o.now();
                            if (httpURLConnectionX != null) {
                                inputStream = httpURLConnectionX.getInputStream();
                                ee6Var.x(-1, inputStream);
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    break;
                                } catch (IOException unused) {
                                }
                            }
                            if (httpURLConnectionX == null) {
                                return;
                            }
                        } catch (IOException e) {
                            e = e;
                            ee6Var.v(e);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    break;
                                } catch (IOException unused2) {
                                }
                            }
                            if (httpURLConnectionX == null) {
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (0 != 0) {
                            try {
                                r6.close();
                                break;
                            } catch (IOException unused3) {
                            }
                        }
                        if (r3 != 0) {
                            throw th;
                        }
                        r3.disconnect();
                        throw th;
                    }
                    break;
                } catch (IOException e2) {
                    e = e2;
                    httpURLConnectionX = null;
                } catch (Throwable th2) {
                    th = th2;
                    r3 = 0;
                    if (0 != 0) {
                        r6.close();
                        break;
                    }
                    if (r3 != 0) {
                        throw th;
                    }
                    r3.disconnect();
                    throw th;
                }
                httpURLConnectionX.disconnect();
                return;
            case 6:
                a aVar = (a) this.c;
                if (aVar.p()) {
                    return;
                }
                aVar.e();
                ((View) this.d).setVisibility(0);
                return;
            case 7:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.b;
                CatalogBean catalogBean = (CatalogBean) this.c;
                Integer num = (Integer) this.d;
                num.getClass();
                PlayerContainerView2.w(playerContainerView2, catalogBean, num.intValue());
                return;
            case 8:
                String str2 = (String) this.b;
                Object obj = this.c;
                c7a c7aVar = (c7a) this.d;
                try {
                    JSONObject jSONObjectE = Policy.e();
                    if (jSONObjectE != null && (jSONObjectOptJSONObject = jSONObjectE.optJSONObject("policy")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("policy")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("destination")) != null) {
                        int i4 = 0;
                        while (i4 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i4);
                            if (com.alibaba.netspeed.network.a.b(jSONObject) && (OptJSONArray = jSONObject.optJSONArray("tags")) != 0 && OptJSONArray.length() != 0) {
                                for (?? r9 = z2; r9 < OptJSONArray.length(); r9++) {
                                    String strOptString = OptJSONArray.optString(r9);
                                    if (strOptString != null && strOptString.equalsIgnoreCase(str2)) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("ipaTag", str2);
                                        k28 k28Var = new k28(jSONObject);
                                        if (k28Var.k.size() <= 0) {
                                            break;
                                        }
                                        ?? r7 = k28Var.k;
                                        int size = r7.size();
                                        ?? r10 = z2;
                                        while (r10 < size) {
                                            Object obj2 = r7.get(r10);
                                            r10++;
                                            m28 m28Var = (m28) obj2;
                                            ?? r12 = m28Var.l;
                                            int size2 = r12.size();
                                            ?? r14 = z2;
                                            while (r14 < size2) {
                                                int i5 = r14 + 1;
                                                ?? r17 = r12;
                                                JSONArray jSONArray = jSONArrayOptJSONArray;
                                                int i6 = size2;
                                                m28 m28Var2 = m28Var;
                                                JSONObject jSONObject3 = jSONObject2;
                                                Policy.c(m28Var.a, (String) r12.get(r14), null, m28Var.c, m28Var.b, m28Var.f, m28Var.g, m28Var.f3613h, m28Var.f3614i, false, null, jSONObject3, new rl7(c7aVar, 2, str2, obj));
                                                m28Var = m28Var2;
                                                r12 = r17;
                                                size2 = i6;
                                                jSONObject2 = jSONObject3;
                                                r14 = i5;
                                                c = 2;
                                                z2 = false;
                                                jSONArrayOptJSONArray = jSONArray;
                                            }
                                        }
                                        break;
                                    }
                                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                    c = c;
                                    z2 = false;
                                }
                            }
                            i4++;
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            c = c;
                            z2 = false;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.b("ns-policy", "detectWithTag" + th3.getMessage());
                    th3.printStackTrace();
                    return;
                }
            case 9:
                xt8 xt8Var = (xt8) this.d;
                xt8Var.b((b70) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) xt8Var.f4590i.c).set(0);
                double dMin = Math.min(3600000.0d, Math.pow(xt8Var.b, xt8Var.a()) * (60000.0d / xt8Var.a));
                String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d));
                try {
                    Thread.sleep((long) dMin);
                    return;
                } catch (InterruptedException unused4) {
                    return;
                }
            case 10:
                try {
                    objCall = ((cv3) this.b).call();
                    break;
                } catch (Exception unused5) {
                }
                ((Handler) this.d).post(new s5((dv3) this.c, 23, objCall, z2));
                return;
            case 11:
                fo4 fo4Var = (fo4) this.d;
                c cVar = (c) this.b;
                String str3 = (String) this.c;
                try {
                    Context context2 = cVar.a;
                    if (context2 == null || (assets = context2.getAssets()) == null || (inputStreamOpen = assets.open(str3)) == null) {
                        return;
                    }
                    SVGACache$Type sVGACache$Type = q29.a;
                    cVar.f(inputStreamOpen, q29.b("file:///assets/".concat(str3)), fo4Var, true, str3);
                    return;
                } catch (Exception e3) {
                    c.i(e3, fo4Var, str3);
                    return;
                }
            case 12:
                StringBuilder sb = new StringBuilder("================ ");
                sb.append((String) this.b);
                sb.append(" parser complete ================");
                w29 w29Var = (w29) this.c;
                if (w29Var != null) {
                    w29Var.s((d) this.d);
                    return;
                }
                return;
            case 13:
                iy4 iy4Var = (iy4) this.b;
                d8a d8aVar = (d8a) iy4Var.a;
                try {
                    ((br1) this.c).a((d8a) this.d);
                    if (d8aVar.g(null)) {
                        return;
                    } else {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                } catch (CancellationException unused6) {
                    if (d8aVar.f()) {
                        return;
                    }
                    j2b.h("Cannot cancel a completed task.");
                    return;
                } catch (Exception e4) {
                    iy4Var.h0(e4);
                    return;
                }
            case 14:
                qza qzaVar = (qza) this.c;
                yq4 yq4Var = (yq4) this.b;
                yza yzaVar = (yza) this.d;
                VastAdMeasurer vastAdMeasurer = yzaVar.g;
                if (vastAdMeasurer != null) {
                    vastAdMeasurer.onError(yq4Var);
                }
                if (qzaVar != null) {
                    if (yzaVar.b != CacheControl.PartialLoad || !yzaVar.t.get() || yzaVar.u.get()) {
                        qzaVar.b(yzaVar, yq4Var);
                        return;
                    }
                    qzaVar.b(yzaVar, new yq4(6, yzaVar.b + " load failed after display - " + yq4Var));
                    return;
                }
                return;
            case 15:
                ((q) this.d).a();
                Runnable runnable2 = (Runnable) this.b;
                if (runnable2 != null) {
                    ((Handler) this.c).postDelayed(runnable2, 1000L);
                    return;
                }
                return;
            case 16:
                r rVar = (r) this.d;
                try {
                    if (rVar.d != null) {
                        rVar.d.error((ErrorType) this.b, (String) this.c);
                        rVar.b("error");
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    az5.i(th4);
                    return;
                }
            case 17:
                a();
                return;
            case 18:
                Bundle bundle = (Bundle) this.c;
                bhc bhcVar = (bhc) this.b;
                gfc gfcVar = (gfc) this.d;
                try {
                    wbc wbcVar = bhcVar.a;
                    if (wbcVar == null) {
                        throw null;
                    }
                    dcc dccVar = (dcc) wbcVar.k;
                    if (dccVar == null) {
                        return;
                    }
                    o9c o9cVar = (o9c) dccVar;
                    Parcel parcelZza = o9cVar.zza();
                    com.google.android.gms.internal.playcore_hsdp.zzc.zzc(parcelZza, bundle);
                    com.google.android.gms.internal.playcore_hsdp.zzc.zzd(parcelZza, gfcVar);
                    o9cVar.zzb(1, parcelZza);
                    return;
                } catch (RemoteException e5) {
                    android.util.Log.e("HpoaClientImpl", "Failed to call hpoaService.startSession", e5);
                    return;
                }
            case 19:
                pec pecVar = (pec) this.b;
                zzp zzpVar = (zzp) this.c;
                zzae zzaeVar = (zzae) this.d;
                b bVar = pecVar.a;
                bVar.e0();
                String str4 = (String) Preconditions.checkNotNull(zzpVar.zza);
                HashMap map = bVar.E;
                fac facVarT = bVar.T();
                zcc zccVar = vbc.J0;
                if (facVarT.R(null, zccVar)) {
                    k5c.r(bVar);
                    kac kacVar = bVar.c;
                    b.w(kacVar);
                    long j = zzaeVar.zza;
                    if (((oec) kacVar.b).g.R(null, zccVar)) {
                        kacVar.I();
                        kacVar.M();
                        try {
                            cursorQuery = kacVar.P().query("upload_queue", new String[]{"rowId", MBridgeConstans.APP_ID, "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id"}, "rowId=?", new String[]{String.valueOf(j)}, null, null, null, "1");
                            try {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        String str5 = (String) Preconditions.checkNotNull(cursorQuery.getString(1));
                                        byte[] blob = cursorQuery.getBlob(2);
                                        String string = cursorQuery.getString(3);
                                        String string2 = cursorQuery.getString(4);
                                        int i7 = cursorQuery.getInt(5);
                                        int i8 = cursorQuery.getInt(6);
                                        cursorQuery.getLong(7);
                                        fhcVarC0 = kacVar.c0(str5, j, blob, string, string2, i7, i8, cursorQuery.getLong(8));
                                        cursorQuery.close();
                                    } else {
                                        cursorQuery.close();
                                        fhcVarC0 = null;
                                    }
                                } catch (SQLiteException e6) {
                                    e = e6;
                                    kacVar.zzj().g.c("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j), e);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e7) {
                            e = e7;
                            cursorQuery = null;
                        } catch (Throwable th6) {
                            th = th6;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } else {
                        fhcVarC0 = null;
                    }
                    if (fhcVarC0 == null) {
                        bVar.zzj().j.c("Queued batch doesn't exist. appId, rowId", str4, Long.valueOf(zzaeVar.zza));
                        return;
                    }
                    String str6 = fhcVarC0.c;
                    if (zzaeVar.zzb != zzlv.SUCCESS.zza()) {
                        wgc wgcVar = (wgc) map.get(str6);
                        if (wgcVar == null) {
                            map.put(str6, new wgc(bVar));
                        } else {
                            wgcVar.b++;
                            wgcVar.c = wgcVar.a();
                        }
                        kac kacVar2 = bVar.c;
                        b.w(kacVar2);
                        kacVar2.B0(Long.valueOf(zzaeVar.zza));
                        return;
                    }
                    if (map.containsKey(str6)) {
                        map.remove(str6);
                    }
                    kac kacVar3 = bVar.c;
                    b.w(kacVar3);
                    kacVar3.g0(Long.valueOf(zzaeVar.zza));
                    if (zzaeVar.zzc > 0) {
                        kac kacVar4 = bVar.c;
                        b.w(kacVar4);
                        oec oecVar = (oec) kacVar4.b;
                        long j2 = zzaeVar.zzc;
                        if (oecVar.g.R(null, vbc.J0)) {
                            kacVar4.I();
                            kacVar4.M();
                            Preconditions.checkNotNull(Long.valueOf(j2));
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("upload_type", Integer.valueOf(zzlu.GOOGLE_SIGNAL.zza()));
                            contentValues.put("creation_timestamp", Long.valueOf(oecVar.n.currentTimeMillis()));
                            try {
                                if (kacVar4.P().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j2), str4, String.valueOf(zzlu.GOOGLE_SIGNAL_PENDING.zza())}) != 1) {
                                    kacVar4.zzj().j.c("Google Signal pending batch not updated. appId, rowId", str4, Long.valueOf(j2));
                                    return;
                                }
                                return;
                            } catch (SQLiteException e8) {
                                kacVar4.zzj().g.d("Failed to update google Signal pending batch. appid, rowId", str4, Long.valueOf(j2), e8);
                                throw e8;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                zzp zzpVar2 = (zzp) this.c;
                b bVar2 = ((pec) this.d).a;
                bVar2.e0();
                zzag zzagVar = (zzag) this.b;
                if (zzagVar.zzc.zza() == null) {
                    bVar2.n(zzagVar, zzpVar2);
                    return;
                } else {
                    bVar2.J(zzagVar, zzpVar2);
                    return;
                }
            case 21:
                c();
                return;
            case 22:
                b bVar3 = ((pec) this.d).a;
                bVar3.e0();
                bVar3.p((zzbl) this.b, (String) this.c);
                return;
            case 23:
                zzp zzpVar3 = (zzp) this.c;
                b bVar4 = ((pec) this.d).a;
                bVar4.e0();
                zzpm zzpmVar = (zzpm) this.b;
                if (zzpmVar.zza() == null) {
                    bVar4.t(zzpmVar.zza, zzpVar3);
                    return;
                } else {
                    bVar4.q(zzpmVar, zzpVar3);
                    return;
                }
            case 24:
                xfc xfcVar = (xfc) this.b;
                zzp zzpVar4 = (zzp) this.c;
                zzae zzaeVar2 = (zzae) this.d;
                adc adcVar = xfcVar.e;
                if (adcVar == null) {
                    xfcVar.zzj().g.a("[sgtm] Discarding data. Failed to update batch upload status.");
                    return;
                }
                try {
                    adcVar.k(zzpVar4, zzaeVar2);
                    xfcVar.Z();
                    return;
                } catch (RemoteException e9) {
                    xfcVar.zzj().g.c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(zzaeVar2.zza), e9);
                    return;
                }
            case 25:
                d();
                return;
            case 26:
                e();
                return;
            case 27:
                zzp zzpVar5 = (zzp) this.b;
                xfc xfcVar2 = (xfc) this.d;
                adc adcVar2 = xfcVar2.e;
                if (adcVar2 == null) {
                    xfcVar2.zzj().g.a("Failed to send default event parameters to service");
                    return;
                }
                try {
                    Preconditions.checkNotNull(zzpVar5);
                    adcVar2.mo2a((Bundle) this.c, zzpVar5);
                    return;
                } catch (RemoteException e10) {
                    xfcVar2.zzj().g.b("Failed to send default event parameters to service", e10);
                    return;
                }
            case 28:
                qza qzaVar2 = (qza) this.b;
                odc odcVar = (odc) this.c;
                JobParameters jobParameters = (JobParameters) this.d;
                odcVar.o.a("AppMeasurementJobService processed last upload request.");
                ((lgc) ((Service) qzaVar2.a)).b(jobParameters);
                return;
            default:
                eac eacVar = (eac) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                el4 el4Var = (el4) this.d;
                try {
                    wdc wdcVar = (wdc) eacVar.b.k;
                    if (wdcVar == null) {
                        return;
                    }
                    String packageName = eacVar.a.getPackageName();
                    ArrayList arrayList2 = new ArrayList();
                    int size3 = arrayList.size();
                    while (i2 < size3) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        lcc lccVar = (lcc) obj3;
                        String str7 = lccVar.a;
                        arrayList2.add(new PrewarmRequest(str7, hya.z0(str7, lccVar.b, lccVar.c).toString(), lccVar.d, null));
                    }
                    x9c x9cVar = new x9c(eacVar, el4Var);
                    vcc vccVar = (vcc) wdcVar;
                    Parcel parcelZza2 = vccVar.zza();
                    parcelZza2.writeString(packageName);
                    parcelZza2.writeTypedList(arrayList2);
                    com.google.android.gms.internal.playcore_hsdp.zzc.zzd(parcelZza2, x9cVar);
                    vccVar.zzb(1, parcelZza2);
                    return;
                } catch (DeadObjectException e11) {
                    android.util.Log.e("HsdpClientImpl", "hsdpService is dead", e11);
                    return;
                } catch (RemoteException e12) {
                    android.util.Log.e("HsdpClientImpl", "Failed to call hsdpService.prewarm", e12);
                    return;
                }
        }
    }

    public /* synthetic */ ky0(int i2) {
        this.a = i2;
    }

    public /* synthetic */ ky0(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
