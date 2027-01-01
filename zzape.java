package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.kd4;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzape {

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final long zzd;
    public final long zze;

    @Nullable
    public final zzapk zzf;
    public final String zzg;

    @Nullable
    public final String zzh;

    @Nullable
    public final zzape zzi;

    @Nullable
    private final String[] zzj;
    private final HashMap zzk;
    private final HashMap zzl;
    private List zzm;

    private zzape(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable zzapk zzapkVar, @Nullable String[] strArr, String str3, @Nullable String str4, @Nullable zzape zzapeVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzh = str4;
        this.zzf = zzapkVar;
        this.zzj = strArr;
        this.zzc = str2 != null;
        this.zzd = j;
        this.zze = j2;
        str3.getClass();
        this.zzg = str3;
        this.zzi = zzapeVar;
        this.zzk = new HashMap();
        this.zzl = new HashMap();
    }

    public static zzape zza(String str) {
        return new zzape(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null, null);
    }

    public static zzape zzb(@Nullable String str, long j, long j2, @Nullable zzapk zzapkVar, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable zzape zzapeVar) {
        return new zzape(str, null, j, j2, zzapkVar, strArr, str2, str3, zzapeVar);
    }

    private final void zzi(TreeSet treeSet, boolean z) {
        String str = this.zza;
        boolean zEquals = "p".equals(str);
        if (z || zEquals || (TtmlNode.TAG_DIV.equals(str) && this.zzh != null)) {
            long j = this.zzd;
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.zze;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.zzm != null) {
            for (int i2 = 0; i2 < this.zzm.size(); i2++) {
                zzape zzapeVar = (zzape) this.zzm.get(i2);
                boolean z2 = true;
                if (!z && !zEquals) {
                    z2 = false;
                }
                zzapeVar.zzi(treeSet, z2);
            }
        }
    }

    private final void zzj(long j, String str, List list) {
        String str2;
        String str3 = this.zzg;
        boolean zEquals = "".equals(str3);
        boolean zZzc = zzc(j);
        if (true != zEquals) {
            str = str3;
        }
        if (zZzc && TtmlNode.TAG_DIV.equals(this.zza) && (str2 = this.zzh) != null) {
            list.add(new Pair(str, str2));
            return;
        }
        for (int i2 = 0; i2 < zzf(); i2++) {
            zze(i2).zzj(j, str, list);
        }
    }

    private final void zzk(long j, boolean z, String str, Map map) {
        HashMap map2 = this.zzk;
        map2.clear();
        HashMap map3 = this.zzl;
        map3.clear();
        String str2 = this.zza;
        if (TtmlNode.TAG_METADATA.equals(str2)) {
            return;
        }
        String str3 = this.zzg;
        String str4 = true != "".equals(str3) ? str3 : str;
        if (this.zzc && z) {
            SpannableStringBuilder spannableStringBuilderZzl = zzl(str4, map);
            String str5 = this.zzb;
            str5.getClass();
            spannableStringBuilderZzl.append((CharSequence) str5);
            return;
        }
        if (TtmlNode.TAG_BR.equals(str2) && z) {
            zzl(str4, map).append('\n');
            return;
        }
        if (zzc(j)) {
            for (Map.Entry entry : map.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequenceZzb = ((zzcx) entry.getValue()).zzb();
                charSequenceZzb.getClass();
                map2.put(str6, Integer.valueOf(charSequenceZzb.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i2 = 0; i2 < zzf(); i2++) {
                zze(i2).zzk(j, z || zEquals, str4, map);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderZzl2 = zzl(str4, map);
                int length = spannableStringBuilderZzl2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (spannableStringBuilderZzl2.charAt(length) == ' ');
                if (length >= 0 && spannableStringBuilderZzl2.charAt(length) != '\n') {
                    spannableStringBuilderZzl2.append('\n');
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequenceZzb2 = ((zzcx) entry2.getValue()).zzb();
                charSequenceZzb2.getClass();
                map3.put(str7, Integer.valueOf(charSequenceZzb2.length()));
            }
        }
    }

    private static SpannableStringBuilder zzl(String str, Map map) {
        if (!map.containsKey(str)) {
            zzcx zzcxVar = new zzcx();
            zzcxVar.zza(new SpannableStringBuilder());
            map.put(str, zzcxVar);
        }
        CharSequence charSequenceZzb = ((zzcx) map.get(str)).zzb();
        charSequenceZzb.getClass();
        return (SpannableStringBuilder) charSequenceZzb;
    }

    private final void zzm(long j, Map map, Map map2, String str, Map map3) {
        zzape zzapeVar;
        zzapk zzapkVarZza;
        int i2;
        boolean z;
        int i3;
        Map map4 = map;
        if (zzc(j)) {
            String str2 = this.zzg;
            String str3 = true != "".equals(str2) ? str2 : str;
            Iterator it = this.zzl.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str4 = (String) entry.getKey();
                HashMap map5 = this.zzk;
                int iIntValue = map5.containsKey(str4) ? ((Integer) map5.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    zzcx zzcxVar = (zzcx) map3.get(str4);
                    zzcxVar.getClass();
                    zzapi zzapiVar = (zzapi) map2.get(str3);
                    zzapiVar.getClass();
                    int i4 = zzapiVar.zzj;
                    zzapk zzapkVarZza2 = zzapj.zza(this.zzf, this.zzj, map4);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) zzcxVar.zzb();
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        zzcxVar.zza(spannableStringBuilder);
                    }
                    if (zzapkVarZza2 != null) {
                        zzape zzapeVar2 = this.zzi;
                        if (zzapkVarZza2.zza() != -1) {
                            spannableStringBuilder.setSpan(new StyleSpan(zzapkVarZza2.zza()), iIntValue, iIntValue2, 33);
                        }
                        if (zzapkVarZza2.zzb()) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (zzapkVarZza2.zzd()) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (zzapkVarZza2.zzl()) {
                            zzde.zza(spannableStringBuilder, new ForegroundColorSpan(zzapkVarZza2.zzj()), iIntValue, iIntValue2, 33);
                        }
                        if (zzapkVarZza2.zzo()) {
                            zzde.zza(spannableStringBuilder, new BackgroundColorSpan(zzapkVarZza2.zzm()), iIntValue, iIntValue2, 33);
                        }
                        if (zzapkVarZza2.zzh() != null) {
                            zzde.zza(spannableStringBuilder, new TypefaceSpan(zzapkVarZza2.zzh()), iIntValue, iIntValue2, 33);
                        }
                        if (zzapkVarZza2.zzE() != null) {
                            zzapd zzapdVarZzE = zzapkVarZza2.zzE();
                            zzapdVarZzE.getClass();
                            int i5 = zzapdVarZzE.zza;
                            if (i5 == -1) {
                                i5 = (i4 == 2 || i4 == 1) ? 3 : 1;
                                i3 = 1;
                            } else {
                                i3 = zzapdVarZzE.zzb;
                            }
                            int i6 = zzapdVarZzE.zzc;
                            if (i6 == -2) {
                                i6 = 1;
                            }
                            zzde.zza(spannableStringBuilder, new zzdf(i5, i3, i6), iIntValue, iIntValue2, 33);
                        }
                        int iZzv = zzapkVarZza2.zzv();
                        if (iZzv == 2) {
                            while (true) {
                                if (zzapeVar2 == null) {
                                    zzapeVar2 = null;
                                    break;
                                }
                                zzapk zzapkVarZza3 = zzapj.zza(zzapeVar2.zzf, zzapeVar2.zzj, map4);
                                if (zzapkVarZza3 != null && zzapkVarZza3.zzv() == 1) {
                                    break;
                                } else {
                                    zzapeVar2 = zzapeVar2.zzi;
                                }
                            }
                            if (zzapeVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(zzapeVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        zzapeVar = null;
                                        break;
                                    }
                                    zzape zzapeVar3 = (zzape) arrayDeque.pop();
                                    zzapk zzapkVarZza4 = zzapj.zza(zzapeVar3.zzf, zzapeVar3.zzj, map4);
                                    if (zzapkVarZza4 != null && zzapkVarZza4.zzv() == 3) {
                                        zzapeVar = zzapeVar3;
                                        break;
                                    }
                                    for (int iZzf = zzapeVar3.zzf() - 1; iZzf >= 0; iZzf--) {
                                        arrayDeque.push(zzapeVar3.zze(iZzf));
                                    }
                                }
                                if (zzapeVar != null) {
                                    if (zzapeVar.zzf() != 1 || zzapeVar.zze(0).zzb == null) {
                                        zzeh.zzb("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = zzapeVar.zze(0).zzb;
                                        String str6 = zzfq.zza;
                                        zzapk zzapkVarZza5 = zzapj.zza(zzapeVar.zzf, zzapeVar.zzj, map4);
                                        int iZzx = zzapkVarZza5 != null ? zzapkVarZza5.zzx() : -1;
                                        if (iZzx == -1 && (zzapkVarZza = zzapj.zza(zzapeVar2.zzf, zzapeVar2.zzj, map4)) != null) {
                                            iZzx = zzapkVarZza.zzx();
                                        }
                                        spannableStringBuilder.setSpan(new zzdd(str5, iZzx), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                        } else if (iZzv == 3 || iZzv == 4) {
                            spannableStringBuilder.setSpan(new zzapc(), iIntValue, iIntValue2, 33);
                        }
                        if (zzapkVarZza2.zzC()) {
                            i2 = 33;
                            zzde.zza(spannableStringBuilder, new zzdc(), iIntValue, iIntValue2, 33);
                        } else {
                            i2 = 33;
                        }
                        int iZzI = zzapkVarZza2.zzI();
                        if (iZzI != 1) {
                            if (iZzI == 2) {
                                zzde.zza(spannableStringBuilder, new RelativeSizeSpan(zzapkVarZza2.zzJ()), iIntValue, iIntValue2, i2);
                            } else if (iZzI == 3) {
                                zzde.zzb(spannableStringBuilder, zzapkVarZza2.zzJ() / 100.0f, iIntValue, iIntValue2, i2);
                            }
                            z = true;
                        } else {
                            z = true;
                            zzde.zza(spannableStringBuilder, new AbsoluteSizeSpan((int) zzapkVarZza2.zzJ(), true), iIntValue, iIntValue2, i2);
                        }
                        if ("p".equals(this.zza)) {
                            if (zzapkVarZza2.zzq() != Float.MAX_VALUE) {
                                zzcxVar.zzp((zzapkVarZza2.zzq() * (-90.0f)) / 100.0f);
                            }
                            if (zzapkVarZza2.zzy() != null) {
                                zzcxVar.zzd(zzapkVarZza2.zzy());
                            }
                            if (zzapkVarZza2.zzA() != null) {
                                zzcxVar.zze(zzapkVarZza2.zzA());
                            }
                        }
                        it = it;
                    }
                }
            }
            int i7 = 0;
            while (i7 < zzf()) {
                zze(i7).zzm(j, map4, map2, str3, map3);
                i7++;
                map4 = map;
            }
        }
    }

    public final boolean zzc(long j) {
        long j2 = this.zzd;
        if (j2 == C.TIME_UNSET) {
            if (this.zze == C.TIME_UNSET) {
                return true;
            }
            j2 = -9223372036854775807L;
        }
        if (j2 <= j && this.zze == C.TIME_UNSET) {
            return true;
        }
        if (j2 != C.TIME_UNSET || j >= this.zze) {
            return j2 <= j && j < this.zze;
        }
        return true;
    }

    public final void zzd(zzape zzapeVar) {
        if (this.zzm == null) {
            this.zzm = new ArrayList();
        }
        this.zzm.add(zzapeVar);
    }

    public final zzape zze(int i2) {
        List list = this.zzm;
        if (list != null) {
            return (zzape) list.get(i2);
        }
        kd4.l();
        return null;
    }

    public final int zzf() {
        List list = this.zzm;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final long[] zzg() {
        TreeSet treeSet = new TreeSet();
        int i2 = 0;
        zzi(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = ((Long) it.next()).longValue();
            i2++;
        }
        return jArr;
    }

    public final List zzh(long j, Map map, Map map2, Map map3) {
        ArrayList arrayList = new ArrayList();
        String str = this.zzg;
        zzj(j, str, arrayList);
        TreeMap treeMap = new TreeMap();
        zzk(j, false, str, treeMap);
        zzm(j, map, map2, str, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Pair pair = (Pair) arrayList.get(i2);
            String str2 = (String) map3.get(pair.second);
            if (str2 != null) {
                byte[] bArrDecode = Base64.decode(str2, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                zzapi zzapiVar = (zzapi) map2.get(pair.first);
                zzapiVar.getClass();
                zzcx zzcxVar = new zzcx();
                zzcxVar.zzc(bitmapDecodeByteArray);
                zzcxVar.zzi(zzapiVar.zzb);
                zzcxVar.zzj(0);
                zzcxVar.zzf(zzapiVar.zzc, 0);
                zzcxVar.zzg(zzapiVar.zze);
                zzcxVar.zzm(zzapiVar.zzf);
                zzcxVar.zzn(zzapiVar.zzg);
                zzcxVar.zzo(zzapiVar.zzj);
                arrayList2.add(zzcxVar.zzr());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            zzapi zzapiVar2 = (zzapi) map2.get(entry.getKey());
            zzapiVar2.getClass();
            zzcx zzcxVar2 = (zzcx) entry.getValue();
            CharSequence charSequenceZzb = zzcxVar2.zzb();
            charSequenceZzb.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequenceZzb;
            for (zzapc zzapcVar : (zzapc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zzapc.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(zzapcVar), spannableStringBuilder.getSpanEnd(zzapcVar), (CharSequence) "");
            }
            int i3 = 0;
            while (i3 < spannableStringBuilder.length()) {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i3) == ' ') {
                    int i5 = i4;
                    while (i5 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i5) == ' ') {
                        i5++;
                    }
                    int i6 = i5 - i4;
                    if (i6 > 0) {
                        spannableStringBuilder.delete(i3, i6 + i3);
                    }
                }
                i3 = i4;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i7 = 0;
            while (i7 < spannableStringBuilder.length() - 1) {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i7) == '\n' && spannableStringBuilder.charAt(i8) == ' ') {
                    spannableStringBuilder.delete(i8, i7 + 2);
                }
                i7 = i8;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i9 = 0;
            while (i9 < spannableStringBuilder.length() - 1) {
                int i10 = i9 + 1;
                if (spannableStringBuilder.charAt(i9) == ' ' && spannableStringBuilder.charAt(i10) == '\n') {
                    spannableStringBuilder.delete(i9, i10);
                }
                i9 = i10;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            zzcxVar2.zzf(zzapiVar2.zzc, zzapiVar2.zzd);
            zzcxVar2.zzg(zzapiVar2.zze);
            zzcxVar2.zzi(zzapiVar2.zzb);
            zzcxVar2.zzm(zzapiVar2.zzf);
            zzcxVar2.zzl(zzapiVar2.zzi, zzapiVar2.zzh);
            zzcxVar2.zzo(zzapiVar2.zzj);
            arrayList2.add(zzcxVar2.zzr());
        }
        return arrayList2;
    }
}
