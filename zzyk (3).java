package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzyk extends zzvp {
    private final zzvp zza;
    private final zzvp zzb;
    private final zzxg zzc;

    public zzyk(zzyl zzylVar, zzvp zzvpVar, zzvp zzvpVar2, zzxg zzxgVar) {
        Objects.requireNonNull(zzylVar);
        this.zza = zzvpVar;
        this.zzb = zzvpVar2;
        this.zzc = zzxgVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        int iZzr = zzabbVar.zzr();
        if (iZzr == 9) {
            zzabbVar.zzi();
            return null;
        }
        Map map = (Map) this.zzc.zza();
        if (iZzr != 1) {
            zzabbVar.zzc();
            while (zzabbVar.zze()) {
                zzwv.zza.zza(zzabbVar);
                Object obj = this.zza.read(zzabbVar);
                if (map.put(obj, this.zzb.read(zzabbVar)) != null) {
                    throw new zzvk("duplicate key: ".concat(String.valueOf(obj)));
                }
            }
            zzabbVar.zzd();
            return map;
        }
        zzabbVar.zza();
        while (zzabbVar.zze()) {
            zzabbVar.zza();
            Object obj2 = this.zza.read(zzabbVar);
            if (map.put(obj2, this.zzb.read(zzabbVar)) != null) {
                throw new zzvk("duplicate key: ".concat(String.valueOf(obj2)));
            }
            zzabbVar.zzb();
        }
        zzabbVar.zzb();
        return map;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            zzabdVar.zzm();
            return;
        }
        zzabdVar.zzd();
        for (Map.Entry entry : map.entrySet()) {
            zzabdVar.zzf(String.valueOf(entry.getKey()));
            this.zzb.write(zzabdVar, entry.getValue());
        }
        zzabdVar.zze();
    }
}
