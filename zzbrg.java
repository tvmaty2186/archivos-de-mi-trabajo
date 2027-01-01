package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.vb7;
import defpackage.vy1;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.http.HttpHost;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbrg implements zzbqs {

    @Nullable
    private final com.google.android.gms.ads.internal.zzb zza;

    @Nullable
    private final zzeaw zzb;

    @Nullable
    private final zzbze zzd;

    @Nullable
    private final zzelr zze;

    @Nullable
    private final zzcuo zzf;

    @Nullable
    private final zzddd zzg;
    private final zzdct zzh;

    @Nullable
    private com.google.android.gms.ads.internal.util.client.zzu zzc = null;
    private com.google.android.gms.ads.internal.overlay.zzaa zzi = null;
    private final zzher zzj = zzcgv.zzh;

    public zzbrg(com.google.android.gms.ads.internal.zzb zzbVar, zzbze zzbzeVar, zzelr zzelrVar, zzeaw zzeawVar, zzcuo zzcuoVar, zzddd zzdddVar, zzdct zzdctVar) {
        this.zza = zzbVar;
        this.zzd = zzbzeVar;
        this.zze = zzelrVar;
        this.zzb = zzeawVar;
        this.zzf = zzcuoVar;
        this.zzg = zzdddVar;
        this.zzh = zzdctVar;
    }

    public static boolean zzb(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    public static int zzc(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    public static Uri zzd(Context context, zzbbo zzbboVar, Uri uri, View view, @Nullable Activity activity, @Nullable zzfmn zzfmnVar) {
        if (zzbboVar != null) {
            try {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznR)).booleanValue() || zzfmnVar == null) {
                    if (zzbboVar.zze(uri)) {
                        return zzbboVar.zzd(uri, context, view, activity);
                    }
                } else if (zzbboVar.zze(uri)) {
                    return zzfmnVar.zza(uri, context, view, activity);
                }
            } catch (zzbbp unused) {
            } catch (Exception e) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            }
        }
        return uri;
    }

    public static Uri zze(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") == null) {
                return uri;
            }
            return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
        } catch (UnsupportedOperationException e) {
            String strValueOf = String.valueOf(uri.toString());
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error adding click uptime parameter to url: ".concat(strValueOf), e);
            return uri;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:135:0x0360  */
    /* JADX WARN: Code duplicated, block: B:197:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:198:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:211:0x050f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0515  */
    /* JADX WARN: Code duplicated, block: B:214:0x053a  */
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final void zzf(String str, com.google.android.gms.ads.internal.client.zza zzaVar, Map map, String str2) throws URISyntaxException {
        String str3;
        boolean zZzb;
        Intent uri;
        int i2;
        HashMap map2;
        boolean z;
        String string;
        boolean z2;
        Bundle bundleZzl;
        zzddd zzdddVar;
        Map map3 = map;
        zzcly zzclyVar = (zzcly) zzaVar;
        zzflq zzflqVarZzC = zzclyVar.zzC();
        zzflt zzfltVarZzaC = zzclyVar.zzaC();
        boolean zZza = false;
        if (zzflqVarZzC == null || zzfltVarZzaC == null) {
            str3 = "";
            zZzb = false;
        } else {
            str3 = zzfltVarZzaC.zzb;
            zZzb = zzflqVarZzC.zzb();
        }
        boolean z3 = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmx)).booleanValue() && map3.containsKey("sc") && ((String) map3.get("sc")).equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) ? false : true;
        boolean z4 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoF)).booleanValue() && map3.containsKey("ig_cl") && ((String) map3.get("ig_cl")).equals("true");
        if ("expand".equalsIgnoreCase(str2)) {
            if (zzclyVar.zzW()) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Cannot expand WebView that is already expanded.");
                return;
            } else {
                zzm(false);
                ((zzcnp) zzaVar).zzaI(zzb(map3), zzc(map3), z3);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            zzm(false);
            boolean z5 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznN)).booleanValue() && Objects.equals(map3.get("is_allowed_for_lock_screen"), "1");
            if (str != null) {
                ((zzcnp) zzaVar).zzaJ(zzb(map3), zzc(map3), str, z3, z5);
                return;
            } else {
                ((zzcnp) zzaVar).zzaK(zzb(map3), zzc(map3), (String) map3.get(TJAdUnitConstants.String.HTML), (String) map3.get("baseurl"), z3);
                return;
            }
        }
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            Context context = zzclyVar.getContext();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfW)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("User opt out chrome custom tab.");
                zzh(10);
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfP)).booleanValue()) {
                    String strB = vy1.b(context, null, false);
                    if (strB != null && !context.getPackageName().equals(strB)) {
                        zZza = true;
                    }
                } else {
                    zZza = zzbks.zza(context);
                }
                if (zZza) {
                    zzm(true);
                    if (TextUtils.isEmpty(str)) {
                        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Cannot open browser with null or empty url");
                        zzh(7);
                        return;
                    }
                    Uri uriZze = zze(zzd(zzclyVar.getContext(), zzclyVar.zzS(), Uri.parse(str), zzclyVar.zzE(), zzclyVar.zzj(), zzclyVar.zzT()));
                    if (zZzb && this.zze != null && zzj(zzaVar, zzclyVar.getContext(), uriZze.toString(), str3)) {
                        return;
                    }
                    this.zzi = new zzbrc(this);
                    zzcnp zzcnpVar = (zzcnp) zzaVar;
                    String string2 = uriZze.toString();
                    com.google.android.gms.ads.internal.overlay.zzaa zzaaVar = this.zzi;
                    Bundle bundle = new Bundle();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfV)).booleanValue()) {
                        if (map3.containsKey("cct_init_h")) {
                            try {
                                bundle.putInt("h", Integer.parseInt((String) map3.get("cct_init_h")));
                            } catch (NumberFormatException e) {
                                com.google.android.gms.ads.internal.util.zze.zzb("Invalid cct initial height parameter.", e);
                                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "OpenGmsgHandler.getChromeCustomTabConfigBundle");
                            }
                        }
                        if (map3.containsKey("cct_bp")) {
                            try {
                                bundle.putInt("cbp", Integer.parseInt((String) map3.get("cct_bp")));
                            } catch (NumberFormatException e2) {
                                com.google.android.gms.ads.internal.util.zze.zzb("Invalid cct close button position parameter.", e2);
                                com.google.android.gms.ads.internal.zzt.zzh().zzh(e2, "OpenGmsgHandler.getChromeCustomTabConfigBundle");
                            }
                        }
                    }
                    zzcnpVar.zzaH(new com.google.android.gms.ads.internal.overlay.zzc(null, string2, null, null, null, null, null, null, new vb7(zzaaVar).asBinder(), true, bundle), z3, z4, str3);
                    return;
                }
                zzh(4);
            }
            map3.put("use_first_package", "true");
            map3.put("use_running_process", "true");
            zzl(zzaVar, map3, zZzb, str3, z3, z4);
            return;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar2 = zzaVar;
        if (MBridgeConstans.DYNAMIC_VIEW_WX_APP.equalsIgnoreCase(str2) && "true".equalsIgnoreCase((String) map3.get("system_browser"))) {
            zzl(zzaVar2, map3, zZzb, str3, z3, z4);
            return;
        }
        boolean z6 = z4;
        boolean z7 = zZzb;
        String str4 = str3;
        if ("open_app".equalsIgnoreCase(str2)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjL)).booleanValue()) {
                zzm(true);
                String str5 = (String) map3.get("p");
                if (str5 == null) {
                    int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Package name missing from open app action.");
                    return;
                }
                if (z7 && this.zze != null && zzj(zzaVar2, zzclyVar.getContext(), str5, str4)) {
                    return;
                }
                PackageManager packageManager = zzclyVar.getContext().getPackageManager();
                if (packageManager == null) {
                    int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Cannot get package manager from open app action.");
                    return;
                } else {
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str5);
                    if (launchIntentForPackage != null) {
                        ((zzcnp) zzaVar2).zzaH(new com.google.android.gms.ads.internal.overlay.zzc(launchIntentForPackage, this.zzi), z3, z6, str4);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        zzm(true);
        String str6 = (String) map3.get("intent_url");
        if (TextUtils.isEmpty(str6)) {
            uri = null;
        } else {
            try {
                uri = Intent.parseUri(str6, 0);
            } catch (URISyntaxException e3) {
                String strValueOf = String.valueOf(str6);
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error parsing the url: ".concat(strValueOf), e3);
                uri = null;
            }
        }
        if (uri == null || uri.getData() == null) {
            i2 = 4;
        } else {
            Uri data = uri.getData();
            if (Uri.EMPTY.equals(data)) {
                i2 = 4;
            } else {
                Uri uriZze2 = zze(zzd(zzclyVar.getContext(), zzclyVar.zzS(), data, zzclyVar.zzE(), zzclyVar.zzj(), zzclyVar.zzT()));
                if (TextUtils.isEmpty(uri.getType())) {
                    i2 = 4;
                } else {
                    i2 = 4;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjM)).booleanValue()) {
                        uri.setDataAndType(uriZze2, uri.getType());
                    }
                }
                uri.setData(uriZze2);
            }
        }
        boolean z8 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkh)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map3.containsKey("event_id");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoK)).booleanValue() && (zzdddVar = this.zzg) != null) {
            zzdddVar.zzl();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoN)).booleanValue() && this.zzh != null && map3.get("hf") != null && ((String) map3.get("hf")).equals("2") && map3.get("hstp") != null) {
            try {
                String str7 = (String) map3.get("hstp");
                String str8 = (String) map3.get("hsr");
                String str9 = (String) map3.get("hseqp");
                boolean zEquals = ((String) map3.getOrDefault("hsat", TJAdUnitConstants.String.FALSE)).equals("true");
                if (str8 != null && str9 != null) {
                    if (TextUtils.isEmpty(str9)) {
                        bundleZzl = null;
                    } else {
                        try {
                            bundleZzl = com.google.android.gms.ads.internal.util.zzbp.zzl(new JSONObject(str9));
                        } catch (JSONException e4) {
                            int i8 = com.google.android.gms.ads.internal.util.zze.zza;
                            if (com.google.android.gms.ads.internal.util.client.zzo.zzm(i2)) {
                                Log.i("Ads", "Failed to parse extra query params", e4);
                            }
                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e4, "OpenGmsgHandler.parseHsdpExtraQueryParams");
                            bundleZzl = null;
                        }
                    }
                    this.zzh.zzc(((zzcly) zzaVar2).getContext(), str7, str8, bundleZzl, zEquals, new zzbrd(this, str4));
                    if (z3) {
                        try {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoO)).booleanValue()) {
                                ((zzdmj) zzaVar2).zzdv();
                            }
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoP)).booleanValue()) {
                                zzaVar2.onAdClicked();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            z2 = true;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoS)).booleanValue()) {
                                zzcbc.zzc(zzclyVar.getContext()).zzh(th, "HsdpServiceUnsampled.invokeOpen");
                            } else {
                                zzcbc.zza(zzclyVar.getContext()).zzh(th, "HsdpService.invokeOpen");
                            }
                            z3 = z2;
                            map2 = new HashMap();
                            if (z8) {
                                zzbre zzbreVar = new zzbre(this, z3, zzaVar2, map2, map3);
                                zzaVar2 = zzaVar2;
                                map3 = map3;
                                this.zzi = zzbreVar;
                                z = false;
                            } else {
                                z = z3;
                            }
                            if (uri != null) {
                                if (z7) {
                                }
                                ((zzcnp) zzaVar2).zzaH(new com.google.android.gms.ads.internal.overlay.zzc(uri, this.zzi), z, z6, str4);
                                return;
                            }
                            if (TextUtils.isEmpty(str)) {
                                string = str;
                            } else {
                                string = zze(zzd(zzclyVar.getContext(), zzclyVar.zzS(), Uri.parse(str), zzclyVar.zzE(), zzclyVar.zzj(), zzclyVar.zzT())).toString();
                            }
                            if (z7) {
                            }
                            ((zzcnp) zzaVar2).zzaH(new com.google.android.gms.ads.internal.overlay.zzc((String) map3.get("i"), string, (String) map3.get("m"), (String) map3.get("p"), (String) map3.get("c"), (String) map3.get("f"), (String) map3.get("e"), this.zzi), z, z6, str4);
                        }
                    }
                    return;
                }
                com.google.android.gms.ads.internal.util.zze.zza("HSDP service parameters missing.");
            } catch (Throwable th2) {
                th = th2;
                z2 = z3;
            }
        }
        map2 = new HashMap();
        if (z8) {
            zzbre zzbreVar2 = new zzbre(this, z3, zzaVar2, map2, map3);
            zzaVar2 = zzaVar2;
            map3 = map3;
            this.zzi = zzbreVar2;
            z = false;
        } else {
            z = z3;
        }
        if (uri != null) {
            if (z7 || this.zze == null || !zzj(zzaVar2, zzclyVar.getContext(), uri.getData().toString(), str4)) {
                ((zzcnp) zzaVar2).zzaH(new com.google.android.gms.ads.internal.overlay.zzc(uri, this.zzi), z, z6, str4);
                return;
            } else {
                if (z8) {
                    map2.put((String) map3.get("event_id"), Boolean.TRUE);
                    ((zzbtq) zzaVar2).zze("openIntentAsync", map2);
                    return;
                }
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            string = zze(zzd(zzclyVar.getContext(), zzclyVar.zzS(), Uri.parse(str), zzclyVar.zzE(), zzclyVar.zzj(), zzclyVar.zzT())).toString();
        } else {
            string = str;
        }
        if (z7 || this.zze == null || !zzj(zzaVar2, zzclyVar.getContext(), string, str4)) {
            ((zzcnp) zzaVar2).zzaH(new com.google.android.gms.ads.internal.overlay.zzc((String) map3.get("i"), string, (String) map3.get("m"), (String) map3.get("p"), (String) map3.get("c"), (String) map3.get("f"), (String) map3.get("e"), this.zzi), z, z6, str4);
        } else if (z8) {
            map2.put((String) map3.get("event_id"), Boolean.TRUE);
            ((zzbtq) zzaVar2).zze("openIntentAsync", map2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzkb)).booleanValue() != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00de, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzjW)).booleanValue() : ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzjV)).booleanValue()) != false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zzj(com.google.android.gms.ads.internal.client.zza r10, android.content.Context r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbrg.zzj(com.google.android.gms.ads.internal.client.zza, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    private final void zzk(Context context, String str, String str2) {
        zzelr zzelrVar = this.zze;
        zzelrVar.zzd(str);
        zzeaw zzeawVar = this.zzb;
        if (zzeawVar != null) {
            zzemc.zzd(context, zzeawVar, zzelrVar, str, "dialog_not_shown", zzgze.zzb("dialog_not_shown_reason", str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:9:0x0089  */
    private final void zzl(com.google.android.gms.ads.internal.client.zza zzaVar, Map map, boolean z, String str, boolean z2, boolean z3) {
        boolean z4;
        Uri uriBuild;
        zzcly zzclyVar;
        Intent intentZzd;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoZzb;
        zzm(true);
        zzcly zzclyVar2 = (zzcly) zzaVar;
        Context context = zzclyVar2.getContext();
        zzbbo zzbboVarZzS = zzclyVar2.zzS();
        View viewZzE = zzclyVar2.zzE();
        zzfmn zzfmnVarZzT = zzclyVar2.zzT();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        if (TextUtils.isEmpty(str2)) {
            zzclyVar = zzclyVar2;
            intentZzd = null;
        } else {
            Uri uriZze = zze(zzd(context, zzbboVarZzS, Uri.parse(str2), viewZzE, null, zzfmnVarZzT));
            boolean z5 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z6 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                z4 = true;
            } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfL)).booleanValue()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (HttpHost.DEFAULT_SCHEME_NAME.equalsIgnoreCase(uriZze.getScheme())) {
                uriBuild = uriZze.buildUpon().scheme("https").build();
            } else {
                uriBuild = "https".equalsIgnoreCase(uriZze.getScheme()) ? uriZze.buildUpon().scheme(HttpHost.DEFAULT_SCHEME_NAME).build() : null;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentZza = zzbrf.zza(uriZze, context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
            Intent intentZza2 = zzbrf.zza(uriBuild, context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
            if (z4) {
                com.google.android.gms.ads.internal.zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzq(context, intentZza);
                com.google.android.gms.ads.internal.zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzq(context, intentZza2);
            }
            ResolveInfo resolveInfoZzc = zzbrf.zzc(intentZza, arrayList, context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
            if (resolveInfoZzc != null) {
                intentZzd = zzbrf.zzd(intentZza, resolveInfoZzc, context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
            } else {
                if (intentZza2 != null && (resolveInfoZzb = zzbrf.zzb(intentZza2, context, zzbboVarZzS, viewZzE, zzfmnVarZzT)) != null) {
                    intentZzd = zzbrf.zzd(intentZza, resolveInfoZzb, context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
                    if (zzbrf.zzb(intentZzd, context, zzbboVarZzS, viewZzE, zzfmnVarZzT) == null) {
                    }
                }
                if (arrayList.isEmpty()) {
                    zzclyVar = zzclyVar2;
                } else if (!z6 || activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                    zzclyVar = zzclyVar2;
                    if (z5) {
                        intentZzd = zzbrf.zzd(intentZza, (ResolveInfo) arrayList.get(0), context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i2);
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                int i3 = i2 + 1;
                                if (it.hasNext()) {
                                    zzclyVar = zzclyVar2;
                                    if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                        intentZzd = zzbrf.zzd(intentZza, resolveInfo, context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
                                    } else {
                                        zzclyVar2 = zzclyVar;
                                    }
                                } else {
                                    i2 = i3;
                                }
                            }
                        } else {
                            zzclyVar = zzclyVar2;
                            if (z5) {
                                intentZzd = zzbrf.zzd(intentZza, (ResolveInfo) arrayList.get(0), context, zzbboVarZzS, viewZzE, zzfmnVarZzT);
                            }
                        }
                    }
                }
                intentZzd = intentZza;
            }
            zzclyVar = zzclyVar2;
        }
        if (!z || this.zze == null || intentZzd == null || !zzj(zzaVar, zzclyVar.getContext(), intentZzd.getData().toString(), str)) {
            try {
                ((zzcnp) zzaVar).zzaH(new com.google.android.gms.ads.internal.overlay.zzc(intentZzd, this.zzi), z2, z3, str);
            } catch (ActivityNotFoundException e) {
                String message = e.getMessage();
                int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi(message);
            }
        }
    }

    private final void zzm(boolean z) {
        zzbze zzbzeVar = this.zzd;
        if (zzbzeVar != null) {
            zzbzeVar.zzb(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final void zzh(int i2) {
        zzeaw zzeawVar;
        String str;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfO)).booleanValue() || (zzeawVar = this.zzb) == null) {
            return;
        }
        zzeav zzeavVarZza = zzeawVar.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "cct_action");
        switch (i2) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            case 9:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        zzeavVarZza.zzc("cct_open_status", str);
        zzeavVarZza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcuo zzcuoVar;
        com.google.android.gms.ads.internal.client.zza zzaVar = (com.google.android.gms.ads.internal.client.zza) obj;
        String str = (String) map.get("u");
        Map map2 = new HashMap();
        zzcly zzclyVar = (zzcly) zzaVar;
        if (zzclyVar.zzC() != null) {
            map2 = zzclyVar.zzC().zzaw;
        }
        String strZza = zzcff.zza(str, zzclyVar.getContext(), true, map2);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Action missing from an open GMSG.");
            return;
        }
        com.google.android.gms.ads.internal.zzb zzbVar = this.zza;
        if (zzbVar == null || zzbVar.zzb()) {
            zzheh.zzs((((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlO)).booleanValue() && (zzcuoVar = this.zzf) != null && zzcuo.zzc(strZza)) ? zzcuoVar.zzb(strZza, com.google.android.gms.ads.internal.client.zzay.zzh()) : zzheh.zza(strZza), new zzbrb(this, map, zzaVar, str2), this.zzj);
        } else {
            zzbVar.zzc(strZza);
        }
    }

    public final /* synthetic */ void zzg(String str, String str2, Bundle bundle) {
        zzeaw zzeawVar = this.zzb;
        if (zzeawVar == null) {
            return;
        }
        String strEncodeToString = bundle != null ? Base64.encodeToString(com.google.android.gms.ads.internal.client.zzay.zza().zzn(bundle, new JSONObject()).toString().getBytes(), 1) : null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            zzeav zzeavVarZza = zzeawVar.zza();
            zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, str);
            if (str2 != null) {
                zzeavVarZza.zzc("gqi", str2);
            }
            if (strEncodeToString != null) {
                zzeavVarZza.zzc("hsoe", strEncodeToString);
            }
            zzeavVarZza.zzf();
        }
    }
}
