package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzve implements zzvs {
    private final zzgwr zza;
    private final zzgwr zzb;
    private boolean zzc;

    public zzve(final int i2) {
        zzgwr zzgwrVar = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzvd
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return new HandlerThread(zzvf.zzw(i2, "ExoPlayer:MediaCodecAsyncAdapter:"));
            }
        };
        zzgwr zzgwrVar2 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzvc
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return new HandlerThread(zzvf.zzw(i2, "ExoPlayer:MediaCodecQueueingThread:"));
            }
        };
        this.zza = zzgwrVar;
        this.zzb = zzgwrVar2;
        this.zzc = true;
    }

    public final void zza(boolean z) {
        this.zzc = z;
    }

    public final zzvf zzb(zzvr zzvrVar) throws Exception {
        Exception exc;
        MediaCodec mediaCodecCreateByCodecName;
        zzvv zzwrVar;
        int i2;
        zzvy zzvyVar = zzvrVar.zza;
        String str = zzvyVar.zza;
        zzvf zzvfVar = null;
        try {
            StringBuilder sb = new StringBuilder(str.length() + 12);
            sb.append("createCodec:");
            sb.append(str);
            Trace.beginSection(sb.toString());
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (this.zzc && Build.VERSION.SDK_INT >= 36) {
                    zzwrVar = new zzwr(mediaCodecCreateByCodecName);
                    i2 = 4;
                } else {
                    zzwrVar = new zzvi(mediaCodecCreateByCodecName, (HandlerThread) this.zzb.zza(), new zzdt(zzdp.zza), false);
                    i2 = 0;
                }
                zzvf zzvfVar2 = new zzvf(mediaCodecCreateByCodecName, (HandlerThread) this.zza.zza(), zzwrVar, zzvrVar.zzf, null);
                try {
                    Trace.endSection();
                    Surface surface = zzvrVar.zzd;
                    if (surface == null && zzvyVar.zzh && Build.VERSION.SDK_INT >= 35) {
                        i2 |= 8;
                    }
                    zzvfVar2.zzt(zzvrVar.zzb, surface, null, i2);
                    return zzvfVar2;
                } catch (Exception e) {
                    exc = e;
                    zzvfVar = zzvfVar2;
                    if (zzvfVar != null) {
                        zzvfVar.zzl();
                        throw exc;
                    }
                    if (mediaCodecCreateByCodecName == null) {
                        throw exc;
                    }
                    mediaCodecCreateByCodecName.release();
                    throw exc;
                }
            } catch (Exception e2) {
                exc = e2;
            }
        } catch (Exception e3) {
            exc = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final /* bridge */ /* synthetic */ zzvu zzc(zzvr zzvrVar) throws IOException {
        throw null;
    }
}
