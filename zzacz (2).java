package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzacz {
    private final ByteBuffer zza = ByteBuffer.allocateDirect(500);

    @Nullable
    private zzha zzb;

    private final void zzd(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((zzgz) list.get(i2)).zza == 1) {
                this.zzb = zzha.zza((zzgz) list.get(i2));
            }
        }
    }

    private final void zze() {
        ByteBuffer byteBuffer = this.zza;
        byteBuffer.position(byteBuffer.limit());
    }

    public final int zza(ByteBuffer byteBuffer, boolean z) {
        zzha zzhaVar;
        zzgw zzgwVarZzb;
        ByteBuffer byteBuffer2 = this.zza;
        if (byteBuffer2.hasRemaining()) {
            zzd(zzhb.zza(byteBuffer2));
            zze();
        }
        List listZza = zzhb.zza(byteBuffer);
        zzd(listZza);
        int size = listZza.size() - 1;
        int i2 = 0;
        while (size >= 0) {
            zzgz zzgzVar = (zzgz) listZza.get(size);
            int i3 = zzgzVar.zza;
            if (i3 != 2 && i3 != 15) {
                if (i3 == 3) {
                    if (!z) {
                        break;
                    }
                    i3 = 3;
                    if (i3 != 6) {
                        break;
                    }
                    break;
                }
                if ((i3 != 6 && i3 != 3) || (zzhaVar = this.zzb) == null || (zzgwVarZzb = zzgw.zzb(zzhaVar, zzgzVar)) == null || zzgwVarZzb.zza()) {
                    break;
                }
            }
            if (((zzgz) listZza.get(size)).zza == 6 || ((zzgz) listZza.get(size)).zza == 3) {
                i2++;
            }
            size--;
        }
        if (i2 > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? ((zzgz) listZza.get(size)).zzb.limit() : byteBuffer.position();
    }

    public final void zzb(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, iPosition + 500));
        ByteBuffer byteBuffer2 = this.zza;
        byteBuffer2.clear();
        byteBuffer2.put(byteBuffer);
        byteBuffer2.flip();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
    }

    public final void zzc() {
        this.zzb = null;
        zze();
    }
}
