package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzux {
    private static final zzadc zza = new zzuw();

    public static /* synthetic */ String zza(int i2) {
        if (i2 == 2) {
            return "KEM_UNKNOWN";
        }
        if (i2 == 3) {
            return "DHKEM_X25519_HKDF_SHA256";
        }
        if (i2 == 4) {
            return "DHKEM_P256_HKDF_SHA256";
        }
        if (i2 != 5) {
            return i2 != 6 ? "UNRECOGNIZED" : "DHKEM_P521_HKDF_SHA512";
        }
        return "DHKEM_P384_HKDF_SHA384";
    }
}
