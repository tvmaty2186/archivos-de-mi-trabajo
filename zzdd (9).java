package com.google.ads.interactivemedia.v3.impl;

import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzdd implements Predicate {
    private final /* synthetic */ Set zza;

    @Override // java.util.function.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        return !this.zza.contains(((Map.Entry) obj).getKey());
    }
}
