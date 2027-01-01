package com.google.ads.interactivemedia.v3.internal;

import defpackage.mhc;
import defpackage.v10;
import java.io.IOException;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzzy extends zzvp {
    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        BitSet bitSet = new BitSet();
        zzabbVar.zza();
        int iZzr = zzabbVar.zzr();
        int i2 = 0;
        while (iZzr != 2) {
            int i3 = iZzr - 1;
            if (i3 == 5 || i3 == 6) {
                int iZzl = zzabbVar.zzl();
                if (iZzl != 0) {
                    if (iZzl != 1) {
                        String strZzq = zzabbVar.zzq();
                        mhc.c("Invalid bitset value ", v10.a(iZzl, 48) + strZzq.length(), ", expected 0 or 1; at path ", strZzq, iZzl);
                        return null;
                    }
                    bitSet.set(i2);
                } else {
                    continue;
                }
            } else {
                if (i3 != 7) {
                    String strZza = zzabc.zza(iZzr);
                    String strZzp = zzabbVar.zzp();
                    throw new zzvk(v10.j(new StringBuilder(strZza.length() + 37 + strZzp.length()), "Invalid bitset value type: ", strZza, "; at path ", strZzp));
                }
                if (zzabbVar.zzh()) {
                    bitSet.set(i2);
                }
            }
            i2++;
            iZzr = zzabbVar.zzr();
        }
        zzabbVar.zzb();
        return bitSet;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        zzabdVar.zzb();
        int length = bitSet.length();
        for (int i2 = 0; i2 < length; i2++) {
            zzabdVar.zzk(bitSet.get(i2) ? 1L : 0L);
        }
        zzabdVar.zzc();
    }
}
