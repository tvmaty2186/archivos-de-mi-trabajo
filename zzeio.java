package com.google.android.gms.internal.ads;

import android.os.Binder;
import defpackage.zu5;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeio {
    private final zzher zza;
    private final zzeht zzb;
    private final zzioz zzc;

    public zzeio(zzher zzherVar, zzeht zzehtVar, zzioz zziozVar) {
        this.zza = zzherVar;
        this.zzb = zzehtVar;
        this.zzc = zziozVar;
    }

    private final zu5 zzg(final zzcch zzcchVar, zzeie zzeieVar, final zzeie zzeieVar2, final zzhdo zzhdoVar) {
        zu5 zu5VarZzh;
        String str = zzcchVar.zzd;
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(str)) {
            zu5VarZzh = zzheh.zzc(new zzeic(1));
        } else {
            zu5VarZzh = zzheh.zzh(zzeieVar.zza(zzcchVar), ExecutionException.class, zzein.zza, this.zza);
        }
        zzher zzherVar = this.zza;
        return (zzhdy) zzheh.zzh((zzhdy) zzheh.zzj((zzhdy) zzheh.zzj(zzhdy.zzw(zu5VarZzh), zzeig.zza, zzherVar), zzhdoVar, zzherVar), zzeic.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeih
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(zzeieVar2, zzcchVar, zzhdoVar, (zzeic) obj);
            }
        }, zzherVar);
    }

    public final zu5 zza(final zzcch zzcchVar) {
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeii
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                String str = new String(zzhca.zza((InputStream) obj), StandardCharsets.UTF_8);
                zzcch zzcchVar2 = zzcchVar;
                zzcchVar2.zzj = str;
                return zzheh.zza(zzcchVar2);
            }
        };
        final zzeht zzehtVar = this.zzb;
        Objects.requireNonNull(zzehtVar);
        return zzg(zzcchVar, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeif
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ zu5 zza(zzcch zzcchVar2) {
                return zzehtVar.zza(zzcchVar2);
            }
        }, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeij
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ zu5 zza(zzcch zzcchVar2) {
                return this.zza.zzd(zzcchVar2);
            }
        }, zzhdoVar);
    }

    public final zu5 zzb(zzcch zzcchVar) {
        return zzg(zzcchVar, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeil
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ zu5 zza(zzcch zzcchVar2) {
                return this.zza.zze(zzcchVar2);
            }
        }, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeim
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ zu5 zza(zzcch zzcchVar2) {
                return this.zza.zzf(zzcchVar2);
            }
        }, zzeik.zza);
    }

    public final /* synthetic */ zu5 zzc(zzeie zzeieVar, zzcch zzcchVar, zzhdo zzhdoVar, zzeic zzeicVar) {
        return zzheh.zzj(zzeieVar.zza(zzcchVar), zzhdoVar, this.zza);
    }

    public final /* synthetic */ zu5 zzd(zzcch zzcchVar) {
        return ((zzejt) this.zzc.zzb()).zzb(zzcchVar, Binder.getCallingUid());
    }

    public final /* synthetic */ zu5 zze(zzcch zzcchVar) {
        return this.zzb.zzd(zzcchVar.zzh);
    }

    public final /* synthetic */ zu5 zzf(zzcch zzcchVar) {
        return ((zzejt) this.zzc.zzb()).zzc(zzcchVar.zzh);
    }
}
