package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzmi {
    public final long zza;
    public final float zzb;
    public final long zzc;

    public /* synthetic */ zzmi(zzmh zzmhVar, byte[] bArr) {
        this.zza = zzmhVar.zze();
        this.zzb = zzmhVar.zzf();
        this.zzc = zzmhVar.zzg();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzmi)) {
            return false;
        }
        zzmi zzmiVar = (zzmi) obj;
        return this.zza == zzmiVar.zza && this.zzb == zzmiVar.zzb && this.zzc == zzmiVar.zzc;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Float.valueOf(this.zzb), Long.valueOf(this.zzc));
    }

    public final zzmh zza() {
        return new zzmh(this, null);
    }
}
