package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgwi implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzgwo zzb;

    public zzgwi(zzgwo zzgwoVar, CharSequence charSequence) {
        this.zza = charSequence;
        Objects.requireNonNull(zzgwoVar);
        this.zzb = zzgwoVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zzh(this.zza);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        zzgvt.zzb(sb, this, ", ");
        sb.append(']');
        return sb.toString();
    }
}
