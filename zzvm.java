package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvm implements zzvs {

    @Nullable
    private final Context zza;
    private boolean zzb;

    public zzvm(Context context, @Nullable zzgwr zzgwrVar, @Nullable zzgwr zzgwrVar2) {
        this.zza = context;
        this.zzb = true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    @Override // com.google.android.gms.internal.ads.zzvs
    public final zzvu zzc(zzvr zzvrVar) throws Throwable {
        Context context;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || ((context = this.zza) != null && i2 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int iZzf = zzas.zzf(zzvrVar.zzc.zzp);
            zzeh.zzb("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(zzfq.zzT(iZzf)));
            zzve zzveVar = new zzve(iZzf);
            zzveVar.zza(this.zzb);
            return zzveVar.zzb(zzvrVar);
        }
        MediaCodec mediaCodec = null;
        try {
            zzvy zzvyVar = zzvrVar.zza;
            String str = zzvyVar.zza;
            Trace.beginSection("createCodec:".concat(str));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            try {
                Trace.beginSection("configureCodec");
                Surface surface = zzvrVar.zzd;
                int i3 = 0;
                if (surface == null && zzvyVar.zzh && i2 >= 35) {
                    i3 = 8;
                }
                mediaCodecCreateByCodecName.configure(zzvrVar.zzb, surface, (MediaCrypto) null, i3);
                Trace.endSection();
                Trace.beginSection("startCodec");
                mediaCodecCreateByCodecName.start();
                Trace.endSection();
                return new zzwq(mediaCodecCreateByCodecName, zzvrVar.zzf, null);
            } catch (IOException e) {
                e = e;
                e = e;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            } catch (RuntimeException e2) {
                e = e2;
                e = e;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (RuntimeException e4) {
            e = e4;
        }
    }

    @Deprecated
    public zzvm() {
        this.zza = null;
    }
}
