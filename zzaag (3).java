package com.google.ads.interactivemedia.v3.internal;

import defpackage.mhc;
import defpackage.v10;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaag extends zzvp {
    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        try {
            int iZzl = zzabbVar.zzl();
            if (iZzl <= 65535 && iZzl >= -32768) {
                return Short.valueOf((short) iZzl);
            }
            String strZzq = zzabbVar.zzq();
            mhc.c("Lossy conversion from ", v10.a(iZzl, 41) + strZzq.length(), " to short; at path ", strZzq, iZzl);
            return null;
        } catch (NumberFormatException e) {
            throw new zzvk(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            zzabdVar.zzm();
        } else {
            zzabdVar.zzk(number.shortValue());
        }
    }
}
