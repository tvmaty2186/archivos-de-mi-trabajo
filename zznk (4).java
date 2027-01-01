package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zznk {
    static boolean zzad(int i2, boolean z) {
        int i3 = i2 & 7;
        if (i3 != 4) {
            return z && i3 == 3;
        }
        return true;
    }

    String zzV();

    int zza();

    int zzae(zzv zzvVar) throws zzjr;

    int zzu() throws zzjr;

    default void zzw() {
    }

    default void zzv(zznj zznjVar) {
    }
}
