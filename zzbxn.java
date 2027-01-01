package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import defpackage.lp4;
import defpackage.vb7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbxn extends zzbwu {
    private final UnifiedNativeAdMapper zza;

    public zzbxn(UnifiedNativeAdMapper unifiedNativeAdMapper) {
        this.zza = unifiedNativeAdMapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final float zzA() {
        return this.zza.getDuration();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final float zzB() {
        return this.zza.getCurrentTime();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzC() {
        this.zza.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zze() {
        return this.zza.getHeadline();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final List zzf() {
        List<NativeAd.Image> images = this.zza.getImages();
        ArrayList arrayList = new ArrayList();
        if (images != null) {
            for (NativeAd.Image image : images) {
                arrayList.add(new zzbmr(image.getDrawable(), image.getUri(), image.getScale(), image.zza(), image.zzb(), null));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzg() {
        return this.zza.getBody();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    @Nullable
    public final zzbng zzh() {
        NativeAd.Image icon = this.zza.getIcon();
        if (icon != null) {
            return new zzbmr(icon.getDrawable(), icon.getUri(), icon.getScale(), icon.zza(), icon.zzb(), null);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzi() {
        return this.zza.getCallToAction();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzj() {
        return this.zza.getAdvertiser();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final double zzk() {
        UnifiedNativeAdMapper unifiedNativeAdMapper = this.zza;
        if (unifiedNativeAdMapper.getStarRating() != null) {
            return unifiedNativeAdMapper.getStarRating().doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzl() {
        return this.zza.getStore();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final String zzm() {
        return this.zza.getPrice();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzea zzn() {
        UnifiedNativeAdMapper unifiedNativeAdMapper = this.zza;
        if (unifiedNativeAdMapper.zzc() != null) {
            return unifiedNativeAdMapper.zzc().zzb();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    @Nullable
    public final zzbmz zzo() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    @Nullable
    public final lp4 zzp() {
        View adChoicesContent = this.zza.getAdChoicesContent();
        if (adChoicesContent == null) {
            return null;
        }
        return new vb7(adChoicesContent);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    @Nullable
    public final lp4 zzq() {
        View viewZzd = this.zza.zzd();
        if (viewZzd == null) {
            return null;
        }
        return new vb7(viewZzd);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    @Nullable
    public final lp4 zzr() {
        Object objZze = this.zza.zze();
        if (objZze == null) {
            return null;
        }
        return new vb7(objZze);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final Bundle zzs() {
        return this.zza.getExtras();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final boolean zzt() {
        return this.zza.getOverrideImpressionRecording();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final boolean zzu() {
        return this.zza.getOverrideClickHandling();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzv() {
        this.zza.recordImpression();
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzw(lp4 lp4Var) {
        this.zza.handleClick((View) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzx(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3) {
        HashMap map = (HashMap) vb7.G(lp4Var2);
        HashMap map2 = (HashMap) vb7.G(lp4Var3);
        this.zza.trackViews((View) vb7.G(lp4Var), map, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final void zzy(lp4 lp4Var) {
        this.zza.untrackView((View) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.ads.zzbwv
    public final float zzz() {
        return this.zza.getMediaContentAspectRatio();
    }
}
