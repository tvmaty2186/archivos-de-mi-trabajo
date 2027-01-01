package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import defpackage.jl5;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzwb extends Exception {

    @Nullable
    public final String zza;
    public final boolean zzb;

    @Nullable
    public final zzvy zzc;

    @Nullable
    public final String zzd;

    public zzwb(zzv zzvVar, @Nullable Throwable th, boolean z, int i2) {
        String string = zzvVar.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 25 + string.length());
        sb.append("Decoder init failed: [");
        sb.append(i2);
        sb.append("], ");
        sb.append(string);
        String string2 = sb.toString();
        String str = zzvVar.zzp;
        int iAbs = Math.abs(i2);
        this(string2, th, str, false, null, jl5.j(new StringBuilder(String.valueOf(iAbs).length() + 60), "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_", iAbs), null);
    }

    public final /* synthetic */ zzwb zza(zzwb zzwbVar) {
        return new zzwb(getMessage(), getCause(), this.zza, false, this.zzc, this.zzd, zzwbVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzwb(zzv zzvVar, @Nullable Throwable th, boolean z, zzvy zzvyVar) {
        String str = zzvyVar.zza;
        int length = str.length();
        String string = zzvVar.toString();
        this(v10.j(new StringBuilder(length + 23 + string.length()), "Decoder init failed: ", str, ", ", string), th, zzvVar.zzp, false, zzvyVar, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
    }

    private zzwb(@Nullable String str, @Nullable Throwable th, @Nullable String str2, boolean z, @Nullable zzvy zzvyVar, @Nullable String str3, @Nullable zzwb zzwbVar) {
        super(str, th);
        this.zza = str2;
        this.zzb = false;
        this.zzc = zzvyVar;
        this.zzd = str3;
    }
}
