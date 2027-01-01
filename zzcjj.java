package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import defpackage.js1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcjj extends zzchx implements TextureView.SurfaceTextureListener, zzcih {
    private final zzcir zzc;
    private final zzcis zzd;
    private final zzciq zze;

    @Nullable
    private final zzeaw zzf;
    private zzchw zzg;
    private Surface zzh;
    private zzcii zzi;
    private String zzj;
    private String[] zzk;
    private boolean zzl;
    private int zzm;
    private zzcip zzn;
    private final boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private int zzr;
    private int zzs;
    private float zzt;

    public zzcjj(Context context, zzcis zzcisVar, zzcir zzcirVar, boolean z, boolean z2, zzciq zzciqVar, @Nullable zzeaw zzeawVar) {
        super(context);
        this.zzm = 1;
        this.zzc = zzcirVar;
        this.zzd = zzcisVar;
        this.zzo = z;
        this.zze = zzciqVar;
        zzcisVar.zza(this);
        this.zzf = zzeawVar;
    }

    private final boolean zzT() {
        zzcii zzciiVar = this.zzi;
        return (zzciiVar == null || !zzciiVar.zzB() || this.zzl) ? false : true;
    }

    private final boolean zzU() {
        return zzT() && this.zzm != 1;
    }

    private final void zzV(boolean z, @Nullable Integer num) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null && !z) {
            zzciiVar.zzn(num);
            return;
        }
        if (this.zzj == null || this.zzh == null) {
            return;
        }
        if (z) {
            if (!zzT()) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                zzciiVar.zzw();
                zzW();
            }
        }
        if (this.zzj.startsWith("cache:")) {
            zzcke zzckeVarZzr = this.zzc.zzr(this.zzj);
            if (zzckeVarZzr instanceof zzckn) {
                zzcii zzciiVarZza = ((zzckn) zzckeVarZzr).zza();
                this.zzi = zzciiVarZza;
                zzciiVarZza.zzn(num);
                if (!this.zzi.zzB()) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(zzckeVarZzr instanceof zzckk)) {
                    String strValueOf = String.valueOf(this.zzj);
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Stream cache miss: ".concat(strValueOf));
                    return;
                }
                zzckk zzckkVar = (zzckk) zzckeVarZzr;
                String strZzF = zzF();
                ByteBuffer byteBufferZzu = zzckkVar.zzu();
                boolean zZzt = zzckkVar.zzt();
                String strZzs = zzckkVar.zzs();
                if (strZzs == null) {
                    int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Stream cache URL is null.");
                    return;
                } else {
                    zzcii zzciiVarZzE = zzE(num);
                    this.zzi = zzciiVarZzE;
                    zzciiVarZzE.zzr(new Uri[]{Uri.parse(strZzs)}, strZzF, byteBufferZzu, zZzt);
                }
            }
        } else {
            this.zzi = zzE(num);
            String strZzF2 = zzF();
            Uri[] uriArr = new Uri[this.zzk.length];
            int i6 = 0;
            while (true) {
                String[] strArr = this.zzk;
                if (i6 >= strArr.length) {
                    break;
                }
                uriArr[i6] = Uri.parse(strArr[i6]);
                i6++;
            }
            this.zzi.zzq(uriArr, strZzF2);
        }
        this.zzi.zzs(this);
        zzX(this.zzh, false);
        if (this.zzi.zzB()) {
            int iZzC = this.zzi.zzC();
            this.zzm = iZzC;
            if (iZzC == 3) {
                zzY();
            }
        }
    }

    private final void zzW() {
        if (this.zzi != null) {
            zzX(null, true);
            zzcii zzciiVar = this.zzi;
            if (zzciiVar != null) {
                zzciiVar.zzs(null);
                this.zzi.zzt();
                this.zzi = null;
            }
            this.zzm = 1;
            this.zzl = false;
            this.zzp = false;
            this.zzq = false;
        }
    }

    private final void zzX(Surface surface, boolean z) {
        if (surface != null && !surface.isValid()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Trying to set an invalid surface to player adapter.");
            return;
        }
        zzcii zzciiVar = this.zzi;
        if (zzciiVar == null) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Trying to set surface before player is initialized.");
            return;
        }
        try {
            zzciiVar.zzu(surface, z);
        } catch (IOException e) {
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("", e);
        }
    }

    private final void zzY() {
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzciw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzH();
            }
        });
        zzq();
        this.zzd.zzb();
        if (this.zzq) {
            zze();
        }
    }

    private static String zzZ(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        StringBuilder sb = new StringBuilder(js1.c(str.length(), 1, String.valueOf(canonicalName).length(), 1, String.valueOf(message).length()));
        dv9.x(sb, str, "/", canonicalName, ":");
        sb.append(message);
        return sb.toString();
    }

    private final void zzaa() {
        zzab(this.zzr, this.zzs);
    }

    private final void zzab(int i2, int i3) {
        float f = i3 > 0 ? i2 / i3 : 1.0f;
        if (this.zzt != f) {
            this.zzt = f;
            requestLayout();
        }
    }

    private final void zzac() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzM(true);
        }
    }

    private final void zzad() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzM(false);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = this.zzt;
        if (f != 0.0f && this.zzn == null) {
            float f2 = measuredWidth;
            float f3 = f2 / measuredHeight;
            if (f > f3) {
                measuredHeight = (int) (f2 / f);
            }
            if (f < f3) {
                measuredWidth = (int) (measuredHeight * f);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzc(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        zzeaw zzeawVar;
        if (this.zzo) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpo)).booleanValue() && (zzeawVar = this.zzf) != null) {
                zzeav zzeavVarZza = zzeawVar.zza();
                zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "svp_aepv");
                zzeavVarZza.zzd();
            }
            zzcip zzcipVar = new zzcip(getContext());
            this.zzn = zzcipVar;
            zzcipVar.zzb(surfaceTexture, i2, i3);
            zzcip zzcipVar2 = this.zzn;
            zzcipVar2.start();
            SurfaceTexture surfaceTextureZze = zzcipVar2.zze();
            if (surfaceTextureZze != null) {
                surfaceTexture = surfaceTextureZze;
            } else {
                this.zzn.zzd();
                this.zzn = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.zzh = surface;
        if (this.zzi == null) {
            zzV(false, null);
        } else {
            zzX(surface, true);
            if (!this.zze.zza) {
                zzac();
            }
        }
        if (this.zzr == 0 || this.zzs == 0) {
            zzab(i2, i3);
        } else {
            zzaa();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjd
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzM();
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzf();
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzd();
            this.zzn = null;
        }
        if (this.zzi != null) {
            zzad();
            Surface surface = this.zzh;
            if (surface != null) {
                surface.release();
            }
            this.zzh = null;
            zzX(null, true);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzO();
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i2, final int i3) {
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzc(i2, i3);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcje
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzN(i2, i3);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zzd.zzd(this);
        this.zza.zzb(surfaceTexture, this.zzg);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 46);
        sb.append("AdExoPlayerView3 window visibility changed to ");
        sb.append(i2);
        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzP(i2);
            }
        });
        super.onWindowVisibilityChanged(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzA(int i2) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzy(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzB(int i2) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzz(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzC(int i2) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzA(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzD() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzciy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzS();
            }
        });
    }

    public final zzcii zzE(@Nullable Integer num) {
        zzciq zzciqVar = this.zze;
        zzcir zzcirVar = this.zzc;
        zzclg zzclgVar = new zzclg(zzcirVar.getContext(), zzciqVar, zzcirVar, num);
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("ExoPlayerAdapter initialized.");
        return zzclgVar;
    }

    public final String zzF() {
        zzcir zzcirVar = this.zzc;
        return com.google.android.gms.ads.internal.zzt.zzc().zze(zzcirVar.getContext(), zzcirVar.zzs().afmaVersion);
    }

    public final /* synthetic */ void zzG() {
        float fZzc = this.zzb.zzc();
        zzcii zzciiVar = this.zzi;
        if (zzciiVar == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Trying to set volume before player is initialized.");
            return;
        }
        try {
            zzciiVar.zzv(fZzc, false);
        } catch (IOException e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("", e);
        }
    }

    public final /* synthetic */ void zzH() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzb();
        }
    }

    public final /* synthetic */ void zzI() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zze();
        }
    }

    public final /* synthetic */ void zzJ(String str) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzf("ExoPlayerAdapter error", str);
        }
    }

    public final /* synthetic */ void zzK() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzc();
        }
    }

    public final /* synthetic */ void zzL() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzd();
        }
    }

    public final /* synthetic */ void zzM() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zza();
        }
    }

    public final /* synthetic */ void zzN(int i2, int i3) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzj(i2, i3);
        }
    }

    public final /* synthetic */ void zzO() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzh();
        }
    }

    public final /* synthetic */ void zzP(int i2) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.onWindowVisibilityChanged(i2);
        }
    }

    public final /* synthetic */ void zzQ(boolean z, long j) {
        this.zzc.zzu(z, j);
    }

    public final /* synthetic */ void zzR(String str) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzg("ExoPlayerAdapter exception", str);
        }
    }

    public final /* synthetic */ void zzS() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final String zza() {
        return "ExoPlayer/2".concat(true != this.zzo ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzb(zzchw zzchwVar) {
        this.zzg = zzchwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzc(@Nullable String str) {
        if (str != null) {
            zzx(str, null, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzd() {
        if (zzT()) {
            this.zzi.zzw();
            zzW();
        }
        zzcis zzcisVar = this.zzd;
        zzcisVar.zzf();
        this.zzb.zze();
        zzcisVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zze() {
        if (!zzU()) {
            this.zzq = true;
            return;
        }
        if (this.zze.zza) {
            zzac();
        }
        this.zzi.zzE(true);
        this.zzd.zze();
        this.zzb.zzd();
        this.zza.zza();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzK();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzf() {
        if (zzU()) {
            if (this.zze.zza) {
                zzad();
            }
            this.zzi.zzE(false);
            this.zzd.zzf();
            this.zzb.zze();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzL();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzg() {
        if (zzU()) {
            return (int) this.zzi.zzH();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzh() {
        if (zzU()) {
            return (int) this.zzi.zzD();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzi(int i2) {
        if (zzU()) {
            this.zzi.zzx(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzj(float f, float f2) {
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzf(f, f2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzk() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzl() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzm() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzI();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzn() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzJ();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzo() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzK();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzp() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzL();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzchx, com.google.android.gms.internal.ads.zzciu
    public final void zzq() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcji
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzG();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzr(final boolean z, final long j) {
        if (this.zzc != null) {
            zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzQ(z, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzs(int i2) {
        if (this.zzm != i2) {
            this.zzm = i2;
            if (i2 == 3) {
                zzY();
                return;
            }
            if (i2 != 4) {
                return;
            }
            if (this.zze.zza) {
                zzad();
            }
            this.zzd.zzf();
            this.zzb.zze();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzciz
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzI();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzt(int i2, int i3) {
        this.zzr = i2;
        this.zzs = i3;
        zzaa();
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzu(String str, Exception exc) {
        final String strZzZ = zzZ(str, exc);
        String strConcat = "ExoPlayerAdapter error: ".concat(strZzZ);
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
        this.zzl = true;
        if (this.zze.zza) {
            zzad();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcja
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzJ(strZzZ);
            }
        });
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "AdExoPlayerView.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzv(String str, Exception exc) {
        final String strZzZ = zzZ("onLoadException", exc);
        String strConcat = "ExoPlayerAdapter exception: ".concat(strZzZ);
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "AdExoPlayerView.onException");
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcix
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzR(strZzZ);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    @Nullable
    public final Integer zzw() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzj();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzx(@Nullable String str, @Nullable String[] strArr, @Nullable Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.zzk = new String[]{str};
        } else {
            this.zzk = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.zzj;
        boolean z = false;
        if (this.zze.zzk && str2 != null && !str.equals(str2) && this.zzm == 4) {
            z = true;
        }
        this.zzj = str;
        zzV(z, num);
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzy(int i2) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzF(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzz(int i2) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzG(i2);
        }
    }
}
