package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.zu5;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzejt extends zzcbt {
    private final Context zza;
    private final zzher zzb;
    private final zzekb zzc;
    private final zzcsv zzd;
    private final ArrayDeque zze;
    private final zzfrw zzf;
    private final zzcol zzg;
    private final zzccp zzh;

    public zzejt(Context context, zzher zzherVar, zzccp zzccpVar, zzcsv zzcsvVar, zzekb zzekbVar, ArrayDeque arrayDeque, zzejy zzejyVar, zzfrw zzfrwVar, zzcol zzcolVar) {
        zzbjr.zza(context);
        this.zza = context;
        this.zzb = zzherVar;
        this.zzh = zzccpVar;
        this.zzc = zzekbVar;
        this.zzd = zzcsvVar;
        this.zze = arrayDeque;
        this.zzf = zzfrwVar;
        this.zzg = zzcolVar;
    }

    private static zu5 zzl(final zzcch zzcchVar, zzfqv zzfqvVar, final zzfex zzfexVar) {
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzejh
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return zzfexVar.zzc().zza(com.google.android.gms.ads.internal.client.zzay.zza().zzo((Bundle) obj), zzcchVar.zzm);
            }
        };
        return zzfqvVar.zza(zzfqp.GMS_SIGNALS, zzheh.zza(zzcchVar.zza)).zzc(zzhdoVar).zzb(zzeji.zza).zzi();
    }

    private static zu5 zzm(zu5 zu5Var, zzfqv zzfqvVar, zzbvm zzbvmVar, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        zzbvc zzbvcVarZza = zzbvmVar.zza("AFMA_getAdDictionary", zzbvj.zza, zzejn.zza);
        zzfrs.zzb(zu5Var, zzfrjVar);
        zzfqc zzfqcVarZzi = zzfqvVar.zza(zzfqp.BUILD_URL, zu5Var).zzc(zzbvcVarZza).zzi();
        zzfrs.zzf(zzfqcVarZzi, zzfrtVar, zzfrjVar);
        return zzfqcVarZzi;
    }

    private final void zzn(zu5 zu5Var, zzcby zzcbyVar, zzcch zzcchVar) {
        zzheh.zzs(zzheh.zzj(zu5Var, new zzhdo(this) { // from class: com.google.android.gms.internal.ads.zzejl
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return zzheh.zza(zzfnk.zza((InputStream) obj));
            }
        }, zzcgv.zza), new zzeje(this, zzcchVar, zzcbyVar), zzcgv.zzh);
    }

    private final synchronized void zzo() {
        int iIntValue = ((Long) zzblz.zzb.zze()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.zze;
            if (arrayDeque.size() >= iIntValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    private final synchronized void zzp(zzejo zzejoVar) {
        zzo();
        this.zze.addLast(zzejoVar);
    }

    @Nullable
    private final synchronized zzejo zzq(String str) {
        Iterator it = this.zze.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            zzejo zzejoVar = (zzejo) it.next();
            if (zzejoVar.zzc.equals(str)) {
                it.remove();
                return zzejoVar;
            }
        }
    }

    public final zu5 zza(final zzcch zzcchVar, int i2) {
        zzejo zzejoVarZzq;
        zzfqc zzfqcVarZzi;
        zzbvd zzbvdVarZzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbvm zzbvmVarZza = zzbvdVarZzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzfex zzfexVarZzy = this.zzd.zzy(zzcchVar, i2);
        zzbvc zzbvcVarZza = zzbvmVarZza.zza("google.afma.response.normalize", zzejq.zzd, zzbvj.zzb);
        if (((Boolean) zzblz.zza.zze()).booleanValue()) {
            zzejoVarZzq = zzq(zzcchVar.zzh);
            if (zzejoVarZzq == null) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzcchVar.zzj;
            zzejoVarZzq = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        }
        zzejo zzejoVar = zzejoVarZzq;
        zzfrj zzfrjVarZzn = zzejoVar == null ? zzfrj.zzn(context, 9) : zzejoVar.zzd;
        zzfrt zzfrtVarZzf = zzfexVarZzy.zzf();
        zzfrtVarZzf.zzb(zzcchVar.zza.getStringArrayList("ad_types"));
        zzeka zzekaVar = new zzeka(zzcchVar.zzg, zzfrtVarZzf, zzfrjVarZzn, this.zzg);
        zzejx zzejxVar = new zzejx(context, zzcchVar.zzb.afmaVersion, this.zzh, i2, null);
        zzfqv zzfqvVarZze = zzfexVarZzy.zze();
        zzfrj zzfrjVarZzn2 = zzfrj.zzn(context, 11);
        if (zzejoVar == null) {
            final zu5 zu5VarZzl = zzl(zzcchVar, zzfqvVarZze, zzfexVarZzy);
            final zu5 zu5VarZzm = zzm(zu5VarZzl, zzfqvVarZze, zzbvmVarZza, zzfrtVarZzf, zzfrjVarZzn);
            zzfrj zzfrjVarZzn3 = zzfrj.zzn(context, 10);
            final zzfqc zzfqcVarZzi2 = zzfqvVarZze.zzb(zzfqp.HTTP, zu5VarZzm, zu5VarZzl).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejm
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    zzccj zzccjVar = (zzccj) zu5VarZzm.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
                        bundle.putLong(zzeaf.GET_AD_DICTIONARY_SDKCORE_START.zza(), zzccjVar.zzj());
                        bundle.putLong(zzeaf.GET_AD_DICTIONARY_SDKCORE_END.zza(), zzccjVar.zzk());
                    }
                    return new zzejz((JSONObject) zu5VarZzl.get(), zzccjVar);
                }
            }).zzb(zzekaVar).zzb(zzfrs.zzc(zzfrjVarZzn3)).zzb(zzejxVar).zzi();
            zzfrs.zzd(zzfqcVarZzi2, zzfrtVarZzf, zzfrjVarZzn3);
            zzfrs.zzb(zzfqcVarZzi2, zzfrjVarZzn2);
            zzfqcVarZzi = zzfqvVarZze.zzb(zzfqp.PRE_PROCESS, zu5VarZzl, zu5VarZzm, zzfqcVarZzi2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejf
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
                        bundle.putLong(zzeaf.HTTP_RESPONSE_READY.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
                    }
                    return new zzejq((zzejw) zzfqcVarZzi2.get(), (JSONObject) zu5VarZzl.get(), (zzccj) zu5VarZzm.get());
                }
            }).zzc(zzbvcVarZza).zzi();
        } else {
            zzejz zzejzVar = new zzejz(zzejoVar.zzb, zzejoVar.zza);
            zzfrj zzfrjVarZzn4 = zzfrj.zzn(context, 10);
            final zzfqc zzfqcVarZzi3 = zzfqvVarZze.zza(zzfqp.HTTP, zzheh.zza(zzejzVar)).zzb(zzekaVar).zzb(zzfrs.zzc(zzfrjVarZzn4)).zzb(zzejxVar).zzi();
            zzfrs.zzd(zzfqcVarZzi3, zzfrtVarZzf, zzfrjVarZzn4);
            final zu5 zu5VarZza = zzheh.zza(zzejoVar);
            zzfrs.zzb(zzfqcVarZzi3, zzfrjVarZzn2);
            zzfqcVarZzi = zzfqvVarZze.zzb(zzfqp.PRE_PROCESS, zzfqcVarZzi3, zu5VarZza).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejg
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    zzejw zzejwVar = (zzejw) zzfqcVarZzi3.get();
                    zu5 zu5Var = zu5VarZza;
                    return new zzejq(zzejwVar, ((zzejo) zu5Var.get()).zzb, ((zzejo) zu5Var.get()).zza);
                }
            }).zzc(zzbvcVarZza).zzi();
        }
        zzfrs.zzd(zzfqcVarZzi, zzfrtVarZzf, zzfrjVarZzn2);
        return zzfqcVarZzi;
    }

    public final zu5 zzb(final zzcch zzcchVar, int i2) {
        if (!((Boolean) zzblz.zza.zze()).booleanValue()) {
            return zzheh.zzc(new Exception("Split request is disabled."));
        }
        zzfof zzfofVar = zzcchVar.zzi;
        if (zzfofVar == null) {
            return zzheh.zzc(new Exception("Pool configuration missing from request."));
        }
        if (zzfofVar.zzc == 0 || zzfofVar.zzd == 0) {
            return zzheh.zzc(new Exception("Caching is disabled."));
        }
        Context context = this.zza;
        zzbvm zzbvmVarZza = com.google.android.gms.ads.internal.zzt.zzr().zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzfex zzfexVarZzy = this.zzd.zzy(zzcchVar, i2);
        zzfqv zzfqvVarZze = zzfexVarZzy.zze();
        final zu5 zu5VarZzl = zzl(zzcchVar, zzfqvVarZze, zzfexVarZzy);
        zzfrt zzfrtVarZzf = zzfexVarZzy.zzf();
        final zzfrj zzfrjVarZzn = zzfrj.zzn(context, 9);
        final zu5 zu5VarZzm = zzm(zu5VarZzl, zzfqvVarZze, zzbvmVarZza, zzfrtVarZzf, zzfrjVarZzn);
        return zzfqvVarZze.zzb(zzfqp.GET_URL_AND_CACHE_KEY, zu5VarZzl, zu5VarZzm).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzejj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzk(zu5VarZzm, zu5VarZzl, zzcchVar, zzfrjVarZzn);
            }
        }).zzi();
    }

    public final zu5 zzc(String str) {
        if (((Boolean) zzblz.zza.zze()).booleanValue()) {
            return zzq(str) == null ? zzheh.zzc(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : zzheh.zza(new zzejd(this));
        }
        return zzheh.zzc(new Exception("Split request is disabled."));
    }

    public final zu5 zzd(final zzcch zzcchVar, int i2) {
        zzbvd zzbvdVarZzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbvm zzbvmVarZza = zzbvdVarZzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        if (!((Boolean) zzbmf.zza.zze()).booleanValue()) {
            return zzheh.zzc(new Exception("Signal collection disabled."));
        }
        zzfex zzfexVarZzy = this.zzd.zzy(zzcchVar, i2);
        final zzfdy zzfdyVarZzd = zzfexVarZzy.zzd();
        zzbvc zzbvcVarZza = zzbvmVarZza.zza("google.afma.request.getSignals", zzbvj.zza, zzbvj.zzb);
        zzfrj zzfrjVarZzn = zzfrj.zzn(context, 22);
        zzfqv zzfqvVarZze = zzfexVarZzy.zze();
        zzfqp zzfqpVar = zzfqp.GET_SIGNALS;
        Bundle bundle = zzcchVar.zza;
        zzfqc zzfqcVarZzi = zzfqvVarZze.zza(zzfqpVar, zzheh.zza(bundle)).zzb(zzfrs.zzc(zzfrjVarZzn)).zzc(new zzhdo() { // from class: com.google.android.gms.internal.ads.zzejk
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) throws JSONException {
                return zzfdyVarZzd.zza(com.google.android.gms.ads.internal.client.zzay.zza().zzo((Bundle) obj), zzcchVar.zzm);
            }
        }).zzj(zzfqp.JS_SIGNALS).zzc(zzbvcVarZza).zzi();
        zzfrt zzfrtVarZzf = zzfexVarZzy.zzf();
        zzfrtVarZzf.zzb(bundle.getStringArrayList("ad_types"));
        zzfrtVarZzf.zzd(bundle.getBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS));
        zzfrs.zze(zzfqcVarZzi, zzfrtVarZzf, zzfrjVarZzn);
        if (((Boolean) zzbls.zzj.zze()).booleanValue()) {
            final zzekb zzekbVar = this.zzc;
            Objects.requireNonNull(zzekbVar);
            zzfqcVarZzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzejr
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzekbVar.zza();
                }
            }, this.zzb);
        }
        return zzfqcVarZzi;
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zze(zzcch zzcchVar, zzcby zzcbyVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
            bundle.putLong(zzeaf.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        zu5 zu5VarZza = zza(zzcchVar, Binder.getCallingUid());
        zzn(zu5VarZza, zzcbyVar, zzcchVar);
        if (((Boolean) zzbls.zzi.zze()).booleanValue()) {
            final zzekb zzekbVar = this.zzc;
            Objects.requireNonNull(zzekbVar);
            zu5VarZza.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzejs
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzekbVar.zza();
                }
            }, this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzf(zzcch zzcchVar, zzcby zzcbyVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzcchVar.zzm) != null) {
            bundle.putLong(zzeaf.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        zzn(zzd(zzcchVar, Binder.getCallingUid()), zzcbyVar, zzcchVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzg(zzcch zzcchVar, zzcby zzcbyVar) {
        zzn(zzb(zzcchVar, Binder.getCallingUid()), zzcbyVar, zzcchVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzh(String str, zzcby zzcbyVar) {
        zzn(zzc(str), zzcbyVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzi(String str) throws RemoteException {
        int callingUid = Binder.getCallingUid();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqd)).booleanValue()) {
            String str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqe);
            if (str2.isEmpty()) {
                return;
            }
            Iterable<String> iterableZzf = zzgwo.zza(zzgvn.zzd(',')).zzf(str2);
            com.google.android.gms.ads.internal.util.zze.zza("AdRequestServiceImpl: Preconnecting");
            for (String str3 : iterableZzf) {
                Context context = this.zza;
                zzejx zzejxVar = new zzejx(context, str, this.zzh, callingUid, "HEAD");
                HashMap map = new HashMap();
                map.put("User-Agent", com.google.android.gms.ads.internal.zzt.zzc().zze(context, str));
                try {
                    zzejw zzejwVarZzb = zzejxVar.zza(new zzejv(str3, 30000, map, new byte[0], "", false));
                    if (zzejwVarZzb.zza != 200) {
                        int i2 = zzejwVarZzb.zza;
                        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 32);
                        sb.append("Unexpected preconnect response: ");
                        sb.append(i2);
                        throw new RemoteException(sb.toString());
                    }
                } catch (Exception e) {
                    throw new RemoteException(e.getMessage());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbu
    public final void zzj(zzcbq zzcbqVar, zzcbz zzcbzVar) {
        if (!((Boolean) zzbmh.zza.zze()).booleanValue()) {
            if (zzcbzVar != null) {
                try {
                    zzcbzVar.zze("", zzcbqVar);
                    return;
                } catch (RemoteException e) {
                    com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
                    return;
                }
            }
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmQ)).booleanValue()) {
            Context context = this.zza;
            int callingUid = Binder.getCallingUid();
            if (context != null && context.getPackageManager() != null) {
                context.getPackageManager().getNameForUid(callingUid);
            }
        }
        this.zzd.zzF();
        zzheh.zzs(zzheh.zza(null), new zzejc(this, zzcbzVar, zzcbqVar), zzcgv.zzh);
    }

    public final /* synthetic */ InputStream zzk(zu5 zu5Var, zu5 zu5Var2, zzcch zzcchVar, zzfrj zzfrjVar) {
        String strZzi = ((zzccj) zu5Var.get()).zzi();
        zzp(new zzejo((zzccj) zu5Var.get(), (JSONObject) zu5Var2.get(), zzcchVar.zzh, strZzi, zzfrjVar));
        return new ByteArrayInputStream(strZzi.getBytes(StandardCharsets.UTF_8));
    }
}
