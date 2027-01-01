package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.zg0;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzye implements zzvq {
    private static final zzvq zza;
    private static final zzvq zzb;
    private final zzwn zzc;
    private final ConcurrentMap zzd = new ConcurrentHashMap();

    static {
        byte[] bArr = null;
        zza = new zzyd(bArr);
        zzb = new zzyd(bArr);
    }

    public zzye(zzwn zzwnVar) {
        this.zzc = zzwnVar;
    }

    private static zzvr zzd(Class cls) {
        return (zzvr) cls.getAnnotation(zzvr.class);
    }

    private static Object zze(zzwn zzwnVar, Class cls) {
        return zzwnVar.zzb(zzaaz.zzd(cls), true).zza();
    }

    private final zzvq zzf(Class cls, zzvq zzvqVar) {
        zzvq zzvqVar2 = (zzvq) this.zzd.putIfAbsent(cls, zzvqVar);
        return zzvqVar2 != null ? zzvqVar2 : zzvqVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        zzvr zzvrVarZzd = zzd(zzaazVar.zza());
        if (zzvrVarZzd == null) {
            return null;
        }
        return zzb(this.zzc, zzuxVar, zzaazVar, zzvrVarZzd, true);
    }

    public final zzvp zzb(zzwn zzwnVar, zzux zzuxVar, zzaaz zzaazVar, zzvr zzvrVar, boolean z) {
        zzvj zzvjVar;
        zzvp zzvpVarZza;
        Object objZze = zze(zzwnVar, zzvrVar.zza());
        boolean z2 = objZze instanceof zzvp;
        boolean zZzb = zzvrVar.zzb();
        if (z2) {
            zzvpVarZza = (zzvp) objZze;
        } else if (objZze instanceof zzvq) {
            zzvq zzvqVarZzf = (zzvq) objZze;
            if (z) {
                zzvqVarZzf = zzf(zzaazVar.zza(), zzvqVarZzf);
            }
            zzvpVarZza = zzvqVarZzf.zza(zzuxVar, zzaazVar);
        } else {
            if (objZze instanceof zzvj) {
                zzvjVar = (zzvj) objZze;
            } else {
                if (!(objZze instanceof zzvb)) {
                    String name = objZze.getClass().getName();
                    String string = zzaazVar.toString();
                    StringBuilder sb = new StringBuilder(String.valueOf(string).length() + name.length() + 62 + 99);
                    dv9.x(sb, "Invalid attempt to bind an instance of ", name, " as a @JsonAdapter for ", string);
                    zg0.s(sb, ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                    return null;
                }
                zzvjVar = null;
            }
            zzzb zzzbVar = new zzzb(zzvjVar, objZze instanceof zzvb ? (zzvb) objZze : null, zzuxVar, zzaazVar, z ? zza : zzb, zZzb);
            zZzb = false;
            zzvpVarZza = zzzbVar;
        }
        return (zzvpVarZza == null || !zZzb) ? zzvpVarZza : zzvpVarZza.nullSafe();
    }

    public final boolean zzc(zzaaz zzaazVar, zzvq zzvqVar) {
        Objects.requireNonNull(zzaazVar);
        Objects.requireNonNull(zzvqVar);
        if (zzvqVar == zza) {
            return true;
        }
        Class clsZza = zzaazVar.zza();
        zzvq zzvqVar2 = (zzvq) this.zzd.get(clsZza);
        if (zzvqVar2 != null) {
            return zzvqVar2 == zzvqVar;
        }
        zzvr zzvrVarZzd = zzd(clsZza);
        if (zzvrVarZzd == null) {
            return false;
        }
        Class clsZza2 = zzvrVarZzd.zza();
        return zzvq.class.isAssignableFrom(clsZza2) && zzf(clsZza, (zzvq) zze(this.zzc, clsZza2)) == zzvqVar;
    }
}
