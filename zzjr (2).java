package com.google.android.gms.internal.play_billing;

import com.cicada.player.utils.webVtt.VttCssStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzjr extends zzfu implements zzhc {
    private static final zzjr zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        zzjr zzjrVar = new zzjr();
        zzb = zzjrVar;
        zzfu.zzB(zzjr.class, zzjrVar);
    }

    private zzjr() {
    }

    public static /* synthetic */ void zzG(zzjr zzjrVar, long j) {
        zzjrVar.zzd |= 512;
        zzjrVar.zzn = 846465066L;
    }

    public static /* synthetic */ void zzH(zzjr zzjrVar, String str) {
        str.getClass();
        zzjrVar.zzd |= 4;
        zzjrVar.zzg = str;
    }

    public static /* synthetic */ void zzI(zzjr zzjrVar, String str) {
        str.getClass();
        zzjrVar.zzd |= 1024;
        zzjrVar.zzo = str;
    }

    public static /* synthetic */ void zzJ(zzjr zzjrVar, String str) {
        str.getClass();
        zzjrVar.zzd |= 8192;
        zzjrVar.zzr = str;
    }

    public static /* synthetic */ void zzK(zzjr zzjrVar, String str) {
        str.getClass();
        zzjrVar.zzd |= 4096;
        zzjrVar.zzq = str;
    }

    public static /* synthetic */ void zzL(zzjr zzjrVar, String str) {
        str.getClass();
        zzjrVar.zzd |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        zzjrVar.zzp = str;
    }

    public static /* synthetic */ void zzM(zzjr zzjrVar, int i2) {
        zzjrVar.zzd |= 16384;
        zzjrVar.zzs = i2;
    }

    public static /* synthetic */ void zzN(zzjr zzjrVar, boolean z) {
        zzjrVar.zzd |= 64;
        zzjrVar.zzk = z;
    }

    public static /* synthetic */ void zzO(zzjr zzjrVar, String str) {
        str.getClass();
        zzjrVar.zzd |= 1;
        zzjrVar.zze = str;
    }

    public static /* synthetic */ void zzP(zzjr zzjrVar, String str) {
        zzjrVar.zzd |= 2;
        zzjrVar.zzf = str;
    }

    public static zzjp zza() {
        return (zzjp) zzb.zzp();
    }

    public static /* synthetic */ void zzc(zzjr zzjrVar, int i2) {
        zzjrVar.zzd |= 128;
        zzjrVar.zzl = i2;
    }

    public static /* synthetic */ void zze(zzjr zzjrVar, int i2) {
        zzjrVar.zzd |= 256;
        zzjrVar.zzm = i2;
    }

    public static /* synthetic */ void zzf(zzjr zzjrVar, int i2) {
        zzjrVar.zzd |= 8;
        zzjrVar.zzh = i2;
    }

    public static /* synthetic */ void zzg(zzjr zzjrVar, long j) {
        zzjrVar.zzd |= 16;
        zzjrVar.zzi = j;
    }

    public static /* synthetic */ void zzh(zzjr zzjrVar, long j) {
        zzjrVar.zzd |= 32;
        zzjrVar.zzj = j;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfu
    public final Object zzd(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfu.zzy(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i3 == 3) {
            return new zzjr();
        }
        zzjq zzjqVar = null;
        if (i3 == 4) {
            return new zzjp(zzjqVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
