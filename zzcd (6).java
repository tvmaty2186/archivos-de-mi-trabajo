package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import defpackage.k5c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcd {
    private final zzgwr zza;
    private final Handler zzb;

    @Nullable
    private zzcc zzc;

    @Nullable
    private zzd zzd;
    private int zzf;
    private zzch zzh;
    private float zzg = 1.0f;
    private int zze = 0;

    public zzcd(final Context context, Looper looper, zzcc zzccVar) {
        this.zza = zzgwu.zza(new zzgwr() { // from class: com.google.android.gms.internal.ads.zzcb
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return zzcj.zza(context);
            }
        });
        this.zzc = zzccVar;
        this.zzb = new Handler(looper);
    }

    private final void zzf() {
        int i2 = this.zze;
        if (i2 == 1 || i2 == 0 || this.zzh == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.zza.zza();
        zzch zzchVar = this.zzh;
        if (Build.VERSION.SDK_INT >= 26) {
            audioManager.abandonAudioFocusRequest(zzchVar.zzc());
        } else {
            audioManager.abandonAudioFocus(zzchVar.zzb());
        }
    }

    private final void zzg(int i2) {
        if (this.zze == i2) {
            return;
        }
        this.zze = i2;
        float f = i2 == 4 ? 0.2f : 1.0f;
        if (this.zzg != f) {
            this.zzg = f;
            zzcc zzccVar = this.zzc;
            if (zzccVar != null) {
                zzccVar.zza(f);
            }
        }
    }

    private final void zzh(int i2) {
        zzcc zzccVar = this.zzc;
        if (zzccVar != null) {
            zzccVar.zzb(i2);
        }
    }

    public final float zza() {
        return this.zzg;
    }

    public final void zzb(@Nullable zzd zzdVar) {
        if (Objects.equals(this.zzd, zzdVar)) {
            return;
        }
        this.zzd = zzdVar;
        this.zzf = zzdVar == null ? 0 : 1;
    }

    public final int zzc(boolean z, int i2) {
        int iRequestAudioFocus;
        if (i2 == 1 || this.zzf != 1) {
            zzf();
            zzg(0);
            return 1;
        }
        int i3 = this.zze;
        int i4 = 3;
        if (!z) {
            if (i3 != 1) {
                return i3 != 3 ? 1 : 0;
            }
            return -1;
        }
        if (i3 == 2) {
            return 1;
        }
        if (this.zzh == null) {
            zzce zzceVar = new zzce(1);
            zzd zzdVar = this.zzd;
            zzdVar.getClass();
            zzceVar.zzb(zzdVar);
            zzceVar.zzc(true);
            zzceVar.zza(new AudioManager.OnAudioFocusChangeListener() { // from class: com.google.android.gms.internal.ads.zzca
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final /* synthetic */ void onAudioFocusChange(int i5) {
                    this.zza.zze(i5);
                }
            }, this.zzb);
            this.zzh = zzceVar.zzd();
        }
        AudioManager audioManager = (AudioManager) this.zza.zza();
        zzch zzchVar = this.zzh;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            iRequestAudioFocus = audioManager.requestAudioFocus(zzchVar.zzc());
        } else {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListenerZzb = zzchVar.zzb();
            zzd zzdVarZza = zzchVar.zza();
            if (i5 >= 26) {
                try {
                    int volumeControlStream = zzdVarZza.zza().getVolumeControlStream();
                    if (volumeControlStream != Integer.MIN_VALUE) {
                        i4 = volumeControlStream;
                    }
                } catch (RuntimeException unused) {
                }
            }
            iRequestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListenerZzb, i4, 1);
        }
        if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
            zzg(2);
            return 1;
        }
        zzg(1);
        return -1;
    }

    public final void zzd() {
        this.zzc = null;
        zzf();
        zzg(0);
    }

    public final /* synthetic */ void zze(int i2) {
        if (i2 == -3 || i2 == -2) {
            if (i2 != -2) {
                zzg(4);
                return;
            } else {
                zzh(0);
                zzg(3);
                return;
            }
        }
        if (i2 == -1) {
            zzh(-1);
            zzf();
            zzg(1);
        } else if (i2 != 1) {
            k5c.v(new StringBuilder(String.valueOf(i2).length() + 27), "Unknown focus change type: ", i2, "AudioFocusManager");
        } else {
            zzg(2);
            zzh(1);
        }
    }
}
