package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhvg extends zzihc implements zziij {
    private static final zzhvg zzd;
    private String zza = "";
    private zzifx zzb = zzifx.zza;
    private int zzc;

    static {
        zzhvg zzhvgVar = new zzhvg();
        zzd = zzhvgVar;
        zzihc.zzbv(zzhvg.class, zzhvgVar);
    }

    private zzhvg() {
    }

    public static zzhvf zzc() {
        return (zzhvf) zzd.zzbn();
    }

    public static zzhvg zzd() {
        return zzd;
    }

    public final String zza() {
        return this.zza;
    }

    public final zzifx zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhvg();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvf(bArr);
    }

    public final /* synthetic */ void zze(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void zzg(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzb = zzifxVar;
    }

    public final int zzi() {
        int i2 = this.zzc;
        int i3 = 2;
        if (i2 != 0) {
            if (i2 == 1) {
                i3 = 3;
            } else if (i2 == 2) {
                i3 = 4;
            } else if (i2 != 3) {
                i3 = i2 != 4 ? 0 : 6;
            } else {
                i3 = 5;
            }
        }
        if (i3 == 0) {
            return 1;
        }
        return i3;
    }

    public final /* synthetic */ void zzj(int i2) {
        this.zzc = i2 - 2;
    }
}
