package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzhx extends IOException {
    public final int zza;

    public zzhx(int i2) {
        this.zza = i2;
    }

    public zzhx(@Nullable String str, int i2) {
        super(str);
        this.zza = i2;
    }

    public zzhx(@Nullable String str, @Nullable Throwable th, int i2) {
        super(str, th);
        this.zza = i2;
    }

    public zzhx(@Nullable Throwable th, int i2) {
        super(th);
        this.zza = i2;
    }
}
