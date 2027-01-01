package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzifi implements zziiq {
    static {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
    }

    @Override // com.google.android.gms.internal.ads.zziiq
    public final /* synthetic */ Object zza(InputStream inputStream, zzigm zzigmVar) throws zzihu {
        zzijj zzijjVarZzaU;
        zzigb zzigbVarZzI = zzigb.zzI(inputStream, 4096);
        zziii zziiiVar = (zziii) zzb(zzigbVarZzI, zzigmVar);
        zzigbVarZzI.zzb(0);
        if (zziiiVar == null || zziiiVar.zzbi()) {
            return zziiiVar;
        }
        if (zziiiVar instanceof zzifg) {
            zzijjVarZzaU = ((zzifg) zziiiVar).zzaU();
        } else {
            if (zziiiVar instanceof zzifh) {
                throw null;
            }
            zzijjVarZzaU = new zzijj(zziiiVar);
        }
        throw zzijjVarZzaU.zza();
    }
}
