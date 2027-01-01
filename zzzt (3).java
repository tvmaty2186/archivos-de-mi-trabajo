package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Currency;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzzt extends zzvp {
    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        String strZzg = zzabbVar.zzg();
        try {
            return Currency.getInstance(strZzg);
        } catch (IllegalArgumentException e) {
            throw new zzvk(zzyt.zzd((byte) 39, strZzg, zzabbVar, "Failed parsing '", "' as Currency; at path "), e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        zzabdVar.zzg(((Currency) obj).getCurrencyCode());
    }
}
