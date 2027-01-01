package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.FormError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzg extends Exception {
    private final int zza;

    public zzg(int i2, String str) {
        super(str);
        this.zza = i2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage();
    }

    public final FormError zza() {
        if (getCause() == null) {
            super.getMessage();
        } else {
            super.getMessage();
            getCause();
        }
        return new FormError(this.zza, super.getMessage());
    }

    public zzg(int i2, String str, Throwable th) {
        super(str, th);
        this.zza = i2;
    }
}
