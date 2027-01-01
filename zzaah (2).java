package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaah extends zzaba implements Comparable {
    private final int zze;
    private final boolean zzf;

    @Nullable
    private final String zzg;
    private final zzaaw zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final int zzu;
    private final boolean zzv;
    private final boolean zzw;
    private final boolean zzx;

    public zzaah(int i2, zzbg zzbgVar, int i3, zzaaw zzaawVar, int i4, boolean z, zzgwa zzgwaVar, int i5) {
        int i6;
        int iZzl;
        int iHashCode;
        int iZzl2;
        boolean z2;
        super(i2, zzbgVar, i3);
        this.zzh = zzaawVar;
        int i7 = 1;
        int i8 = true != zzaawVar.zzT ? 16 : 24;
        this.zzg = zzabi.zzk(this.zzd.zzd);
        this.zzi = zznk.zzad(i4, false);
        int i9 = 0;
        while (true) {
            i6 = Integer.MAX_VALUE;
            if (i9 >= zzaawVar.zzq.size()) {
                iZzl = 0;
                i9 = Integer.MAX_VALUE;
                break;
            } else {
                iZzl = zzabi.zzl(this.zzd, (String) zzaawVar.zzq.get(i9), false);
                if (iZzl > 0) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.zzk = i9;
        this.zzj = iZzl;
        this.zzl = zzabi.zzo(this.zzd.zzf, 0);
        this.zzm = zzabi.zzp(this.zzd, zzaawVar.zzr);
        zzv zzvVar = this.zzd;
        int i10 = zzvVar.zzf;
        this.zzn = i10 == 0 || (i10 & 1) != 0;
        this.zzq = 1 == (zzvVar.zze & 1);
        String str = zzvVar.zzp;
        this.zzx = str != null && ((iHashCode = str.hashCode()) == -2123537834 ? str.equals(MimeTypes.AUDIO_E_AC3_JOC) : !(iHashCode == 187078297 ? !str.equals("audio/ac4") : !(iHashCode == 1504698186 && str.equals("audio/iamf"))));
        int i11 = zzvVar.zzI;
        this.zzr = i11;
        this.zzs = zzvVar.zzK;
        int i12 = zzvVar.zzj;
        this.zzt = i12;
        this.zzf = (i12 == -1 || i12 <= zzaawVar.zzu) && (i11 == -1 || i11 <= zzaawVar.zzt) && zzgwaVar.zza(zzvVar);
        String str2 = zzfq.zza;
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
            strArrSplit[i13] = zzfq.zzi(strArrSplit[i13]);
        }
        int i14 = 0;
        while (true) {
            if (i14 >= strArrSplit.length) {
                iZzl2 = 0;
                i14 = Integer.MAX_VALUE;
                break;
            } else {
                iZzl2 = zzabi.zzl(this.zzd, strArrSplit[i14], false);
                if (iZzl2 > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.zzo = i14;
        this.zzp = iZzl2;
        for (int i15 = 0; i15 < zzaawVar.zzv.size(); i15++) {
            String str3 = this.zzd.zzp;
            if (str3 != null && str3.equals(zzaawVar.zzv.get(i15))) {
                i6 = i15;
                break;
            }
        }
        this.zzu = i6;
        this.zzv = (i4 & 384) == 128;
        this.zzw = (i4 & 64) == 64;
        zzaaw zzaawVar2 = this.zzh;
        if (zznk.zzad(i4, zzaawVar2.zzV) && ((z2 = this.zzf) || zzaawVar2.zzO)) {
            int i16 = zzaawVar2.zzw.zzb;
            if (zznk.zzad(i4, false) && z2 && this.zzd.zzj != -1 && ((zzaawVar2.zzX || !z) && (i8 & i4) != 0)) {
                i7 = 2;
            }
        } else {
            i7 = 0;
        }
        this.zze = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzaah zzaahVar) {
        boolean z = this.zzf;
        zzhav zzhavVarZza = (z && this.zzi) ? zzabi.zzc : zzabi.zzc.zza();
        zzgyo zzgyoVarZza = zzgyo.zzg().zzd(this.zzi, zzaahVar.zzi).zza(Integer.valueOf(this.zzk), Integer.valueOf(zzaahVar.zzk), zzhav.zzb().zza()).zzb(this.zzj, zzaahVar.zzj).zzb(this.zzl, zzaahVar.zzl).zza(Integer.valueOf(this.zzm), Integer.valueOf(zzaahVar.zzm), zzhav.zzb().zza()).zzd(this.zzq, zzaahVar.zzq).zzd(this.zzn, zzaahVar.zzn).zza(Integer.valueOf(this.zzo), Integer.valueOf(zzaahVar.zzo), zzhav.zzb().zza()).zzb(this.zzp, zzaahVar.zzp).zzd(z, zzaahVar.zzf).zza(Integer.valueOf(this.zzu), Integer.valueOf(zzaahVar.zzu), zzhav.zzb().zza());
        boolean z2 = this.zzh.zzF;
        zzgyo zzgyoVarZza2 = zzgyoVarZza.zzd(this.zzv, zzaahVar.zzv).zzd(this.zzw, zzaahVar.zzw).zzd(this.zzx, zzaahVar.zzx).zza(Integer.valueOf(this.zzr), Integer.valueOf(zzaahVar.zzr), zzhavVarZza).zza(Integer.valueOf(this.zzs), Integer.valueOf(zzaahVar.zzs), zzhavVarZza);
        if (Objects.equals(this.zzg, zzaahVar.zzg)) {
            zzgyoVarZza2 = zzgyoVarZza2.zza(Integer.valueOf(this.zzt), Integer.valueOf(zzaahVar.zzt), zzhavVarZza);
        }
        return zzgyoVarZza2.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final /* bridge */ /* synthetic */ boolean zzc(zzaba zzabaVar) {
        String str;
        int i2;
        zzaah zzaahVar = (zzaah) zzabaVar;
        boolean z = this.zzh.zzR;
        zzv zzvVar = this.zzd;
        int i3 = zzvVar.zzI;
        if (i3 == -1) {
            return false;
        }
        zzv zzvVar2 = zzaahVar.zzd;
        return i3 == zzvVar2.zzI && (str = zzvVar.zzp) != null && TextUtils.equals(str, zzvVar2.zzp) && (i2 = zzvVar.zzK) != -1 && i2 == zzvVar2.zzK && this.zzv == zzaahVar.zzv && this.zzw == zzaahVar.zzw;
    }
}
