package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.vb7;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfdb implements zzfdv {
    public static final /* synthetic */ int zzb = 0;
    private static final zzfdc zzc = new zzfdc(new JSONArray().toString(), new Bundle(), "");
    final String zza;
    private final zzher zzd;
    private final ScheduledExecutorService zze;
    private final zzeth zzf;
    private final Context zzg;
    private final zzfmj zzh;
    private final zzetc zzi;
    private final zzdyn zzj;
    private final zzedj zzk;

    public zzfdb(zzher zzherVar, ScheduledExecutorService scheduledExecutorService, String str, zzeth zzethVar, Context context, zzfmj zzfmjVar, zzetc zzetcVar, zzdyn zzdynVar, zzedj zzedjVar) {
        this.zzd = zzherVar;
        this.zze = scheduledExecutorService;
        this.zza = str;
        this.zzf = zzethVar;
        this.zzg = context;
        this.zzh = zzfmjVar;
        this.zzi = zzetcVar;
        this.zzj = zzdynVar;
        this.zzk = zzedjVar;
    }

    private final void zzf(List list, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            zzetl zzetlVar = (zzetl) ((Map.Entry) it.next()).getValue();
            String str = zzetlVar.zza;
            zzfdb zzfdbVar = this;
            list.add(zzfdbVar.zzh(str, Collections.singletonList(zzetlVar.zze), this.zzg(str), zzetlVar.zzb, zzetlVar.zzc));
            this = zzfdbVar;
        }
    }

    @Nullable
    private final Bundle zzg(String str) {
        Bundle bundle = this.zzh.zzd.zzm;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    private final zzhdy zzh(final String str, final List list, final Bundle bundle, final boolean z, final boolean z2) {
        zzhdn zzhdnVar = new zzhdn() { // from class: com.google.android.gms.internal.ads.zzfcw
            @Override // com.google.android.gms.internal.ads.zzhdn
            public final /* synthetic */ zu5 zza() {
                return this.zza.zzd(str, list, bundle, z, z2);
            }
        };
        zzher zzherVar = this.zzd;
        zzhdy zzhdyVarZzw = zzhdy.zzw(zzheh.zzf(zzhdnVar, zzherVar));
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcs)).booleanValue()) {
            zzhdyVarZzw = (zzhdy) zzheh.zzi(zzhdyVarZzw, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcl)).longValue(), TimeUnit.MILLISECONDS, this.zze);
        }
        return (zzhdy) zzheh.zzg(zzhdyVarZzw, Throwable.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzfcx
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                int i2 = zzfdb.zzb;
                String str2 = str;
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("Error calling adapter: ".concat(String.valueOf(str2)));
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpe)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                    return null;
                }
                com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                return null;
            }
        }, zzherVar);
    }

    private final void zzi(zzbyf zzbyfVar, Bundle bundle, @NonNull List list, zzetk zzetkVar) throws RemoteException {
        zzbyfVar.zze(new vb7(this.zzg), this.zza, bundle, (Bundle) list.get(0), this.zzh.zzf, zzetkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zzfmj zzfmjVar = this.zzh;
        if (zzfmjVar.zzs) {
            if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcy)).split(",")).contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(zzfmjVar.zzd)))) {
                return zzheh.zza(zzc);
            }
        }
        return zzheh.zzf(new zzhdn() { // from class: com.google.android.gms.internal.ads.zzfcz
            @Override // com.google.android.gms.internal.ads.zzhdn
            public final /* synthetic */ zu5 zza() {
                return this.zza.zzc();
            }
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 32;
    }

    public final /* synthetic */ zu5 zzc() {
        final String str;
        zzfdb zzfdbVar;
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmJ)).booleanValue();
        zzfmj zzfmjVar = this.zzh;
        String lowerCase = zBooleanValue ? zzfmjVar.zzg.toLowerCase(Locale.ROOT) : zzfmjVar.zzg;
        final Bundle bundleZzg = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcw)).booleanValue() ? this.zzk.zzg() : new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfs)).booleanValue()) {
            int iZzk = com.google.android.gms.ads.internal.zzt.zzh().zzp().zzi().zzk();
            str = iZzk != 1 ? iZzk != 2 ? "EMPTY" : "INVALID" : "VALID";
        } else {
            str = "";
        }
        final ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = this.zzh.zzw;
        if (jSONArray != null) {
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rtb_adapters");
                    String string = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? "" : jSONArrayOptJSONArray.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        Bundle bundle = new Bundle();
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                bundle.putString(next, jSONObjectOptJSONObject.optString(next, ""));
                            }
                        }
                        map.put(string, new zzetl(string, true, true, false, bundle));
                    }
                } catch (JSONException e) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(new JSONException("Malformed RTB adapter config."), "RecursiveRtbAdapterMap.parseAdapters");
                    com.google.android.gms.ads.internal.util.zze.zzb("Malformed RTB adapter config.", e);
                }
            }
            zzf(arrayList, map);
            zzfdbVar = this;
        } else {
            boolean zBooleanValue2 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcF)).booleanValue();
            zzeth zzethVar = this.zzf;
            if (zBooleanValue2) {
                zzfdbVar = this;
                zzfdbVar.zzf(arrayList, zzethVar.zzd(zzfdbVar.zza, lowerCase));
            } else {
                for (Map.Entry entry : zzethVar.zzc(this.zza, lowerCase).entrySet()) {
                    String str2 = (String) entry.getKey();
                    zzfdb zzfdbVar2 = this;
                    arrayList.add(zzfdbVar2.zzh(str2, (List) entry.getValue(), this.zzg(str2), true, true));
                    this = zzfdbVar2;
                }
                zzfdbVar = this;
                zzfdbVar.zzf(arrayList, zzethVar.zzb());
            }
        }
        return zzheh.zzp(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzfcv
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                int i3 = zzfdb.zzb;
                JSONArray jSONArray2 = new JSONArray();
                for (zu5 zu5Var : arrayList) {
                    if (((JSONObject) zu5Var.get()) != null) {
                        jSONArray2.put(zu5Var.get());
                    }
                }
                String str3 = str;
                Bundle bundle2 = bundleZzg;
                if (jSONArray2.length() != 0) {
                    return new zzfdc(jSONArray2.toString(), bundle2, str3);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfs)).booleanValue()) {
                    return new zzfdc(new JSONArray().toString(), bundle2, str3);
                }
                return null;
            }
        }, zzfdbVar.zzd);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final /* synthetic */ zu5 zzd(String str, final List list, final Bundle bundle, boolean z, boolean z2) throws RemoteException {
        final zzbyf zzbyfVar;
        zzbyf zzbyfVarZzb;
        final zzcha zzchaVar = new zzcha();
        if (z2) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcx)).booleanValue()) {
                try {
                    zzbyfVarZzb = this.zzj.zzb(str);
                } catch (RemoteException e) {
                    com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", e);
                    zzbyfVar = null;
                }
            } else {
                zzetc zzetcVar = this.zzi;
                zzetcVar.zza(str);
                zzbyfVarZzb = zzetcVar.zzb(str);
            }
            zzbyfVar = zzbyfVarZzb;
        } else {
            zzbyfVarZzb = this.zzj.zzb(str);
            zzbyfVar = zzbyfVarZzb;
        }
        if (zzbyfVar == null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcn)).booleanValue()) {
                throw null;
            }
            zzetk.zzc(str, zzchaVar);
            return zzchaVar;
        }
        final zzetk zzetkVar = new zzetk(str, zzbyfVar, zzchaVar, com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcs)).booleanValue()) {
            this.zze.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfda
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzetkVar.zzb();
                }
            }, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcl)).longValue(), TimeUnit.MILLISECONDS);
        }
        if (!z) {
            zzetkVar.zza();
            return zzchaVar;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcz)).booleanValue()) {
            this.zzd.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfcy
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zze(zzbyfVar, bundle, list, zzetkVar, zzchaVar);
                }
            });
            return zzchaVar;
        }
        zzi(zzbyfVar, bundle, list, zzetkVar);
        return zzchaVar;
    }

    public final /* synthetic */ void zze(zzbyf zzbyfVar, Bundle bundle, List list, zzetk zzetkVar, zzcha zzchaVar) {
        try {
            zzi(zzbyfVar, bundle, list, zzetkVar);
        } catch (RemoteException e) {
            zzchaVar.zzd(e);
        }
    }
}
