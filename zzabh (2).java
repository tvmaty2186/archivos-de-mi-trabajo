package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzabh extends zzaba {
    private final boolean zze;
    private final zzaaw zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final boolean zzv;
    private final int zzw;
    private final boolean zzx;

    @Nullable
    private final String zzy;

    /* JADX WARN: Code duplicated, block: B:127:0x018c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0197  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:33:0x004d  */
    public zzabh(int i2, zzbg zzbgVar, int i3, zzaaw zzaawVar, int i4, @Nullable String str, int i5, boolean z) {
        boolean z2;
        boolean z3;
        int i6;
        int iZzl;
        boolean z4;
        int i7;
        boolean z5;
        boolean z6;
        int i8;
        zzv zzvVar;
        int i9;
        int i10;
        int i11;
        zzv zzvVar2;
        int i12;
        int i13;
        int i14;
        super(i2, zzbgVar, i3);
        this.zzf = zzaawVar;
        int i15 = 1;
        int i16 = true != zzaawVar.zzM ? 16 : 24;
        if (!z || (((i12 = (zzvVar2 = this.zzd).zzw) != -1 && i12 > zzaawVar.zza) || ((i13 = zzvVar2.zzx) != -1 && i13 > zzaawVar.zzb))) {
            z2 = false;
        } else {
            float f = zzvVar2.zzA;
            if ((f == -1.0f || f <= zzaawVar.zzc) && ((i14 = zzvVar2.zzj) == -1 || i14 <= zzaawVar.zzd)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.zze = z2;
        if (!z || (((i9 = (zzvVar = this.zzd).zzw) != -1 && i9 < 0) || ((i10 = zzvVar.zzx) != -1 && i10 < 0))) {
            z3 = false;
        } else {
            float f2 = zzvVar.zzA;
            if ((f2 == -1.0f || f2 >= 0.0f) && ((i11 = zzvVar.zzj) == -1 || i11 >= 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.zzg = z3;
        this.zzh = zznk.zzad(i4, false);
        zzv zzvVar3 = this.zzd;
        float f3 = zzvVar3.zzA;
        this.zzi = f3 != -1.0f && f3 >= 10.0f;
        this.zzj = zzvVar3.zzj;
        this.zzk = zzvVar3.zzc();
        int i17 = 0;
        while (true) {
            i6 = Integer.MAX_VALUE;
            if (i17 >= zzaawVar.zzo.size()) {
                iZzl = 0;
                i17 = Integer.MAX_VALUE;
                break;
            } else {
                iZzl = zzabi.zzl(this.zzd, (String) zzaawVar.zzo.get(i17), false);
                if (iZzl > 0) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        this.zzm = i17;
        this.zzn = iZzl;
        this.zzo = zzabi.zzo(this.zzd.zzf, 0);
        int i18 = this.zzd.zzf;
        this.zzq = i18 == 0 || (i18 & 1) != 0;
        this.zzr = zzabi.zzl(this.zzd, str, zzabi.zzk(str) == null);
        zzv zzvVar4 = this.zzd;
        String str2 = zzvVar4.zzp;
        int i19 = i4 & 384;
        int i20 = 256;
        if (i19 == 256) {
            String strZzg = zzwp.zzg(zzvVar4);
            str2 = strZzg != null ? strZzg : str2;
            i19 = 256;
        }
        for (int i21 = 0; i21 < zzaawVar.zzm.size(); i21++) {
            if (str2 != null && str2.equals(zzaawVar.zzm.get(i21))) {
                i6 = i21;
                break;
            }
        }
        this.zzl = i6;
        this.zzp = zzabi.zzp(this.zzd, zzaawVar.zzn);
        if (i19 == 128) {
            z4 = true;
            i20 = i19;
        } else if (i19 == 256) {
            z4 = true;
        } else {
            i20 = i19;
            z4 = false;
        }
        this.zzt = z4;
        boolean z7 = i20 == 128;
        this.zzu = z7;
        this.zzv = (i4 & 64) == 64;
        this.zzy = str2;
        if (str2 != null) {
            switch (str2) {
                case "video/dolby-vision":
                    i7 = 5;
                    break;
                case "video/av01":
                    i7 = 4;
                    break;
                case "video/hevc":
                    i7 = 3;
                    break;
                case "video/avc":
                    i7 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i7 = 2;
                    break;
                default:
                    i7 = 0;
                    break;
            }
        } else {
            i7 = 0;
        }
        this.zzw = i7;
        if (z7) {
            zzi zziVar = this.zzd.zzG;
            zzi zziVar2 = zzi.zza;
            if (zziVar == null || !((i8 = zziVar.zzd) == 7 || i8 == 6)) {
                z5 = false;
            } else {
                z5 = true;
            }
        } else {
            z5 = false;
        }
        this.zzx = z5;
        zzv zzvVar5 = this.zzd;
        if ((zzvVar5.zzf & 16384) != 0) {
            i15 = 0;
        } else {
            zzaaw zzaawVar2 = this.zzf;
            if (!zznk.zzad(i4, zzaawVar2.zzV) || (!(z6 = this.zze) && !zzaawVar2.zzK)) {
                i15 = 0;
            } else if (zznk.zzad(i4, false) && this.zzg && z6 && zzvVar5.zzj != -1 && (i16 & i4) != 0) {
                i15 = 2;
            }
        }
        this.zzs = i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzi(zzabh zzabhVar, zzabh zzabhVar2) {
        return zzgyo.zzg().zzd(zzabhVar.zzh, zzabhVar2.zzh).zza(Integer.valueOf(zzabhVar.zzm), Integer.valueOf(zzabhVar2.zzm), zzhav.zzb().zza()).zzb(zzabhVar.zzn, zzabhVar2.zzn).zzb(zzabhVar.zzo, zzabhVar2.zzo).zza(Integer.valueOf(zzabhVar.zzp), Integer.valueOf(zzabhVar2.zzp), zzhav.zzb().zza()).zzd(zzabhVar.zzq, zzabhVar2.zzq).zzb(zzabhVar.zzr, zzabhVar2.zzr).zzd(zzabhVar.zzi, zzabhVar2.zzi).zzd(zzabhVar.zze, zzabhVar2.zze).zzd(zzabhVar.zzg, zzabhVar2.zzg).zza(Integer.valueOf(zzabhVar.zzl), Integer.valueOf(zzabhVar2.zzl), zzhav.zzb().zza()).zzd(zzabhVar.zzt, zzabhVar2.zzt).zzd(zzabhVar.zzv, zzabhVar2.zzv).zze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzj(zzabh zzabhVar, zzabh zzabhVar2) {
        zzhav zzhavVarZza = (zzabhVar.zze && zzabhVar.zzh) ? zzabi.zzc : zzabi.zzc.zza();
        zzgyo zzgyoVarZzg = zzgyo.zzg();
        boolean z = zzabhVar.zzf.zzF;
        zzgyo zzgyoVarZza = zzgyoVarZzg.zzd(zzabhVar.zzx, zzabhVar2.zzx).zza(Integer.valueOf(zzabhVar.zzk), Integer.valueOf(zzabhVar2.zzk), zzhavVarZza);
        if (zzabhVar.zzt && zzabhVar.zzv) {
            zzgyoVarZza = zzgyoVarZza.zzb(zzabhVar.zzw, zzabhVar2.zzw);
        }
        return zzgyoVarZza.zzd(zzabhVar.zzu, zzabhVar2.zzu).zza(Integer.valueOf(zzabhVar.zzj), Integer.valueOf(zzabhVar2.zzj), zzhavVarZza).zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final int zza() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final /* bridge */ /* synthetic */ boolean zzc(zzaba zzabaVar) {
        zzabh zzabhVar = (zzabh) zzabaVar;
        if (!Objects.equals(this.zzy, zzabhVar.zzy)) {
            return false;
        }
        boolean z = this.zzf.zzN;
        return this.zzt == zzabhVar.zzt && this.zzv == zzabhVar.zzv;
    }
}
