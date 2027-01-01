package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhql {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public zzhql(zzhqm zzhqmVar) {
        this.zza = new HashMap(zzhqmVar.zzg());
        this.zzb = new HashMap(zzhqmVar.zzh());
        this.zzc = new HashMap(zzhqmVar.zzi());
        this.zzd = new HashMap(zzhqmVar.zzj());
    }

    public final zzhql zza(zzhoq zzhoqVar) throws GeneralSecurityException {
        Map map = this.zza;
        if (!map.containsKey(zzhoqVar.zzb())) {
            map.put(zzhoqVar.zzb(), zzhoqVar);
            return this;
        }
        zzhoq zzhoqVar2 = (zzhoq) map.get(zzhoqVar.zzb());
        if (zzhoqVar2.equals(zzhoqVar) && zzhoqVar.equals(zzhoqVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzhoqVar.zzb().toString()));
    }

    public final zzhql zzb(zzhon zzhonVar) throws GeneralSecurityException {
        Map map = this.zzb;
        String strZzb = zzhonVar.zzb();
        if (!map.containsKey(strZzb)) {
            map.put(strZzb, zzhonVar);
            return this;
        }
        zzhon zzhonVar2 = (zzhon) map.get(strZzb);
        if (zzhonVar2.equals(zzhonVar) && zzhonVar.equals(zzhonVar2)) {
            return this;
        }
        j2b.m("Attempt to register non-equal parser for already existing object of type: ".concat(strZzb));
        return null;
    }

    public final zzhql zzc(zzhpu zzhpuVar) throws GeneralSecurityException {
        Map map = this.zzc;
        if (!map.containsKey(zzhpuVar.zzb())) {
            map.put(zzhpuVar.zzb(), zzhpuVar);
            return this;
        }
        zzhpu zzhpuVar2 = (zzhpu) map.get(zzhpuVar.zzb());
        if (zzhpuVar2.equals(zzhpuVar) && zzhpuVar.equals(zzhpuVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzhpuVar.zzb().toString()));
    }

    public final zzhql zzd(zzhpr zzhprVar) throws GeneralSecurityException {
        Map map = this.zzd;
        String strZzb = zzhprVar.zzb();
        if (!map.containsKey(strZzb)) {
            map.put(strZzb, zzhprVar);
            return this;
        }
        zzhpr zzhprVar2 = (zzhpr) map.get(strZzb);
        if (zzhprVar2.equals(zzhprVar) && zzhprVar.equals(zzhprVar2)) {
            return this;
        }
        j2b.m("Attempt to register non-equal parser for already existing object of type: ".concat(strZzb));
        return null;
    }

    public final /* synthetic */ Map zze() {
        return this.zza;
    }

    public final /* synthetic */ Map zzf() {
        return this.zzb;
    }

    public final /* synthetic */ Map zzg() {
        return this.zzc;
    }

    public final /* synthetic */ Map zzh() {
        return this.zzd;
    }

    public zzhql() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
    }
}
