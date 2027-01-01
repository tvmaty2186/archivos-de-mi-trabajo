package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcjn {
    private long zza;

    public final long zza(ByteBuffer byteBuffer) {
        zzavo zzavoVar;
        zzavn zzavnVar;
        long j = this.zza;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            Iterator it = new zzavj(new zzcjm(byteBufferDuplicate), zzcjr.zzb).zzc().iterator();
            while (true) {
                zzavoVar = null;
                if (!it.hasNext()) {
                    zzavnVar = null;
                    break;
                }
                zzavl zzavlVar = (zzavl) it.next();
                if (zzavlVar instanceof zzavn) {
                    zzavnVar = (zzavn) zzavlVar;
                    break;
                }
            }
            for (zzavl zzavlVar2 : zzavnVar.zzc()) {
                if (zzavlVar2 instanceof zzavo) {
                    zzavoVar = (zzavo) zzavlVar2;
                    break;
                }
            }
            long jZzd = (zzavoVar.zzd() * 1000) / zzavoVar.zzc();
            this.zza = jZzd;
            return jZzd;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
