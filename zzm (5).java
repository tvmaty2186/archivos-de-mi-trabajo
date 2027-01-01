package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import androidx.annotation.Nullable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbji;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbpi;
import com.google.android.gms.internal.ads.zzbpk;
import com.google.android.gms.internal.ads.zzbzk;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcae;
import com.google.android.gms.internal.ads.zzcly;
import com.google.android.gms.internal.ads.zzcmo;
import com.google.android.gms.internal.ads.zzcnv;
import com.google.android.gms.internal.ads.zzcnx;
import com.google.android.gms.internal.ads.zzcoj;
import com.google.android.gms.internal.ads.zzdep;
import com.google.android.gms.internal.ads.zzdmj;
import com.google.android.gms.internal.ads.zzeav;
import com.google.android.gms.internal.ads.zzeaw;
import com.google.android.gms.internal.ads.zzemd;
import com.google.android.gms.internal.ads.zzeme;
import com.google.android.gms.internal.ads.zzemw;
import com.google.android.gms.internal.ads.zzemy;
import com.google.android.gms.internal.ads.zzgdf;
import com.google.android.gms.internal.ads.zzgwq;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.abc;
import defpackage.lp4;
import defpackage.vb7;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzm extends zzcae implements zzah {
    static final int zza = Color.argb(0, 0, 0, 0);
    public static final /* synthetic */ int zzp = 0;
    protected final Activity zzb;

    @Nullable
    AdOverlayInfoParcel zzc;
    zzcly zzd;
    zzj zze;
    zzu zzf;
    FrameLayout zzh;
    WebChromeClient.CustomViewCallback zzi;
    zzi zzl;
    private Runnable zzs;
    private boolean zzt;
    private boolean zzu;
    private Toolbar zzy;
    boolean zzg = false;
    boolean zzj = false;
    boolean zzk = false;
    boolean zzm = false;
    int zzo = 1;
    int zzn = 0;
    private final Object zzq = new Object();
    private final View.OnClickListener zzr = new zzd(this);
    private boolean zzv = false;
    private boolean zzw = false;
    private boolean zzx = true;

    public zzm(Activity activity) {
        this.zzb = activity;
    }

    private final void zzI(View view) {
        zzemy zzemyVarZzU;
        zzemw zzemwVarZzV;
        zzcly zzclyVar = this.zzd;
        if (zzclyVar == null) {
            return;
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && (zzemwVarZzV = zzclyVar.zzV()) != null) {
            zzemwVarZzV.zzf(view);
        } else if (((Boolean) zzba.zzc().zzd(zzbjr.zzgz)).booleanValue() && (zzemyVarZzU = zzclyVar.zzU()) != null && zzemyVarZzU.zzb()) {
            com.google.android.gms.ads.internal.zzt.zzu().zzf(zzemyVarZzU.zza(), view);
        }
    }

    private static final void zzJ(@Nullable zzemy zzemyVar, @Nullable View view) {
        if (zzemyVar == null || view == null) {
            return;
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzgz)).booleanValue() && zzemyVar.zzb()) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzg(zzemyVar.zza(), view);
    }

    public final void zzA() {
        zzcly zzclyVar;
        zzr zzrVar;
        if (this.zzw) {
            return;
        }
        this.zzw = true;
        zzcly zzclyVar2 = this.zzd;
        if (zzclyVar2 != null) {
            this.zzl.removeView(zzclyVar2.zzE());
            zzj zzjVar = this.zze;
            if (zzjVar != null) {
                this.zzd.zzai(zzjVar.zzd);
                this.zzd.zzag(false);
                if (((Boolean) zzba.zzc().zzd(zzbjr.zzoB)).booleanValue() && this.zzd.getParent() != null) {
                    ((ViewGroup) this.zzd.getParent()).removeView(this.zzd.zzE());
                }
                ViewGroup viewGroup = this.zze.zzc;
                View viewZzE = this.zzd.zzE();
                zzj zzjVar2 = this.zze;
                viewGroup.addView(viewZzE, zzjVar2.zza, zzjVar2.zzb);
                this.zze = null;
            } else {
                Activity activity = this.zzb;
                if (activity.getApplicationContext() != null) {
                    this.zzd.zzai(activity.getApplicationContext());
                }
            }
            this.zzd = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.zzc) != null) {
            zzrVar.zzdX(this.zzo);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.zzc;
        if (adOverlayInfoParcel2 == null || (zzclyVar = adOverlayInfoParcel2.zzd) == null) {
            return;
        }
        zzJ(zzclyVar.zzU(), this.zzc.zzd.zzE());
    }

    public final void zzB() {
        if (this.zzm) {
            this.zzm = false;
            zzC();
        }
    }

    public final void zzC() {
        this.zzd.zzI();
    }

    public final void zzD() {
        this.zzl.zzb = true;
    }

    public final void zzE() {
        synchronized (this.zzq) {
            try {
                this.zzt = true;
                Runnable runnable = this.zzs;
                if (runnable != null) {
                    zzgdf zzgdfVar = com.google.android.gms.ads.internal.util.zzs.zza;
                    zzgdfVar.removeCallbacks(runnable);
                    zzgdfVar.post(this.zzs);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzF(zzeme zzemeVar) throws RemoteException, zzh {
        zzbzy zzbzyVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel == null || (zzbzyVar = adOverlayInfoParcel.zzv) == null) {
            throw new zzh("noioou");
        }
        zzbzyVar.zzh(new vb7(zzemeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzG(int i2, String[] strArr, int[] iArr) {
        if (i2 == 12345) {
            Activity activity = this.zzb;
            zzemd zzemdVarZze = zzeme.zze();
            zzemdVarZze.zza(activity);
            zzemdVarZze.zzb(this.zzc.zzk == 5 ? this : null);
            try {
                this.zzc.zzv.zzi(strArr, iArr, new vb7(zzemdVarZze.zze()));
            } catch (RemoteException unused) {
            }
        }
    }

    public final void zza() {
        this.zzo = 3;
        Activity activity = this.zzb;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.zzk != 5) {
            return;
        }
        activity.overridePendingTransition(0, 0);
        zzcly zzclyVar = this.zzd;
        if (zzclyVar != null) {
            zzclyVar.zzae(null);
        }
    }

    public final void zzb() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && this.zzg) {
            zzv(adOverlayInfoParcel.zzj);
        }
        if (this.zzh != null) {
            this.zzb.setContentView(this.zzl);
            this.zzu = true;
            this.zzh.removeAllViews();
            this.zzh = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.zzi;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.zzi = null;
        }
        this.zzg = false;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzah
    public final void zzc() {
        this.zzo = 2;
        this.zzb.finish();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzd() {
        this.zzo = 1;
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zze() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel == null || (zzrVar = adOverlayInfoParcel.zzc) == null) {
            return;
        }
        zzrVar.zzdw();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final boolean zzf() {
        this.zzo = 1;
        if (this.zzd == null) {
            return true;
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && this.zzd.canGoBack()) {
            this.zzd.goBack();
            return false;
        }
        boolean zZzZ = this.zzd.zzZ();
        if (!zZzZ) {
            this.zzd.zze("onbackblocked", Collections.EMPTY_MAP);
        }
        return zZzZ;
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public void zzg(Bundle bundle) {
        zzr zzrVar;
        if (!this.zzu) {
            this.zzb.requestWindowFeature(1);
        }
        this.zzj = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
        try {
            Activity activity = this.zzb;
            AdOverlayInfoParcel adOverlayInfoParcelZza = AdOverlayInfoParcel.zza(activity.getIntent());
            this.zzc = adOverlayInfoParcelZza;
            if (adOverlayInfoParcelZza == null) {
                throw new zzh("Could not get info for ad overlay.");
            }
            if (adOverlayInfoParcelZza.zzw) {
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.setShowWhenLocked(true);
                } else {
                    activity.getWindow().addFlags(524288);
                }
            }
            if (this.zzc.zzm.clientJarVersion > 7500000) {
                this.zzo = 4;
            }
            if (activity.getIntent() != null) {
                this.zzx = activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
            com.google.android.gms.ads.internal.zzl zzlVar = adOverlayInfoParcel.zzo;
            if (zzlVar != null) {
                boolean z = zzlVar.zza;
                this.zzk = z;
                this.zzn = (int) zzlVar.zze;
                if (z) {
                    if (adOverlayInfoParcel.zzk != 5 && zzlVar.zzf != -1) {
                        new zzl(this, null).zzb();
                    }
                }
            } else if (adOverlayInfoParcel.zzk == 5) {
                this.zzk = true;
                if (adOverlayInfoParcel.zzk != 5) {
                    new zzl(this, null).zzb();
                }
            } else {
                this.zzk = false;
            }
            if (bundle == null) {
                if (this.zzx) {
                    zzdep zzdepVar = this.zzc.zzt;
                    if (zzdepVar != null) {
                        zzdepVar.zza();
                    }
                    zzr zzrVar2 = this.zzc.zzc;
                    if (zzrVar2 != null) {
                        zzrVar2.zzh();
                    }
                }
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.zzc;
                if (adOverlayInfoParcel2.zzk != 1) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = adOverlayInfoParcel2.zzb;
                    if (zzaVar != null) {
                        zzaVar.onAdClicked();
                    }
                    zzdmj zzdmjVar = this.zzc.zzu;
                    if (zzdmjVar != null) {
                        zzdmjVar.zzdv();
                    }
                }
            }
            AdOverlayInfoParcel adOverlayInfoParcel3 = this.zzc;
            if (adOverlayInfoParcel3 != null && (zzrVar = adOverlayInfoParcel3.zzc) != null) {
                zzrVar.zzdp();
            }
            AdOverlayInfoParcel adOverlayInfoParcel4 = this.zzc;
            zzi zziVar = new zzi(activity, adOverlayInfoParcel4.zzn, adOverlayInfoParcel4.zzm.afmaVersion, adOverlayInfoParcel4.zzs);
            this.zzl = zziVar;
            zziVar.setId(1000);
            com.google.android.gms.ads.internal.zzt.zzf().zzh(activity);
            AdOverlayInfoParcel adOverlayInfoParcel5 = this.zzc;
            int i2 = adOverlayInfoParcel5.zzk;
            if (i2 == 1) {
                zzx(false);
                return;
            }
            if (i2 == 2) {
                this.zze = new zzj(adOverlayInfoParcel5.zzd);
                zzx(false);
            } else if (i2 == 3) {
                zzx(true);
            } else {
                if (i2 != 5) {
                    throw new zzh("Could not determine ad overlay type.");
                }
                zzx(false);
            }
        } catch (zzh e) {
            String message = e.getMessage();
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(message);
            this.zzo = 4;
            this.zzb.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzh() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel == null || (zzrVar = adOverlayInfoParcel.zzc) == null) {
            return;
        }
        zzrVar.zzdr();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzi() {
        zzr zzrVar;
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzgo)).booleanValue()) {
            zzcly zzclyVar = this.zzd;
            if (zzclyVar == null || zzclyVar.zzX()) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("The webview does not exist. Ignoring action.");
            } else {
                this.zzd.onResume();
            }
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel == null || (zzrVar = adOverlayInfoParcel.zzc) == null) {
            return;
        }
        zzrVar.zzdq();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzj() {
        int i2;
        com.google.android.gms.ads.internal.zzl zzlVar;
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.zzc) != null) {
            zzrVar.zzdy();
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.zzc;
        boolean z = (adOverlayInfoParcel2 == null || (zzlVar = adOverlayInfoParcel2.zzo) == null || !zzlVar.zzg) ? false : true;
        Window window = this.zzb.getWindow();
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzbY)).booleanValue()) {
            window.getDecorView().setSystemUiVisibility(true != z ? 5380 : 5894);
        } else {
            window.addFlags(1024);
            window.clearFlags(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
            if (z) {
                window.getDecorView().setSystemUiVisibility(4098);
            }
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzpw)).booleanValue() && (i2 = Build.VERSION.SDK_INT) <= 34 && i2 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
            abc.H(window, false);
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzgo)).booleanValue()) {
            return;
        }
        zzcly zzclyVar = this.zzd;
        if (zzclyVar != null && !zzclyVar.zzX()) {
            this.zzd.onResume();
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("The webview does not exist. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzk() {
        zzr zzrVar;
        zzb();
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.zzc) != null) {
            zzrVar.zzdx();
        }
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zzgo)).booleanValue() && this.zzd != null && (!this.zzb.isFinishing() || this.zze == null)) {
            this.zzd.onPause();
        }
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzl(int i2, int i3, Intent intent) {
        zzeaw zzeawVarZzI;
        AdOverlayInfoParcel adOverlayInfoParcel;
        if (i2 == 236) {
            zzbji zzbjiVar = zzbjr.zzpi;
            if (((Boolean) zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 66);
                sb.append("Callback from intent launch with requestCode: 236 and resultCode: ");
                sb.append(i3);
                com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                zzcly zzclyVar = this.zzd;
                if (zzclyVar == null || zzclyVar.zzP() == null || (zzeawVarZzI = zzclyVar.zzP().zzI()) == null || (adOverlayInfoParcel = this.zzc) == null || !((Boolean) zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                    return;
                }
                zzeav zzeavVarZza = zzeawVarZzI.zza();
                zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "hilca");
                zzeavVarZza.zzc("gqi", zzgwq.zza(adOverlayInfoParcel.zzq));
                StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length());
                sb2.append(i3);
                zzeavVarZza.zzc("hilr", sb2.toString());
                if (i3 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("callerPackage");
                    String stringExtra2 = intent.getStringExtra("loadingStage");
                    if (stringExtra != null) {
                        zzeavVarZza.zzc("hilcp", stringExtra);
                    }
                    if (stringExtra2 != null) {
                        zzeavVarZza.zzc("hills", stringExtra2);
                    }
                }
                zzeavVarZza.zzf();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzn(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzo() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.zzc) != null) {
            zzrVar.zzdz();
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzgo)).booleanValue() && this.zzd != null && (!this.zzb.isFinishing() || this.zze == null)) {
            this.zzd.onPause();
        }
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzp() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.zzc) != null) {
            zzrVar.zzdA();
        }
        zzcly zzclyVar = this.zzd;
        if (zzclyVar != null) {
            try {
                this.zzl.removeView(zzclyVar.zzE());
            } catch (NullPointerException unused) {
            }
        }
        zzz();
    }

    public final void zzq(boolean z) {
        if (this.zzc.zzw) {
            return;
        }
        int iIntValue = ((Integer) zzba.zzc().zzd(zzbjr.zzgq)).intValue();
        boolean z2 = ((Boolean) zzba.zzc().zzd(zzbjr.zzbU)).booleanValue() || z;
        zzt zztVar = new zzt();
        zztVar.zzd = 50;
        zztVar.zza = true != z2 ? 0 : iIntValue;
        zztVar.zzb = true != z2 ? iIntValue : 0;
        zztVar.zzc = iIntValue;
        this.zzf = new zzu(this.zzb, zztVar, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z2 ? 9 : 11);
        zzs(z, this.zzc.zzg);
        this.zzl.addView(this.zzf, layoutParams);
        zzI(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzr() {
        this.zzu = true;
    }

    public final void zzs(boolean z, boolean z2) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        com.google.android.gms.ads.internal.zzl zzlVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        com.google.android.gms.ads.internal.zzl zzlVar2;
        boolean z3 = true;
        boolean z4 = ((Boolean) zzba.zzc().zzd(zzbjr.zzbS)).booleanValue() && (adOverlayInfoParcel2 = this.zzc) != null && (zzlVar2 = adOverlayInfoParcel2.zzo) != null && zzlVar2.zzh;
        boolean z5 = ((Boolean) zzba.zzc().zzd(zzbjr.zzbT)).booleanValue() && (adOverlayInfoParcel = this.zzc) != null && (zzlVar = adOverlayInfoParcel.zzo) != null && zzlVar.zzi;
        if (z && z2 && z4 && !z5) {
            new zzbzk(this.zzd, "useCustomClose").zzg("Custom close has been disabled for interstitial ads in this ad slot.");
        }
        zzu zzuVar = this.zzf;
        if (zzuVar != null) {
            if (!z5 && (!z2 || z4)) {
                z3 = false;
            }
            zzuVar.zza(z3);
        }
    }

    public final void zzt(boolean z, int i2) {
        zzi zziVar = this.zzl;
        if (!z) {
            zziVar.setBackgroundColor(-16777216);
            return;
        }
        zziVar.setBackgroundColor(0);
        this.zzn = i2;
        Window window = this.zzb.getWindow();
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zzbC)).booleanValue() || Build.VERSION.SDK_INT < 31 || window == null) {
            return;
        }
        window.setBackgroundBlurRadius(i2);
    }

    public final void zzu() {
        this.zzl.removeView(this.zzf);
        zzq(true);
    }

    public final void zzv(int i2) {
        Activity activity = this.zzb;
        if (activity.getApplicationInfo().targetSdkVersion >= ((Integer) zzba.zzc().zzd(zzbjr.zzhi)).intValue()) {
            if (activity.getApplicationInfo().targetSdkVersion <= ((Integer) zzba.zzc().zzd(zzbjr.zzhj)).intValue()) {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= ((Integer) zzba.zzc().zzd(zzbjr.zzhk)).intValue()) {
                    if (i3 <= ((Integer) zzba.zzc().zzd(zzbjr.zzhl)).intValue()) {
                        return;
                    }
                }
            }
        }
        try {
            activity.setRequestedOrientation(i2);
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "AdOverlay.setRequestedOrientation");
        }
    }

    public final void zzw(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Activity activity = this.zzb;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.zzh = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.zzh.addView(view, -1, -1);
        activity.setContentView(this.zzh);
        this.zzu = true;
        this.zzi = customViewCallback;
        this.zzg = true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    public final void zzx(boolean z) throws zzh {
        boolean z2;
        ?? r2;
        if (!this.zzu) {
            this.zzb.requestWindowFeature(1);
        }
        Activity activity = this.zzb;
        Window window = activity.getWindow();
        if (window == null) {
            throw new zzh("Invalid activity, no window available.");
        }
        zzcly zzclyVar = this.zzc.zzd;
        zzcnx zzcnxVarZzP = zzclyVar != null ? zzclyVar.zzP() : null;
        boolean z3 = zzcnxVarZzP != null && zzcnxVarZzP.zzk();
        this.zzm = false;
        if (z3) {
            int i2 = this.zzc.zzj;
            if (i2 == 6) {
                z2 = activity.getResources().getConfiguration().orientation == 1;
                this.zzm = z2;
            } else if (i2 == 7) {
                z2 = activity.getResources().getConfiguration().orientation == 2;
                this.zzm = z2;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 41);
        sb.append("Delay onShow to next orientation change: ");
        sb.append(z2);
        String string = sb.toString();
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd(string);
        zzv(this.zzc.zzj);
        window.setFlags(16777216, 16777216);
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Hardware acceleration on the AdActivity window enabled.");
        activity.setContentView(this.zzl);
        this.zzu = true;
        boolean z4 = this.zzk;
        zzi zziVar = this.zzl;
        if (z4) {
            zziVar.setBackgroundColor(zza);
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzbC)).booleanValue() && Build.VERSION.SDK_INT >= 31) {
                window.setBackgroundBlurRadius(this.zzn);
            }
        } else {
            zziVar.setBackgroundColor(-16777216);
        }
        if (z) {
            try {
                com.google.android.gms.ads.internal.zzt.zzd();
                zzcly zzclyVar2 = this.zzc.zzd;
                zzcoj zzcojVarZzN = zzclyVar2 != null ? zzclyVar2.zzN() : null;
                zzcly zzclyVar3 = this.zzc.zzd;
                String strZzO = zzclyVar3 != null ? zzclyVar3.zzO() : null;
                AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
                VersionInfoParcel versionInfoParcel = adOverlayInfoParcel.zzm;
                zzcly zzclyVar4 = adOverlayInfoParcel.zzd;
                boolean z5 = false;
                zzcly zzclyVarZza = zzcmo.zza(activity, zzcojVarZzN, strZzO, true, z3, null, null, versionInfoParcel, null, null, zzclyVar4 != null ? zzclyVar4.zzk() : null, zzbiq.zza(), null, null, null, null, null);
                this.zzd = zzclyVarZza;
                zzcnx zzcnxVarZzP2 = zzclyVarZza.zzP();
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.zzc;
                zzbpi zzbpiVar = adOverlayInfoParcel2.zzp;
                zzbpk zzbpkVar = adOverlayInfoParcel2.zze;
                zzad zzadVar = adOverlayInfoParcel2.zzi;
                zzcly zzclyVar5 = adOverlayInfoParcel2.zzd;
                zzcnxVarZzP2.zzab(null, zzbpiVar, null, zzbpkVar, zzadVar, true, null, zzclyVar5 != null ? zzclyVar5.zzP().zzh() : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                this.zzd.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.ads.internal.overlay.zzg
                    @Override // com.google.android.gms.internal.ads.zzcnv
                    public final /* synthetic */ void zza(boolean z6, int i4, String str, String str2) {
                        zzcly zzclyVar6 = this.zza.zzd;
                        if (zzclyVar6 != null) {
                            zzclyVar6.zzI();
                        }
                    }
                });
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.zzc;
                String str = adOverlayInfoParcel3.zzl;
                if (str != null) {
                    this.zzd.loadUrl(str);
                } else {
                    String str2 = adOverlayInfoParcel3.zzh;
                    if (str2 == null) {
                        throw new zzh("No URL or HTML to display in ad overlay.");
                    }
                    this.zzd.loadDataWithBaseURL(adOverlayInfoParcel3.zzf, str2, "text/html", C.UTF8_NAME, null);
                }
                zzcly zzclyVar6 = this.zzc.zzd;
                r2 = z5;
                if (zzclyVar6 != null) {
                    zzclyVar6.zzan(this);
                    r2 = z5;
                }
            } catch (Exception e) {
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error obtaining webview.", e);
                throw new zzh("Could not obtain webview for the overlay.", e);
            }
        } else {
            r2 = 0;
            zzcly zzclyVar7 = this.zzc.zzd;
            this.zzd = zzclyVar7;
            zzclyVar7.zzai(this.zzb);
        }
        if (this.zzc.zzw) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.zzd.zzD(), r2);
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzbJ)).booleanValue() && Build.VERSION.SDK_INT >= 27) {
                this.zzd.zzD().setTextClassifier(TextClassifier.NO_OP);
            }
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzbK)).booleanValue()) {
                this.zzd.zzD().setDownloadListener(zze.zza);
            }
        }
        this.zzd.zzae(this);
        zzcly zzclyVar8 = this.zzc.zzd;
        if (zzclyVar8 != null) {
            zzJ(zzclyVar8.zzU(), this.zzl);
        }
        if (this.zzc.zzk != 5) {
            ViewParent parent = this.zzd.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.zzd.zzE());
            }
            if (this.zzk) {
                this.zzd.zzat();
                if (((Boolean) zzba.zzc().zzd(zzbjr.zzbC)).booleanValue() && Build.VERSION.SDK_INT >= 31) {
                    window.setBackgroundBlurRadius(this.zzn);
                }
            }
            if (this.zzc.zzw) {
                Toolbar toolbar = new Toolbar(this.zzb);
                this.zzy = toolbar;
                toolbar.setId(View.generateViewId());
                this.zzd.zzE().setId(View.generateViewId());
                this.zzy.setBackgroundColor(-12303292);
                this.zzy.setVisibility(r2);
                try {
                    this.zzy.setNavigationIcon(com.google.android.gms.ads.internal.zzt.zzh().zzg().getDrawable(R.drawable.admob_close_button_white_cross, null));
                } catch (Resources.NotFoundException | NullPointerException e2) {
                    com.google.android.gms.ads.internal.util.zze.zzb("Error obtaining close icon.", e2);
                }
                this.zzy.setNavigationOnClickListener(this.zzr);
                this.zzy.setTitleMarginStart(r2);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(10);
                this.zzl.addView(this.zzy, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(3, this.zzy.getId());
                layoutParams2.addRule(12);
                this.zzl.addView(this.zzd.zzE(), layoutParams2);
                zzI(this.zzy);
            } else {
                this.zzl.addView(this.zzd.zzE(), -1, -1);
            }
        }
        if (!z && !this.zzm) {
            if (!((Boolean) zzba.zzc().zzd(zzbjr.zzqy)).booleanValue()) {
                zzC();
            }
        }
        if (this.zzc.zzk != 5) {
            zzq(z3);
            if (this.zzd.zzR()) {
                zzs(z3, true);
                return;
            }
            return;
        }
        Activity activity2 = this.zzb;
        zzemd zzemdVarZze = zzeme.zze();
        zzemdVarZze.zza(activity2);
        zzemdVarZze.zzb(this);
        zzemdVarZze.zzc(this.zzc.zzq);
        zzemdVarZze.zzd(this.zzc.zzr);
        try {
            zzF(zzemdVarZze.zze());
        } catch (RemoteException | zzh e3) {
            throw new zzh(e3.getMessage(), e3);
        }
    }

    public final void zzy(String str) {
        Toolbar toolbar = this.zzy;
        if (toolbar != null) {
            toolbar.setSubtitle(str);
        }
    }

    public final void zzz() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        zzr zzrVar;
        if (!this.zzb.isFinishing() || this.zzv) {
            return;
        }
        this.zzv = true;
        zzcly zzclyVar = this.zzd;
        if (zzclyVar != null) {
            zzclyVar.zzH(this.zzo - 1);
            synchronized (this.zzq) {
                try {
                    if (!this.zzt && this.zzd.zzaa()) {
                        if (((Boolean) zzba.zzc().zzd(zzbjr.zzgn)).booleanValue() && !this.zzw && (adOverlayInfoParcel = this.zzc) != null && (zzrVar = adOverlayInfoParcel.zzc) != null) {
                            zzrVar.zzdW();
                        }
                        Runnable runnable = new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzf
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzA();
                            }
                        };
                        this.zzs = runnable;
                        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(runnable, ((Long) zzba.zzc().zzd(zzbjr.zzbR)).longValue());
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzm(lp4 lp4Var) {
    }
}
