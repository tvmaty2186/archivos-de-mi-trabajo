package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzjc extends zzix {

    @Nullable
    public zzv zza;
    public final zziz zzb = new zziz();

    @Nullable
    public ByteBuffer zzc;
    public long zzd;

    @Nullable
    public ByteBuffer zze;
    private final int zzf;

    static {
        zzal.zzb("media3.decoder");
    }

    public zzjc(int i2, int i3) {
        this.zzf = i2;
    }

    private final ByteBuffer zzn(int i2) {
        int i3 = this.zzf;
        if (i3 == 1) {
            return ByteBuffer.allocate(i2);
        }
        if (i3 == 2) {
            return ByteBuffer.allocateDirect(i2);
        }
        ByteBuffer byteBuffer = this.zzc;
        throw new zzjb(byteBuffer == null ? 0 : byteBuffer.capacity(), i2);
    }

    @Override // com.google.android.gms.internal.ads.zzix
    public void zza() {
        super.zza();
        ByteBuffer byteBuffer = this.zzc;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.zze;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
    }

    public final void zzj(int i2) {
        ByteBuffer byteBuffer = this.zze;
        if (byteBuffer == null || byteBuffer.capacity() < i2) {
            this.zze = ByteBuffer.allocate(i2);
        } else {
            this.zze.clear();
        }
    }

    public final void zzk(int i2) {
        ByteBuffer byteBuffer = this.zzc;
        if (byteBuffer == null) {
            this.zzc = zzn(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.zzc = byteBuffer;
            return;
        }
        ByteBuffer byteBufferZzn = zzn(i3);
        byteBufferZzn.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferZzn.put(byteBuffer);
        }
        this.zzc = byteBufferZzn;
    }

    public final boolean zzl() {
        return zzi(1073741824);
    }

    public final void zzm() {
        ByteBuffer byteBuffer = this.zzc;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.zze;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
