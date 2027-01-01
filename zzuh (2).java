package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinEventTypes;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzuh extends zzwf implements zzmj {
    private final Context zzb;
    private final zzsc zzc;
    private final zzsm zzd;

    @Nullable
    private final zzvq zze;
    private int zzf;
    private boolean zzg;

    @Nullable
    private zzv zzh;

    @Nullable
    private zzv zzi;
    private long zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;
    private boolean zzp;
    private long zzq;
    private long zzr;
    private boolean zzs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzuh(Context context, zzvs zzvsVar, zzwh zzwhVar, boolean z, @Nullable Handler handler, @Nullable zzsd zzsdVar, zzsm zzsmVar) {
        super(context.getApplicationContext(), 1, zzvsVar, zzwhVar, false, 0.0f);
        zzvq zzvqVar = Build.VERSION.SDK_INT >= 35 ? new zzvq(zzvp.zzb) : null;
        this.zzb = context.getApplicationContext();
        this.zzd = zzsmVar;
        this.zze = zzvqVar;
        this.zzo = -1000;
        this.zzc = new zzsc(handler, zzsdVar);
        this.zzq = C.TIME_UNSET;
        this.zzr = C.TIME_UNSET;
        this.zzs = false;
    }

    private static List zzbo(zzwh zzwhVar, zzv zzvVar, boolean z, zzsm zzsmVar) throws zzwj {
        zzvy zzvyVarZza;
        if (zzvVar.zzp == null) {
            return zzgzb.zzi();
        }
        return (!zzsmVar.zzd(zzvVar) || (zzvyVarZza = zzwp.zza(MimeTypes.AUDIO_RAW, false, false)) == null) ? zzwp.zzc(zzwhVar, zzvVar, false, false) : zzgzb.zzj(zzvyVarZza);
    }

    private final void zzbp() {
        long jZzg = this.zzd.zzg(zzac());
        if (jZzg != Long.MIN_VALUE) {
            if (!this.zzk) {
                jZzg = Math.max(this.zzj, jZzg);
            }
            this.zzj = jZzg;
            this.zzk = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzA(long j, boolean z, boolean z2) throws zzjr {
        super.zzA(j, z, z2);
        this.zzd.zzC();
        this.zzj = j;
        this.zzq = C.TIME_UNSET;
        this.zzr = C.TIME_UNSET;
        this.zzs = false;
        this.zzm = false;
        this.zzn = false;
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzB() {
        this.zzd.zzi();
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzC() {
        zzbp();
        this.zzp = false;
        this.zzd.zzB();
        this.zzn = false;
        this.zzr = C.TIME_UNSET;
        this.zzs = false;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzD() {
        this.zzl = true;
        this.zzh = null;
        this.zzq = C.TIME_UNSET;
        this.zzn = false;
        try {
            this.zzd.zzC();
            super.zzD();
        } catch (Throwable th) {
            super.zzD();
            throw th;
        } finally {
            this.zzc.zzg(((zzwf) this).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzE() {
        this.zzm = false;
        this.zzn = false;
        this.zzq = C.TIME_UNSET;
        try {
            super.zzE();
            if (this.zzl) {
            }
        } finally {
            if (this.zzl) {
                this.zzl = false;
                this.zzd.zzD();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzF() {
        zzvq zzvqVar;
        this.zzd.zzE();
        if (Build.VERSION.SDK_INT < 35 || (zzvqVar = this.zze) == null) {
            return;
        }
        zzvqVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzni, com.google.android.gms.internal.ads.zznk
    public final String zzV() {
        return "MediaCodecAudioRenderer";
    }

    public final /* synthetic */ zzsc zzaB() {
        return this.zzc;
    }

    public final /* synthetic */ zzvq zzaC() {
        return this.zze;
    }

    public final /* synthetic */ void zzaD(boolean z) {
        this.zzm = true;
    }

    public final /* synthetic */ void zzaE(boolean z) {
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzab() {
        if (this.zzd.zzn()) {
            this.zzr = C.TIME_UNSET;
            this.zzs = true;
            return true;
        }
        if (!this.zzs || !this.zzp || !zzT() || zzcX()) {
            return false;
        }
        long jZzb = zzM().zzb();
        long j = this.zzr;
        if (j != C.TIME_UNSET) {
            return jZzb - j < 100;
        }
        this.zzr = jZzb;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzac() {
        return super.zzac() && this.zzd.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final int zzaf(zzwh zzwhVar, zzv zzvVar) throws zzwj {
        int i2;
        boolean z;
        String str = zzvVar.zzp;
        if (!zzas.zza(str)) {
            return 128;
        }
        int i3 = zzvVar.zzQ;
        boolean zZzbl = zzwf.zzbl(zzvVar);
        if (!zZzbl || (i3 != 0 && zzwp.zza(MimeTypes.AUDIO_RAW, false, false) == null)) {
            i2 = 0;
        } else {
            zzsm zzsmVar = this.zzd;
            zzra zzraVarZzf = zzsmVar.zzf(zzvVar);
            if (zzraVarZzf.zzb) {
                i2 = true != zzraVarZzf.zzc ? 512 : 1536;
                if (zzraVarZzf.zzd) {
                    i2 |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                }
            } else {
                i2 = 0;
            }
            if (zzsmVar.zzd(zzvVar)) {
                return i2 | 172;
            }
        }
        if (MimeTypes.AUDIO_RAW.equals(str) && !this.zzd.zzd(zzvVar)) {
            return 129;
        }
        zzsm zzsmVar2 = this.zzd;
        if (!zzsmVar2.zzd(zzfq.zzB(2, zzvVar.zzI, zzvVar.zzK))) {
            return 129;
        }
        List listZzbo = zzbo(zzwhVar, zzvVar, false, zzsmVar2);
        if (listZzbo.isEmpty()) {
            return 129;
        }
        if (!zZzbl) {
            return 130;
        }
        zzvy zzvyVar = (zzvy) listZzbo.get(0);
        Context context = this.zzb;
        boolean zZzc = zzvyVar.zzc(context, zzvVar);
        if (!zZzc) {
            int i4 = 1;
            while (true) {
                if (i4 >= listZzbo.size()) {
                    z = true;
                    break;
                }
                zzvy zzvyVar2 = (zzvy) listZzbo.get(i4);
                if (zzvyVar2.zzc(context, zzvVar)) {
                    zzvyVar = zzvyVar2;
                    zZzc = true;
                    z = false;
                    break;
                }
                i4++;
            }
        } else {
            z = true;
            break;
        }
        int i5 = true != zZzc ? 3 : 4;
        int i6 = 8;
        if (zZzc && zzvyVar.zze(zzvVar)) {
            i6 = 16;
        }
        return i5 | i6 | 32 | (true != zzvyVar.zzg ? 0 : 64) | (true != z ? 0 : 128) | i2;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final List zzag(zzwh zzwhVar, zzv zzvVar, boolean z) throws zzwj {
        return zzwp.zze(this.zzb, zzbo(zzwhVar, zzvVar, false, this.zzd), zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzah(zzv zzvVar) {
        zzK();
        return this.zzd.zzd(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzvr zzai(zzvy zzvyVar, zzv zzvVar, @Nullable MediaCrypto mediaCrypto, float f) {
        zzv[] zzvVarArrZzJ = zzJ();
        int length = zzvVarArrZzJ.length;
        int iMax = zzvVar.zzq;
        if (length != 1) {
            for (zzv zzvVar2 : zzvVarArrZzJ) {
                if (zzvyVar.zzf(zzvVar, zzvVar2).zzd != 0) {
                    iMax = Math.max(iMax, zzvVar2.zzq);
                }
            }
        }
        String str = zzvyVar.zza;
        this.zzf = iMax;
        int i2 = zzal.zza;
        this.zzg = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str2 = zzvyVar.zzc;
        int i3 = this.zzf;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        int i4 = zzvVar.zzI;
        mediaFormat.setInteger("channel-count", i4);
        int i5 = zzvVar.zzK;
        mediaFormat.setInteger("sample-rate", i5);
        zzek.zza(mediaFormat, zzvVar.zzs);
        zzek.zzb(mediaFormat, "max-input-size", i3);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        String str3 = zzvVar.zzp;
        if ("audio/ac4".equals(str3)) {
            Pair pairZze = zzdr.zze(zzvVar);
            if (pairZze != null) {
                zzek.zzb(mediaFormat, "profile", ((Integer) pairZze.first).intValue());
                zzek.zzb(mediaFormat, AppLovinEventTypes.USER_COMPLETED_LEVEL, ((Integer) pairZze.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        zzsm zzsmVar = this.zzd;
        if (zzsmVar.zze(zzfq.zzB(4, i4, i5)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i6 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzo));
        }
        if (Objects.equals(str3, "audio/iamf")) {
            zzqp zzqpVarZzs = zzsmVar.zzs();
            if (zzqpVarZzs == null) {
                zzeh.zzc("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                int iZza = zzuf.zza(zzqpVarZzs);
                int iBitCount = Integer.bitCount(iZza);
                mediaFormat.setInteger("channel-mask", iZza);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        zzbk(mediaFormat);
        this.zzi = (!MimeTypes.AUDIO_RAW.equals(zzvyVar.zzb) || MimeTypes.AUDIO_RAW.equals(str3)) ? null : zzvVar;
        return zzvr.zza(zzvyVar, mediaFormat, zzvVar, null, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzjj zzaj(zzvy zzvyVar, zzv zzvVar, zzv zzvVar2, boolean z) {
        int i2;
        int i3;
        zzjj zzjjVarZzf = zzvyVar.zzf(zzvVar, zzvVar2);
        int i4 = zzjjVarZzf.zze;
        if (zzaH(zzvVar2)) {
            i4 |= 32768;
        }
        String str = zzvyVar.zza;
        if (zzvVar2.zzq > this.zzf) {
            i4 |= 64;
        }
        if (i4 != 0) {
            i3 = 0;
            i2 = i4;
        } else {
            i2 = 0;
            i3 = zzjjVarZzf.zzd;
        }
        return new zzjj(str, zzvVar, zzvVar2, i3, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final long zzak(long j, long j2, boolean z) {
        zzsm zzsmVar = this.zzd;
        boolean z2 = false;
        if (zzsmVar.zzn() && this.zzq != C.TIME_UNSET) {
            z2 = true;
        }
        if (!this.zzp) {
            return (z2 || super.zzac()) ? 1000000L : 10000L;
        }
        long jZzy = zzsmVar.zzy();
        if (this.zzn && z2 && jZzy != C.TIME_UNSET) {
            return Math.max(10000L, (long) ((Math.min(jZzy, this.zzq - j) / (zzj() != null ? zzj().zzb : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final float zzal(float f, zzv zzvVar, zzv[] zzvVarArr) {
        int integer = -1;
        for (zzv zzvVar2 : zzvVarArr) {
            int i2 = zzvVar2.zzK;
            if (i2 != -1) {
                integer = Math.max(integer, i2);
            }
        }
        if (integer == -1) {
            MediaFormat mediaFormatZzaM = zzaM();
            integer = (mediaFormatZzaM == null || !mediaFormatZzaM.containsKey("sample-rate")) ? -1 : mediaFormatZzaM.getInteger("sample-rate");
        }
        if (integer == -1) {
            return -1.0f;
        }
        return integer * f;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzam(String str, zzvr zzvrVar, long j, long j2) {
        this.zzc.zzb(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzan(String str) {
        this.zzc.zzf(str);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzao(Exception exc) {
        zzeh.zzf("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.zzc.zzj(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    @Nullable
    public final zzjj zzap(zzme zzmeVar) throws zzjr {
        zzv zzvVar = zzmeVar.zzb;
        zzvVar.getClass();
        this.zzh = zzvVar;
        zzjj zzjjVarZzap = super.zzap(zzmeVar);
        this.zzc.zzc(zzvVar, zzjjVarZzap);
        return zzjjVarZzap;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaq(zzv zzvVar, @Nullable MediaFormat mediaFormat) throws zzjr {
        int iZzC;
        int integer;
        zzv zzvVar2 = this.zzi;
        zzhcn zzhcnVarZza = null;
        if (zzvVar2 != null) {
            zzvVar = zzvVar2;
        } else if (zzaK() != null) {
            mediaFormat.getClass();
            if (MimeTypes.AUDIO_RAW.equals(zzvVar.zzp)) {
                iZzC = zzvVar.zzL;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iZzC = mediaFormat.getInteger("pcm-encoding");
            } else {
                iZzC = mediaFormat.containsKey("v-bits-per-sample") ? zzfq.zzC(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = zzvVar.zzJ;
            if (i2 == -1 || zzvVar.zzI != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            zzt zztVar = new zzt();
            zztVar.zzo(MimeTypes.AUDIO_RAW);
            zztVar.zzK(iZzC);
            zztVar.zzL(zzvVar.zzM);
            zztVar.zzM(zzvVar.zzN);
            zztVar.zzl(zzvVar.zzl);
            zztVar.zza(zzvVar.zza);
            zztVar.zzc(zzvVar.zzb);
            zztVar.zzd(zzvVar.zzc);
            zztVar.zze(zzvVar.zzd);
            zztVar.zzf(zzvVar.zze);
            zztVar.zzg(zzvVar.zzf);
            zztVar.zzH(integer2);
            zztVar.zzI(i2);
            zztVar.zzJ(mediaFormat.getInteger("sample-rate"));
            zzvVar = zztVar.zzQ();
            if (this.zzg) {
                zzhcnVarZza = zzaic.zza(zzvVar.zzI);
            }
        }
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                if (zzaJ()) {
                    zzK();
                }
                zzgvz.zzh(i3 >= 29);
            }
            zzsm zzsmVar = this.zzd;
            zzse zzseVar = new zzse(zzvVar);
            zzseVar.zza(zzhcnVarZza);
            zzseVar.zzb(zzN());
            zzseVar.zzc(zzO());
            zzsmVar.zzh(zzseVar.zzd());
            zzbf();
        } catch (zzsh e) {
            throw zzQ(e, e.zza, false, 5001);
        }
    }

    public final void zzar() {
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzas() {
        this.zzd.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzat(long j, long j2, @Nullable zzvu zzvuVar, @Nullable ByteBuffer byteBuffer, int i2, int i3, int i4, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjr {
        byteBuffer.getClass();
        this.zzq = C.TIME_UNSET;
        if (this.zzi != null && (i3 & 2) != 0) {
            zzvuVar.getClass();
            zzvuVar.zzc(i2, false);
            return true;
        }
        if (z) {
            if (zzvuVar != null) {
                zzvuVar.zzc(i2, false);
            }
            ((zzwf) this).zza.zzf += i4;
            this.zzd.zzj();
            return true;
        }
        try {
            if (!this.zzd.zzk(byteBuffer, j3, i4)) {
                this.zzq = j3;
                return false;
            }
            if (zzvuVar != null) {
                zzvuVar.zzc(i2, false);
            }
            ((zzwf) this).zza.zze += i4;
            return true;
        } catch (zzsi e) {
            zzv zzvVar2 = this.zzh;
            if (zzaJ()) {
                zzK();
            }
            throw zzQ(e, zzvVar2, false, 5001);
        } catch (zzsl e2) {
            if (zzaJ()) {
                zzK();
            }
            throw zzQ(e2, zzvVar, e2.zzb, 5002);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzau(zzjg zzjgVar) {
        this.zzc.zzn(zzjgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzav() throws zzjr {
        try {
            this.zzd.zzl();
            if (zzbg() != C.TIME_UNSET) {
                this.zzq = zzbg();
            }
        } catch (zzsl e) {
            throw zzQ(e, e.zzc, e.zzb, true != zzaJ() ? 5002 : 5003);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaw(long j) {
        this.zzd.zzx(j);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzax(zzjc zzjcVar) {
        zzv zzvVar;
        if (Build.VERSION.SDK_INT < 29 || (zzvVar = zzjcVar.zza) == null || !Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_OPUS) || !zzaJ()) {
            return;
        }
        ByteBuffer byteBuffer = zzjcVar.zze;
        byteBuffer.getClass();
        zzv zzvVar2 = zzjcVar.zza;
        zzvVar2.getClass();
        int i2 = zzvVar2.zzM;
        if (byteBuffer.remaining() == 8) {
            this.zzd.zzz(i2, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C.NANOS_PER_SECOND));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final long zzg() {
        if (zze() == 2) {
            zzbp();
        }
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final boolean zzh() {
        boolean z = this.zzm;
        this.zzm = false;
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzi(zzav zzavVar) {
        this.zzd.zzo(zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final zzav zzj() {
        return this.zzd.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznd
    public final void zzx(int i2, @Nullable Object obj) throws zzjr {
        zzvq zzvqVar;
        if (i2 == 2) {
            zzsm zzsmVar = this.zzd;
            obj.getClass();
            zzsmVar.zzA(((Float) obj).floatValue());
            return;
        }
        if (i2 == 3) {
            zzd zzdVar = (zzd) obj;
            zzsm zzsmVar2 = this.zzd;
            zzdVar.getClass();
            zzsmVar2.zzr(zzdVar);
            return;
        }
        if (i2 == 6) {
            zze zzeVar = (zze) obj;
            zzsm zzsmVar3 = this.zzd;
            zzeVar.getClass();
            zzsmVar3.zzu(zzeVar);
            return;
        }
        if (i2 == 12) {
            this.zzd.zzv((AudioDeviceInfo) obj);
            return;
        }
        if (i2 == 16) {
            obj.getClass();
            this.zzo = ((Integer) obj).intValue();
            zzvu zzvuVarZzaK = zzaK();
            if (zzvuVarZzaK == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.zzo));
            zzvuVarZzaK.zzp(bundle);
            return;
        }
        if (i2 == 19) {
            zzsm zzsmVar4 = this.zzd;
            obj.getClass();
            zzsmVar4.zzw(((Integer) obj).intValue());
            return;
        }
        if (i2 == 9) {
            zzsm zzsmVar5 = this.zzd;
            obj.getClass();
            zzsmVar5.zzq(((Boolean) obj).booleanValue());
        } else {
            if (i2 != 10) {
                super.zzx(i2, obj);
                return;
            }
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            this.zzd.zzt(iIntValue);
            if (Build.VERSION.SDK_INT < 35 || (zzvqVar = this.zze) == null) {
                return;
            }
            zzvqVar.zza(iIntValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzy(boolean z, boolean z2) throws zzjr {
        super.zzy(z, z2);
        this.zzc.zza(((zzwf) this).zza);
        zzK();
        zzsm zzsmVar = this.zzd;
        zzsmVar.zzb(zzL());
        zzsmVar.zzc(zzM());
        zzsmVar.zza(new zzug(this, null));
    }

    @Override // com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zzni
    @Nullable
    public final zzmj zzd() {
        return this;
    }
}
