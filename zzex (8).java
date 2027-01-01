package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import defpackage.v10;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzex implements zzvj {
    public zzex(zzey zzeyVar) {
        Objects.requireNonNull(zzeyVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvj
    public final /* bridge */ /* synthetic */ zzvc zza(Object obj, Type type, zzvi zzviVar) {
        CompanionAdSlot companionAdSlot = (CompanionAdSlot) obj;
        int width = companionAdSlot.getWidth();
        int height = companionAdSlot.getHeight();
        return new zzvh(v10.d(width, height, "x", new StringBuilder(String.valueOf(width).length() + 1 + String.valueOf(height).length())));
    }
}
