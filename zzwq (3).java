package com.google.ads.interactivemedia.v3.internal;

import com.applovin.shadow.okhttp3.HttpUrl;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzwq implements GenericArrayType, Serializable {
    private final Type zza;

    public zzwq(Type type) {
        Objects.requireNonNull(type);
        this.zza = zzwt.zza(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && zzwt.zzc(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return String.valueOf(zzwt.zzd(this.zza)).concat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
    }
}
