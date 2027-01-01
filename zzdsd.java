package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeAd;
import defpackage.lp4;
import defpackage.vb7;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdsd {
    static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final com.google.android.gms.ads.internal.util.zzg zzb;
    private final zzfmj zzc;
    private final zzdrj zzd;
    private final zzdre zze;

    @Nullable
    private final zzdsr zzf;

    @Nullable
    private final zzdsz zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbmv zzj;
    private final zzdrb zzk;

    public zzdsd(com.google.android.gms.ads.internal.util.zzg zzgVar, zzfmj zzfmjVar, zzdrj zzdrjVar, zzdre zzdreVar, @Nullable zzdsr zzdsrVar, @Nullable zzdsz zzdszVar, Executor executor, Executor executor2, zzdrb zzdrbVar) {
        this.zzb = zzgVar;
        this.zzc = zzfmjVar;
        this.zzj = zzfmjVar.zzj;
        this.zzd = zzdrjVar;
        this.zze = zzdreVar;
        this.zzf = zzdsrVar;
        this.zzg = zzdszVar;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdrbVar;
    }

    private static void zzh(RelativeLayout.LayoutParams layoutParams, int i2) {
        if (i2 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i2 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i2 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzi(@NonNull ViewGroup viewGroup, boolean z) {
        zzdre zzdreVar = this.zze;
        View viewZzJ = z ? zzdreVar.zzJ() : zzdreVar.zzK();
        if (viewZzJ == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewZzJ.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewZzJ.getParent()).removeView(viewZzJ);
        }
        viewGroup.addView(viewZzJ, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeY)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    public final void zza(final zzdtb zzdtbVar) {
        this.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdsc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzf(zzdtbVar);
            }
        });
    }

    public final void zzb(@Nullable zzdtb zzdtbVar) {
        zzdsr zzdsrVar;
        if (zzdtbVar == null || (zzdsrVar = this.zzf) == null || zzdtbVar.zzdB() == null || !this.zzd.zzb()) {
            return;
        }
        try {
            zzdtbVar.zzdB().addView(zzdsrVar.zza());
        } catch (zzcmn e) {
            com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
        }
    }

    public final void zzc(@Nullable zzdtb zzdtbVar) {
        if (zzdtbVar == null) {
            return;
        }
        Context context = zzdtbVar.zzdG().getContext();
        if (com.google.android.gms.ads.internal.util.zzbs.zzi(context, this.zzd.zza)) {
            if (!(context instanceof Activity)) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Activity context is needed for policy validator.");
                return;
            }
            zzdsz zzdszVar = this.zzg;
            if (zzdszVar == null || zzdtbVar.zzdB() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(zzdszVar.zza(zzdtbVar.zzdB(), windowManager), com.google.android.gms.ads.internal.util.zzbs.zzk());
            } catch (zzcmn e) {
                com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
            }
        }
    }

    public final boolean zzd(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, true);
    }

    public final boolean zze(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, false);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    public final /* synthetic */ void zzf(zzdtb zzdtbVar) {
        ViewGroup viewGroup;
        View viewZzA;
        final ViewGroup viewGroup2;
        zzbnd zzbndVarZza;
        Drawable drawable;
        zzdrj zzdrjVar = this.zzd;
        if (!zzdrjVar.zze() && !zzdrjVar.zzc()) {
            viewGroup = null;
            break;
        }
        String[] strArr = {NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW, "3011"};
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                viewGroup = null;
                break;
            }
            View viewZzk = zzdtbVar.zzk(strArr[i2]);
            if (viewZzk instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewZzk;
                break;
            }
            i2++;
        }
        Context context = zzdtbVar.zzdG().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdre zzdreVar = this.zze;
        if (zzdreVar.zzA() != null) {
            viewZzA = zzdreVar.zzA();
            zzbmv zzbmvVar = this.zzj;
            if (zzbmvVar != null && viewGroup == null) {
                zzh(layoutParams, zzbmvVar.zze);
                viewZzA.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (zzdreVar.zzz() instanceof zzbmo) {
            zzbmo zzbmoVar = (zzbmo) zzdreVar.zzz();
            if (viewGroup == null) {
                zzh(layoutParams, zzbmoVar.zzh());
                viewGroup = null;
            }
            View zzbmpVar = new zzbmp(context, zzbmoVar, layoutParams);
            zzbmpVar.setContentDescription((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeW));
            viewZzA = zzbmpVar;
        } else {
            viewZzA = null;
        }
        if (viewZzA != null) {
            if (viewZzA.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewZzA.getParent()).removeView(viewZzA);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(viewZzA);
            } else {
                com.google.android.gms.ads.formats.zza zzaVar = new com.google.android.gms.ads.formats.zza(zzdtbVar.zzdG().getContext());
                zzaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zzaVar.addView(viewZzA);
                FrameLayout frameLayoutZzdB = zzdtbVar.zzdB();
                if (frameLayoutZzdB != null) {
                    frameLayoutZzdB.addView(zzaVar);
                }
            }
            zzdtbVar.zzg(zzdtbVar.zzl(), viewZzA, true);
        }
        zzgzb zzgzbVar = zzdrz.zza;
        int size = zzgzbVar.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                viewGroup2 = null;
                break;
            }
            View viewZzk2 = zzdtbVar.zzk((String) zzgzbVar.get(i3));
            i3++;
            if (viewZzk2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewZzk2;
                break;
            }
        }
        this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdsb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg(viewGroup2);
            }
        });
        if (viewGroup2 == null) {
            return;
        }
        if (zzi(viewGroup2, true)) {
            if (zzdreVar.zzT() != null) {
                zzdreVar.zzT().zzaq(new zzdsa(zzdtbVar, viewGroup2));
                return;
            }
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlN)).booleanValue() && zzi(viewGroup2, false)) {
            if (zzdreVar.zzU() != null) {
                zzdreVar.zzU().zzaq(new zzdsa(zzdtbVar, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View viewZzdG = zzdtbVar.zzdG();
        Context context2 = viewZzdG != null ? viewZzdG.getContext() : null;
        if (context2 == null || (zzbndVarZza = this.zzk.zza()) == null) {
            return;
        }
        try {
            lp4 lp4VarZzg = zzbndVarZza.zzg();
            if (lp4VarZzg == null || (drawable = (Drawable) vb7.G(lp4VarZzg)) == null) {
                return;
            }
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            lp4 lp4VarZzm = zzdtbVar.zzm();
            if (lp4VarZzm == null) {
                imageView.setScaleType(zza);
            } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzht)).booleanValue()) {
                imageView.setScaleType((ImageView.ScaleType) vb7.G(lp4VarZzm));
            } else {
                imageView.setScaleType(zza);
            }
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup2.addView(imageView);
        } catch (RemoteException unused) {
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not get main image drawable");
        }
    }

    public final /* synthetic */ void zzg(ViewGroup viewGroup) {
        zzdre zzdreVar = this.zze;
        if (zzdreVar.zzJ() != null) {
            boolean z = viewGroup != null;
            if (zzdreVar.zzx() == 2 || zzdreVar.zzx() == 1) {
                this.zzb.zzr(this.zzc.zzg, String.valueOf(zzdreVar.zzx()), z);
            } else if (zzdreVar.zzx() == 6) {
                com.google.android.gms.ads.internal.util.zzg zzgVar = this.zzb;
                String str = this.zzc.zzg;
                zzgVar.zzr(str, "2", z);
                zzgVar.zzr(str, "1", z);
            }
        }
    }
}
