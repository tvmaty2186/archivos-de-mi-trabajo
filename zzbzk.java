package com.google.android.gms.internal.ads;

import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzbzk {
    private final zzcly zza;
    private final String zzb;

    public zzbzk(zzcly zzclyVar, String str) {
        this.zza = zzclyVar;
        this.zzb = str;
    }

    public final void zzg(String str) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("message", str).put(HandleInvocationsFromAdViewer.KEY_ACTION, this.zzb);
            zzcly zzclyVar = this.zza;
            if (zzclyVar != null) {
                zzclyVar.zzd("onError", jSONObjectPut);
            }
        } catch (JSONException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error occurred while dispatching error event.", e);
        }
    }

    public final void zzh(String str) {
        try {
            this.zza.zzd("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error occurred while dispatching ready Event.", e);
        }
    }

    public final void zzi(int i2, int i3, int i4, int i5) {
        try {
            this.zza.zzd("onSizeChanged", new JSONObject().put("x", i2).put("y", i3).put(TJAdUnitConstants.String.WIDTH, i4).put(TJAdUnitConstants.String.HEIGHT, i5));
        } catch (JSONException e) {
            int i6 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error occurred while dispatching size change.", e);
        }
    }

    public final void zzj(int i2, int i3, int i4, int i5) {
        try {
            this.zza.zzd("onDefaultPositionReceived", new JSONObject().put("x", i2).put("y", i3).put(TJAdUnitConstants.String.WIDTH, i4).put(TJAdUnitConstants.String.HEIGHT, i5));
        } catch (JSONException e) {
            int i6 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error occurred while dispatching default position.", e);
        }
    }

    public final void zzk(String str) {
        try {
            this.zza.zzd("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error occurred while dispatching state change.", e);
        }
    }

    public final void zzl(int i2, int i3, int i4, int i5, float f, int i6) {
        try {
            this.zza.zzd("onScreenInfoChanged", new JSONObject().put(TJAdUnitConstants.String.WIDTH, i2).put(TJAdUnitConstants.String.HEIGHT, i3).put("maxSizeWidth", i4).put("maxSizeHeight", i5).put("density", f).put(TJAdUnitConstants.String.ROTATION, i6));
        } catch (JSONException e) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error occurred while obtaining screen information.", e);
        }
    }
}
