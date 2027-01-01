package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeAd;
import defpackage.lp4;
import defpackage.vb7;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdrx extends zzbno implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzdtb {
    private final WeakReference zza;
    private final Map zzb = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private zzdqz zze;
    private zzbft zzf;

    public zzdrx(View view, HashMap map, HashMap map2) {
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        com.google.android.gms.ads.internal.zzt.zzC();
        zzchi.zza(view, this);
        com.google.android.gms.ads.internal.zzt.zzC();
        zzchi.zzb(view, this);
        this.zza = new WeakReference(view);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            View view2 = (View) entry.getValue();
            if (view2 != null) {
                this.zzb.put(str, new WeakReference(view2));
                if (!NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW.equals(str) && !"3011".equals(str)) {
                    view2.setOnTouchListener(this);
                    view2.setClickable(true);
                    view2.setOnClickListener(this);
                }
            }
        }
        this.zzd.putAll(this.zzb);
        for (Map.Entry entry2 : map2.entrySet()) {
            View view3 = (View) entry2.getValue();
            if (view3 != null) {
                this.zzc.put((String) entry2.getKey(), new WeakReference(view3));
                view3.setOnTouchListener(this);
                view3.setClickable(false);
            }
        }
        this.zzd.putAll(this.zzc);
        this.zzf = new zzbft(view.getContext(), view);
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        zzdqz zzdqzVar = this.zze;
        if (zzdqzVar != null) {
            zzdqzVar.zzi(view, zzdG(), zzh(), zzi(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        zzdqz zzdqzVar = this.zze;
        if (zzdqzVar != null) {
            zzdqzVar.zzu(zzdG(), zzh(), zzi(), zzdqz.zzI(zzdG()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        zzdqz zzdqzVar = this.zze;
        if (zzdqzVar != null) {
            zzdqzVar.zzu(zzdG(), zzh(), zzi(), zzdqz.zzI(zzdG()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        zzdqz zzdqzVar = this.zze;
        if (zzdqzVar != null) {
            zzdqzVar.zzk(view, motionEvent, zzdG());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbnp
    public final synchronized void zza(lp4 lp4Var) {
        Object objG = vb7.G(lp4Var);
        if (!(objG instanceof zzdqz)) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Not an instance of InternalNativeAd. This is most likely a transient error");
            return;
        }
        zzdqz zzdqzVar = this.zze;
        if (zzdqzVar != null) {
            zzdqzVar.zzh(this);
        }
        zzdqz zzdqzVar2 = (zzdqz) objG;
        if (!zzdqzVar2.zzJ()) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
        } else {
            this.zze = zzdqzVar2;
            zzdqzVar2.zzg(this);
            this.zze.zzN(zzdG());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnp
    public final synchronized void zzb() {
        zzdqz zzdqzVar = this.zze;
        if (zzdqzVar != null) {
            zzdqzVar.zzh(this);
            this.zze = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnp
    public final synchronized void zzc(lp4 lp4Var) {
        try {
            if (this.zze != null) {
                Object objG = vb7.G(lp4Var);
                if (!(objG instanceof View)) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                }
                this.zze.zzx((View) objG);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    @Nullable
    public final FrameLayout zzdB() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    @Nullable
    public final View zzdG() {
        return (View) this.zza.get();
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final zzbft zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized void zzg(String str, View view, boolean z) {
        this.zzd.put(str, new WeakReference(view));
        if (!NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW.equals(str) && !"3011".equals(str)) {
            this.zzb.put(str, new WeakReference(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized Map zzh() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized Map zzi() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    @Nullable
    public final synchronized Map zzj() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    @Nullable
    public final synchronized View zzk(String str) {
        WeakReference weakReference = (WeakReference) this.zzd.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized String zzl() {
        return "1007";
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    @Nullable
    public final synchronized lp4 zzm() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    @Nullable
    public final synchronized JSONObject zzn() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    @Nullable
    public final synchronized JSONObject zzo() {
        zzdqz zzdqzVar = this.zze;
        if (zzdqzVar == null) {
            return null;
        }
        return zzdqzVar.zzw(zzdG(), zzh(), zzi());
    }
}
