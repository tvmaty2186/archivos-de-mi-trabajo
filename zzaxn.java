package com.google.android.gms.internal.ads;

import com.cicada.player.utils.webVtt.VttCssStyle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaxn extends zzihc implements zziij {
    private static final zzaxn zzu;
    private int zza;
    private long zzc;
    private int zzg;
    private long zzi;
    private long zzl;
    private long zzm;
    private int zzo;
    private int zzp;
    private zziho zzb = zzihc.zzbN();
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private zzihk zzn = zzihc.zzbD();

    static {
        zzaxn zzaxnVar = new zzaxn();
        zzu = zzaxnVar;
        zzihc.zzbv(zzaxn.class, zzaxnVar);
    }

    private zzaxn() {
    }

    public static zzaxm zza() {
        return (zzaxm) zzu.zzbn();
    }

    public final /* synthetic */ void zzb(zzayf zzayfVar) {
        Objects.requireNonNull(zzayfVar);
        zziho zzihoVar = this.zzb;
        if (!zzihoVar.zza()) {
            this.zzb = zzihc.zzbO(zzihoVar);
        }
        this.zzb.add(zzayfVar);
    }

    public final /* synthetic */ void zzc() {
        this.zzb = zzihc.zzbN();
    }

    public final /* synthetic */ void zzd(long j) {
        this.zza |= 1;
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzu, "\u0004\u000f\u0000\u0001\bB\u000f\u0000\u0002\u0000\b\u001b\u0015ဂ\u0000\u0016ဈ\u0001\u0017ဈ\u0002\u0018ဈ\u0003\u0019᠌\u0004(ဈ\u0005)ဂ\u0006<ဈ\u0007=ဈ\b>ဂ\t?ဂ\n@'Aဌ\u000bBဌ\f", new Object[]{"zza", "zzb", zzayf.class, "zzc", "zzd", "zze", "zzf", "zzg", zzayd.zza, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (iOrdinal == 3) {
            return new zzaxn();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzaxm(bArr);
    }

    public final /* synthetic */ void zze(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzd = str;
    }

    public final /* synthetic */ void zzg(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zze = str;
    }

    public final /* synthetic */ void zzh(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zzf = str;
    }

    public final /* synthetic */ void zzi(String str) {
        Objects.requireNonNull(str);
        this.zza |= 32;
        this.zzh = str;
    }

    public final /* synthetic */ void zzj(long j) {
        this.zza |= 64;
        this.zzi = j;
    }

    public final /* synthetic */ void zzk(String str) {
        Objects.requireNonNull(str);
        this.zza |= 128;
        this.zzj = str;
    }

    public final /* synthetic */ void zzl(String str) {
        Objects.requireNonNull(str);
        this.zza |= 256;
        this.zzk = str;
    }

    public final /* synthetic */ void zzm(long j) {
        this.zza |= 512;
        this.zzl = j;
    }

    public final /* synthetic */ void zzn(long j) {
        this.zza |= 1024;
        this.zzm = j;
    }

    public final /* synthetic */ void zzo(Iterable iterable) {
        zzihk zzihkVar = this.zzn;
        if (!zzihkVar.zza()) {
            this.zzn = zzihc.zzbE(zzihkVar);
        }
        zzifg.zzaW(iterable, this.zzn);
    }

    public final /* synthetic */ void zzq(int i2) {
        this.zzg = i2 - 1;
        this.zza |= 16;
    }

    public final /* synthetic */ void zzr(int i2) {
        this.zzo = zzbew.zza(i2);
        this.zza |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
    }

    public final /* synthetic */ void zzs(int i2) {
        this.zzp = 1;
        this.zza |= 4096;
    }
}
