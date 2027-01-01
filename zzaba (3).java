package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaba extends zzwv {
    @Override // com.google.ads.interactivemedia.v3.internal.zzwv
    public final void zza(zzabb zzabbVar) throws IOException {
        if (zzabbVar instanceof zzyh) {
            ((zzyh) zzabbVar).zzo();
            return;
        }
        int iZzv = zzabbVar.zza;
        if (iZzv == 0) {
            iZzv = zzabbVar.zzv();
        }
        if (iZzv == 13) {
            zzabbVar.zza = 9;
        } else if (iZzv == 12) {
            zzabbVar.zza = 8;
        } else {
            if (iZzv != 14) {
                throw zzabbVar.zzx("a name");
            }
            zzabbVar.zza = 10;
        }
    }
}
