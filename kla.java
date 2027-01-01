package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kla {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final pla f;
    public final String[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3507i;
    public final kla j;
    public final HashMap k;
    public final HashMap l;
    public ArrayList m;

    public kla(String str, String str2, long j, long j2, pla plaVar, String[] strArr, String str3, String str4, kla klaVar) {
        this.a = str;
        this.b = str2;
        this.f3507i = str4;
        this.f = plaVar;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        str3.getClass();
        this.f3506h = str3;
        this.j = klaVar;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static kla a(String str) {
        return new kla(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            zw1 zw1Var = new zw1();
            zw1Var.a = new SpannableStringBuilder();
            treeMap.put(str, zw1Var);
        }
        CharSequence charSequence = ((zw1) treeMap.get(str)).a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final kla b(int i2) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (kla) arrayList.get(i2);
        }
        kd4.l();
        return null;
    }

    public final int c() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z) {
        String str = this.a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(str);
        if (z || zEquals || (zEquals2 && this.f3507i != null)) {
            long j = this.d;
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            ((kla) this.m.get(i2)).d(treeSet, z || zEquals);
        }
    }

    public final boolean f(long j) {
        long j2 = this.d;
        long j3 = this.e;
        if (j2 == C.TIME_UNSET && j3 == C.TIME_UNSET) {
            return true;
        }
        if (j2 <= j && j3 == C.TIME_UNSET) {
            return true;
        }
        if (j2 != C.TIME_UNSET || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f3506h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && TtmlNode.TAG_DIV.equals(this.a) && (str2 = this.f3507i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i2 = 0; i2 < c(); i2++) {
            b(i2).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    public final void h(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        int i2;
        kla klaVar;
        pla plaVarI;
        int i3;
        int i4;
        int i5;
        int i6;
        Map map3 = map;
        if (f(j)) {
            String str2 = this.f3506h;
            String str3 = "".equals(str2) ? str : str2;
            for (Map.Entry entry : this.l.entrySet()) {
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    zw1 zw1Var = (zw1) treeMap.get(str4);
                    zw1Var.getClass();
                    nla nlaVar = (nla) map2.get(str3);
                    nlaVar.getClass();
                    int i7 = nlaVar.j;
                    pla plaVarI2 = yzb.I(this.f, this.g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) zw1Var.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        zw1Var.a = spannableStringBuilder;
                    }
                    if (plaVarI2 != null) {
                        int i8 = plaVarI2.f3891h;
                        int i9 = 1;
                        if (((i8 == -1 && plaVarI2.f3892i == -1) ? -1 : (i8 == 1 ? (char) 1 : (char) 0) | (plaVarI2.f3892i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i10 = plaVarI2.f3891h;
                            if (i10 != -1) {
                                if (i10 == i9) {
                                    i4 = i9;
                                } else {
                                    i4 = 0;
                                }
                                if (plaVarI2.f3892i == i9) {
                                    i5 = 2;
                                } else {
                                    i5 = 0;
                                }
                                i6 = i4 | i5;
                            } else if (plaVarI2.f3892i == -1) {
                                i6 = -1;
                                i9 = 1;
                            } else {
                                i9 = 1;
                                if (i10 == i9) {
                                    i4 = i9;
                                } else {
                                    i4 = 0;
                                }
                                if (plaVarI2.f3892i == i9) {
                                    i5 = 2;
                                } else {
                                    i5 = 0;
                                }
                                i6 = i4 | i5;
                            }
                            StyleSpan styleSpan = new StyleSpan(i6);
                            i2 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i2 = 33;
                        }
                        if (plaVarI2.f == i9) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (plaVarI2.g == i9) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (plaVarI2.c) {
                            if (!plaVarI2.c) {
                                j2b.h("Font color has not been defined.");
                                return;
                            }
                            d94.c(spannableStringBuilder, new ForegroundColorSpan(plaVarI2.b), iIntValue, iIntValue2);
                        }
                        if (plaVarI2.e) {
                            if (!plaVarI2.e) {
                                j2b.h("Background color has not been defined.");
                                return;
                            }
                            d94.c(spannableStringBuilder, new BackgroundColorSpan(plaVarI2.d), iIntValue, iIntValue2);
                        }
                        if (plaVarI2.a != null) {
                            d94.c(spannableStringBuilder, new TypefaceSpan(plaVarI2.a), iIntValue, iIntValue2);
                        }
                        s9a s9aVar = plaVarI2.r;
                        if (s9aVar != null) {
                            int i11 = s9aVar.a;
                            if (i11 == -1) {
                                i11 = (i7 == 2 || i7 == 1) ? 3 : 1;
                                i3 = 1;
                            } else {
                                i3 = s9aVar.b;
                            }
                            int i12 = s9aVar.c;
                            if (i12 == -2) {
                                i12 = 1;
                            }
                            d94.c(spannableStringBuilder, new u9a(i11, i3, i12), iIntValue, iIntValue2);
                        }
                        int i13 = plaVarI2.m;
                        if (i13 == 2) {
                            kla klaVar2 = this.j;
                            while (true) {
                                if (klaVar2 == null) {
                                    klaVar2 = null;
                                    break;
                                }
                                pla plaVarI3 = yzb.I(klaVar2.f, klaVar2.g, map3);
                                if (plaVarI3 != null && plaVarI3.m == 1) {
                                    break;
                                } else {
                                    klaVar2 = klaVar2.j;
                                }
                            }
                            if (klaVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(klaVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        klaVar = null;
                                        break;
                                    }
                                    kla klaVar3 = (kla) arrayDeque.pop();
                                    pla plaVarI4 = yzb.I(klaVar3.f, klaVar3.g, map3);
                                    if (plaVarI4 != null && plaVarI4.m == 3) {
                                        klaVar = klaVar3;
                                        break;
                                    }
                                    for (int iC = klaVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(klaVar3.b(iC));
                                    }
                                }
                                if (klaVar != null) {
                                    if (klaVar.c() != 1 || klaVar.b(0).b == null) {
                                        hw6.h0("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = klaVar.b(0).b;
                                        int i14 = iya.a;
                                        pla plaVarI5 = yzb.I(klaVar.f, klaVar.g, map3);
                                        int i15 = plaVarI5 != null ? plaVarI5.n : -1;
                                        if (i15 == -1 && (plaVarI = yzb.I(klaVar2.f, klaVar2.g, map3)) != null) {
                                            i15 = plaVarI.n;
                                        }
                                        spannableStringBuilder.setSpan(new c29(str5, i15), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                        } else if (i13 == 3 || i13 == 4) {
                            spannableStringBuilder.setSpan(new re2(), iIntValue, iIntValue2, 33);
                        }
                        if (plaVarI2.q == 1) {
                            d94.c(spannableStringBuilder, new yk4(), iIntValue, iIntValue2);
                        }
                        int i16 = plaVarI2.j;
                        if (i16 == 1) {
                            d94.c(spannableStringBuilder, new AbsoluteSizeSpan((int) plaVarI2.k, true), iIntValue, iIntValue2);
                        } else if (i16 == 2) {
                            d94.c(spannableStringBuilder, new RelativeSizeSpan(plaVarI2.k), iIntValue, iIntValue2);
                        } else if (i16 == 3) {
                            d94.c(spannableStringBuilder, new RelativeSizeSpan(plaVarI2.k / 100.0f), iIntValue, iIntValue2);
                        }
                        if ("p".equals(this.a)) {
                            float f = plaVarI2.s;
                            if (f != Float.MAX_VALUE) {
                                zw1Var.q = (f * (-90.0f)) / 100.0f;
                            }
                            Layout.Alignment alignment = plaVarI2.o;
                            if (alignment != null) {
                                zw1Var.c = alignment;
                            }
                            Layout.Alignment alignment2 = plaVarI2.p;
                            if (alignment2 != null) {
                                zw1Var.d = alignment2;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            int i17 = 0;
            while (i17 < c()) {
                b(i17).h(j, map3, map2, str3, treeMap);
                i17++;
                map3 = map;
            }
        }
    }

    public final void i(long j, boolean z, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.l;
        map2.clear();
        String str2 = this.a;
        if (TtmlNode.TAG_METADATA.equals(str2)) {
            return;
        }
        String str3 = this.f3506h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.c && z) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if (TtmlNode.TAG_BR.equals(str2) && z) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((zw1) entry.getValue()).a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i2 = 0; i2 < c(); i2++) {
                b(i2).i(j, z || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((zw1) entry2.getValue()).a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
