package com.google.android.gms.internal.ads;

import defpackage.dv9;
import defpackage.jl5;
import defpackage.yz0;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzji {
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    public int zzj;
    public long zzk;
    public int zzl;

    public final String toString() {
        int i2 = this.zza;
        int i3 = this.zzb;
        int i4 = this.zzc;
        int i5 = this.zzd;
        int i6 = this.zze;
        int i7 = this.zzf;
        int i8 = this.zzg;
        int i9 = this.zzh;
        int i10 = this.zzi;
        int i11 = this.zzj;
        long j = this.zzk;
        int i12 = this.zzl;
        String str = zzfq.zza;
        Locale locale = Locale.US;
        StringBuilder sbM = jl5.m(i2, i3, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        dv9.r(i4, i5, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", sbM);
        dv9.r(i6, i7, "\n skippedOutputBuffers=", "\n droppedBuffers=", sbM);
        dv9.r(i8, i9, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", sbM);
        dv9.r(i10, i11, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", sbM);
        yz0.r(sbM, j, "\n videoFrameProcessingOffsetCount=", i12);
        sbM.append("\n}");
        return sbM.toString();
    }

    public final synchronized void zza() {
    }
}
