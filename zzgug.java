package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
final class zzgug {
    public static final /* synthetic */ int zzb = 0;
    private static final zzguy zzc = new zzguy("OverlayDisplayService");
    private static final Intent zzd = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");
    final zzgux zza;
    private final String zze;

    public zzgug(Context context) {
        if (zzgva.zza(context)) {
            this.zza = new zzgux(context.getApplicationContext(), zzc, "OverlayDisplayService", zzd, zzgtr.zza);
        } else {
            this.zza = null;
        }
        this.zze = context.getPackageName();
    }

    private static boolean zzh(String str) {
        return zzgwq.zza(str).trim().isEmpty();
    }

    private static void zzi(String str, zzguf zzgufVar) {
        if (zzh(str)) {
            return;
        }
        str.getClass();
        zzgufVar.zza(str.trim());
    }

    private static boolean zzj(zzgul zzgulVar, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!zzh((String) it.next())) {
                return true;
            }
        }
        zzc.zzc(str, new Object[0]);
        zzguj zzgujVarZze = zzguk.zze();
        zzgujVarZze.zzc(0);
        zzgujVarZze.zza(8160);
        zzgulVar.zza(zzgujVarZze.zze());
        return false;
    }

    public final void zza(final zzgui zzguiVar, final zzgul zzgulVar) {
        zzgux zzguxVar = this.zza;
        if (zzguxVar == null) {
            zzc.zzc("error: %s", "Play Store not found.");
        } else if (zzj(zzgulVar, "Failed to apply OverlayDisplayShowRequest: missing appId and sessionToken.", Arrays.asList(null, zzguiVar.zzb()))) {
            zzguxVar.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgud
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zze(zzguiVar, zzgulVar);
                }
            });
        }
    }

    public final void zzb(final zzgtn zzgtnVar, final zzgul zzgulVar) {
        zzgux zzguxVar = this.zza;
        if (zzguxVar == null) {
            zzc.zzc("error: %s", "Play Store not found.");
        } else if (zzj(zzgulVar, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(zzgtnVar.zza(), zzgtnVar.zzb()))) {
            zzguxVar.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgts
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzf(zzgtnVar, zzgulVar);
                }
            });
        }
    }

    public final void zzc(final zzgun zzgunVar, final zzgul zzgulVar, final int i2) {
        zzgux zzguxVar = this.zza;
        if (zzguxVar == null) {
            zzc.zzc("error: %s", "Play Store not found.");
        } else if (zzj(zzgulVar, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(zzgunVar.zza(), zzgunVar.zzb()))) {
            zzguxVar.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgtu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzg(zzgunVar, i2, zzgulVar);
                }
            });
        }
    }

    public final void zzd() {
        zzgux zzguxVar = this.zza;
        if (zzguxVar == null) {
            return;
        }
        zzc.zza("unbind LMD display overlay service", new Object[0]);
        zzguxVar.zzb();
    }

    public final /* synthetic */ void zze(zzgui zzguiVar, zzgul zzgulVar) {
        try {
            zzgux zzguxVar = this.zza;
            if (zzguxVar == null) {
                throw null;
            }
            zzgtb zzgtbVar = (zzgtb) zzguxVar.zzc();
            if (zzgtbVar == null) {
                return;
            }
            String str = this.zze;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putBinder("windowToken", zzguiVar.zza());
            zzi(zzguiVar.zzk(), new zzguf() { // from class: com.google.android.gms.internal.ads.zzgtv
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i2 = zzgug.zzb;
                    bundle.putString("adFieldEnifd", str2);
                }
            });
            bundle.putInt("layoutGravity", zzguiVar.zzc());
            bundle.putFloat("layoutVerticalMargin", zzguiVar.zzd());
            bundle.putInt("displayMode", 0);
            bundle.putInt("triggerMode", 0);
            bundle.putInt("theme", 0);
            bundle.putInt("windowWidthPx", zzguiVar.zzi());
            zzi(null, new zzguf() { // from class: com.google.android.gms.internal.ads.zzgtw
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i2 = zzgug.zzb;
                    bundle.putString("deeplinkUrl", str2);
                }
            });
            zzi(null, new zzguf() { // from class: com.google.android.gms.internal.ads.zzgtx
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i2 = zzgug.zzb;
                    bundle.putString("sessionToken", str2);
                }
            });
            zzi(zzguiVar.zzb(), new zzguf() { // from class: com.google.android.gms.internal.ads.zzgty
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i2 = zzgug.zzb;
                    bundle.putString("appId", str2);
                }
            });
            zzi(null, new zzguf() { // from class: com.google.android.gms.internal.ads.zzgtz
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i2 = zzgug.zzb;
                    bundle.putString("thirdPartyAuthCallerId", str2);
                }
            });
            bundle.putBoolean("stableSessionToken", true);
            zzgtbVar.zze(str, bundle, new zzgue(this, zzgulVar));
        } catch (RemoteException e) {
            zzc.zzd(e, "show overlay display from: %s", this.zze);
        }
    }

    public final /* synthetic */ void zzf(zzgtn zzgtnVar, zzgul zzgulVar) {
        try {
            zzgux zzguxVar = this.zza;
            if (zzguxVar == null) {
                throw null;
            }
            zzgtb zzgtbVar = (zzgtb) zzguxVar.zzc();
            if (zzgtbVar == null) {
                return;
            }
            String str = this.zze;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            zzi(zzgtnVar.zza(), new zzguf() { // from class: com.google.android.gms.internal.ads.zzgua
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i2 = zzgug.zzb;
                    bundle.putString("sessionToken", str2);
                }
            });
            zzi(zzgtnVar.zzb(), new zzguf() { // from class: com.google.android.gms.internal.ads.zzgub
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i2 = zzgug.zzb;
                    bundle.putString("appId", str2);
                }
            });
            zzgtbVar.zzf(bundle, new zzgue(this, zzgulVar));
        } catch (RemoteException e) {
            zzc.zzd(e, "dismiss overlay display from: %s", this.zze);
        }
    }

    public final /* synthetic */ void zzg(zzgun zzgunVar, int i2, zzgul zzgulVar) {
        try {
            zzgux zzguxVar = this.zza;
            if (zzguxVar == null) {
                throw null;
            }
            zzgtb zzgtbVar = (zzgtb) zzguxVar.zzc();
            if (zzgtbVar == null) {
                return;
            }
            String str = this.zze;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putInt("displayMode", i2);
            zzi(zzgunVar.zza(), new zzguf() { // from class: com.google.android.gms.internal.ads.zzguc
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i3 = zzgug.zzb;
                    bundle.putString("sessionToken", str2);
                }
            });
            zzi(zzgunVar.zzb(), new zzguf() { // from class: com.google.android.gms.internal.ads.zzgtt
                @Override // com.google.android.gms.internal.ads.zzguf
                public final /* synthetic */ void zza(String str2) {
                    int i3 = zzgug.zzb;
                    bundle.putString("appId", str2);
                }
            });
            zzgtbVar.zzg(bundle, new zzgue(this, zzgulVar));
        } catch (RemoteException e) {
            zzc.zzd(e, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i2), this.zze);
        }
    }
}
