package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.jl5;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaix extends zzajc {
    private static final int[] zzb = {5512, 11025, 22050, 44100};
    private boolean zzc;
    private boolean zzd;
    private int zze;

    public zzaix(zzaia zzaiaVar) {
        super(zzaiaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zza(zzey zzeyVar) throws zzajb {
        if (this.zzc) {
            zzeyVar.zzk(1);
        } else {
            int iZzs = zzeyVar.zzs();
            int i2 = iZzs >> 4;
            this.zze = i2;
            if (i2 == 2) {
                int i3 = zzb[(iZzs >> 2) & 3];
                zzt zztVar = new zzt();
                zztVar.zzn("video/x-flv");
                zztVar.zzo(MimeTypes.AUDIO_MPEG);
                zztVar.zzH(1);
                zztVar.zzJ(i3);
                this.zza.zzD(zztVar.zzQ());
                this.zzd = true;
            } else if (i2 == 7 || i2 == 8) {
                zzt zztVar2 = new zzt();
                zztVar2.zzn("video/x-flv");
                zztVar2.zzo(i2 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW);
                zztVar2.zzH(1);
                zztVar2.zzJ(8000);
                this.zza.zzD(zztVar2.zzQ());
                this.zzd = true;
            } else if (i2 != 10) {
                throw new zzajb(jl5.j(new StringBuilder(String.valueOf(i2).length() + 28), "Audio format not supported: ", i2));
            }
            this.zzc = true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zzb(zzey zzeyVar, long j) throws zzat {
        if (this.zze == 2) {
            int iZzd = zzeyVar.zzd();
            zzaia zzaiaVar = this.zza;
            zzaiaVar.zzc(zzeyVar, iZzd);
            zzaiaVar.zze(j, 1, iZzd, 0, null);
            return true;
        }
        int iZzs = zzeyVar.zzs();
        if (iZzs != 0 || this.zzd) {
            if (this.zze == 10 && iZzs != 1) {
                return false;
            }
            int iZzd2 = zzeyVar.zzd();
            zzaia zzaiaVar2 = this.zza;
            zzaiaVar2.zzc(zzeyVar, iZzd2);
            zzaiaVar2.zze(j, 1, iZzd2, 0, null);
            return true;
        }
        int iZzd3 = zzeyVar.zzd();
        byte[] bArr = new byte[iZzd3];
        zzeyVar.zzm(bArr, 0, iZzd3);
        zzafl zzaflVarZza = zzafm.zza(bArr);
        zzt zztVar = new zzt();
        zztVar.zzn("video/x-flv");
        zztVar.zzo(MimeTypes.AUDIO_AAC);
        zztVar.zzk(zzaflVarZza.zzc);
        zztVar.zzH(zzaflVarZza.zzb);
        zztVar.zzJ(zzaflVarZza.zza);
        zztVar.zzr(Collections.singletonList(bArr));
        this.zza.zzD(zztVar.zzQ());
        this.zzd = true;
        return false;
    }
}
