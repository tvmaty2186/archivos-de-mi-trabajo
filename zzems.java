package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzems implements zzemt {
    public static /* synthetic */ zzemy zzk(String str, String str2, String str3, zzemu zzemuVar, String str4, WebView webView, String str5, String str6, zzemv zzemvVar) {
        zzfww zzfwwVarZza = zzfww.zza("Google", str2);
        zzfwv zzfwvVarZzn = zzn("javascript");
        zzfwo zzfwoVarZzp = zzp(zzemuVar.toString());
        zzfwv zzfwvVar = zzfwv.NONE;
        if (zzfwvVarZzn == zzfwvVar) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzfwoVarZzp == null) {
            String strConcat = "Omid html session error; Unable to parse creative type: ".concat(zzemuVar.toString());
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
            return null;
        }
        zzfwv zzfwvVarZzn2 = zzn(str4);
        if (zzfwoVarZzp != zzfwo.VIDEO || zzfwvVarZzn2 != zzfwvVar) {
            zzfwi zzfwiVarZza = zzfwi.zza(zzfwwVarZza, webView, str5, "");
            return new zzemy(zzfwg.zze(zzfwh.zza(zzfwoVarZzp, zzo(zzemvVar.toString()), zzfwvVarZzn, zzfwvVarZzn2, true), zzfwiVarZza), zzfwiVarZza);
        }
        String strValueOf = String.valueOf(str4);
        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid html session error; Video events owner unknown for video creative: ".concat(strValueOf));
        return null;
    }

    public static /* synthetic */ zzemy zzl(String str, String str2, String str3, String str4, zzemu zzemuVar, WebView webView, String str5, String str6, zzemv zzemvVar) {
        zzfww zzfwwVarZza = zzfww.zza(str, str2);
        zzfwv zzfwvVarZzn = zzn("javascript");
        zzfwv zzfwvVarZzn2 = zzn(str4);
        zzfwo zzfwoVarZzp = zzp(zzemuVar.toString());
        zzfwv zzfwvVar = zzfwv.NONE;
        if (zzfwvVarZzn == zzfwvVar) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzfwoVarZzp == null) {
            String strConcat = "Omid js session error; Unable to parse creative type: ".concat(zzemuVar.toString());
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
            return null;
        }
        if (zzfwoVarZzp != zzfwo.VIDEO || zzfwvVarZzn2 != zzfwvVar) {
            zzfwi zzfwiVarZzb = zzfwi.zzb(zzfwwVarZza, webView, str5, "");
            return new zzemy(zzfwg.zze(zzfwh.zza(zzfwoVarZzp, zzo(zzemvVar.toString()), zzfwvVarZzn, zzfwvVarZzn2, true), zzfwiVarZzb), zzfwiVarZzb);
        }
        String strValueOf = String.valueOf(str4);
        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid js session error; Video events owner unknown for video creative: ".concat(strValueOf));
        return null;
    }

    @Nullable
    public static final zzemy zzm(final String str, final WebView webView, String str2, String str3, @Nullable final String str4, String str5, final zzemv zzemvVar, final zzemu zzemuVar, @Nullable final String str6) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() || !zzfwd.zzb()) {
            return null;
        }
        final String str7 = "javascript";
        final String str8 = "Google";
        final String str9 = "";
        return (zzemy) zzq(new zzemr(str8, str, str7, zzemuVar, str4, webView, str6, str9, zzemvVar) { // from class: com.google.android.gms.internal.ads.zzemi
            private final /* synthetic */ String zzb;
            private final /* synthetic */ zzemu zzd;
            private final /* synthetic */ String zze;
            private final /* synthetic */ WebView zzf;
            private final /* synthetic */ String zzg;
            private final /* synthetic */ zzemv zzi;
            private final /* synthetic */ String zza = "Google";
            private final /* synthetic */ String zzc = "javascript";
            private final /* synthetic */ String zzh = "";

            {
                this.zzb = str;
                this.zzd = zzemuVar;
                this.zze = str4;
                this.zzf = webView;
                this.zzg = str6;
                this.zzi = zzemvVar;
            }

            @Override // com.google.android.gms.internal.ads.zzemr
            public final /* synthetic */ Object zza() {
                return zzems.zzk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    private static zzfwv zzn(@Nullable String str) {
        if ("native".equals(str)) {
            return zzfwv.NATIVE;
        }
        return "javascript".equals(str) ? zzfwv.JAVASCRIPT : zzfwv.NONE;
    }

    private static zzfwr zzo(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    return zzfwr.ONE_PIXEL;
                }
            } else if (str.equals("definedByJavascript")) {
                return zzfwr.DEFINED_BY_JAVASCRIPT;
            }
        } else if (str.equals("beginToRender")) {
            return zzfwr.BEGIN_TO_RENDER;
        }
        return zzfwr.UNSPECIFIED;
    }

    @Nullable
    private static zzfwo zzp(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -382745961) {
            if (str.equals("htmlDisplay")) {
                return zzfwo.HTML_DISPLAY;
            }
            return null;
        }
        if (iHashCode == 112202875) {
            if (str.equals("video")) {
                return zzfwo.VIDEO;
            }
            return null;
        }
        if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
            return zzfwo.NATIVE_DISPLAY;
        }
        return null;
    }

    @Nullable
    private static final Object zzq(zzemr zzemrVar) {
        try {
            return zzemrVar.zza();
        } catch (RuntimeException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "omid exception");
            return null;
        }
    }

    private static final void zzr(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "omid exception");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final boolean zza(final Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue()) {
            Boolean bool = (Boolean) zzq(new zzemr() { // from class: com.google.android.gms.internal.ads.zzemq
                @Override // com.google.android.gms.internal.ads.zzemr
                public final /* synthetic */ Object zza() {
                    if (zzfwd.zzb()) {
                        return Boolean.TRUE;
                    }
                    zzfwd.zza(context);
                    return Boolean.valueOf(zzfwd.zzb());
                }
            });
            return bool != null && bool.booleanValue();
        }
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid flag is disabled");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    @Nullable
    public final String zzb(Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue()) {
            return (String) zzq(zzemh.zza);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    @Nullable
    public final zzemy zzc(final String str, final WebView webView, String str2, String str3, @Nullable final String str4, final String str5, final zzemv zzemvVar, final zzemu zzemuVar, @Nullable final String str6) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() || !zzfwd.zzb()) {
            return null;
        }
        final String str7 = "";
        final String str8 = "javascript";
        return (zzemy) zzq(new zzemr(str5, str, str8, str4, zzemuVar, webView, str6, str7, zzemvVar) { // from class: com.google.android.gms.internal.ads.zzemj
            private final /* synthetic */ String zza;
            private final /* synthetic */ String zzb;
            private final /* synthetic */ String zzd;
            private final /* synthetic */ zzemu zze;
            private final /* synthetic */ WebView zzf;
            private final /* synthetic */ String zzg;
            private final /* synthetic */ zzemv zzi;
            private final /* synthetic */ String zzc = "javascript";
            private final /* synthetic */ String zzh = "";

            {
                this.zzd = str4;
                this.zze = zzemuVar;
                this.zzf = webView;
                this.zzg = str6;
                this.zzi = zzemvVar;
            }

            @Override // com.google.android.gms.internal.ads.zzemr
            public final /* synthetic */ Object zza() {
                return zzems.zzl(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzd(final zzfwg zzfwgVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
            Objects.requireNonNull(zzfwgVar);
            zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfwgVar.zza();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zze(final zzfwg zzfwgVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemk
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
                    zzfwgVar.zzc();
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzf(final zzfwg zzfwgVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeml
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
                    zzfwgVar.zzd(view, zzfwq.NOT_VISIBLE, "Ad overlay");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzg(final zzfwg zzfwgVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue() && zzfwd.zzb()) {
                    zzfwgVar.zzb(view);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    @Nullable
    public final zzfwu zzh(final VersionInfoParcel versionInfoParcel, final WebView webView, boolean z) {
        final boolean z2 = true;
        return (zzfwu) zzq(new zzemr(webView, z2) { // from class: com.google.android.gms.internal.ads.zzemn
            private final /* synthetic */ WebView zzb;

            @Override // com.google.android.gms.internal.ads.zzemr
            public final /* synthetic */ Object zza() {
                VersionInfoParcel versionInfoParcel2 = this.zza;
                int i2 = versionInfoParcel2.buddyApkVersion;
                int i3 = versionInfoParcel2.clientJarVersion;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 1 + String.valueOf(i3).length());
                sb.append(i2);
                sb.append(".");
                sb.append(i3);
                return zzfwu.zza(zzfww.zza("Google", sb.toString()), this.zzb, true);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzi(final zzfwu zzfwuVar, final zzfwt zzfwtVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemo
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfwuVar.zzb(zzfwtVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzemt
    public final void zzj(final zzfwu zzfwuVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemp
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfwuVar.zzd(view, zzfwq.NOT_VISIBLE, "Ad overlay");
            }
        });
    }
}
