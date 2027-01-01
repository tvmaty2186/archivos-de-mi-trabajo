package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzkk implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, zzaff, zzsd, zzaaa, zzws, zzby, zzfb {
    public static final /* synthetic */ int zzb = 0;
    final /* synthetic */ zzlo zza;

    public /* synthetic */ zzkk(zzlo zzloVar, byte[] bArr) {
        Objects.requireNonNull(zzloVar);
        this.zza = zzloVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        zzlo zzloVar = this.zza;
        zzloVar.zzQ(surfaceTexture);
        zzloVar.zzS(i2, i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzlo zzloVar = this.zza;
        zzloVar.zzR(null);
        zzloVar.zzS(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.zza.zzS(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        this.zza.zzS(i3, i4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.zza.zzS(0, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzfb
    public final void zza(zzfi zzfiVar) {
        this.zza.zzP(zzjr.zzc(zzfiVar, 1003));
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzb(zzji zzjiVar) {
        this.zza.zzV().zzN(zzjiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzc(String str, long j, long j2) {
        this.zza.zzV().zzO(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzd(zzv zzvVar, @Nullable zzjj zzjjVar) {
        this.zza.zzV().zzP(zzvVar, zzjjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zze(int i2, long j) {
        this.zza.zzV().zzQ(i2, j);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzf(final zzbv zzbvVar) {
        zzeb zzebVar = new zzeb() { // from class: com.google.android.gms.internal.ads.zzki
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zzaz) obj).zzt(zzbvVar);
            }
        };
        zzeg zzegVarZzU = this.zza.zzU();
        zzegVarZzU.zze(25, zzebVar);
        zzegVarZzU.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzg(Object obj, long j) {
        zzlo zzloVar = this.zza;
        zzloVar.zzV().zzT(obj, j);
        if (zzloVar.zzab() == obj) {
            zzeg zzegVarZzU = zzloVar.zzU();
            zzegVarZzU.zze(26, zzkj.zza);
            zzegVarZzU.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzh(String str) {
        this.zza.zzV().zzR(str);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzi(zzji zzjiVar) {
        this.zza.zzV().zzS(zzjiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzj(long j, int i2) {
        this.zza.zzV().zzU(j, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzk(Exception exc) {
        this.zza.zzV().zzV(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzl(zzji zzjiVar) {
        this.zza.zzV().zzC(zzjiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzm(String str, long j, long j2) {
        this.zza.zzV().zzD(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzn(zzv zzvVar, @Nullable zzjj zzjjVar) {
        this.zza.zzV().zzE(zzvVar, zzjjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzo(long j) {
        this.zza.zzV().zzF(j);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzp(int i2, long j, long j2) {
        this.zza.zzV().zzG(i2, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzq(String str) {
        this.zza.zzV().zzH(str);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzr(zzji zzjiVar) {
        this.zza.zzV().zzI(zzjiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzs(final boolean z) {
        zzlo zzloVar = this.zza;
        if (zzloVar.zzac() == z) {
            return;
        }
        zzloVar.zzad(z);
        zzeg zzegVarZzU = zzloVar.zzU();
        zzegVarZzU.zze(23, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkf
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zzaz) obj).zzs(z);
            }
        });
        zzegVarZzU.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzt(Exception exc) {
        this.zza.zzV().zzJ(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzu(Exception exc) {
        this.zza.zzV().zzK(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzv(zzsg zzsgVar) {
        this.zza.zzV().zzL(zzsgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzw(zzsg zzsgVar) {
        this.zza.zzV().zzM(zzsgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzx(final int i2) {
        this.zza.zzY().zzb(new zzgvq() { // from class: com.google.android.gms.internal.ads.zzkg
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return Integer.valueOf(i2);
            }
        }, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzkh
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return Integer.valueOf(i2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzsd
    public final void zzy(zzjg zzjgVar) {
        this.zza.zzZ().zza(zzjgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaff
    public final void zzz(zzjg zzjgVar) {
        this.zza.zzaa().zza(zzjgVar);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
    }
}
