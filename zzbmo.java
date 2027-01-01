package com.google.android.gms.internal.ads;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbmo extends zzbmy {
    static final int zza;
    static final int zzb;
    private static final int zzc;
    private final String zzd;
    private final List zze = new ArrayList();
    private final List zzf = new ArrayList();
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;

    static {
        int iRgb = Color.rgb(12, 174, 206);
        zzc = iRgb;
        zza = Color.rgb(204, 204, 204);
        zzb = iRgb;
    }

    public zzbmo(String str, List list, Integer num, Integer num2, Integer num3, int i2, int i3, boolean z) {
        this.zzd = str;
        for (int i4 = 0; i4 < list.size(); i4++) {
            zzbmr zzbmrVar = (zzbmr) list.get(i4);
            this.zze.add(zzbmrVar);
            this.zzf.add(zzbmrVar);
        }
        this.zzg = num != null ? num.intValue() : zza;
        this.zzh = num2 != null ? num2.intValue() : zzb;
        this.zzi = num3 != null ? num3.intValue() : 12;
        this.zzj = i2;
        this.zzk = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzbmz
    public final String zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbmz
    public final List zzb() {
        return this.zzf;
    }

    public final List zzc() {
        return this.zze;
    }

    public final int zzd() {
        return this.zzg;
    }

    public final int zze() {
        return this.zzh;
    }

    public final int zzf() {
        return this.zzi;
    }

    public final int zzg() {
        return this.zzj;
    }

    public final int zzh() {
        return this.zzk;
    }
}
