package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.oy1;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbkt extends oy1 {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    private final List zzb = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlG)).split(","));
    private final zzbkw zzc;

    @Nullable
    private final oy1 zzd;
    private final zzebb zze;

    public zzbkt(@NonNull zzbkw zzbkwVar, @Nullable oy1 oy1Var, zzebb zzebbVar) {
        this.zzd = oy1Var;
        this.zzc = zzbkwVar;
        this.zze = zzebbVar;
    }

    private final void zzb(String str) {
        com.google.android.gms.ads.nonagon.signalgeneration.zzv.zze(this.zze, null, "pact_action", new Pair("pe", str));
    }

    @Override // defpackage.oy1
    public final void extraCallback(String str, @Nullable Bundle bundle) {
        oy1 oy1Var = this.zzd;
        if (oy1Var != null) {
            oy1Var.extraCallback(str, bundle);
        }
    }

    @Override // defpackage.oy1
    @Nullable
    public final Bundle extraCallbackWithResult(String str, @Nullable Bundle bundle) {
        oy1 oy1Var = this.zzd;
        if (oy1Var != null) {
            return oy1Var.extraCallbackWithResult(str, bundle);
        }
        return null;
    }

    @Override // defpackage.oy1
    public final void onActivityResized(int i2, int i3, Bundle bundle) {
        oy1 oy1Var = this.zzd;
        if (oy1Var != null) {
            oy1Var.onActivityResized(i2, i3, bundle);
        }
    }

    @Override // defpackage.oy1
    public final void onMessageChannelReady(@Nullable Bundle bundle) {
        this.zza.set(false);
        oy1 oy1Var = this.zzd;
        if (oy1Var != null) {
            oy1Var.onMessageChannelReady(bundle);
        }
    }

    @Override // defpackage.oy1
    public final void onNavigationEvent(int i2, @Nullable Bundle bundle) {
        this.zza.set(false);
        oy1 oy1Var = this.zzd;
        if (oy1Var != null) {
            oy1Var.onNavigationEvent(i2, bundle);
        }
        zzbkw zzbkwVar = this.zzc;
        zzbkwVar.zzg(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        List list = this.zzb;
        if (list == null || !list.contains(String.valueOf(i2))) {
            return;
        }
        zzbkwVar.zzc();
        zzb("pact_reqpmc");
    }

    @Override // defpackage.oy1
    public final void onPostMessage(String str, @Nullable Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.zza.set(true);
                zzb("pact_con");
                this.zzc.zzd(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Message is not in JSON format: ", e);
        }
        oy1 oy1Var = this.zzd;
        if (oy1Var != null) {
            oy1Var.onPostMessage(str, bundle);
        }
    }

    @Override // defpackage.oy1
    public final void onRelationshipValidationResult(int i2, Uri uri, boolean z, @Nullable Bundle bundle) {
        oy1 oy1Var = this.zzd;
        if (oy1Var != null) {
            oy1Var.onRelationshipValidationResult(i2, uri, z, bundle);
        }
    }

    public final Boolean zza() {
        return Boolean.valueOf(this.zza.get());
    }
}
