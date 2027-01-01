package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzakp implements zzao {
    public final float zza;
    public final int zzb;

    public zzakp(float f, int i2) {
        this.zza = f;
        this.zzb = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzakp.class == obj.getClass()) {
            zzakp zzakpVar = (zzakp) obj;
            if (this.zza == zzakpVar.zza && this.zzb == zzakpVar.zzb) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return js1.a(this.zza, 527, 31) + this.zzb;
    }

    public final String toString() {
        float f = this.zza;
        int length = String.valueOf(f).length();
        int i2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 47 + String.valueOf(i2).length());
        sb.append("smta: captureFrameRate=");
        sb.append(f);
        sb.append(", svcTemporalLayerCount=");
        sb.append(i2);
        return sb.toString();
    }
}
