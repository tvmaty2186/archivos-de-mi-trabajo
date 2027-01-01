package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbhd {
    private final zzbgt zza;
    private final int zzb;
    private final int zzc;

    public zzbhd(int i2, int i3, int i4) {
        this.zzb = i2;
        i3 = (i3 > 64 || i3 < 0) ? 64 : i3;
        if (i4 <= 0) {
            this.zzc = 1;
        } else {
            this.zzc = i4;
        }
        this.zza = new zzbhb(i3);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    public final String zza(ArrayList arrayList, ArrayList arrayList2) {
        Collections.sort(arrayList2, new zzbhc(this));
        HashSet hashSet = new HashSet();
        loop0: for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            String[] strArrSplit = Normalizer.normalize((CharSequence) arrayList.get(((zzbgs) arrayList2.get(i2)).zze()), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (strArrSplit.length != 0) {
                for (String str : strArrSplit) {
                    if (str.contains("'")) {
                        StringBuilder sb = new StringBuilder(str);
                        int i3 = 1;
                        boolean z = false;
                        while (true) {
                            int i4 = i3 + 2;
                            if (i4 > sb.length()) {
                                break;
                            }
                            if (sb.charAt(i3) == '\'') {
                                if (sb.charAt(i3 - 1) != ' ') {
                                    int i5 = i3 + 1;
                                    if ((sb.charAt(i5) == 's' || sb.charAt(i5) == 'S') && (i4 == sb.length() || sb.charAt(i4) == ' ')) {
                                        sb.insert(i3, ' ');
                                        i3 = i4;
                                    } else {
                                        sb.setCharAt(i3, ' ');
                                    }
                                } else {
                                    sb.setCharAt(i3, ' ');
                                }
                                z = true;
                            }
                            i3++;
                        }
                        String string = z ? sb.toString() : null;
                        if (string != null) {
                            str = string;
                        }
                    }
                    String[] strArrZzb = zzbgx.zzb(str, true);
                    int length = strArrZzb.length;
                    int i6 = this.zzc;
                    if (length >= i6) {
                        int i7 = 0;
                        while (true) {
                            if (i7 >= strArrZzb.length) {
                                break;
                            }
                            String strConcat = "";
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i6) {
                                    break;
                                }
                                int i9 = i7 + i8;
                                if (i9 >= strArrZzb.length) {
                                    break;
                                }
                                if (i8 > 0) {
                                    strConcat = strConcat.concat(" ");
                                }
                                strConcat = strConcat.concat(String.valueOf(strArrZzb[i9]));
                                i8++;
                            }
                            hashSet.add(strConcat);
                            if (hashSet.size() >= this.zzb) {
                                break loop0;
                            }
                            i7++;
                        }
                        if (hashSet.size() >= this.zzb) {
                            break loop0;
                        }
                    }
                }
            }
        }
        zzbgv zzbgvVar = new zzbgv();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                zzbgvVar.zzb.write(this.zza.zza((String) it.next()));
            } catch (IOException e) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error while writing hash to byteStream", e);
            }
        }
        return zzbgvVar.toString();
    }
}
