package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzvu {
    void zza(int i2, int i3, int i4, long j, int i5);

    void zzb(int i2, int i3, zziz zzizVar, long j, int i4);

    void zzc(int i2, boolean z);

    void zzd(int i2, long j);

    int zze();

    int zzf(MediaCodec.BufferInfo bufferInfo);

    MediaFormat zzg();

    @Nullable
    ByteBuffer zzh(int i2);

    default void zzi(Runnable runnable) {
        runnable.run();
    }

    @Nullable
    ByteBuffer zzj(int i2);

    void zzk();

    void zzl();

    default boolean zzm(zzvt zzvtVar) {
        return false;
    }

    void zzn(Surface surface);

    void zzo();

    void zzp(Bundle bundle);

    void zzq(int i2);

    void zzr(List list);
}
