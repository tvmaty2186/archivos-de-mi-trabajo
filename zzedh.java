package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import defpackage.zu5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzedh {
    private final Context zzf;
    private final WeakReference zzg;
    private final zzdyn zzh;
    private final Executor zzi;
    private final Executor zzj;
    private final ScheduledExecutorService zzk;
    private final zzebh zzl;
    private final VersionInfoParcel zzm;
    private final zzdli zzo;
    private final zzfrw zzp;
    private boolean zza = false;
    private boolean zzb = false;
    private boolean zzc = false;
    private final zzcha zze = new zzcha();
    private final Map zzn = new ConcurrentHashMap();
    private boolean zzq = true;
    private final long zzd = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();

    public zzedh(Executor executor, Context context, WeakReference weakReference, Executor executor2, zzdyn zzdynVar, ScheduledExecutorService scheduledExecutorService, zzebh zzebhVar, VersionInfoParcel versionInfoParcel, zzdli zzdliVar, zzfrw zzfrwVar) {
        this.zzh = zzdynVar;
        this.zzf = context;
        this.zzg = weakReference;
        this.zzi = executor2;
        this.zzk = scheduledExecutorService;
        this.zzj = executor;
        this.zzl = zzebhVar;
        this.zzm = versionInfoParcel;
        this.zzo = zzdliVar;
        this.zzp = zzfrwVar;
        zzm("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    private final synchronized zu5 zzu() {
        String strZzd = com.google.android.gms.ads.internal.zzt.zzh().zzp().zzi().zzd();
        if (!TextUtils.isEmpty(strZzd)) {
            return zzheh.zza(strZzd);
        }
        final zzcha zzchaVar = new zzcha();
        com.google.android.gms.ads.internal.zzt.zzh().zzp().zzk(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeda
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg(zzchaVar);
            }
        });
        return zzchaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
    public final void zzm(String str, boolean z, String str2, int i2) {
        this.zzn.put(str, new zzbst(str, z, i2, str2));
    }

    public final void zza() {
        this.zzq = false;
    }

    public final void zzb(final zzbta zzbtaVar) {
        this.zze.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzedg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    zzbtaVar.zza(this.zza.zzd());
                } catch (RemoteException e) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
                }
            }
        }, this.zzj);
    }

    public final void zzc() {
        if (!((Boolean) zzbly.zza.zze()).booleanValue()) {
            if (this.zzm.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcG)).intValue() && this.zzq) {
                if (this.zza) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.zza) {
                            return;
                        }
                        this.zzl.zze();
                        this.zzo.zze();
                        zzcha zzchaVar = this.zze;
                        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzecz
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzf();
                            }
                        };
                        Executor executor = this.zzi;
                        zzchaVar.addListener(runnable, executor);
                        this.zza = true;
                        zu5 zu5VarZzu = zzu();
                        this.zzk.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzedb
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzh();
                            }
                        }, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcI)).longValue(), TimeUnit.SECONDS);
                        zzheh.zzs(zu5VarZzu, new zzecx(this), executor);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (this.zza) {
            return;
        }
        zzm("com.google.android.gms.ads.MobileAds", true, "", 0);
        this.zze.zzc(Boolean.FALSE);
        this.zza = true;
        this.zzb = true;
    }

    public final List zzd() {
        ArrayList arrayList = new ArrayList();
        Map map = this.zzn;
        for (String str : map.keySet()) {
            zzbst zzbstVar = (zzbst) map.get(str);
            arrayList.add(new zzbst(str, zzbstVar.zzb, zzbstVar.zzc, zzbstVar.zzd));
        }
        return arrayList;
    }

    public final boolean zze() {
        return this.zzb;
    }

    public final /* synthetic */ void zzf() {
        this.zzl.zzf();
        this.zzo.zzf();
        this.zzb = true;
    }

    public final /* synthetic */ void zzg(final zzcha zzchaVar) {
        this.zzi.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzedf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                String strZzd = com.google.android.gms.ads.internal.zzt.zzh().zzp().zzi().zzd();
                boolean zIsEmpty = TextUtils.isEmpty(strZzd);
                zzcha zzchaVar2 = zzchaVar;
                if (zIsEmpty) {
                    zzchaVar2.zzd(new Exception());
                } else {
                    zzchaVar2.zzc(strZzd);
                }
            }
        });
    }

    public final /* synthetic */ void zzh() {
        synchronized (this) {
            try {
                if (this.zzc) {
                    return;
                }
                zzm("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - this.zzd));
                this.zzl.zzc("com.google.android.gms.ads.MobileAds", "timeout");
                this.zzo.zzc("com.google.android.gms.ads.MobileAds", "timeout");
                this.zze.zzd(new Exception());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void zzi(Object obj, zzcha zzchaVar, String str, long j, zzfrj zzfrjVar) {
        synchronized (obj) {
            try {
                if (!zzchaVar.isDone()) {
                    zzm(str, false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - j));
                    this.zzl.zzc(str, "timeout");
                    this.zzo.zzc(str, "timeout");
                    zzfrw zzfrwVar = this.zzp;
                    zzfrjVar.zzk(AndroidInitializeBoldSDK.MSG_TIMEOUT);
                    zzfrjVar.zzd(false);
                    zzfrwVar.zzb(zzfrjVar.zzm());
                    zzchaVar.zzc(Boolean.FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ Object zzj(zzfrj zzfrjVar) {
        this.zze.zzc(Boolean.TRUE);
        zzfrjVar.zzd(true);
        this.zzp.zzb(zzfrjVar.zzm());
        return null;
    }

    public final /* synthetic */ void zzk(String str, zzbsx zzbsxVar, zzfnh zzfnhVar, List list) {
        try {
            try {
                if (Objects.equals(str, "com.google.ads.mediation.admob.AdMobAdapter")) {
                    zzbsxVar.zze();
                    return;
                }
                Context context = (Context) this.zzg.get();
                if (context == null) {
                    context = this.zzf;
                }
                zzfnhVar.zzA(context, zzbsxVar, list);
            } catch (RemoteException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
            }
        } catch (RemoteException e2) {
            throw new zzgww(e2);
        } catch (zzfmq unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 74);
            sb.append("Failed to initialize adapter. ");
            sb.append(str);
            sb.append(" does not implement the initialize() method.");
            zzbsxVar.zzf(sb.toString());
        }
    }

    public final /* synthetic */ void zzl(String str) {
        final zzedh zzedhVar = this;
        Context context = zzedhVar.zzf;
        int i2 = 5;
        final zzfrj zzfrjVarZzn = zzfrj.zzn(context, 5);
        zzfrjVarZzn.zza();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                final String next = itKeys.next();
                final zzfrj zzfrjVarZzn2 = zzfrj.zzn(context, i2);
                zzfrjVarZzn2.zza();
                zzfrjVarZzn2.zzi(next);
                final Object obj = new Object();
                final zzcha zzchaVar = new zzcha();
                zu5 zu5VarZzi = zzheh.zzi(zzchaVar, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcH)).longValue(), TimeUnit.SECONDS, zzedhVar.zzk);
                zzedhVar.zzl.zza(next);
                zzedhVar.zzo.zza(next);
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
                zu5VarZzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzedc
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzi(obj, zzchaVar, next, jElapsedRealtime, zzfrjVarZzn2);
                    }
                }, zzedhVar.zzi);
                arrayList.add(zu5VarZzi);
                try {
                    try {
                        final zzecy zzecyVar = new zzecy(this, obj, next, jElapsedRealtime, zzfrjVarZzn2, zzchaVar);
                        zzedhVar = this;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        final ArrayList arrayList2 = new ArrayList();
                        if (jSONObjectOptJSONObject != null) {
                            try {
                                JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                                int i3 = 0;
                                while (i3 < jSONArray.length()) {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                                    String strOptString = jSONObject2.optString("format", "");
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                                    Bundle bundle = new Bundle();
                                    if (jSONObjectOptJSONObject2 != null) {
                                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                        while (itKeys2.hasNext()) {
                                            String next2 = itKeys2.next();
                                            bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                            jSONArray = jSONArray;
                                        }
                                    }
                                    JSONArray jSONArray2 = jSONArray;
                                    arrayList2.add(new zzbtd(strOptString, bundle));
                                    i3++;
                                    jSONArray = jSONArray2;
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        zzedhVar.zzm(next, false, "", 0);
                        try {
                            final zzfnh zzfnhVarZza = zzedhVar.zzh.zza(next, new JSONObject());
                            zzedhVar.zzj.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzede
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.zza.zzk(next, zzecyVar, zzfnhVarZza, arrayList2);
                                }
                            });
                        } catch (zzfmq e) {
                            try {
                                String string = "Failed to create Adapter.";
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpc)).booleanValue()) {
                                    String message = e.getMessage();
                                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 26);
                                    sb.append("Failed to create Adapter.");
                                    sb.append(" ");
                                    sb.append(message);
                                    string = sb.toString();
                                }
                                zzecyVar.zzf(string);
                            } catch (RemoteException e2) {
                                int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzg("", e2);
                            }
                        }
                        i2 = 5;
                    } catch (JSONException e3) {
                        e = e3;
                        zzedhVar = this;
                        com.google.android.gms.ads.internal.util.zze.zzb("Malformed CLD response", e);
                        zzedhVar.zzo.zzd("MalformedJson");
                        zzedhVar.zzl.zzd("MalformedJson");
                        zzedhVar.zze.zzd(e);
                        com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdapterInitializer.updateAdapterStatus");
                        zzfrw zzfrwVar = zzedhVar.zzp;
                        zzfrjVarZzn.zzj(e);
                        zzfrjVarZzn.zzd(false);
                        zzfrwVar.zzb(zzfrjVarZzn.zzm());
                    }
                } catch (JSONException e4) {
                    e = e4;
                    zzedhVar = this;
                }
            }
            zzheh.zzn(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzedd
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    this.zza.zzj(zzfrjVarZzn);
                    return null;
                }
            }, zzedhVar.zzi);
        } catch (JSONException e5) {
            e = e5;
            com.google.android.gms.ads.internal.util.zze.zzb("Malformed CLD response", e);
            zzedhVar.zzo.zzd("MalformedJson");
            zzedhVar.zzl.zzd("MalformedJson");
            zzedhVar.zze.zzd(e);
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdapterInitializer.updateAdapterStatus");
            zzfrw zzfrwVar2 = zzedhVar.zzp;
            zzfrjVarZzn.zzj(e);
            zzfrjVarZzn.zzd(false);
            zzfrwVar2.zzb(zzfrjVarZzn.zzm());
        }
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zzc = true;
    }

    public final /* synthetic */ long zzo() {
        return this.zzd;
    }

    public final /* synthetic */ zzcha zzp() {
        return this.zze;
    }

    public final /* synthetic */ Executor zzq() {
        return this.zzi;
    }

    public final /* synthetic */ zzebh zzr() {
        return this.zzl;
    }

    public final /* synthetic */ zzdli zzs() {
        return this.zzo;
    }

    public final /* synthetic */ zzfrw zzt() {
        return this.zzp;
    }
}
