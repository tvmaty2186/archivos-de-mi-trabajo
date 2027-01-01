package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.lp4;
import defpackage.vb7;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdtg implements zzdrm, zzdje {

    @Nullable
    private final zzbwv zza;
    private final zzdeu zzb;
    private final zzdgv zzc;
    private final zzdea zzd;
    private final zzdmh zze;
    private final Context zzf;
    private final zzflq zzg;
    private final VersionInfoParcel zzh;
    private final zzfmj zzi;
    private boolean zzj = false;
    private boolean zzk = false;
    private boolean zzl = true;

    @Nullable
    private final zzbwr zzm;

    @Nullable
    private final zzbws zzn;

    public zzdtg(@Nullable zzbwr zzbwrVar, @Nullable zzbws zzbwsVar, @Nullable zzbwv zzbwvVar, zzdeu zzdeuVar, zzdgv zzdgvVar, zzdea zzdeaVar, zzdmh zzdmhVar, Context context, zzflq zzflqVar, VersionInfoParcel versionInfoParcel, zzfmj zzfmjVar) {
        this.zzm = zzbwrVar;
        this.zzn = zzbwsVar;
        this.zza = zzbwvVar;
        this.zzb = zzdeuVar;
        this.zzc = zzdgvVar;
        this.zzd = zzdeaVar;
        this.zze = zzdmhVar;
        this.zzf = context;
        this.zzg = zzflqVar;
        this.zzh = versionInfoParcel;
        this.zzi = zzfmjVar;
    }

    private static final HashMap zzB(Map map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        map2.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map2;
    }

    private final void zzi(View view) {
        try {
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar != null && !zzbwvVar.zzu()) {
                zzbwvVar.zzw(new vb7(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                    this.zze.zzdv();
                    return;
                }
                return;
            }
            zzbwr zzbwrVar = this.zzm;
            if (zzbwrVar != null && !zzbwrVar.zzq()) {
                zzbwrVar.zzn(new vb7(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                    this.zze.zzdv();
                    return;
                }
                return;
            }
            zzbws zzbwsVar = this.zzn;
            if (zzbwsVar == null || zzbwsVar.zzo()) {
                return;
            }
            zzbwsVar.zzl(new vb7(view));
            this.zzd.onAdClicked();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                this.zze.zzdv();
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call handleClick", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzA() {
        try {
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar != null) {
                zzbwvVar.zzC();
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call destroy", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ca A[Catch: JSONException -> 0x0045, RemoteException -> 0x0124, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0045, blocks: (B:47:0x00b2, B:49:0x00ca), top: B:69:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00c8 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zza(View view, @Nullable Map map, @Nullable Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        ArrayList arrayList;
        ClassLoader classLoader;
        int size;
        int i2;
        Object obj2;
        lp4 lp4VarZzq;
        try {
            vb7 vb7Var = new vb7(view);
            JSONObject jSONObject = this.zzg.zzaj;
            boolean z = true;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcq)).booleanValue() && jSONObject.length() != 0) {
                Map map3 = map == null ? new HashMap() : map;
                Map map4 = map2 == null ? new HashMap() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcr)).booleanValue() && next.equals("3010")) {
                                zzbwv zzbwvVar = this.zza;
                                Object objG = null;
                                if (zzbwvVar != null) {
                                    try {
                                        lp4VarZzq = zzbwvVar.zzq();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else {
                                    zzbwr zzbwrVar = this.zzm;
                                    if (zzbwrVar != null) {
                                        lp4VarZzq = zzbwrVar.zzw();
                                    } else {
                                        zzbws zzbwsVar = this.zzn;
                                        lp4VarZzq = zzbwsVar != null ? zzbwsVar.zzu() : null;
                                    }
                                }
                                if (lp4VarZzq != null) {
                                    objG = vb7.G(lp4VarZzq);
                                }
                                if (objG != null) {
                                    cls = objG.getClass();
                                    arrayList = new ArrayList();
                                    com.google.android.gms.ads.internal.util.zzbp.zza(jSONArrayOptJSONArray, arrayList);
                                    com.google.android.gms.ads.internal.zzt.zzc();
                                    classLoader = this.zzf.getClassLoader();
                                    size = arrayList.size();
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < size) {
                                            obj2 = arrayList.get(i2);
                                            i2++;
                                            if (Class.forName((String) obj2, false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                try {
                                    arrayList = new ArrayList();
                                    com.google.android.gms.ads.internal.util.zzbp.zza(jSONArrayOptJSONArray, arrayList);
                                    com.google.android.gms.ads.internal.zzt.zzc();
                                    classLoader = this.zzf.getClassLoader();
                                    size = arrayList.size();
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < size) {
                                            obj2 = arrayList.get(i2);
                                            i2++;
                                            if (Class.forName((String) obj2, false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused2) {
                                    continue;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            this.zzl = z;
            HashMap mapZzB = zzB(map);
            HashMap mapZzB2 = zzB(map2);
            zzbwv zzbwvVar2 = this.zza;
            if (zzbwvVar2 != null) {
                zzbwvVar2.zzx(vb7Var, new vb7(mapZzB), new vb7(mapZzB2));
                return;
            }
            zzbwr zzbwrVar2 = this.zzm;
            if (zzbwrVar2 != null) {
                zzbwrVar2.zzy(vb7Var, new vb7(mapZzB), new vb7(mapZzB2));
                zzbwrVar2.zzo(vb7Var);
                return;
            }
            zzbws zzbwsVar2 = this.zzn;
            if (zzbwsVar2 != null) {
                zzbwsVar2.zzw(vb7Var, new vb7(mapZzB), new vb7(mapZzB2));
                zzbwsVar2.zzm(vb7Var);
            }
        } catch (RemoteException e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call trackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzb(View view, @Nullable Map map) {
        try {
            vb7 vb7Var = new vb7(view);
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar != null) {
                zzbwvVar.zzy(vb7Var);
                return;
            }
            zzbwr zzbwrVar = this.zzm;
            if (zzbwrVar != null) {
                zzbwrVar.zzs(vb7Var);
                return;
            }
            zzbws zzbwsVar = this.zzn;
            if (zzbwsVar != null) {
                zzbwsVar.zzq(vb7Var);
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call untrackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzc(View view, @Nullable View view2, @Nullable Map map, @Nullable Map map2, boolean z, @Nullable ImageView.ScaleType scaleType) {
        if (this.zzk && this.zzg.zzL) {
            return;
        }
        zzi(view);
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdI() {
        try {
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar == null || !zzbwvVar.zzt()) {
                return;
            }
            zzflq zzflqVar = this.zzg;
            if (zzflqVar.zze == 4 || zzflqVar.zzaD) {
                zzbwvVar.zzv();
                this.zzb.zza();
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to report impression from an adapter", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzf(View view, View view2, Map map, Map map2, boolean z, @Nullable ImageView.ScaleType scaleType, int i2) {
        if (!this.zzk) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.zzg.zzL) {
            zzi(view2);
        } else {
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzg() {
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final boolean zzh() {
        return this.zzg.zzL;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    @Nullable
    public final JSONObject zzl(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    @Nullable
    public final JSONObject zzm(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzr(@Nullable com.google.android.gms.ads.internal.client.zzdg zzdgVar) {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzs(com.google.android.gms.ads.internal.client.zzdc zzdcVar) {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzt() {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final int zzu() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final boolean zzv() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzw(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
        try {
            if (!this.zzj) {
                this.zzj = com.google.android.gms.ads.internal.zzt.zzo().zzg(this.zzf, this.zzh.afmaVersion, this.zzg.zzC.toString(), this.zzi.zzg);
            }
            if (this.zzl) {
                zzbwv zzbwvVar = this.zza;
                if (zzbwvVar == null) {
                    zzbwr zzbwrVar = this.zzm;
                    if (zzbwrVar != null && !zzbwrVar.zzp()) {
                        zzbwrVar.zzm();
                        this.zzb.zza();
                        return;
                    }
                    zzbws zzbwsVar = this.zzn;
                    if (zzbwsVar == null || zzbwsVar.zzn()) {
                        return;
                    }
                    zzbwsVar.zzk();
                    this.zzb.zza();
                    return;
                }
                zzflq zzflqVar = this.zzg;
                if (zzflqVar.zzaD) {
                    if (zzbwvVar.zzt()) {
                        return;
                    }
                    zzbwvVar.zzv();
                    this.zzb.zza();
                    return;
                }
                if (zzbwvVar.zzt() && zzflqVar.zze == 4) {
                    this.zzc.zza();
                } else {
                    zzbwvVar.zzv();
                    this.zzb.zza();
                }
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call recordImpression", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final boolean zzz(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdJ() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzn() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzq() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzy() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzd(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zze(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzk(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzo(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzp(zzbou zzbouVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzj(View view, MotionEvent motionEvent, @Nullable View view2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzx(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
    }
}
