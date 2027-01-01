package com.google.ads.interactivemedia.v3.internal;

import defpackage.v10;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzyn extends zzvp {
    private static final zzvq zza = zzb(2);
    private final int zzb;

    private zzyn(int i2) {
        this.zzb = i2;
    }

    public static zzvq zza(int i2) {
        return i2 == 2 ? zza : zzb(i2);
    }

    private static zzvq zzb(int i2) {
        return new zzym(new zzyn(i2));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        int iZzr = zzabbVar.zzr();
        int i2 = iZzr - 1;
        if (i2 == 5 || i2 == 6) {
            return zzvn.zza(this.zzb, zzabbVar);
        }
        if (i2 == 8) {
            zzabbVar.zzi();
            return null;
        }
        String strZza = zzabc.zza(iZzr);
        String strZzp = zzabbVar.zzp();
        throw new zzvk(v10.j(new StringBuilder(strZza.length() + 33 + strZzp.length()), "Expecting number, got: ", strZza, "; at path ", strZzp));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        zzabdVar.zzl((Number) obj);
    }
}
