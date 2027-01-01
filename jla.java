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
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jla {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final ola f;
    public final String[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3409i;
    public final jla j;
    public final HashMap k;
    public final HashMap l;
    public ArrayList m;

    public jla(String str, String str2, long j, long j2, ola olaVar, String[] strArr, String str3, String str4, jla jlaVar) {
        this.a = str;
        this.b = str2;
        this.f3409i = str4;
        this.f = olaVar;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        str3.getClass();
        this.f3408h = str3;
        this.j = jlaVar;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static jla a(String str) {
        return new jla(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            yw1 yw1Var = new yw1();
            yw1Var.a = new SpannableStringBuilder();
            treeMap.put(str, yw1Var);
        }
        CharSequence charSequence = ((yw1) treeMap.get(str)).a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final jla b(int i2) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (jla) arrayList.get(i2);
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
        if (z || zEquals || (zEquals2 && this.f3409i != null)) {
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
            ((jla) this.m.get(i2)).d(treeSet, z || zEquals);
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
        String str3 = this.f3408h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && TtmlNode.TAG_DIV.equals(this.a) && (str2 = this.f3409i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i2 = 0; i2 < c(); i2++) {
            b(i2).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0207  */
    /* JADX WARN: Code duplicated, block: B:146:0x0215  */
    /* JADX WARN: Code duplicated, block: B:148:0x0218  */
    /* JADX WARN: Code duplicated, block: B:150:0x021b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0221  */
    /* JADX WARN: Code duplicated, block: B:153:0x0234  */
    /* JADX WARN: Code duplicated, block: B:165:0x0266  */
    /* JADX WARN: Code duplicated, block: B:168:0x027e  */
    /* JADX WARN: Code duplicated, block: B:169:0x028d  */
    /* JADX WARN: Code duplicated, block: B:172:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:177:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    public final void h(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator it;
        int i2;
        jla jlaVar;
        int i3;
        ola olaVarM;
        int i4;
        float f;
        float f2;
        float f3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        float sizeChange;
        int i5;
        RelativeSizeSpan relativeSizeSpan;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Map map3 = map;
        if (f(j)) {
            String str2 = this.f3408h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    yw1 yw1Var = (yw1) treeMap.get(str4);
                    yw1Var.getClass();
                    mla mlaVar = (mla) map2.get(str3);
                    mlaVar.getClass();
                    int i11 = mlaVar.j;
                    ola olaVarM2 = bxb.M(this.f, this.g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) yw1Var.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        yw1Var.a = spannableStringBuilder;
                    }
                    if (olaVarM2 != null) {
                        int i12 = olaVarM2.f3819h;
                        int i13 = 1;
                        if (((i12 == -1 && olaVarM2.f3820i == -1) ? -1 : (i12 == 1 ? (char) 1 : (char) 0) | (olaVarM2.f3820i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i14 = olaVarM2.f3819h;
                            if (i14 != -1) {
                                if (i14 == i13) {
                                    i8 = i13;
                                } else {
                                    i8 = 0;
                                }
                                if (olaVarM2.f3820i == i13) {
                                    i9 = 2;
                                } else {
                                    i9 = 0;
                                }
                                i10 = i8 | i9;
                            } else if (olaVarM2.f3820i == -1) {
                                i10 = -1;
                                i13 = 1;
                            } else {
                                i13 = 1;
                                if (i14 == i13) {
                                    i8 = i13;
                                } else {
                                    i8 = 0;
                                }
                                if (olaVarM2.f3820i == i13) {
                                    i9 = 2;
                                } else {
                                    i9 = 0;
                                }
                                i10 = i8 | i9;
                            }
                            StyleSpan styleSpan = new StyleSpan(i10);
                            i2 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i2 = 33;
                        }
                        if (olaVarM2.f == i13) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (olaVarM2.g == i13) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (olaVarM2.c) {
                            if (!olaVarM2.c) {
                                j2b.h("Font color has not been defined.");
                                return;
                            }
                            c94.a(spannableStringBuilder, new ForegroundColorSpan(olaVarM2.b), iIntValue, iIntValue2);
                        }
                        if (olaVarM2.e) {
                            if (!olaVarM2.e) {
                                j2b.h("Background color has not been defined.");
                                return;
                            }
                            c94.a(spannableStringBuilder, new BackgroundColorSpan(olaVarM2.d), iIntValue, iIntValue2);
                        }
                        if (olaVarM2.a != null) {
                            c94.a(spannableStringBuilder, new TypefaceSpan(olaVarM2.a), iIntValue, iIntValue2);
                        }
                        r9a r9aVar = olaVarM2.r;
                        if (r9aVar != null) {
                            int i15 = r9aVar.a;
                            if (i15 == -1) {
                                i15 = (i11 == 2 || i11 == 1) ? 3 : 1;
                                i7 = 1;
                            } else {
                                i7 = r9aVar.b;
                            }
                            int i16 = r9aVar.c;
                            if (i16 == -2) {
                                i16 = 1;
                            }
                            c94.a(spannableStringBuilder, new t9a(i15, i7, i16), iIntValue, iIntValue2);
                        }
                        int i17 = olaVarM2.m;
                        if (i17 == 2) {
                            jla jlaVar2 = this.j;
                            while (true) {
                                if (jlaVar2 == null) {
                                    jlaVar2 = null;
                                    break;
                                }
                                ola olaVarM3 = bxb.M(jlaVar2.f, jlaVar2.g, map3);
                                if (olaVarM3 != null && olaVarM3.m == 1) {
                                    break;
                                } else {
                                    jlaVar2 = jlaVar2.j;
                                }
                            }
                            if (jlaVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(jlaVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        jlaVar = null;
                                        break;
                                    }
                                    jla jlaVar3 = (jla) arrayDeque.pop();
                                    ola olaVarM4 = bxb.M(jlaVar3.f, jlaVar3.g, map3);
                                    if (olaVarM4 != null && olaVarM4.m == 3) {
                                        jlaVar = jlaVar3;
                                        break;
                                    }
                                    for (int iC = jlaVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(jlaVar3.b(iC));
                                    }
                                }
                                if (jlaVar != null) {
                                    if (jlaVar.c() == 1) {
                                        i3 = 0;
                                        if (jlaVar.b(0).b != null) {
                                            String str5 = jlaVar.b(0).b;
                                            int i18 = jya.a;
                                            ola olaVarM5 = bxb.M(jlaVar.f, jlaVar.g, map3);
                                            int i19 = olaVarM5 != null ? olaVarM5.n : -1;
                                            if (i19 == -1 && (olaVarM = bxb.M(jlaVar2.f, jlaVar2.g, map3)) != null) {
                                                i19 = olaVarM.n;
                                            }
                                            spannableStringBuilder.setSpan(new b29(str5, i19), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i3 = 0;
                                    }
                                    te6.k0("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                            }
                            if (olaVarM2.q == 1) {
                                c94.a(spannableStringBuilder, new xk4(), iIntValue, iIntValue2);
                            }
                            i4 = olaVarM2.j;
                            f = 100.0f;
                            if (i4 != 1) {
                                it = it2;
                                f2 = 100.0f;
                                c94.a(spannableStringBuilder, new AbsoluteSizeSpan((int) olaVarM2.k, true), iIntValue, iIntValue2);
                            } else if (i4 != 2) {
                                it = it2;
                                f2 = 100.0f;
                                c94.a(spannableStringBuilder, new RelativeSizeSpan(olaVarM2.k), iIntValue, iIntValue2);
                            } else if (i4 != 3) {
                                it = it2;
                                f2 = 100.0f;
                            } else {
                                float f4 = olaVarM2.k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                int i20 = i3;
                                sizeChange = f4;
                                i5 = i20;
                                while (i5 < length) {
                                    float f5 = f;
                                    relativeSizeSpan = relativeSizeSpanArr[i5];
                                    Iterator it3 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue || spannableStringBuilder.getSpanEnd(relativeSizeSpan) != iIntValue2) {
                                        i6 = i5;
                                    } else {
                                        i6 = i5;
                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                        }
                                    }
                                    i5 = i6 + 1;
                                    f = f5;
                                    it2 = it3;
                                }
                                it = it2;
                                f2 = f;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            if ("p".equals(this.a)) {
                                f3 = olaVarM2.s;
                                if (f3 != Float.MAX_VALUE) {
                                    yw1Var.q = (f3 * (-90.0f)) / f2;
                                }
                                alignment = olaVarM2.o;
                                if (alignment != null) {
                                    yw1Var.c = alignment;
                                }
                                alignment2 = olaVarM2.p;
                                if (alignment2 != null) {
                                    yw1Var.d = alignment2;
                                }
                            }
                        } else if (i17 == 3 || i17 == 4) {
                            spannableStringBuilder.setSpan(new qe2(), iIntValue, iIntValue2, 33);
                        }
                        i3 = 0;
                        if (olaVarM2.q == 1) {
                            c94.a(spannableStringBuilder, new xk4(), iIntValue, iIntValue2);
                        }
                        i4 = olaVarM2.j;
                        f = 100.0f;
                        if (i4 != 1) {
                            it = it2;
                            f2 = 100.0f;
                            c94.a(spannableStringBuilder, new AbsoluteSizeSpan((int) olaVarM2.k, true), iIntValue, iIntValue2);
                        } else if (i4 != 2) {
                            it = it2;
                            f2 = 100.0f;
                            c94.a(spannableStringBuilder, new RelativeSizeSpan(olaVarM2.k), iIntValue, iIntValue2);
                        } else if (i4 != 3) {
                            it = it2;
                            f2 = 100.0f;
                        } else {
                            float f6 = olaVarM2.k / 100.0f;
                            relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                            length = relativeSizeSpanArr.length;
                            int i21 = i3;
                            sizeChange = f6;
                            i5 = i21;
                            while (i5 < length) {
                                float f7 = f;
                                relativeSizeSpan = relativeSizeSpanArr[i5];
                                Iterator it4 = it2;
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                    sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                }
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue) {
                                    i6 = i5;
                                } else {
                                    i6 = i5;
                                }
                                i5 = i6 + 1;
                                f = f7;
                                it2 = it4;
                            }
                            it = it2;
                            f2 = f;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                        }
                        if ("p".equals(this.a)) {
                            f3 = olaVarM2.s;
                            if (f3 != Float.MAX_VALUE) {
                                yw1Var.q = (f3 * (-90.0f)) / f2;
                            }
                            alignment = olaVarM2.o;
                            if (alignment != null) {
                                yw1Var.c = alignment;
                            }
                            alignment2 = olaVarM2.p;
                            if (alignment2 != null) {
                                yw1Var.d = alignment2;
                            }
                        }
                    }
                    it2 = it;
                }
                it = it2;
                it2 = it;
            }
            int i22 = 0;
            while (i22 < c()) {
                b(i22).h(j, map3, map2, str3, treeMap);
                i22++;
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
        String str3 = this.f3408h;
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
                CharSequence charSequence = ((yw1) entry.getValue()).a;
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
                CharSequence charSequence2 = ((yw1) entry2.getValue()).a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
