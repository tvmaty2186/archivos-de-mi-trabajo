package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import defpackage.dv9;
import defpackage.k5c;
import defpackage.v10;
import defpackage.x7c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqp {
    public static final zzqp zza;
    static final zzgze zzb;
    private static final zzgzb zzc;
    private static final zzgzb zzd;

    @SuppressLint({"InlinedApi"})
    private static final zzgzb zze;
    private final SparseArray zzf = new SparseArray();
    private final int zzg;
    private final zzgzb zzh;
    private final zzgzb zzi;

    static {
        zzgzb zzgzbVarZzj = zzgzb.zzj(12);
        zzc = zzgzbVarZzj;
        zzgzb zzgzbVarZzi = zzgzb.zzi();
        zzd = zzgzbVarZzi;
        zza = new zzqp(zzgzb.zzj(zzqo.zza), zzgzbVarZzj, zzgzbVarZzi);
        zze = zzgzb.zzl(2, 5, 6);
        zzgzd zzgzdVar = new zzgzd();
        zzgzdVar.zza(5, 6);
        zzgzdVar.zza(17, 6);
        zzgzdVar.zza(7, 6);
        zzgzdVar.zza(30, 10);
        zzgzdVar.zza(18, 6);
        zzgzdVar.zza(6, 8);
        zzgzdVar.zza(8, 8);
        zzgzdVar.zza(14, 8);
        zzb = zzgzdVar.zzc();
    }

    private zzqp(List list, List list2, List list3) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzqo zzqoVar = (zzqo) list.get(i2);
            this.zzf.put(zzqoVar.zzb, zzqoVar);
        }
        int iMax = 0;
        for (int i3 = 0; i3 < this.zzf.size(); i3++) {
            iMax = Math.max(iMax, ((zzqo) this.zzf.valueAt(i3)).zzc);
        }
        this.zzg = iMax;
        this.zzh = zzgzb.zzp(list2);
        this.zzi = zzgzb.zzp(list3);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public static zzqp zza(Context context, zzd zzdVar, @Nullable AudioDeviceInfo audioDeviceInfo, List list) {
        return zzb(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zzdVar, audioDeviceInfo, list);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @SuppressLint({"InlinedApi"})
    public static zzqp zzb(Context context, @Nullable Intent intent, zzd zzdVar, @Nullable AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager audioManagerZza = zzcj.zza(context);
        if (audioDeviceInfo == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                List<AudioDeviceInfo> audioDevicesForAttributes = audioManagerZza.getAudioDevicesForAttributes(zzdVar.zza());
                if (audioDevicesForAttributes.isEmpty()) {
                    audioDeviceInfo = null;
                } else {
                    audioDeviceInfo = audioDevicesForAttributes.get(0);
                }
            } else {
                audioDeviceInfo = null;
            }
        }
        zzgzb zzgzbVarZza = audioDeviceInfo != null ? zzul.zza(audioDeviceInfo) : zzc;
        if (Build.VERSION.SDK_INT >= 33 && (zzfq.zzR(context) || zzfq.zzS(context))) {
            List<AudioProfile> directProfilesForAttributes = audioManagerZza.getDirectProfilesForAttributes(zzdVar.zza());
            HashMap map = new HashMap();
            map.put(2, new HashSet(zzhcr.zzf(12)));
            for (int i2 = 0; i2 < directProfilesForAttributes.size(); i2++) {
                AudioProfile audioProfileD = x7c.d(directProfilesForAttributes.get(i2));
                if (audioProfileD.getEncapsulationType() != 1) {
                    int format = audioProfileD.getFormat();
                    if (zzfq.zzE(format) || zzb.containsKey(Integer.valueOf(format))) {
                        Integer numValueOf = Integer.valueOf(format);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            set.getClass();
                            set.addAll(zzhcr.zzf(audioProfileD.getChannelMasks()));
                        } else {
                            map.put(numValueOf, new HashSet(zzhcr.zzf(audioProfileD.getChannelMasks())));
                        }
                    }
                }
            }
            int i3 = zzgzb.zzd;
            zzgyy zzgyyVar = new zzgyy();
            for (Map.Entry entry : map.entrySet()) {
                zzgyyVar.zzf(new zzqo(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new zzqp(zzgyyVar.zzi(), zzgzbVarZza, list);
        }
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? audioManagerZza.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (zzue.zza(audioDeviceInfo2.getType())) {
                return new zzqp(zzgzb.zzj(zzqo.zza), zzgzbVarZza, list);
            }
        }
        zzgzk zzgzkVar = new zzgzk();
        zzgzkVar.zzf((Object) 2);
        if (Build.VERSION.SDK_INT >= 29 && (zzfq.zzR(context) || zzfq.zzS(context))) {
            int i4 = zzgzb.zzd;
            zzgyy zzgyyVar2 = new zzgyy();
            zzhbp it = zzb.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= zzfq.zzH(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), zzdVar.zza())) {
                    zzgyyVar2.zzf(num);
                }
            }
            zzgyyVar2.zzf((Object) 2);
            zzgzkVar.zzg(zzgyyVar2.zzi());
            return new zzqp(zzh(zzhcr.zze(zzgzkVar.zzh()), 10), zzgzbVarZza, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || zzg()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zzgzkVar.zzg(zze);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new zzqp(zzh(zzhcr.zze(zzgzkVar.zzh()), 10), zzgzbVarZza, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            zzgzkVar.zzg(zzhcr.zzf(intArrayExtra));
        }
        return new zzqp(zzh(zzhcr.zze(zzgzkVar.zzh()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), zzgzbVarZza, list);
    }

    @Nullable
    public static Uri zzc() {
        if (zzg()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    private static boolean zzg() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    private static zzgzb zzh(@Nullable int[] iArr, int i2) {
        int i3 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i4 : iArr) {
            zzgyyVar.zzf(new zzqo(i4, i2));
        }
        return zzgyyVar.zzi();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzqp)) {
            return false;
        }
        zzqp zzqpVar = (zzqp) obj;
        SparseArray sparseArray = this.zzf;
        SparseArray<?> sparseArray2 = zzqpVar.zzf;
        String str = zzfq.zza;
        if (Build.VERSION.SDK_INT < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    if (Objects.equals(sparseArray.valueAt(i2), sparseArray2.get(sparseArray.keyAt(i2)))) {
                        i2++;
                    }
                }
                if (this.zzg != zzqpVar.zzg) {
                }
            }
        } else if (sparseArray.contentEquals(sparseArray2)) {
            if (this.zzg != zzqpVar.zzg && Objects.equals(this.zzh, zzqpVar.zzh) && Objects.equals(this.zzi, zzqpVar.zzi)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iContentHashCode;
        String str = zzfq.zza;
        int i2 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.zzf;
        if (i2 >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iHashCode = 17;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i3)) + ((sparseArray.keyAt(i3) + (iHashCode * 31)) * 31);
            }
            iContentHashCode = iHashCode;
        }
        return Objects.hashCode(this.zzi) + ((Objects.hashCode(this.zzh) + k5c.b(this.zzg, 31, iContentHashCode, 31)) * 31);
    }

    public final String toString() {
        zzgzb zzgzbVar = this.zzi;
        zzgzb zzgzbVar2 = this.zzh;
        String string = this.zzf.toString();
        String strValueOf = String.valueOf(zzgzbVar2);
        String strValueOf2 = String.valueOf(zzgzbVar);
        int i2 = this.zzg;
        int length = String.valueOf(i2).length();
        int length2 = string.length();
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 28 + strValueOf.length() + 26 + strValueOf2.length() + 1);
        v10.r(i2, "AudioCapabilities[maxChannelCount=", ", audioProfiles=", string, sb);
        dv9.x(sb, ", speakerLayoutChannelMasks=", strValueOf, ", spatializerChannelMasks=", strValueOf2);
        sb.append("]");
        return sb.toString();
    }

    public final zzgzb zzd() {
        return this.zzh;
    }

    public final zzgzb zze() {
        return this.zzi;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[PHI: r1
      0x003a: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:11:0x002c, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    @Nullable
    public final Pair zzf(zzv zzvVar, zzd zzdVar) {
        int iZza;
        String str = zzvVar.zzp;
        str.getClass();
        int iZzg = zzas.zzg(str, zzvVar.zzk);
        if (!zzb.containsKey(Integer.valueOf(iZzg))) {
            return null;
        }
        int i2 = 8;
        if (iZzg != 18) {
            if (iZzg != 8) {
                if (iZzg == 30 && !zzfq.zza(this.zzf, 30)) {
                    iZzg = 7;
                }
            } else if (zzfq.zza(this.zzf, 8)) {
                iZzg = 8;
                if (iZzg == 30) {
                    iZzg = 7;
                }
            } else {
                iZzg = 7;
            }
        } else if (zzfq.zza(this.zzf, 18)) {
            iZzg = 18;
            if (iZzg != 8) {
                if (iZzg == 30) {
                    iZzg = 7;
                }
            } else if (zzfq.zza(this.zzf, 8)) {
                iZzg = 8;
                if (iZzg == 30) {
                    iZzg = 7;
                }
            } else {
                iZzg = 7;
            }
        } else {
            iZzg = 6;
        }
        SparseArray sparseArray = this.zzf;
        if (!zzfq.zza(sparseArray, iZzg)) {
            return null;
        }
        zzqo zzqoVar = (zzqo) sparseArray.get(iZzg);
        zzqoVar.getClass();
        int i3 = zzvVar.zzI;
        if (i3 == -1 || iZzg == 18) {
            int i4 = zzvVar.zzK;
            if (i4 == -1) {
                i4 = 48000;
            }
            iZza = zzqoVar.zza(i4, zzdVar);
        } else {
            if (!str.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                if (!zzqoVar.zzb(i3, zzvVar)) {
                    return null;
                }
            } else if (i3 > 10) {
                return null;
            }
            iZza = i3;
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 28) {
            i2 = iZza;
        } else if (iZza != 7) {
            if (iZza == 3 || iZza == 4 || iZza == 5) {
                i2 = 6;
            } else {
                i2 = iZza;
            }
        }
        int i6 = zzal.zza;
        if (i5 <= 26 && "fugu".equals(Build.DEVICE) && i2 == 1) {
            i2 = 2;
        }
        int iZzG = zzvVar.zzJ;
        if (iZzG == -1 || i3 != i2) {
            iZzG = zzfq.zzG(i2);
        }
        if (iZzG != 0) {
            return Pair.create(Integer.valueOf(iZzg), Integer.valueOf(iZzG));
        }
        return null;
    }
}
