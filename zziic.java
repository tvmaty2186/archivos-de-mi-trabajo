package com.google.android.gms.internal.ads;

import defpackage.yz0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziic {
    private final zziib zza;

    private zziic(zzijx zzijxVar, Object obj, zzijx zzijxVar2, Object obj2) {
        this.zza = new zziib(zzijxVar, "", zzijxVar2, obj2);
    }

    public static zziic zza(zzijx zzijxVar, Object obj, zzijx zzijxVar2, Object obj2) {
        return new zziic(zzijxVar, "", zzijxVar2, obj2);
    }

    public static void zzb(zzigh zzighVar, zziib zziibVar, Object obj, Object obj2) throws IOException {
        zzigr.zze(zzighVar, zziibVar.zza, 1, obj);
        zzigr.zze(zzighVar, zziibVar.zzc, 2, obj2);
    }

    public static int zzc(zziib zziibVar, Object obj, Object obj2) {
        return zzigr.zzf(zziibVar.zza, 1, obj) + zzigr.zzf(zziibVar.zzc, 2, obj2);
    }

    public final int zzd(int i2, Object obj, Object obj2) {
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2 << 3) * 9;
        int iZzc = zzc(this.zza, obj, obj2);
        return ((352 - iNumberOfLeadingZeros) >>> 6) + (yz0.a(iZzc, 9, 352) >>> 6) + iZzc;
    }

    public final zziib zze() {
        return this.zza;
    }
}
