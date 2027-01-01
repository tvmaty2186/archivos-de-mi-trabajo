package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzsy {
    private final AudioTrack zza;
    private final zzsu zzb;
    private final Handler zzc;

    @Nullable
    private AudioRouting.OnRoutingChangedListener zzd;

    public /* synthetic */ zzsy(AudioTrack audioTrack, zzsu zzsuVar, byte[] bArr) {
        this.zza = audioTrack;
        this.zzb = zzsuVar;
        Handler handlerZzd = zzfq.zzd(null);
        this.zzc = handlerZzd;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: com.google.android.gms.internal.ads.zzsx
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final /* synthetic */ void onRoutingChanged(AudioRouting audioRouting) {
                this.zza.zza(audioRouting);
            }
        };
        this.zzd = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerZzd);
    }

    public final /* synthetic */ void zza(final AudioRouting audioRouting) {
        if (this.zzd == null) {
            return;
        }
        zzdi.zza().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzb(audioRouting);
            }
        });
    }

    public final /* synthetic */ void zzb(AudioRouting audioRouting) {
        final AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.zzc.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzc(routedDevice);
                }
            });
        }
    }

    public final /* synthetic */ void zzc(AudioDeviceInfo audioDeviceInfo) {
        if (this.zzd == null) {
            return;
        }
        zztn zztnVar = ((zztm) this.zzb).zza;
        if (zztnVar.zzj() != null) {
            zztnVar.zzj().zzc(audioDeviceInfo);
        }
    }

    public final /* synthetic */ void zzd() {
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.zzd;
        onRoutingChangedListener.getClass();
        this.zza.removeOnRoutingChangedListener(onRoutingChangedListener);
        this.zzd = null;
    }
}
