package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zznm {
    private final zzni zza;
    private final int zzb;

    @Nullable
    private final zzni zzc;
    private int zzd = 0;
    private boolean zze = false;
    private boolean zzf = false;

    public zznm(zzni zzniVar, @Nullable zzni zzniVar2, int i2) {
        this.zza = zzniVar;
        this.zzb = i2;
        this.zzc = zzniVar2;
    }

    private final boolean zzO() {
        int i2 = this.zzd;
        return i2 == 2 || i2 == 5;
    }

    private final boolean zzP() {
        int i2 = this.zzd;
        return i2 == 3 || i2 == 4;
    }

    private final boolean zzQ(zzmk zzmkVar, @Nullable zzni zzniVar) {
        if (zzniVar == null) {
            return true;
        }
        zzzm[] zzzmVarArr = zzmkVar.zzc;
        int i2 = this.zzb;
        zzzm zzzmVar = zzzmVarArr[i2];
        if (zzniVar.zzcW() != null) {
            if (zzniVar.zzcW() == zzzmVar) {
                if (zzzmVar != null && !zzniVar.zzcX()) {
                    zzmkVar.zzp();
                    boolean z = zzmkVar.zzg.zzf;
                }
            }
            for (zzmk zzmkVarZzp = zzmkVar.zzp(); zzmkVarZzp != null; zzmkVarZzp = zzmkVarZzp.zzp()) {
                if (Objects.equals(zzmkVarZzp.zzc[i2], zzniVar.zzcW())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    private final void zzR(boolean z) throws zzjr {
        if (z) {
            zzni zzniVar = this.zzc;
            zzniVar.getClass();
            zzniVar.zzx(17, this.zza);
        } else {
            zzni zzniVar2 = this.zza;
            zzni zzniVar3 = this.zzc;
            zzniVar3.getClass();
            zzniVar2.zzx(17, zzniVar3);
        }
    }

    private final void zzS(zzni zzniVar, zzzm zzzmVar, zzjp zzjpVar, long j, boolean z) throws zzjr {
        if (zzX(zzniVar)) {
            if (zzzmVar != zzniVar.zzcW()) {
                zzT(zzniVar, zzjpVar);
            } else if (z) {
                zzniVar.zzp(j, true);
            }
        }
    }

    private final void zzT(zzni zzniVar, zzjp zzjpVar) {
        boolean z = true;
        if (this.zza != zzniVar && this.zzc != zzniVar) {
            z = false;
        }
        zzgvz.zzh(z);
        if (zzX(zzniVar)) {
            zzjpVar.zze(zzniVar);
            zzZ(zzniVar);
            zzniVar.zzr();
        }
    }

    private final void zzU(boolean z) {
        if (z) {
            if (this.zze) {
                this.zza.zzs();
                this.zze = false;
                return;
            }
            return;
        }
        if (this.zzf) {
            zzni zzniVar = this.zzc;
            zzniVar.getClass();
            zzniVar.zzs();
            this.zzf = false;
        }
    }

    private final int zzV(@Nullable zzni zzniVar, zzmk zzmkVar, zzabs zzabsVar, zzjp zzjpVar) throws zzjr {
        if (zzniVar != null && zzX(zzniVar)) {
            zzni zzniVar2 = this.zza;
            boolean z = zzniVar != zzniVar2;
            if ((zzniVar != zzniVar2 || !zzO()) && (zzniVar != this.zzc || !zzP())) {
                zzzm zzzmVarZzcW = zzniVar.zzcW();
                zzzm[] zzzmVarArr = zzmkVar.zzc;
                int i2 = this.zzb;
                zzzm zzzmVar = zzzmVarArr[i2];
                boolean zZza = zzabsVar.zza(i2);
                if (zZza && zzzmVarZzcW == zzzmVar) {
                    return 1;
                }
                if (!zzniVar.zzm()) {
                    zzv[] zzvVarArrZzW = zzW(zzabsVar.zzc[i2]);
                    zzzm zzzmVar2 = zzzmVarArr[i2];
                    zzzmVar2.getClass();
                    zzniVar.zzcV(zzvVarArrZzW, zzzmVar2, zzmkVar.zzc(), zzmkVar.zza(), zzmkVar.zzg.zza);
                    return 3;
                }
                if (!zzniVar.zzac()) {
                    return 0;
                }
                zzT(zzniVar, zzjpVar);
                if (!zZza || zzc()) {
                    zzU(!z);
                }
                return 1;
            }
        }
        return 1;
    }

    private static zzv[] zzW(@Nullable zzabk zzabkVar) {
        int iZze = zzabkVar != null ? zzabkVar.zze() : 0;
        zzv[] zzvVarArr = new zzv[iZze];
        for (int i2 = 0; i2 < iZze; i2++) {
            zzabkVar.getClass();
            zzvVarArr[i2] = zzabkVar.zzb(i2);
        }
        return zzvVarArr;
    }

    private static boolean zzX(zzni zzniVar) {
        return zzniVar.zze() != 0;
    }

    @Nullable
    private final zzni zzY(@Nullable zzmk zzmkVar) {
        if (zzmkVar != null) {
            int i2 = this.zzb;
            zzzm[] zzzmVarArr = zzmkVar.zzc;
            if (zzzmVarArr[i2] != null) {
                zzni zzniVar = this.zza;
                zzzm zzzmVarZzcW = zzniVar.zzcW();
                zzzm zzzmVar = zzzmVarArr[i2];
                if (zzzmVarZzcW == zzzmVar) {
                    return zzniVar;
                }
                zzni zzniVar2 = this.zzc;
                if (zzniVar2 != null && zzniVar2.zzcW() == zzzmVar) {
                    return zzniVar2;
                }
            }
        }
        return null;
    }

    private static final void zzZ(zzni zzniVar) {
        if (zzniVar.zze() == 2) {
            zzniVar.zzq();
        }
    }

    private static final void zzaa(zzni zzniVar, long j) {
        zzniVar.zzl();
        if (zzniVar instanceof zzaab) {
            throw null;
        }
    }

    public final void zzA(zzjp zzjpVar) throws zzjr {
        zzT(this.zza, zzjpVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            int i2 = this.zzd;
            boolean z = i2 == 5 || i2 == 1 || i2 == 3;
            zzT(zzniVar, zzjpVar);
            zzU(false);
            if (z) {
                zzR(true);
            }
        }
        this.zzd = 0;
    }

    public final void zzB() throws zzjr {
        int i2 = this.zzd;
        if (i2 == 4 || i2 == 5) {
            zzR(i2 == 5);
            this.zzd = this.zzd == 5 ? 0 : 1;
        } else if (i2 == 2) {
            this.zzd = 0;
        } else if (i2 == 3) {
            this.zzd = 1;
        }
    }

    public final void zzC(zzjp zzjpVar) {
        boolean z;
        zzni zzniVar;
        if (zzc()) {
            int i2 = this.zzd;
            if (i2 == 5) {
                z = true;
            } else if (i2 == 2) {
                i2 = 2;
                z = true;
            } else {
                z = false;
            }
            int i3 = (i2 == 5 || i2 == 3) ? 1 : 0;
            try {
                if (z) {
                    zzniVar = this.zza;
                } else {
                    zzniVar = this.zzc;
                    if (zzniVar == null) {
                        throw null;
                    }
                }
                zzT(zzniVar, zzjpVar);
            } catch (RuntimeException e) {
                zzeh.zzf("RendererHolder", "Disable prewarming failed.", e);
            }
            try {
                zzU(z);
            } catch (RuntimeException e2) {
                zzeh.zzf("RendererHolder", "Reset prewarming failed.", e2);
            }
            this.zzd = i3;
        }
    }

    public final void zzD(zzzm zzzmVar, zzjp zzjpVar, long j, boolean z) throws zzjr {
        zzS(this.zza, zzzmVar, zzjpVar, j, z);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzS(zzniVar, zzzmVar, zzjpVar, j, z);
        }
    }

    public final void zzE(zzmk zzmkVar, long j, boolean z) throws zzjr {
        zzni zzniVarZzY = zzY(zzmkVar);
        if (zzniVarZzY != null) {
            zzniVarZzY.zzp(j, z);
        }
    }

    public final boolean zzF(zzmk zzmkVar, long j) {
        zzni zzniVarZzY = zzY(zzmkVar);
        return zzniVarZzY != null && zzniVarZzY.zzX(j);
    }

    public final void zzG() {
        if (!zzX(this.zza)) {
            zzU(true);
        }
        zzni zzniVar = this.zzc;
        if (zzniVar == null || zzX(zzniVar)) {
            return;
        }
        zzU(false);
    }

    public final int zzH(zzmk zzmkVar, zzabs zzabsVar, zzjp zzjpVar) throws zzjr {
        int iZzV = zzV(this.zza, zzmkVar, zzabsVar, zzjpVar);
        return iZzV == 1 ? zzV(this.zzc, zzmkVar, zzabsVar, zzjpVar) : iZzV;
    }

    public final void zzI() {
        this.zza.zzt();
        this.zze = false;
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzt();
            this.zzf = false;
        }
    }

    public final void zzJ(@Nullable Object obj) throws zzjr {
        if (zze() != 2) {
            return;
        }
        int i2 = this.zzd;
        if (i2 != 5 && i2 != 3 && i2 != 1) {
            this.zza.zzx(1, obj);
            return;
        }
        zzni zzniVar = this.zzc;
        zzniVar.getClass();
        zzniVar.zzx(1, obj);
    }

    public final void zzK(zzaeh zzaehVar) throws zzjr {
        if (zze() != 2) {
            zze();
            return;
        }
        this.zza.zzx(7, zzaehVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzx(7, zzaehVar);
        }
    }

    public final void zzL(float f) throws zzjr {
        if (zze() != 1) {
            return;
        }
        zzni zzniVar = this.zza;
        Float fValueOf = Float.valueOf(f);
        zzniVar.zzx(2, fValueOf);
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 != null) {
            zzniVar2.zzx(2, fValueOf);
        }
    }

    public final void zzM(int i2) throws zzjr {
        if (zze() == 1 || zze() == 2) {
            zzni zzniVar = this.zza;
            Integer numValueOf = Integer.valueOf(i2);
            zzniVar.zzx(10, numValueOf);
            zzni zzniVar2 = this.zzc;
            if (zzniVar2 != null) {
                zzniVar2.zzx(10, numValueOf);
            }
        }
    }

    public final boolean zzN() {
        int i2 = this.zzd;
        if (i2 == 0 || i2 == 2 || i2 == 5) {
            return zzX(this.zza);
        }
        zzni zzniVar = this.zzc;
        zzniVar.getClass();
        return zzX(zzniVar);
    }

    public final boolean zza() {
        return this.zzc != null;
    }

    public final void zzb() {
        int i2;
        zzgvz.zzh(!zzc());
        if (zzX(this.zza)) {
            i2 = 4;
        } else {
            zzni zzniVar = this.zzc;
            if (zzniVar == null || !zzX(zzniVar)) {
                i2 = this.zzd == 0 ? 2 : 3;
            } else {
                i2 = 5;
            }
        }
        this.zzd = i2;
    }

    public final boolean zzc() {
        return zzO() || zzP();
    }

    public final int zzd() {
        zzni zzniVar = this.zzc;
        boolean zZzX = zzX(this.zza);
        int i2 = 0;
        if (zzniVar != null && zzX(zzniVar)) {
            i2 = 1;
        }
        return (zZzX ? 1 : 0) + i2;
    }

    public final int zze() {
        return this.zza.zza();
    }

    public final long zzf(@Nullable zzmk zzmkVar) {
        zzni zzniVarZzY = zzY(zzmkVar);
        Objects.requireNonNull(zzniVarZzY);
        return zzniVarZzY.zzk();
    }

    public final boolean zzg(zzmk zzmkVar) {
        zzni zzniVarZzY = zzY(zzmkVar);
        zzniVarZzY.getClass();
        return zzniVarZzY.zzcX();
    }

    public final void zzh(zzmk zzmkVar, long j) {
        zzni zzniVarZzY = zzY(zzmkVar);
        zzniVarZzY.getClass();
        zzaa(zzniVarZzY, j);
    }

    public final void zzi(zzabs zzabsVar, zzabs zzabsVar2, long j) {
        int i2;
        int i3 = this.zzb;
        boolean zZza = zzabsVar.zza(i3);
        boolean zZza2 = zzabsVar2.zza(i3);
        zzni zzniVar = this.zzc;
        if (zzniVar == null || (i2 = this.zzd) == 4 || i2 == 3 || (i2 == 0 && zzX(this.zza))) {
            zzniVar = this.zza;
        }
        if (!zZza || zzniVar.zzm()) {
            return;
        }
        zze();
        zznl zznlVar = zzabsVar.zzb[i3];
        zznl zznlVar2 = zzabsVar2.zzb[i3];
        if (zZza2 && Objects.equals(zznlVar2, zznlVar) && !zzc()) {
            return;
        }
        zzaa(zzniVar, j);
    }

    public final void zzj(long j) {
        int i2;
        int i3;
        zzni zzniVar = this.zza;
        if (zzX(zzniVar) && (i3 = this.zzd) != 5 && i3 != 2) {
            zzaa(zzniVar, j);
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2) || (i2 = this.zzd) == 4 || i2 == 3) {
            return;
        }
        zzaa(zzniVar2, j);
    }

    public final long zzk(long j, long j2) {
        zzni zzniVar = this.zza;
        long jZzW = zzX(zzniVar) ? zzniVar.zzW(j, j2) : Long.MAX_VALUE;
        zzni zzniVar2 = this.zzc;
        return (zzniVar2 == null || !zzX(zzniVar2)) ? jZzW : Math.min(jZzW, zzniVar2.zzW(j, j2));
    }

    public final void zzl() {
        zzni zzniVar = this.zza;
        if (zzX(zzniVar)) {
            zzniVar.zzZ();
            return;
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2)) {
            return;
        }
        zzniVar2.zzZ();
    }

    public final void zzm(float f, float f2) throws zzjr {
        this.zza.zzY(f, f2);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzY(f, f2);
        }
    }

    public final void zzn(zzbf zzbfVar) {
        this.zza.zzo(zzbfVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzo(zzbfVar);
        }
    }

    public final boolean zzo() {
        zzni zzniVar = this.zza;
        boolean zZzac = zzX(zzniVar) ? zzniVar.zzac() : true;
        zzni zzniVar2 = this.zzc;
        return (zzniVar2 == null || !zzX(zzniVar2)) ? zZzac : zzniVar2.zzac() & zZzac;
    }

    public final boolean zzp(@Nullable zzmk zzmkVar) {
        return zzY(zzmkVar) != null;
    }

    public final boolean zzq(zzmk zzmkVar) {
        return (zzO() && zzY(zzmkVar) == this.zza) || (zzP() && zzY(zzmkVar) == this.zzc);
    }

    public final boolean zzr(zzmk zzmkVar) {
        return zzQ(zzmkVar, this.zza) && zzQ(zzmkVar, this.zzc);
    }

    public final void zzs(long j, long j2) throws zzjr {
        zzni zzniVar = this.zza;
        if (zzX(zzniVar)) {
            zzniVar.zzaa(j, j2);
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2)) {
            return;
        }
        zzniVar2.zzaa(j, j2);
    }

    public final boolean zzt(zzmk zzmkVar) {
        zzni zzniVarZzY = zzY(zzmkVar);
        return zzniVarZzY == null || zzniVarZzY.zzcX() || zzniVarZzY.zzab() || zzniVarZzY.zzac();
    }

    public final void zzu(zzmk zzmkVar) throws IOException {
        zzni zzniVarZzY = zzY(zzmkVar);
        zzniVarZzY.getClass();
        zzniVarZzY.zzn();
    }

    public final void zzv() throws zzjr {
        zzni zzniVar = this.zza;
        if (zzniVar.zze() == 1 && this.zzd != 5) {
            zzniVar.zzcU();
            return;
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || zzniVar2.zze() != 1 || this.zzd == 4) {
            return;
        }
        zzniVar2.zzcU();
    }

    public final void zzw() {
        zzni zzniVar = this.zza;
        if (zzX(zzniVar)) {
            zzZ(zzniVar);
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2)) {
            return;
        }
        zzZ(zzniVar2);
    }

    public final void zzx(zznl zznlVar, zzabk zzabkVar, zzzm zzzmVar, long j, boolean z, boolean z2, long j2, long j3, zzxt zzxtVar, zzjp zzjpVar) throws zzjr {
        zzv[] zzvVarArrZzW = zzW(zzabkVar);
        int i2 = this.zzd;
        if (i2 == 0 || i2 == 2 || i2 == 5) {
            this.zze = true;
            zzni zzniVar = this.zza;
            zzniVar.zzf(zznlVar, zzvVarArrZzW, zzzmVar, j, z, z2, j2, j3, zzxtVar);
            zzjpVar.zzd(zzniVar);
            return;
        }
        this.zzf = true;
        zzni zzniVar2 = this.zzc;
        zzniVar2.getClass();
        zzniVar2.zzf(zznlVar, zzvVarArrZzW, zzzmVar, j, z, z2, j2, j3, zzxtVar);
        zzjpVar.zzd(zzniVar2);
    }

    public final void zzy(int i2, @Nullable Object obj, zzmk zzmkVar) throws zzjr {
        zzni zzniVarZzY = zzY(zzmkVar);
        zzniVarZzY.getClass();
        zzniVarZzY.zzx(11, obj);
    }

    public final void zzz(@Nullable zznp zznpVar) throws zzjr {
        this.zza.zzx(18, zznpVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzx(18, zznpVar);
        }
    }
}
