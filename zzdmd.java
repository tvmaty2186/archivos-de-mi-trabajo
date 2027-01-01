package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdmd extends zzdka implements zzbfr {
    private final Map zzb;
    private final Context zzc;
    private final zzflq zzd;

    public zzdmd(Context context, Set set, zzflq zzflqVar) {
        super(set);
        this.zzb = new WeakHashMap(1);
        this.zzc = context;
        this.zzd = zzflqVar;
    }

    public final synchronized void zza(View view) {
        try {
            Map map = this.zzb;
            zzbft zzbftVar = (zzbft) map.get(view);
            if (zzbftVar == null) {
                zzbft zzbftVar2 = new zzbft(this.zzc, view);
                zzbftVar2.zza(this);
                map.put(view, zzbftVar2);
                zzbftVar = zzbftVar2;
            }
            if (this.zzd.zzX) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzci)).booleanValue()) {
                    zzbftVar.zzd(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzch)).longValue());
                    return;
                }
            }
            zzbftVar.zze();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzb(View view) {
        Map map = this.zzb;
        if (map.containsKey(view)) {
            ((zzbft) map.get(view)).zzb(this);
            map.remove(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final synchronized void zzdk(final zzbfq zzbfqVar) {
        zzs(new zzdjz() { // from class: com.google.android.gms.internal.ads.zzdmc
            @Override // com.google.android.gms.internal.ads.zzdjz
            public final /* synthetic */ void zza(Object obj) {
                ((zzbfr) obj).zzdk(zzbfqVar);
            }
        });
    }
}
