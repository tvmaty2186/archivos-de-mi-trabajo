package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzabj {
    public int zza;
    public long zzb;
    public Object zzc;
    public final zzace zzd;
    public int zze;

    public zzabj() {
        int i2 = zzace.zzb;
        int i3 = zzabi.zza;
        this.zzd = zzace.zza;
    }

    public static /* synthetic */ String zza(int i2, int i3, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + b + String.valueOf(i2).length());
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
        sb.append(i2);
        return sb.toString();
    }

    public zzabj(zzace zzaceVar) {
        zzaceVar.getClass();
        this.zzd = zzaceVar;
    }
}
