package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaat extends zzaba implements Comparable {
    private final int zze;
    private final int zzf;

    public zzaat(int i2, zzbg zzbgVar, int i3, zzaaw zzaawVar, int i4) {
        super(i2, zzbgVar, i3);
        this.zze = zznk.zzad(i4, zzaawVar.zzV) ? 1 : 0;
        this.zzf = this.zzd.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzaat zzaatVar) {
        return Integer.compare(this.zzf, zzaatVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final /* bridge */ /* synthetic */ boolean zzc(zzaba zzabaVar) {
        return false;
    }
}
