package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.ij6;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzsi extends Exception {
    public final boolean zza;

    public zzsi(int i2, int i3, int i4, int i5, int i6, zzv zzvVar, boolean z, @Nullable Exception exc) {
        String strValueOf = String.valueOf(zzvVar);
        int length = String.valueOf(i3).length();
        int length2 = String.valueOf(i4).length();
        int length3 = String.valueOf(i5).length();
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 2 + length3 + 2 + String.valueOf(i6).length() + 2 + strValueOf.length());
        v10.p(i3, i4, "AudioTrack init failed 0 Config(", ", ", sb);
        v10.p(i5, i6, ", ", ", ", sb);
        super(ij6.q(sb, ") ", strValueOf, ""), exc);
        this.zza = false;
    }
}
