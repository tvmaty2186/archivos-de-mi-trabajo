package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzwq implements zzvu {
    private final MediaCodec zza;

    @Nullable
    private final zzvq zzb;

    public /* synthetic */ zzwq(MediaCodec mediaCodec, zzvq zzvqVar, byte[] bArr) {
        this.zza = mediaCodec;
        this.zzb = zzvqVar;
        if (Build.VERSION.SDK_INT < 35 || zzvqVar == null) {
            return;
        }
        zzvqVar.zzb(mediaCodec);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zza(int i2, int i3, int i4, long j, int i5) {
        this.zza.queueInputBuffer(i2, 0, i4, j, i5);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzb(int i2, int i3, zziz zzizVar, long j, int i4) {
        this.zza.queueSecureInputBuffer(i2, 0, zzizVar.zzb(), j, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzc(int i2, boolean z) {
        this.zza.releaseOutputBuffer(i2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzd(int i2, long j) {
        this.zza.releaseOutputBuffer(i2, j);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final int zze() {
        return this.zza.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final int zzf(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.zza.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final MediaFormat zzg() {
        return this.zza.getOutputFormat();
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    @Nullable
    public final ByteBuffer zzh(int i2) {
        return this.zza.getInputBuffer(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    @Nullable
    public final ByteBuffer zzj(int i2) {
        return this.zza.getOutputBuffer(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzk() {
        this.zza.flush();
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzl() {
        zzvq zzvqVar;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && i2 < 33) {
                this.zza.stop();
            }
            if (i2 >= 35 && this.zzb != null) {
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (zzvqVar = this.zzb) != null) {
                zzvqVar.zzc(this.zza);
            }
            this.zza.release();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzn(Surface surface) {
        this.zza.setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzo() {
        this.zza.detachOutputSurface();
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzp(Bundle bundle) {
        this.zza.setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzq(int i2) {
        this.zza.setVideoScalingMode(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzvu
    public final void zzr(List list) {
        this.zza.subscribeToVendorParameters(list);
    }
}
