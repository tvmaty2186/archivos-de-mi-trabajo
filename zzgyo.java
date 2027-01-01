package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgyo {
    private static final zzgyo zza = new zzgym();
    private static final zzgyo zzb = new zzgyn(-1);
    private static final zzgyo zzc = new zzgyn(1);

    public /* synthetic */ zzgyo(byte[] bArr) {
    }

    public static zzgyo zzg() {
        return zza;
    }

    public abstract zzgyo zza(Object obj, Object obj2, Comparator comparator);

    public abstract zzgyo zzb(int i2, int i3);

    public abstract zzgyo zzc(boolean z, boolean z2);

    public abstract zzgyo zzd(boolean z, boolean z2);

    public abstract int zze();
}
