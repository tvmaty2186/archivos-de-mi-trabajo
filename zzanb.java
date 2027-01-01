package com.google.android.gms.internal.ads;

import com.facebook.g0;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzanb {
    private static final zzgwo zza = zzgwo.zza(zzgvn.zzd(':'));
    private static final zzgwo zzb = zzgwo.zza(zzgvn.zzd('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    public final void zza() {
        this.zzc.clear();
        this.zzd = 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int zzb(zzagp zzagpVar, zzaho zzahoVar, List list) throws IOException {
        char c;
        int i2;
        ArrayList arrayList;
        List listZzg;
        int i3;
        List listZzg2;
        int i4 = this.zzd;
        if (i4 == 0) {
            long jZzo = zzagpVar.zzo();
            zzahoVar.zza = (jZzo == -1 || jZzo < 8) ? 0L : jZzo - 8;
            this.zzd = 1;
            return 1;
        }
        int i5 = 8;
        if (i4 != 1) {
            short s = 2192;
            short s2 = 2819;
            short s3 = 2816;
            short s4 = 2820;
            short s5 = 2817;
            if (i4 != 2) {
                long jZzn = zzagpVar.zzn();
                int iZzo = (int) ((zzagpVar.zzo() - zzagpVar.zzn()) - ((long) this.zze));
                zzey zzeyVar = new zzey(iZzo);
                zzagpVar.zzc(zzeyVar.zzi(), 0, iZzo);
                int i6 = 0;
                while (true) {
                    List list2 = this.zzc;
                    if (i6 >= list2.size()) {
                        zzahoVar.zza = 0L;
                        break;
                    }
                    zzana zzanaVar = (zzana) list2.get(i6);
                    zzeyVar.zzh((int) (zzanaVar.zza - jZzn));
                    zzeyVar.zzk(4);
                    int iZzC = zzeyVar.zzC();
                    Charset charset = StandardCharsets.UTF_8;
                    String strZzK = zzeyVar.zzK(iZzC, charset);
                    switch (strZzK.hashCode()) {
                        case -1711564334:
                            if (!strZzK.equals("SlowMotion_Data")) {
                                throw zzat.zzb("Invalid SEF name", null);
                            }
                            c = 2192;
                            i2 = zzanaVar.zzb - (iZzC + 8);
                            if (c == 2192) {
                                arrayList = new ArrayList();
                                listZzg = zzb.zzg(zzeyVar.zzK(i2, charset));
                                for (i3 = 0; i3 < listZzg.size(); i3++) {
                                    listZzg2 = zza.zzg((CharSequence) listZzg.get(i3));
                                    if (listZzg2.size() != 3) {
                                        throw zzat.zzb(null, null);
                                    }
                                    try {
                                        arrayList.add(new zzakn(Long.parseLong((String) listZzg2.get(0)), Long.parseLong((String) listZzg2.get(1)), 1 << (Integer.parseInt((String) listZzg2.get(2)) - 1)));
                                    } catch (NumberFormatException e) {
                                        throw zzat.zzb(null, e);
                                    }
                                }
                                list.add(new zzako(arrayList));
                            } else if (c == 2816 && c != 2817 && c != 2819 && c != 2820) {
                                g0.e();
                                return 0;
                            }
                            i6++;
                            break;
                            break;
                        case -1332107749:
                            if (!strZzK.equals("Super_SlowMotion_Edit_Data")) {
                                throw zzat.zzb("Invalid SEF name", null);
                            }
                            c = 2819;
                            i2 = zzanaVar.zzb - (iZzC + 8);
                            if (c == 2192) {
                                arrayList = new ArrayList();
                                listZzg = zzb.zzg(zzeyVar.zzK(i2, charset));
                                while (i3 < listZzg.size()) {
                                    listZzg2 = zza.zzg((CharSequence) listZzg.get(i3));
                                    if (listZzg2.size() != 3) {
                                        throw zzat.zzb(null, null);
                                    }
                                    arrayList.add(new zzakn(Long.parseLong((String) listZzg2.get(0)), Long.parseLong((String) listZzg2.get(1)), 1 << (Integer.parseInt((String) listZzg2.get(2)) - 1)));
                                }
                                list.add(new zzako(arrayList));
                            } else if (c == 2816) {
                            }
                            i6++;
                            break;
                            break;
                        case -1251387154:
                            if (!strZzK.equals("Super_SlowMotion_Data")) {
                                throw zzat.zzb("Invalid SEF name", null);
                            }
                            c = 2816;
                            i2 = zzanaVar.zzb - (iZzC + 8);
                            if (c == 2192) {
                                arrayList = new ArrayList();
                                listZzg = zzb.zzg(zzeyVar.zzK(i2, charset));
                                while (i3 < listZzg.size()) {
                                    listZzg2 = zza.zzg((CharSequence) listZzg.get(i3));
                                    if (listZzg2.size() != 3) {
                                        throw zzat.zzb(null, null);
                                    }
                                    arrayList.add(new zzakn(Long.parseLong((String) listZzg2.get(0)), Long.parseLong((String) listZzg2.get(1)), 1 << (Integer.parseInt((String) listZzg2.get(2)) - 1)));
                                }
                                list.add(new zzako(arrayList));
                            } else if (c == 2816) {
                            }
                            i6++;
                            break;
                            break;
                        case -830665521:
                            if (!strZzK.equals("Super_SlowMotion_Deflickering_On")) {
                                throw zzat.zzb("Invalid SEF name", null);
                            }
                            c = 2820;
                            i2 = zzanaVar.zzb - (iZzC + 8);
                            if (c == 2192) {
                                arrayList = new ArrayList();
                                listZzg = zzb.zzg(zzeyVar.zzK(i2, charset));
                                while (i3 < listZzg.size()) {
                                    listZzg2 = zza.zzg((CharSequence) listZzg.get(i3));
                                    if (listZzg2.size() != 3) {
                                        throw zzat.zzb(null, null);
                                    }
                                    arrayList.add(new zzakn(Long.parseLong((String) listZzg2.get(0)), Long.parseLong((String) listZzg2.get(1)), 1 << (Integer.parseInt((String) listZzg2.get(2)) - 1)));
                                }
                                list.add(new zzako(arrayList));
                            } else if (c == 2816) {
                            }
                            i6++;
                            break;
                            break;
                        case 1760745220:
                            if (!strZzK.equals("Super_SlowMotion_BGM")) {
                                throw zzat.zzb("Invalid SEF name", null);
                            }
                            c = 2817;
                            i2 = zzanaVar.zzb - (iZzC + 8);
                            if (c == 2192) {
                                arrayList = new ArrayList();
                                listZzg = zzb.zzg(zzeyVar.zzK(i2, charset));
                                while (i3 < listZzg.size()) {
                                    listZzg2 = zza.zzg((CharSequence) listZzg.get(i3));
                                    if (listZzg2.size() != 3) {
                                        throw zzat.zzb(null, null);
                                    }
                                    arrayList.add(new zzakn(Long.parseLong((String) listZzg2.get(0)), Long.parseLong((String) listZzg2.get(1)), 1 << (Integer.parseInt((String) listZzg2.get(2)) - 1)));
                                }
                                list.add(new zzako(arrayList));
                            } else if (c == 2816) {
                            }
                            i6++;
                            break;
                            break;
                        default:
                            throw zzat.zzb("Invalid SEF name", null);
                    }
                }
            } else {
                long jZzo2 = zzagpVar.zzo();
                int i7 = this.zze - 20;
                zzey zzeyVar2 = new zzey(i7);
                zzagpVar.zzc(zzeyVar2.zzi(), 0, i7);
                int i8 = 0;
                while (i8 < i7 / 12) {
                    zzeyVar2.zzk(2);
                    short sZzw = zzeyVar2.zzw();
                    if (sZzw == s || sZzw == s3 || sZzw == s5 || sZzw == s2 || sZzw == s4) {
                        this.zzc.add(new zzana(sZzw, (jZzo2 - ((long) this.zze)) - ((long) zzeyVar2.zzC()), zzeyVar2.zzC()));
                    } else {
                        zzeyVar2.zzk(i5);
                    }
                    i8++;
                    i5 = 8;
                    s = 2192;
                    s2 = 2819;
                    s3 = 2816;
                    s4 = 2820;
                    s5 = 2817;
                }
                List list3 = this.zzc;
                if (list3.isEmpty()) {
                    zzahoVar.zza = 0L;
                } else {
                    this.zzd = 3;
                    zzahoVar.zza = ((zzana) list3.get(0)).zza;
                }
            }
        } else {
            zzey zzeyVar3 = new zzey(8);
            zzagpVar.zzc(zzeyVar3.zzi(), 0, 8);
            this.zze = zzeyVar3.zzC() + 8;
            if (zzeyVar3.zzB() != 1397048916) {
                zzahoVar.zza = 0L;
            } else {
                zzahoVar.zza = zzagpVar.zzn() - ((long) (this.zze - 12));
                this.zzd = 2;
            }
        }
        return 1;
    }
}
