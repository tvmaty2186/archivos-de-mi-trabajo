package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class zzvc {
    @Deprecated
    public zzvc() {
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            zzabd zzabdVar = new zzabd(zzxn.zzb(sb));
            zzabdVar.zzp(zzvm.LENIENT);
            zzaak.zzV.write(zzabdVar, this);
            return sb.toString();
        } catch (IOException e) {
            zg0.o(e);
            return null;
        }
    }
}
