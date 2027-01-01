package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcem implements zzcer {
    public static final /* synthetic */ int zzb = 0;
    private static final List zzc = Collections.synchronizedList(new ArrayList());
    boolean zza;
    private final zzikz zzd;
    private final LinkedHashMap zze;
    private final Context zzh;
    private final zzceo zzi;
    private final List zzf = new ArrayList();
    private final List zzg = new ArrayList();
    private final Object zzj = new Object();
    private HashSet zzk = new HashSet();
    private boolean zzl = false;
    private boolean zzm = false;

    public zzcem(Context context, VersionInfoParcel versionInfoParcel, zzceo zzceoVar, @Nullable String str, zzcen zzcenVar) {
        Preconditions.checkNotNull(zzceoVar, "SafeBrowsing config is not present.");
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap();
        this.zzi = zzceoVar;
        Iterator it = zzceoVar.zze.iterator();
        while (it.hasNext()) {
            this.zzk.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzikz zzikzVarZzg = zzimy.zzg();
        zzikzVarZzg.zzn(9);
        if (str != null) {
            zzikzVarZzg.zzb(str);
            zzikzVarZzg.zzc(str);
        }
        zzila zzilaVarZzc = zzilb.zzc();
        String str2 = this.zzi.zza;
        if (str2 != null) {
            zzilaVarZzc.zza(str2);
        }
        zzikzVarZzg.zzd((zzilb) zzilaVarZzc.zzbu());
        zzimk zzimkVarZzc = zziml.zzc();
        zzimkVarZzc.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String str3 = versionInfoParcel.afmaVersion;
        if (str3 != null) {
            zzimkVarZzc.zza(str3);
        }
        long apkVersion = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (apkVersion > 0) {
            zzimkVarZzc.zzb(apkVersion);
        }
        zzikzVarZzg.zzk((zziml) zzimkVarZzc.zzbu());
        this.zzd = zzikzVarZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final zzceo zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final void zzb(String str) {
        synchronized (this.zzj) {
            zzikz zzikzVar = this.zzd;
            try {
                if (str == null) {
                    zzikzVar.zzi();
                } else {
                    zzikzVar.zzh(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final boolean zzc() {
        return this.zzi.zzc && !this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final void zzd(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.zzi.zzc && !this.zzl) {
            com.google.android.gms.ads.internal.zzt.zzc();
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e) {
                        e = e;
                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e3) {
                        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Fail to capture the webview", e3);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                zzceq.zza("Failed to capture the webview bitmap.");
                return;
            }
            this.zzl = true;
            Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzcel
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzg(bitmap);
                }
            };
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                runnable.run();
            } else {
                zzcgv.zza.execute(runnable);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final void zze(String str, Map map, int i2) {
        int iZza;
        synchronized (this.zzj) {
            if (i2 == 3) {
                try {
                    this.zzm = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            LinkedHashMap linkedHashMap = this.zze;
            if (linkedHashMap.containsKey(str)) {
                if (i2 == 3 && (iZza = zzimh.zza(3)) != 0) {
                    ((zzimi) linkedHashMap.get(str)).zze(iZza);
                }
                return;
            }
            zzimi zzimiVarZze = zzimj.zze();
            int iZza2 = zzimh.zza(i2);
            if (iZza2 != 0) {
                zzimiVarZze.zze(iZza2);
            }
            zzimiVarZze.zza(linkedHashMap.size());
            zzimiVarZze.zzb(str);
            zzilm zzilmVarZzc = zzilp.zzc();
            if (!this.zzk.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.zzk.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        zzilk zzilkVarZzc = zzill.zzc();
                        zzilkVarZzc.zza(zzifx.zzx(str2));
                        zzilkVarZzc.zzb(zzifx.zzx(str3));
                        zzilmVarZzc.zza((zzill) zzilkVarZzc.zzbu());
                    }
                }
            }
            zzimiVarZze.zzc((zzilp) zzilmVarZzc.zzbu());
            linkedHashMap.put(str, zzimiVarZze);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final void zzf() {
        synchronized (this.zzj) {
            this.zze.keySet();
            zu5 zu5VarZza = zzheh.zza(Collections.EMPTY_MAP);
            zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzcei
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj) {
                    return this.zza.zzh((Map) obj);
                }
            };
            zzher zzherVar = zzcgv.zzh;
            zu5 zu5VarZzj = zzheh.zzj(zu5VarZza, zzhdoVar, zzherVar);
            zu5 zu5VarZzi = zzheh.zzi(zu5VarZzj, 10L, TimeUnit.SECONDS, zzcgv.zzd);
            zzheh.zzs(zu5VarZzj, new zzceh(this, zu5VarZzi), zzherVar);
            zzc.add(zu5VarZzi);
        }
    }

    public final /* synthetic */ void zzg(Bitmap bitmap) {
        zzifw zzifwVarZzC = zzifx.zzC();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzifwVarZzC);
        synchronized (this.zzj) {
            zzikz zzikzVar = this.zzd;
            zzimc zzimcVarZzc = zzime.zzc();
            zzimcVarZzc.zzb(zzifwVarZzC.zza());
            zzimcVarZzc.zza("image/png");
            zzimcVarZzc.zzc(2);
            zzikzVar.zzj((zzime) zzimcVarZzc.zzbu());
        }
    }

    public final /* synthetic */ zu5 zzh(Map map) {
        int length;
        zzimi zzimiVar;
        zu5 zu5VarZzk;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        Object obj = this.zzj;
                        synchronized (obj) {
                            try {
                                length = jSONArrayOptJSONArray.length();
                                synchronized (obj) {
                                    zzimiVar = (zzimi) this.zze.get(str);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (zzimiVar == null) {
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
                            sb.append("Cannot find the corresponding resource object for ");
                            sb.append(str);
                            zzceq.zza(sb.toString());
                        } else {
                            for (int i2 = 0; i2 < length; i2++) {
                                zzimiVar.zzd(jSONArrayOptJSONArray.getJSONObject(i2).getString("threat_type"));
                            }
                            this.zza = (length > 0) | this.zza;
                        }
                    }
                }
            } catch (JSONException e) {
                if (((Boolean) zzbma.zza.zze()).booleanValue()) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zze("Failed to get SafeBrowsing metadata", e);
                }
                return zzheh.zzc(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (this.zza) {
            synchronized (this.zzj) {
                this.zzd.zzn(10);
            }
        }
        boolean z = this.zza;
        if (!(z && this.zzi.zzg) && (!(this.zzm && this.zzi.zzf) && (z || !this.zzi.zzd))) {
            return zzheh.zza(null);
        }
        synchronized (this.zzj) {
            try {
                Iterator it = this.zze.values().iterator();
                while (it.hasNext()) {
                    this.zzd.zzf((zzimj) ((zzimi) it.next()).zzbu());
                }
                zzikz zzikzVar = this.zzd;
                zzikzVar.zzl(this.zzf);
                zzikzVar.zzm(this.zzg);
                if (zzceq.zzb()) {
                    String strZza = zzikzVar.zza();
                    String strZzg = zzikzVar.zzg();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strZza).length() + 38 + String.valueOf(strZzg).length() + 15);
                    sb2.append("Sending SB report\n  url: ");
                    sb2.append(strZza);
                    sb2.append("\n  clickUrl: ");
                    sb2.append(strZzg);
                    sb2.append("\n  resources: \n");
                    StringBuilder sb3 = new StringBuilder(sb2.toString());
                    for (zzimj zzimjVar : zzikzVar.zze()) {
                        sb3.append("    [");
                        sb3.append(zzimjVar.zzd());
                        sb3.append("] ");
                        sb3.append(zzimjVar.zzc());
                    }
                    zzceq.zza(sb3.toString());
                }
                zu5 zu5VarZzb = new com.google.android.gms.ads.internal.util.zzbl(this.zzh).zzb(1, this.zzi.zzb, null, ((zzimy) zzikzVar.zzbu()).zzaN());
                if (zzceq.zzb()) {
                    zu5VarZzb.addListener(zzcek.zza, zzcgv.zza);
                }
                zu5VarZzk = zzheh.zzk(zu5VarZzb, zzcej.zza, zzcgv.zzh);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zu5VarZzk;
    }
}
