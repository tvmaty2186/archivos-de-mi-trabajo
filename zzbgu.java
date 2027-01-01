package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbgu implements Comparator {
    public zzbgu(zzbgw zzbgwVar) {
        Objects.requireNonNull(zzbgwVar);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbgz zzbgzVar = (zzbgz) obj;
        zzbgz zzbgzVar2 = (zzbgz) obj2;
        int i2 = zzbgzVar.zzc - zzbgzVar2.zzc;
        return i2 != 0 ? i2 : Long.compare(zzbgzVar.zza, zzbgzVar2.zza);
    }
}
