package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.annotation.Nullable;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzapk {

    @Nullable
    private String zza;
    private int zzb;
    private boolean zzc;
    private int zzd;
    private boolean zze;
    private float zzk;

    @Nullable
    private String zzl;

    @Nullable
    private Layout.Alignment zzo;

    @Nullable
    private Layout.Alignment zzp;

    @Nullable
    private zzapd zzr;

    @Nullable
    private String zzt;

    @Nullable
    private String zzu;

    @Nullable
    private String zzv;
    private int zzf = -1;
    private int zzg = -1;
    private int zzh = -1;
    private int zzi = -1;
    private int zzj = -1;
    private int zzm = -1;
    private int zzn = -1;
    private int zzq = -1;
    private float zzs = Float.MAX_VALUE;

    @Nullable
    public final Layout.Alignment zzA() {
        return this.zzp;
    }

    public final zzapk zzB(@Nullable Layout.Alignment alignment) {
        this.zzp = alignment;
        return this;
    }

    public final boolean zzC() {
        return this.zzq == 1;
    }

    public final zzapk zzD(boolean z) {
        this.zzq = z ? 1 : 0;
        return this;
    }

    @Nullable
    public final zzapd zzE() {
        return this.zzr;
    }

    public final zzapk zzF(@Nullable zzapd zzapdVar) {
        this.zzr = zzapdVar;
        return this;
    }

    public final zzapk zzG(float f) {
        this.zzk = f;
        return this;
    }

    public final zzapk zzH(int i2) {
        this.zzj = i2;
        return this;
    }

    public final int zzI() {
        return this.zzj;
    }

    public final float zzJ() {
        return this.zzk;
    }

    public final zzapk zzK(@Nullable String str) {
        this.zzt = str;
        return this;
    }

    @Nullable
    public final String zzL() {
        return this.zzt;
    }

    public final zzapk zzM(@Nullable String str) {
        this.zzu = str;
        return this;
    }

    @Nullable
    public final String zzN() {
        return this.zzu;
    }

    public final zzapk zzO(String str) {
        this.zzv = str;
        return this;
    }

    @Nullable
    public final String zzP() {
        return this.zzv;
    }

    public final int zza() {
        int i2 = this.zzh;
        if (i2 == -1 && this.zzi == -1) {
            return -1;
        }
        return (i2 == 1 ? 1 : 0) | (this.zzi == 1 ? 2 : 0);
    }

    public final boolean zzb() {
        return this.zzf == 1;
    }

    public final zzapk zzc(boolean z) {
        this.zzf = z ? 1 : 0;
        return this;
    }

    public final boolean zzd() {
        return this.zzg == 1;
    }

    public final zzapk zze(boolean z) {
        this.zzg = z ? 1 : 0;
        return this;
    }

    public final zzapk zzf(boolean z) {
        this.zzh = z ? 1 : 0;
        return this;
    }

    public final zzapk zzg(boolean z) {
        this.zzi = z ? 1 : 0;
        return this;
    }

    @Nullable
    public final String zzh() {
        return this.zza;
    }

    public final zzapk zzi(@Nullable String str) {
        this.zza = str;
        return this;
    }

    public final int zzj() {
        if (this.zzc) {
            return this.zzb;
        }
        j2b.h("Font color has not been defined.");
        return 0;
    }

    public final zzapk zzk(int i2) {
        this.zzb = i2;
        this.zzc = true;
        return this;
    }

    public final boolean zzl() {
        return this.zzc;
    }

    public final int zzm() {
        if (this.zze) {
            return this.zzd;
        }
        j2b.h("Background color has not been defined.");
        return 0;
    }

    public final zzapk zzn(int i2) {
        this.zzd = i2;
        this.zze = true;
        return this;
    }

    public final boolean zzo() {
        return this.zze;
    }

    public final zzapk zzp(float f) {
        this.zzs = f;
        return this;
    }

    public final float zzq() {
        return this.zzs;
    }

    public final zzapk zzr(@Nullable zzapk zzapkVar) {
        int i2;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (zzapkVar != null) {
            if (!this.zzc && zzapkVar.zzc) {
                zzk(zzapkVar.zzb);
            }
            if (this.zzh == -1) {
                this.zzh = zzapkVar.zzh;
            }
            if (this.zzi == -1) {
                this.zzi = zzapkVar.zzi;
            }
            if (this.zza == null && (str = zzapkVar.zza) != null) {
                this.zza = str;
            }
            if (this.zzf == -1) {
                this.zzf = zzapkVar.zzf;
            }
            if (this.zzg == -1) {
                this.zzg = zzapkVar.zzg;
            }
            if (this.zzn == -1) {
                this.zzn = zzapkVar.zzn;
            }
            if (this.zzo == null && (alignment2 = zzapkVar.zzo) != null) {
                this.zzo = alignment2;
            }
            if (this.zzp == null && (alignment = zzapkVar.zzp) != null) {
                this.zzp = alignment;
            }
            if (this.zzq == -1) {
                this.zzq = zzapkVar.zzq;
            }
            if (this.zzj == -1) {
                this.zzj = zzapkVar.zzj;
                this.zzk = zzapkVar.zzk;
            }
            if (this.zzr == null) {
                this.zzr = zzapkVar.zzr;
            }
            if (this.zzs == Float.MAX_VALUE) {
                this.zzs = zzapkVar.zzs;
            }
            if (this.zzt == null) {
                this.zzt = zzapkVar.zzt;
            }
            if (this.zzu == null) {
                this.zzu = zzapkVar.zzu;
            }
            if (this.zzv == null) {
                this.zzv = zzapkVar.zzv;
            }
            if (!this.zze && zzapkVar.zze) {
                zzn(zzapkVar.zzd);
            }
            if (this.zzm == -1 && (i2 = zzapkVar.zzm) != -1) {
                this.zzm = i2;
            }
        }
        return this;
    }

    public final zzapk zzs(@Nullable String str) {
        this.zzl = str;
        return this;
    }

    @Nullable
    public final String zzt() {
        return this.zzl;
    }

    public final zzapk zzu(int i2) {
        this.zzm = i2;
        return this;
    }

    public final int zzv() {
        return this.zzm;
    }

    public final zzapk zzw(int i2) {
        this.zzn = i2;
        return this;
    }

    public final int zzx() {
        return this.zzn;
    }

    @Nullable
    public final Layout.Alignment zzy() {
        return this.zzo;
    }

    public final zzapk zzz(@Nullable Layout.Alignment alignment) {
        this.zzo = alignment;
        return this;
    }
}
