package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import defpackage.js1;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfdy {
    private final Context zza;
    private final Set zzb;
    private final Executor zzc;
    private final zzfrt zzd;

    public zzfdy(Context context, Executor executor, Set set, zzfrt zzfrtVar) {
        this.zza = context;
        this.zzc = executor;
        this.zzb = set;
        this.zzd = zzfrtVar;
    }

    public final zu5 zza(final Object obj, @Nullable final Bundle bundle) {
        zzfrj zzfrjVarZzn = zzfrj.zzn(this.zza, 8);
        zzfrjVarZzn.zza();
        Set<zzfdv> set = this.zzb;
        final ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        zzbji zzbjiVar = zzbjr.zznD;
        if (!((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).split(","));
        }
        final Bundle bundle2 = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && bundle != null) {
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            if (obj instanceof Bundle) {
                bundle.putLong(zzeaf.CLIENT_SIGNALS_START.zza(), jCurrentTimeMillis);
            } else {
                bundle.putLong(zzeaf.GMS_SIGNALS_START.zza(), jCurrentTimeMillis);
            }
        }
        for (final zzfdv zzfdvVar : set) {
            if (!arrayList2.contains(String.valueOf(zzfdvVar.zzb()))) {
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
                zu5 zu5VarZza = zzfdvVar.zza();
                final zzfdy zzfdyVar = this;
                zu5VarZza.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfdw
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
                        boolean zBooleanValue = ((Boolean) zzblu.zza.zze()).booleanValue();
                        Bundle bundle3 = bundle2;
                        zzfdv zzfdvVar2 = zzfdvVar;
                        if (zBooleanValue) {
                            String strZza = zzgwq.zza(zzfdvVar2.getClass().getCanonicalName());
                            StringBuilder sb = new StringBuilder(strZza.length() + 25 + String.valueOf(jElapsedRealtime2).length());
                            js1.s(sb, "Signal runtime (ms) : ", strZza, " = ");
                            sb.append(jElapsedRealtime2);
                            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdb)).booleanValue()) {
                                synchronized (this.zza) {
                                    int iZzb = zzfdvVar2.zzb();
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzb).length() + 3);
                                    sb2.append("sig");
                                    sb2.append(iZzb);
                                    bundle3.putLong(sb2.toString(), jElapsedRealtime2);
                                }
                            }
                        }
                    }
                }, zzcgv.zzh);
                arrayList.add(zu5VarZza);
                this = zzfdyVar;
            }
        }
        zzfdy zzfdyVar2 = this;
        zu5 zu5VarZza2 = zzheh.zzp(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzfdx
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Object obj2;
                Bundle bundle3;
                Iterator it = arrayList.iterator();
                while (true) {
                    obj2 = obj;
                    if (!it.hasNext()) {
                        break;
                    }
                    zzfdt zzfdtVar = (zzfdt) ((zu5) it.next()).get();
                    if (zzfdtVar != null) {
                        zzfdtVar.zza(obj2);
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle3 = bundle) != null) {
                    Bundle bundle4 = bundle2;
                    long jCurrentTimeMillis2 = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
                    if (obj2 instanceof Bundle) {
                        bundle3.putLong(zzeaf.CLIENT_SIGNALS_END.zza(), jCurrentTimeMillis2);
                        bundle3.putBundle("client_sig_latency_key", bundle4);
                        return obj2;
                    }
                    bundle3.putLong(zzeaf.GMS_SIGNALS_END.zza(), jCurrentTimeMillis2);
                    bundle3.putBundle("gms_sig_latency_key", bundle4);
                }
                return obj2;
            }
        }, zzfdyVar2.zzc);
        if (zzfrw.zza()) {
            zzfrs.zzd(zu5VarZza2, zzfdyVar2.zzd, zzfrjVarZzn);
        }
        return zu5VarZza2;
    }
}
