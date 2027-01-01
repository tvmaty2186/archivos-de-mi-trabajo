package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import defpackage.k5c;
import defpackage.mhc;
import defpackage.x7c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzul {
    private static final zzgzb zza = zzgzb.zzj(12);

    /* JADX WARN: Code duplicated, block: B:117:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x0190 A[RETURN] */
    public static zzgzb zza(AudioDeviceInfo audioDeviceInfo) {
        int type;
        zzgzb zzgzbVarZzb;
        zzgzb zzgzbVarZzi;
        int speakerLayoutChannelMask;
        if (!zzue.zza(audioDeviceInfo.getType())) {
            if (audioDeviceInfo.getType() == 1) {
                return zzgzb.zzj(4);
            }
            if (audioDeviceInfo.getType() == 2) {
                if (Build.VERSION.SDK_INT >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return zzgzb.zzj(Integer.valueOf(speakerLayoutChannelMask));
                }
                zzeh.zzc("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return zza;
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31 && audioDeviceInfo.getType() == 10) {
                zzgzb zzgzbVarZzb2 = zzb(audioDeviceInfo);
                if (!zzgzbVarZzb2.isEmpty()) {
                    return zzgzbVarZzb2;
                }
                zzgzb zzgzbVarZza = zzqy.zza(audioDeviceInfo.getAudioDescriptors());
                if (!zzgzbVarZza.isEmpty()) {
                    return zzgzbVarZza;
                }
            } else if (i2 >= 31) {
                int type2 = audioDeviceInfo.getType();
                if (i2 >= 31 && type2 == 29) {
                    zzgzb zzgzbVarZzb3 = zzb(audioDeviceInfo);
                    if (!zzgzbVarZzb3.isEmpty()) {
                        return zzgzbVarZzb3;
                    }
                    List<AudioDescriptor> audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                    if (i2 >= 34) {
                        if (i2 < 34 || audioDescriptors == null) {
                            zzgzbVarZzi = zzgzb.zzi();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Iterator<AudioDescriptor> it = audioDescriptors.iterator();
                            while (it.hasNext()) {
                                AudioDescriptor audioDescriptorB = mhc.b(it.next());
                                if (audioDescriptorB.getStandard() == 2) {
                                    byte[] descriptor = audioDescriptorB.getDescriptor();
                                    int length = descriptor.length;
                                    if (length != 3) {
                                        k5c.v(new StringBuilder(String.valueOf(length).length() + 21), "Invalid SADB length: ", length, "AudioDescriptorUtil");
                                    } else {
                                        int i3 = 0;
                                        if (Build.VERSION.SDK_INT >= 34) {
                                            byte b = descriptor[0];
                                            i3 = 1 == (b & 1) ? 12 : 0;
                                            if ((b & 2) != 0) {
                                                i3 |= 32;
                                            }
                                            if ((b & 4) != 0) {
                                                i3 |= 16;
                                            }
                                            if ((b & 8) != 0) {
                                                i3 |= 192;
                                            }
                                            if ((b & 16) != 0) {
                                                i3 |= 1024;
                                            }
                                            if ((b & 32) != 0) {
                                                i3 |= 768;
                                            }
                                            if ((b & 128) != 0) {
                                                i3 |= 201326592;
                                            }
                                            byte b2 = descriptor[1];
                                            if ((b2 & 1) != 0) {
                                                i3 |= 81920;
                                            }
                                            if ((b2 & 2) != 0) {
                                                i3 |= 8192;
                                            }
                                            if ((b2 & 4) != 0) {
                                                i3 |= 32768;
                                            }
                                            if ((b2 & 8) != 0) {
                                                i3 |= 6144;
                                            }
                                            if ((b2 & 16) != 0) {
                                                i3 |= 33554432;
                                            }
                                            if ((b2 & 32) != 0) {
                                                i3 |= 262144;
                                            }
                                            if ((b2 & 64) != 0) {
                                                i3 |= 6144;
                                            }
                                            if ((b2 & 128) != 0) {
                                                i3 |= 3145728;
                                            }
                                            byte b3 = descriptor[2];
                                            if ((b3 & 1) != 0) {
                                                i3 |= 655360;
                                            }
                                            if ((b3 & 2) != 0) {
                                                i3 = 8388608 | i3;
                                            }
                                            if ((b3 & 4) != 0) {
                                                i3 |= 20971520;
                                            }
                                        }
                                        arrayList.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                            arrayList.sort(zzqw.zza);
                            zzgzbVarZzi = zzgzb.zzp(arrayList);
                        }
                        if (!zzgzbVarZzi.isEmpty()) {
                            return zzgzbVarZzi;
                        }
                    }
                    zzgzb zzgzbVarZza2 = zzqy.zza(audioDescriptors);
                    if (!zzgzbVarZza2.isEmpty()) {
                        return zzgzbVarZza2;
                    }
                } else if (i2 >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i2 >= 31 && type == 22))) {
                    zzgzbVarZzb = zzb(audioDeviceInfo);
                    if (!zzgzbVarZzb.isEmpty()) {
                        return zzgzbVarZzb;
                    }
                }
            } else if (i2 >= 31) {
                zzgzbVarZzb = zzb(audioDeviceInfo);
                if (!zzgzbVarZzb.isEmpty()) {
                    return zzgzbVarZzb;
                }
            }
        }
        return zza;
    }

    private static zzgzb zzb(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(zzuk.zza).reversed());
        Iterator<AudioProfile> it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileD = x7c.d(it.next());
            if (audioProfileD.getEncapsulationType() != 1 && zzfq.zzE(audioProfileD.getFormat())) {
                for (int i2 : audioProfileD.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i2));
                }
            }
        }
        return zzgzb.zzp(treeSet);
    }
}
