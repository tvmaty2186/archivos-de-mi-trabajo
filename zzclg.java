package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.v10;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzclg extends zzcii implements zziu, zznx {
    public static final /* synthetic */ int zza = 0;
    private final Context zzb;
    private final zzckq zzc;
    private final zzabi zzd;
    private final zzciq zze;
    private final WeakReference zzf;
    private final zzzd zzg;

    @Nullable
    private zzkc zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private zzcih zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private final String zzo;
    private final int zzp;

    @Nullable
    private Integer zzr;
    private final ArrayList zzs;

    @Nullable
    private volatile zzckt zzt;
    private final Object zzq = new Object();
    private final Set zzu = new HashSet();

    /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:23:0x00f0  */
    public zzclg(Context context, zzciq zzciqVar, zzcir zzcirVar, @Nullable Integer num) {
        final boolean z;
        final zzhv zzhvVar;
        this.zzb = context;
        this.zze = zzciqVar;
        this.zzr = num;
        this.zzf = new WeakReference(zzcirVar);
        zzckq zzckqVar = new zzckq(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS, 30000, 2500L, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.zzc = zzckqVar;
        zzabi zzabiVar = new zzabi(context);
        this.zzd = zzabiVar;
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        zzcii.zzf().incrementAndGet();
        zznr zznrVar = new zznr(context, new zznn() { // from class: com.google.android.gms.internal.ads.zzclb
            @Override // com.google.android.gms.internal.ads.zznn
            public final /* synthetic */ zzni[] zza(Handler handler, zzaff zzaffVar, zzsd zzsdVar, zzaaa zzaaaVar, zzws zzwsVar) {
                return this.zza.zzW(handler, zzaffVar, zzsdVar, zzaaaVar, zzwsVar);
            }
        });
        zznrVar.zza(zzabiVar);
        zznrVar.zzb(zzckqVar);
        zzns zznsVarZzc = zznrVar.zzc();
        this.zzh = zznsVarZzc;
        zznsVarZzc.zzD(this);
        this.zzl = 0;
        this.zzn = 0L;
        this.zzm = 0;
        this.zzs = new ArrayList();
        this.zzt = null;
        this.zzo = (String) zzgvx.zzd(zzcirVar != null ? zzcirVar.zzn() : null).zza("");
        this.zzp = zzcirVar != null ? zzcirVar.zzp() : 0;
        final String strZze = com.google.android.gms.ads.internal.zzt.zzc().zze(context, zzcirVar.zzs().afmaVersion);
        if (!this.zzj || this.zzi.limit() <= 0) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcR)).booleanValue()) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue()) {
                    z = zzciqVar.zzi ? false : true;
                }
            } else if (zzciqVar.zzi) {
            }
            final zzhv zzhvVar2 = zzciqVar.zzl ? new zzhv() { // from class: com.google.android.gms.internal.ads.zzckw
                @Override // com.google.android.gms.internal.ads.zzhv
                public final /* synthetic */ zzhw zza() {
                    return this.zza.zzS(strZze, z);
                }
            } : zzciqVar.zzh > 0 ? new zzhv() { // from class: com.google.android.gms.internal.ads.zzcky
                @Override // com.google.android.gms.internal.ads.zzhv
                public final /* synthetic */ zzhw zza() {
                    return this.zza.zzU(strZze, z);
                }
            } : new zzhv() { // from class: com.google.android.gms.internal.ads.zzckx
                @Override // com.google.android.gms.internal.ads.zzhv
                public final /* synthetic */ zzhw zza() {
                    return this.zza.zzT(strZze, z);
                }
            };
            zzhvVar = zzciqVar.zzi ? new zzhv() { // from class: com.google.android.gms.internal.ads.zzckz
                @Override // com.google.android.gms.internal.ads.zzhv
                public final /* synthetic */ zzhw zza() {
                    return this.zza.zzV(zzhvVar2);
                }
            } : zzhvVar2;
            ByteBuffer byteBuffer = this.zzi;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                final byte[] bArr = new byte[this.zzi.limit()];
                this.zzi.get(bArr);
                zzhvVar = new zzhv() { // from class: com.google.android.gms.internal.ads.zzcla
                    @Override // com.google.android.gms.internal.ads.zzhv
                    public final /* synthetic */ zzhw zza() {
                        int i2 = zzclg.zza;
                        zzhw zzhwVarZza = zzhvVar.zza();
                        byte[] bArr2 = bArr;
                        return new zzcku(new zzhr(bArr2), bArr2.length, zzhwVarZza);
                    }
                };
            }
        } else {
            final byte[] bArr2 = new byte[this.zzi.limit()];
            this.zzi.get(bArr2);
            zzhvVar = new zzhv() { // from class: com.google.android.gms.internal.ads.zzckv
                @Override // com.google.android.gms.internal.ads.zzhv
                public final /* synthetic */ zzhw zza() {
                    int i2 = zzclg.zza;
                    return new zzhr(bArr2);
                }
            };
        }
        this.zzg = new zzzd(zzhvVar, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzq)).booleanValue() ? zzcld.zza : zzclc.zza);
    }

    private final boolean zzY() {
        return this.zzt != null && this.zzt.zzl();
    }

    public final void finalize() {
        zzcii.zzf().decrementAndGet();
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzA(int i2) {
        Iterator it = this.zzu.iterator();
        while (it.hasNext()) {
            zzckp zzckpVar = (zzckp) ((WeakReference) it.next()).get();
            if (zzckpVar != null) {
                zzckpVar.zzk(i2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final boolean zzB() {
        return this.zzh != null;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final int zzC() {
        return this.zzh.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzD() {
        return this.zzh.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzE(boolean z) {
        this.zzh.zzj(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzF(int i2) {
        this.zzc.zzk(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzG(int i2) {
        this.zzc.zzl(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzH() {
        return this.zzh.zzt();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzI() {
        if (zzY()) {
            return 0L;
        }
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzJ() {
        if (zzY() && this.zzt.zzm()) {
            return Math.min(this.zzl, this.zzt.zzo());
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzK() {
        if (zzY()) {
            return this.zzt.zzp();
        }
        synchronized (this.zzq) {
            while (true) {
                ArrayList arrayList = this.zzs;
                if (!arrayList.isEmpty()) {
                    long j = this.zzn;
                    Map mapZzj = ((zzip) arrayList.remove(0)).zzj();
                    long j2 = 0;
                    if (mapZzj != null) {
                        for (Map.Entry entry : mapZzj.entrySet()) {
                            if (entry != null) {
                                try {
                                    if (entry.getKey() != null && zzgvh.zze("content-length", (CharSequence) entry.getKey()) && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                        j2 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                        break;
                                    }
                                } catch (NumberFormatException unused) {
                                    continue;
                                }
                            }
                        }
                    }
                    this.zzn = j + j2;
                }
            }
        }
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final int zzL() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzM(boolean z) {
        if (this.zzh == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            this.zzh.zzF();
            if (i2 >= 2) {
                return;
            }
            zzabi zzabiVar = this.zzd;
            zzaav zzaavVarZzd = zzabiVar.zze().zzd();
            zzaavVarZzd.zzy(i2, !z);
            zzabiVar.zzh(zzaavVarZzd);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzN() {
        return this.zzh.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzO() {
        return this.zzl;
    }

    public final zzxv zzR(Uri uri) {
        zzz zzzVar = new zzz();
        zzzVar.zzb(uri);
        zzak zzakVarZzc = zzzVar.zzc();
        zzzd zzzdVar = this.zzg;
        zzzdVar.zza(this.zze.zzf);
        return zzzdVar.zzb(zzakVarZzc);
    }

    public final /* synthetic */ zzhw zzS(String str, boolean z) {
        zzclg zzclgVar = true != z ? null : this;
        zzciq zzciqVar = this.zze;
        return new zzclj(str, zzclgVar, zzciqVar.zzd, zzciqVar.zze, zzciqVar.zzm, zzciqVar.zzn);
    }

    public final /* synthetic */ zzhw zzT(String str, boolean z) {
        zzid zzidVar = new zzid();
        zzidVar.zzb(str);
        zzidVar.zzf(true != z ? null : this);
        zzciq zzciqVar = this.zze;
        zzidVar.zzc(zzciqVar.zzd);
        zzidVar.zzd(zzciqVar.zze);
        zzidVar.zze(true);
        return zzidVar.zza();
    }

    public final /* synthetic */ zzhw zzU(String str, boolean z) {
        zzclg zzclgVar = true != z ? null : this;
        zzciq zzciqVar = this.zze;
        zzckp zzckpVar = new zzckp(str, zzclgVar, zzciqVar.zzd, zzciqVar.zze, zzciqVar.zzh);
        this.zzu.add(new WeakReference(zzckpVar));
        return zzckpVar;
    }

    public final /* synthetic */ zzhw zzV(zzhv zzhvVar) {
        zzhw zzhwVarZza = zzhvVar.zza();
        zzckr zzckrVar = new zzckr() { // from class: com.google.android.gms.internal.ads.zzcle
            @Override // com.google.android.gms.internal.ads.zzckr
            public final /* synthetic */ void zza(boolean z, long j) {
                this.zza.zzX(z, j);
            }
        };
        return new zzckt(this.zzb, zzhwVarZza, this.zzo, this.zzp, this, zzckrVar);
    }

    public final /* synthetic */ zzni[] zzW(Handler handler, zzaff zzaffVar, zzsd zzsdVar, zzaaa zzaaaVar, zzws zzwsVar) {
        zzwh zzwhVar = zzwh.zzb;
        Context context = this.zzb;
        zzuh zzuhVar = new zzuh(context, new zzvm(context, null, null), zzwhVar, false, handler, zzsdVar, new zztu(context).zza());
        zzadr zzadrVar = new zzadr(context);
        zzadrVar.zza(zzwhVar);
        zzadrVar.zzb(handler);
        zzadrVar.zzc(zzaffVar);
        return new zzni[]{zzuhVar, zzadrVar.zzd()};
    }

    public final /* synthetic */ void zzX(boolean z, long j) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzr(z, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzb(zzhw zzhwVar, zzia zziaVar, boolean z) {
        if (zzhwVar instanceof zzip) {
            synchronized (this.zzq) {
                this.zzs.add((zzip) zzhwVar);
            }
        } else if (zzhwVar instanceof zzckt) {
            this.zzt = (zzckt) zzhwVar;
            final zzcir zzcirVar = (zzcir) this.zzf.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() && zzcirVar != null && this.zzt.zzk()) {
                final HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.zzt.zzm()));
                map.put("gcacheDownloaded", String.valueOf(this.zzt.zzn()));
                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        int i2 = zzclg.zza;
                        zzcirVar.zze("onGcacheInfoEvent", map);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzc(zzhw zzhwVar, zzia zziaVar, boolean z, int i2) {
        this.zzl += i2;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zze(zznv zznvVar, int i2) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzs(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzg(zznv zznvVar, zzau zzauVar) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzu("onPlayerError", zzauVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzh(zznv zznvVar, zzxk zzxkVar, zzxp zzxpVar, IOException iOException, boolean z) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            if (this.zze.zzj) {
                zzcihVar.zzv("onLoadException", iOException);
            } else {
                zzcihVar.zzu("onLoadError", iOException);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    @Nullable
    public final Integer zzj() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzk(zznv zznvVar, zzv zzvVar, @Nullable zzjj zzjjVar) {
        zzcir zzcirVar = (zzcir) this.zzf.get();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() || zzcirVar == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = zzvVar.zzo;
        if (str != null) {
            map.put("audioMime", str);
        }
        String str2 = zzvVar.zzp;
        if (str2 != null) {
            map.put("audioSampleMime", str2);
        }
        String str3 = zzvVar.zzk;
        if (str3 != null) {
            map.put("audioCodec", str3);
        }
        zzcirVar.zze("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzl(zznv zznvVar, zzv zzvVar, @Nullable zzjj zzjjVar) {
        zzcir zzcirVar = (zzcir) this.zzf.get();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() || zzcirVar == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(zzvVar.zzA));
        map.put("bitRate", String.valueOf(zzvVar.zzj));
        int i2 = zzvVar.zzw;
        int i3 = zzvVar.zzx;
        map.put("resolution", v10.d(i2, i3, "x", new StringBuilder(String.valueOf(i2).length() + 1 + String.valueOf(i3).length())));
        String str = zzvVar.zzo;
        if (str != null) {
            map.put("videoMime", str);
        }
        String str2 = zzvVar.zzp;
        if (str2 != null) {
            map.put("videoSampleMime", str2);
        }
        String str3 = zzvVar.zzk;
        if (str3 != null) {
            map.put("videoCodec", str3);
        }
        zzcirVar.zze("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzm(zznv zznvVar, int i2, long j) {
        this.zzm += i2;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzn(@Nullable Integer num) {
        this.zzr = num;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzo(zznv zznvVar, Object obj, long j) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzD();
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzp(zznv zznvVar, zzbv zzbvVar) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzt(zzbvVar.zzb, zzbvVar.zzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzq(Uri[] uriArr, String str) {
        zzr(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzr(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z) {
        zzxv zzykVar;
        if (this.zzh != null) {
            this.zzi = byteBuffer;
            this.zzj = z;
            int length = uriArr.length;
            if (length == 1) {
                zzykVar = zzR(uriArr[0]);
            } else {
                zzxv[] zzxvVarArr = new zzxv[length];
                for (int i2 = 0; i2 < uriArr.length; i2++) {
                    zzxvVarArr[i2] = zzR(uriArr[i2]);
                }
                zzykVar = new zzyk(false, false, new zzxd(), zzxvVarArr);
            }
            this.zzh.zzG(zzykVar);
            this.zzh.zzg();
            zzcii.zzi().incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzs(zzcih zzcihVar) {
        this.zzk = zzcihVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzt() {
        zzkc zzkcVar = this.zzh;
        if (zzkcVar != null) {
            zzkcVar.zzE(this);
            this.zzh.zzH();
            this.zzh = null;
            zzcii.zzi().decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzu(Surface surface, boolean z) {
        if (surface != null && !surface.isValid()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Skipping setVideoSurface on invalid surface.");
        } else {
            zzkc zzkcVar = this.zzh;
            if (zzkcVar != null) {
                zzkcVar.zzC(surface);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzv(float f, boolean z) {
        zzkc zzkcVar = this.zzh;
        if (zzkcVar != null) {
            zzkcVar.zzB(f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzw() {
        this.zzh.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzx(long j) {
        this.zzh.zzb(j);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzy(int i2) {
        this.zzc.zzm(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzz(int i2) {
        this.zzc.zzn(i2);
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zza(zzhw zzhwVar, zzia zziaVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzd(zzhw zzhwVar, zzia zziaVar, boolean z) {
    }
}
