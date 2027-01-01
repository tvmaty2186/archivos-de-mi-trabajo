package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaeb implements zzaem {
    private final zzadx zza;
    private final zzaex zzb;
    private final boolean zzc;
    private final zzacf zzd;

    private zzaeb(zzaex zzaexVar, zzacf zzacfVar, zzadx zzadxVar) {
        this.zzb = zzaexVar;
        this.zzc = zzadxVar instanceof zzacp;
        this.zzd = zzacfVar;
        this.zza = zzadxVar;
    }

    public static zzaeb zzh(zzaex zzaexVar, zzacf zzacfVar, zzadx zzadxVar) {
        return new zzaeb(zzaexVar, zzacfVar, zzadxVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final Object zza() {
        zzadx zzadxVar = this.zza;
        return zzadxVar instanceof zzacs ? ((zzacs) zzadxVar).zzau() : zzadxVar.zzaM().zzao();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final boolean zzb(Object obj, Object obj2) {
        if (!((zzacs) obj).zzc.equals(((zzacs) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzacp) obj).zzb.equals(((zzacp) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final int zzc(Object obj) {
        int iHashCode = ((zzacs) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzacp) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzd(Object obj, Object obj2) {
        zzaeo.zzE(this.zzb, obj, obj2);
        if (this.zzc) {
            zzaeo.zzD(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final int zze(Object obj) {
        int iZzh = ((zzacs) obj).zzc.zzh();
        return this.zzc ? iZzh + ((zzacp) obj).zzb.zzf() : iZzh;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzf(Object obj, zzafk zzafkVar) throws IOException {
        Iterator itZzc = ((zzacp) obj).zzb.zzc();
        while (itZzc.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzc.next();
            zzaci zzaciVar = (zzaci) entry.getKey();
            if (zzaciVar.zzc() != zzafj.MESSAGE || zzaciVar.zzd() || zzaciVar.zze()) {
                j2b.h("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof zzadf) {
                zzafkVar.zzv(zzaciVar.zza(), ((zzadf) entry).zza().zzc());
            } else {
                zzafkVar.zzv(zzaciVar.zza(), entry.getValue());
            }
        }
        ((zzacs) obj).zzc.zzf(zzafkVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzg(Object obj, zzaeh zzaehVar, zzace zzaceVar) throws IOException {
        this.zzb.zzh(obj);
        throw null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzj(Object obj, byte[] bArr, int i2, int i3, zzabj zzabjVar) throws IOException {
        zzacs zzacsVar = (zzacs) obj;
        if (zzacsVar.zzc == zzaey.zza()) {
            zzacsVar.zzc = zzaey.zzb();
        }
        throw null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final void zzk(Object obj) {
        this.zzb.zzj(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaem
    public final boolean zzl(Object obj) {
        return ((zzacp) obj).zzb.zze();
    }
}
