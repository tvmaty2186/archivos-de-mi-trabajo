package com.google.ads.interactivemedia.v3.internal;

import com.cicada.player.utils.webVtt.VttCssStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzr extends zzacs implements zzady {
    private static final zzr zzq;
    private int zzb;
    private long zze;
    private long zzi;
    private long zzj;
    private long zzl;
    private int zzp;
    private String zzd = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzk = "";
    private String zzm = "";
    private String zzn = "";
    private zzada zzo = zzacs.zzaH();

    static {
        zzr zzrVar = new zzr();
        zzq = zzrVar;
        zzacs.zzaD(zzr.class, zzrVar);
    }

    private zzr() {
    }

    public static zzn zza() {
        return (zzn) zzq.zzax();
    }

    public final /* synthetic */ void zzb(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void zzc(long j) {
        this.zzb |= 2;
        this.zze = j;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzg = str;
    }

    public final /* synthetic */ void zzf(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    public final /* synthetic */ void zzg(String str) {
        this.zzb |= 1024;
        this.zzn = str;
    }

    public final /* synthetic */ void zzi(int i2) {
        this.zzp = i2 - 1;
        this.zzb |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzq, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", zzp.class, "zzp", zzq.zza});
        }
        if (i3 == 3) {
            return new zzr();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzn(bArr);
        }
        if (i3 == 5) {
            return zzq;
        }
        throw null;
    }
}
