package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzps implements zzpu {
    private final String zza;
    private final zzyv zzb;
    private final zzaby zzc;
    private final zzvn zzd;
    private final Integer zze;
    private final int zzf;

    private zzps(String str, zzaby zzabyVar, zzvn zzvnVar, int i2, Integer num) {
        this.zza = str;
        this.zzb = zzqd.zza(str);
        this.zzc = zzabyVar;
        this.zzd = zzvnVar;
        this.zzf = i2;
        this.zze = num;
    }

    public static zzps zzf(String str, zzaby zzabyVar, zzvn zzvnVar, int i2, Integer num) throws GeneralSecurityException {
        if (i2 == 5) {
            if (num != null) {
                j2b.m("Keys with output prefix type raw should not have an id requirement.");
                return null;
            }
        } else if (num == null) {
            j2b.m("Keys with output prefix type different from raw should have an id requirement.");
            return null;
        }
        return new zzps(str, zzabyVar, zzvnVar, i2, num);
    }

    public final zzvn zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.pal.zzpu
    public final zzyv zzb() {
        return this.zzb;
    }

    public final zzaby zzc() {
        return this.zzc;
    }

    public final Integer zzd() {
        return this.zze;
    }

    public final String zze() {
        return this.zza;
    }

    public final int zzg() {
        return this.zzf;
    }
}
