package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.v10;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcif extends FrameLayout implements zzchw {
    final zzcit zza;
    private final zzcir zzb;
    private final FrameLayout zzc;
    private final View zzd;
    private final zzbkg zze;
    private final long zzf;

    @Nullable
    private final zzchx zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String[] zzo;
    private Bitmap zzp;
    private final ImageView zzq;
    private boolean zzr;

    public zzcif(Context context, zzcir zzcirVar, int i2, boolean z, zzbkg zzbkgVar, zzciq zzciqVar, @Nullable zzeaw zzeawVar) {
        zzchx zzchvVar;
        zzbkg zzbkgVar2;
        zzchx zzclnVar;
        super(context);
        this.zzb = zzcirVar;
        this.zze = zzbkgVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.zzc = frameLayout;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzt)).booleanValue()) {
            frameLayout.setBackgroundColor(-16777216);
        }
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        Preconditions.checkNotNull(zzcirVar.zzk());
        zzchy zzchyVar = zzcirVar.zzk().zza;
        zzcis zzcisVar = new zzcis(context, zzcirVar.zzs(), zzcirVar.zzm(), zzbkgVar, zzcirVar.zzi());
        if (i2 == 3) {
            zzclnVar = new zzcln(context, zzcisVar);
            zzbkgVar2 = zzbkgVar;
        } else {
            if (i2 == 2) {
                zzchvVar = new zzcjj(context, zzcisVar, zzcirVar, z, zzchy.zza(zzcirVar), zzciqVar, zzeawVar);
                zzbkgVar2 = zzbkgVar;
            } else {
                zzbkgVar2 = zzbkgVar;
                zzchvVar = new zzchv(context, zzcirVar, z, zzchy.zza(zzcirVar), zzciqVar, new zzcis(context, zzcirVar.zzs(), zzcirVar.zzm(), zzbkgVar, zzcirVar.zzi()), zzeawVar);
            }
            zzclnVar = zzchvVar;
        }
        this.zzg = zzclnVar;
        View view = new View(context);
        this.zzd = view;
        view.setBackgroundColor(0);
        frameLayout.addView(zzclnVar, new FrameLayout.LayoutParams(-1, -1, 17));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaz)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaw)).booleanValue()) {
            zzD();
        }
        this.zzq = new ImageView(context);
        this.zzf = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaB)).longValue();
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzay)).booleanValue();
        this.zzk = zBooleanValue;
        if (zzbkgVar2 != null) {
            zzbkgVar2.zzd("spinner_used", true != zBooleanValue ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
        }
        this.zza = new zzcit(this);
        zzclnVar.zzb(this);
    }

    private final boolean zzJ() {
        return this.zzq.getParent() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzK, reason: merged with bridge method [inline-methods] */
    public final void zzI(String str, String... strArr) {
        HashMap map = new HashMap();
        Integer numZzl = zzl();
        if (numZzl != null) {
            map.put("playerId", numZzl.toString());
        }
        map.put(NotificationCompat.CATEGORY_EVENT, str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.zzb.zze("onVideoEvent", map);
    }

    private final void zzL() {
        zzcir zzcirVar = this.zzb;
        if (zzcirVar.zzj() == null || !this.zzi || this.zzj) {
            return;
        }
        zzcirVar.zzj().getWindow().clearFlags(128);
        this.zzi = false;
    }

    public final void finalize() throws Throwable {
        try {
            this.zza.zza();
            final zzchx zzchxVar = this.zzg;
            if (zzchxVar != null) {
                zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcic
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzchxVar.zzd();
                    }
                });
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(final boolean z) {
        super.onWindowFocusChanged(z);
        zzcit zzcitVar = this.zza;
        if (z) {
            zzcitVar.zzb();
        } else {
            zzcitVar.zza();
            this.zzm = this.zzl;
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcie
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzG(z);
            }
        });
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzchw
    public final void onWindowVisibilityChanged(int i2) {
        boolean z;
        super.onWindowVisibilityChanged(i2);
        zzcit zzcitVar = this.zza;
        if (i2 == 0) {
            zzcitVar.zzb();
            z = true;
        } else {
            zzcitVar.zza();
            this.zzm = this.zzl;
            z = false;
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcib(this, z));
    }

    public final void zzA(int i2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzB(i2);
    }

    public final void zzB(int i2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzC(i2);
    }

    public final void zzC(MotionEvent motionEvent) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.dispatchTouchEvent(motionEvent);
    }

    public final void zzD() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        TextView textView = new TextView(zzchxVar.getContext());
        Resources resourcesZzg = com.google.android.gms.ads.internal.zzt.zzh().zzg();
        textView.setText(String.valueOf(resourcesZzg == null ? "AdMob - " : resourcesZzg.getString(R.string.watermark_label_prefix)).concat(zzchxVar.zza()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout frameLayout = this.zzc;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.bringChildToFront(textView);
    }

    public final void zzE() {
        this.zza.zza();
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null) {
            zzchxVar.zzd();
        }
        zzL();
    }

    public final void zzF() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        long jZzh = zzchxVar.zzh();
        if (this.zzl == jZzh || jZzh <= 0) {
            return;
        }
        float f = jZzh / 1000.0f;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue()) {
            zzI("timeupdate", "time", String.valueOf(f), "totalBytes", String.valueOf(zzchxVar.zzo()), "qoeCachedBytes", String.valueOf(zzchxVar.zzn()), "qoeLoadedBytes", String.valueOf(zzchxVar.zzm()), "droppedFrames", String.valueOf(zzchxVar.zzp()), "reportTime", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis()));
        } else {
            zzI("timeupdate", "time", String.valueOf(f));
        }
        this.zzl = jZzh;
    }

    public final /* synthetic */ void zzG(boolean z) {
        zzI("windowFocusChanged", "hasWindowFocus", String.valueOf(z));
    }

    public final /* synthetic */ void zzH() {
        zzI("firstFrameRendered", new String[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zza() {
        this.zza.zzb();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzchz(this));
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzb() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null && this.zzm == 0) {
            zzI("canplaythrough", "duration", String.valueOf(zzchxVar.zzg() / 1000.0f), "videoWidth", String.valueOf(zzchxVar.zzk()), "videoHeight", String.valueOf(zzchxVar.zzl()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzc() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcL)).booleanValue()) {
            this.zza.zzb();
        }
        zzcir zzcirVar = this.zzb;
        if (zzcirVar.zzj() != null && !this.zzi) {
            boolean z = (zzcirVar.zzj().getWindow().getAttributes().flags & 128) != 0;
            this.zzj = z;
            if (!z) {
                zzcirVar.zzj().getWindow().addFlags(128);
                this.zzi = true;
            }
        }
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzd() {
        zzI(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, new String[0]);
        zzL();
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zze() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcL)).booleanValue()) {
            this.zza.zza();
        }
        zzI("ended", new String[0]);
        zzL();
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzf(String str, @Nullable String str2) {
        zzI("error", "what", str, "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzg(String str, @Nullable String str2) {
        zzI("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzh() {
        if (this.zzr && this.zzp != null && !zzJ()) {
            ImageView imageView = this.zzq;
            imageView.setImageBitmap(this.zzp);
            imageView.invalidate();
            FrameLayout frameLayout = this.zzc;
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(imageView);
        }
        this.zza.zza();
        this.zzm = this.zzl;
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcia(this));
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzi() {
        if (this.zzh && zzJ()) {
            this.zzc.removeView(this.zzq);
        }
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null || this.zzp == null) {
            return;
        }
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
        if (zzchxVar.getBitmap(this.zzp) != null) {
            this.zzr = true;
        }
        long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - jElapsedRealtime;
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            StringBuilder sb = new StringBuilder(String.valueOf(jElapsedRealtime2).length() + 26);
            sb.append("Spinner frame grab took ");
            sb.append(jElapsedRealtime2);
            sb.append("ms");
            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        }
        if (jElapsedRealtime2 > this.zzf) {
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Spinner frame grab crossed jank threshold! Suspending spinner.");
            this.zzk = false;
            this.zzp = null;
            zzbkg zzbkgVar = this.zze;
            if (zzbkgVar != null) {
                zzbkgVar.zzd("spinner_jank", Long.toString(jElapsedRealtime2));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzj(int i2, int i3) {
        if (this.zzk) {
            zzbji zzbjiVar = zzbjr.zzaA;
            int iMax = Math.max(i2 / ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue(), 1);
            int iMax2 = Math.max(i3 / ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue(), 1);
            Bitmap bitmap = this.zzp;
            if (bitmap != null && bitmap.getWidth() == iMax && this.zzp.getHeight() == iMax2) {
                return;
            }
            this.zzp = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.zzr = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzk() {
        this.zzd.setVisibility(4);
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcid
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzH();
            }
        });
    }

    @Nullable
    public final Integer zzl() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null) {
            return zzchxVar.zzw();
        }
        return null;
    }

    public final void zzm(int i2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaz)).booleanValue()) {
            this.zzc.setBackgroundColor(i2);
            this.zzd.setBackgroundColor(i2);
        }
    }

    public final void zzn(int i2, int i3, int i4, int i5) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            int length = String.valueOf(i2).length();
            StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(i3).length() + 3 + String.valueOf(i4).length() + 3 + String.valueOf(i5).length());
            v10.p(i2, i3, "Set video bounds to x:", ";y:", sb);
            sb.append(";w:");
            sb.append(i4);
            sb.append(";h:");
            sb.append(i5);
            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        }
        if (i4 == 0 || i5 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i4, i5);
        layoutParams.setMargins(i2, i3, 0, 0);
        this.zzc.setLayoutParams(layoutParams);
        requestLayout();
    }

    public final void zzo(String str, String[] strArr) {
        this.zzn = str;
        this.zzo = strArr;
    }

    public final void zzp(float f, float f2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null) {
            zzchxVar.zzj(f, f2);
        }
    }

    public final void zzq(Integer num) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        if (TextUtils.isEmpty(this.zzn)) {
            zzI("no_src", new String[0]);
        } else {
            zzchxVar.zzx(this.zzn, this.zzo, num);
        }
    }

    public final void zzr() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzf();
    }

    public final void zzs() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zze();
    }

    public final void zzt(int i2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzi(i2);
    }

    public final void zzu() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzb.zza(true);
        zzchxVar.zzq();
    }

    public final void zzv() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzb.zza(false);
        zzchxVar.zzq();
    }

    public final void zzw(float f) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzb.zzb(f);
        zzchxVar.zzq();
    }

    public final void zzx(int i2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzy(i2);
    }

    public final void zzy(int i2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzz(i2);
    }

    public final void zzz(int i2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzA(i2);
    }
}
