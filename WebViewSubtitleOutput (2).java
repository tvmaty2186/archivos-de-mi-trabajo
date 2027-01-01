package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.SparseArray;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ah6;
import defpackage.br9;
import defpackage.bx1;
import defpackage.c29;
import defpackage.c2a;
import defpackage.dr9;
import defpackage.dv9;
import defpackage.fr9;
import defpackage.gf8;
import defpackage.ij6;
import defpackage.iya;
import defpackage.j01;
import defpackage.jl5;
import defpackage.jna;
import defpackage.u9a;
import defpackage.w34;
import defpackage.w51;
import defpackage.wqb;
import defpackage.yk4;
import defpackage.yqb;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class WebViewSubtitleOutput extends FrameLayout implements c2a {
    public final CanvasSubtitleOutput a;
    public final wqb b;
    public List c;
    public j01 d;
    public float e;
    public float f;

    public WebViewSubtitleOutput(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = Collections.EMPTY_LIST;
        this.d = j01.g;
        this.e = 0.0533f;
        this.f = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.a = canvasSubtitleOutput;
        wqb wqbVar = new wqb(context, attributeSet, 1);
        this.b = wqbVar;
        wqbVar.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(wqbVar);
    }

    @Override // defpackage.c2a
    public final void a(List list, j01 j01Var, float f, float f2) {
        this.d = j01Var;
        this.e = f;
        this.f = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            bx1 bx1Var = (bx1) list.get(i2);
            if (bx1Var.d != null) {
                arrayList.add(bx1Var);
            } else {
                arrayList2.add(bx1Var);
            }
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            c();
        }
        this.a.a(arrayList, j01Var, f, f2);
        invalidate();
    }

    public final String b(float f, int i2) {
        float fQ = gf8.Q(i2, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (fQ == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fQ / getContext().getResources().getDisplayMetrics().density)};
        int i3 = iya.a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0247  */
    /* JADX WARN: Code duplicated, block: B:104:0x024d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0264  */
    /* JADX WARN: Code duplicated, block: B:107:0x0282 A[LOOP:2: B:106:0x0280->B:107:0x0282, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02a5 A[LOOP:3: B:109:0x029f->B:111:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:116:0x0306  */
    /* JADX WARN: Code duplicated, block: B:119:0x0316  */
    /* JADX WARN: Code duplicated, block: B:121:0x031c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0334  */
    /* JADX WARN: Code duplicated, block: B:124:0x033a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0350  */
    /* JADX WARN: Code duplicated, block: B:127:0x0356  */
    /* JADX WARN: Code duplicated, block: B:128:0x0359  */
    /* JADX WARN: Code duplicated, block: B:130:0x035d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0366  */
    /* JADX WARN: Code duplicated, block: B:133:0x036c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0386  */
    /* JADX WARN: Code duplicated, block: B:137:0x038a  */
    /* JADX WARN: Code duplicated, block: B:138:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:146:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:153:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:155:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:156:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:165:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:166:0x0400  */
    /* JADX WARN: Code duplicated, block: B:167:0x0404  */
    /* JADX WARN: Code duplicated, block: B:168:0x0408  */
    /* JADX WARN: Code duplicated, block: B:170:0x040c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0410  */
    /* JADX WARN: Code duplicated, block: B:173:0x0414  */
    /* JADX WARN: Code duplicated, block: B:175:0x0425  */
    /* JADX WARN: Code duplicated, block: B:178:0x0429  */
    /* JADX WARN: Code duplicated, block: B:179:0x042f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0437  */
    /* JADX WARN: Code duplicated, block: B:183:0x043a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x043c  */
    /* JADX WARN: Code duplicated, block: B:186:0x043f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0443  */
    /* JADX WARN: Code duplicated, block: B:188:0x0449  */
    /* JADX WARN: Code duplicated, block: B:189:0x044f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0455  */
    /* JADX WARN: Code duplicated, block: B:193:0x0463  */
    /* JADX WARN: Code duplicated, block: B:194:0x0466  */
    /* JADX WARN: Code duplicated, block: B:197:0x0479  */
    /* JADX WARN: Code duplicated, block: B:209:0x0491  */
    /* JADX WARN: Code duplicated, block: B:239:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:241:0x050c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0521  */
    /* JADX WARN: Code duplicated, block: B:250:0x0552  */
    /* JADX WARN: Code duplicated, block: B:252:0x057b A[LOOP:6: B:251:0x0579->B:252:0x057b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x059b A[LOOP:7: B:254:0x0599->B:255:0x059b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:261:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:263:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:267:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:271:0x0618  */
    /* JADX WARN: Code duplicated, block: B:273:0x061b  */
    /* JADX WARN: Code duplicated, block: B:277:0x0622  */
    /* JADX WARN: Code duplicated, block: B:280:0x063d  */
    /* JADX WARN: Code duplicated, block: B:283:0x0658  */
    /* JADX WARN: Code duplicated, block: B:285:0x0663  */
    /* JADX WARN: Code duplicated, block: B:287:0x0666  */
    /* JADX WARN: Code duplicated, block: B:288:0x0669  */
    /* JADX WARN: Code duplicated, block: B:289:0x066c  */
    /* JADX WARN: Code duplicated, block: B:291:0x068a  */
    /* JADX WARN: Code duplicated, block: B:309:0x052e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0175  */
    /* JADX WARN: Code duplicated, block: B:55:0x0188  */
    /* JADX WARN: Code duplicated, block: B:58:0x0195  */
    /* JADX WARN: Code duplicated, block: B:59:0x019a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01be  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0207  */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x02a5, please report this as an issue */
    public final void c() {
        String strConcat;
        String str;
        String str2;
        int i2;
        float f;
        String str3;
        Layout.Alignment alignment;
        String str4;
        int i3;
        int i4;
        Object obj;
        int i5;
        String str5;
        int i6;
        String str6;
        int i7;
        String str7;
        Object obj2;
        String str8;
        CharSequence charSequence;
        float f2;
        String str9;
        String str10;
        Spanned spanned;
        HashSet hashSet;
        BackgroundColorSpan[] backgroundColorSpanArr;
        int length;
        int i8;
        HashMap map;
        Iterator it;
        String str11;
        SparseArray sparseArray;
        Object[] spans;
        int length2;
        int i9;
        StringBuilder sb;
        int i10;
        int i11;
        ah6 ah6Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i12;
        int size2;
        int i13;
        Object obj3;
        boolean z;
        boolean z2;
        int i14;
        u9a u9aVar;
        int i15;
        int i16;
        StringBuilder sb2;
        int i17;
        String str12;
        String strH;
        int i18;
        int style;
        String family;
        AbsoluteSizeSpan absoluteSizeSpan;
        float size3;
        String str13;
        int spanStart;
        int spanEnd;
        dr9 dr9Var;
        dr9 dr9Var2;
        String str14;
        float f3;
        String str15;
        Layout.Alignment alignment2;
        int i19;
        String str16;
        String str17;
        String str18;
        boolean z3;
        WebViewSubtitleOutput webViewSubtitleOutput = this;
        StringBuilder sb3 = new StringBuilder();
        String strW = w34.W(webViewSubtitleOutput.d.a);
        int i20 = 0;
        String strB = webViewSubtitleOutput.b(webViewSubtitleOutput.e, 0);
        float f4 = 1.2f;
        Float fValueOf = Float.valueOf(1.2f);
        j01 j01Var = webViewSubtitleOutput.d;
        int i21 = j01Var.d;
        int i22 = j01Var.e;
        int i23 = 2;
        int i24 = 1;
        if (i21 == 1) {
            Object[] objArr = {w34.W(i22)};
            int i25 = iya.a;
            strConcat = String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i21 == 2) {
            String strW2 = w34.W(i22);
            int i26 = iya.a;
            Locale locale = Locale.US;
            strConcat = "0.1em 0.12em 0.15em ".concat(strW2);
        } else if (i21 == 3) {
            String strW3 = w34.W(i22);
            int i27 = iya.a;
            Locale locale2 = Locale.US;
            strConcat = "0.06em 0.08em 0.15em ".concat(strW3);
        } else if (i21 != 4) {
            strConcat = "unset";
        } else {
            String strW4 = w34.W(i22);
            int i28 = iya.a;
            Locale locale3 = Locale.US;
            strConcat = "-0.05em -0.05em 0.15em ".concat(strW4);
        }
        Object[] objArr2 = {strW, strB, fValueOf, strConcat};
        int i29 = iya.a;
        sb3.append(String.format(Locale.US, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr2));
        HashMap map2 = new HashMap();
        String strW5 = w34.W(webViewSubtitleOutput.d.b);
        String str19 = "background-color:";
        StringBuilder sb4 = new StringBuilder("background-color:");
        sb4.append(strW5);
        String str20 = ";";
        sb4.append(";");
        map2.put(".default_bg,.default_bg *", sb4.toString());
        int i30 = 0;
        while (i30 < webViewSubtitleOutput.c.size()) {
            bx1 bx1Var = (bx1) webViewSubtitleOutput.c.get(i30);
            float f5 = bx1Var.f387h;
            int i31 = bx1Var.p;
            float f6 = f5 != -3.4028235E38f ? f5 * 100.0f : 50.0f;
            float f7 = f4;
            int i32 = bx1Var.f388i;
            int i33 = -100;
            int i34 = i32 != i24 ? i32 != i23 ? i20 : -100 : -50;
            float f8 = bx1Var.e;
            if (f8 != -8388609) {
                if (bx1Var.f != i24) {
                    str = String.format(Locale.US, "%.2f%%", Float.valueOf(f8 * 100.0f));
                    int i35 = bx1Var.g;
                    if (i31 == i24) {
                        i33 = -(i35 != i24 ? i35 != i23 ? 0 : -100 : -50);
                    } else {
                        i33 = i35 != i24 ? i35 != i23 ? 0 : -100 : -50;
                    }
                } else {
                    if (f8 >= 0.0f) {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(f8 * f7));
                        i2 = 0;
                    } else {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f8) - 1.0f) * f7));
                        i2 = i24;
                    }
                    i33 = 0;
                }
                f = bx1Var.j;
                if (f != -8388609) {
                    str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f * 100.0f));
                } else {
                    str3 = "fit-content";
                }
                String str21 = str3;
                alignment = bx1Var.b;
                str4 = TtmlNode.END;
                if (alignment == null) {
                    i5 = i24;
                    obj = TtmlNode.CENTER;
                    i4 = 2;
                } else {
                    i3 = yqb.a[alignment.ordinal()];
                    if (i3 != i24) {
                        i4 = 2;
                        if (i3 != 2) {
                            obj = TtmlNode.CENTER;
                        } else {
                            obj = TtmlNode.END;
                        }
                    } else {
                        i4 = 2;
                        obj = "start";
                    }
                    i5 = 1;
                }
                if (i31 != i5) {
                    str5 = "vertical-rl";
                } else if (i31 != i4) {
                    str5 = "horizontal-tb";
                } else {
                    str5 = "vertical-lr";
                }
                String str22 = str5;
                String strB2 = webViewSubtitleOutput.b(bx1Var.o, bx1Var.n);
                if (bx1Var.l) {
                    i6 = bx1Var.m;
                } else {
                    i6 = webViewSubtitleOutput.d.c;
                }
                String strW6 = w34.W(i6);
                str6 = TtmlNode.RIGHT;
                i7 = i2;
                if (i31 != 1) {
                    if (i7 != 0) {
                        str6 = TtmlNode.LEFT;
                    }
                    str7 = str6;
                    obj2 = "top";
                } else if (i31 != 2) {
                    String str23 = i7 != 0 ? "bottom" : "top";
                    obj2 = TtmlNode.LEFT;
                    str7 = str23;
                } else {
                    if (i7 == 0) {
                        str6 = TtmlNode.LEFT;
                    }
                    str7 = str6;
                    obj2 = "top";
                }
                if (i31 != 2 || i31 == 1) {
                    str8 = TJAdUnitConstants.String.HEIGHT;
                    int i36 = i33;
                    i33 = i34;
                    i34 = i36;
                } else {
                    str8 = TJAdUnitConstants.String.WIDTH;
                }
                String str24 = str8;
                charSequence = bx1Var.a;
                f2 = webViewSubtitleOutput.getContext().getResources().getDisplayMetrics().density;
                Pattern pattern = fr9.a;
                int i37 = i34;
                int i38 = i30;
                str9 = "";
                if (charSequence == null) {
                    str10 = "start";
                    ah6Var = new ah6(16, "", ImmutableMap.of());
                } else {
                    str10 = "start";
                    if (charSequence instanceof Spanned) {
                        str9 = "";
                        spanned = (Spanned) charSequence;
                        hashSet = new HashSet();
                        backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        length = backgroundColorSpanArr.length;
                        i8 = 0;
                        while (i8 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i8].getBackgroundColor()));
                            i8++;
                            backgroundColorSpanArr = backgroundColorSpanArr;
                        }
                        map = new HashMap();
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            String strH2 = dv9.h("bg_", iIntValue);
                            Iterator it2 = it;
                            String strI = jl5.i(".", strH2, ",.", strH2, " *");
                            String strW7 = w34.W(iIntValue);
                            int i39 = iya.a;
                            Locale locale4 = Locale.US;
                            map.put(strI, str19 + strW7 + str20);
                            it = it2;
                            str4 = str4;
                        }
                        str11 = str4;
                        sparseArray = new SparseArray();
                        spans = spanned.getSpans(0, spanned.length(), Object.class);
                        i9 = 0;
                        for (length2 = spans.length; i9 < length2; length2 = i14) {
                            String str25 = str20;
                            obj3 = spans[i9];
                            String str26 = str19;
                            z = obj3 instanceof StrikethroughSpan;
                            String str27 = null;
                            if (z) {
                                z2 = z;
                                strH = "<span style='text-decoration:line-through;'>";
                            } else {
                                z2 = z;
                                if (obj3 instanceof ForegroundColorSpan) {
                                    String strW8 = w34.W(((ForegroundColorSpan) obj3).getForegroundColor());
                                    int i40 = iya.a;
                                    Locale locale5 = Locale.US;
                                    strH = yz0.h("<span style='color:", strW8, ";'>");
                                } else {
                                    spans = spans;
                                    if (obj3 instanceof BackgroundColorSpan) {
                                        int backgroundColor = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                        int i41 = iya.a;
                                        Locale locale6 = Locale.US;
                                        i14 = length2;
                                        strH = ij6.k(backgroundColor, "<span class='bg_", "'>");
                                    } else {
                                        i14 = length2;
                                        if (obj3 instanceof yk4) {
                                            strH = "<span style='text-combine-upright:all;'>";
                                        } else if (obj3 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                            if (absoluteSizeSpan.getDip()) {
                                                size3 = absoluteSizeSpan.getSize();
                                            } else {
                                                size3 = absoluteSizeSpan.getSize() / f2;
                                            }
                                            Object[] objArr3 = {Float.valueOf(size3)};
                                            int i42 = iya.a;
                                            strH = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr3);
                                        } else if (obj3 instanceof RelativeSizeSpan) {
                                            Object[] objArr4 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                            int i43 = iya.a;
                                            strH = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr4);
                                        } else if (obj3 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj3).getFamily();
                                            if (family != null) {
                                                int i44 = iya.a;
                                                Locale locale7 = Locale.US;
                                                strH = yz0.h("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strH = null;
                                            }
                                        } else if (obj3 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj3).getStyle();
                                            if (style != 1) {
                                                strH = "<b>";
                                            } else if (style != 2) {
                                                strH = "<i>";
                                            } else if (style != 3) {
                                                strH = null;
                                            } else {
                                                strH = "<b><i>";
                                            }
                                        } else if (obj3 instanceof c29) {
                                            i18 = ((c29) obj3).b;
                                            if (i18 != -1) {
                                                strH = "<ruby style='ruby-position:unset;'>";
                                            } else if (i18 != 1) {
                                                strH = "<ruby style='ruby-position:over;'>";
                                            } else if (i18 != 2) {
                                                strH = null;
                                            } else {
                                                strH = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            strH = "<u>";
                                        } else if (obj3 instanceof u9a) {
                                            u9aVar = (u9a) obj3;
                                            i15 = u9aVar.a;
                                            i16 = u9aVar.b;
                                            sb2 = new StringBuilder();
                                            if (i16 != 1) {
                                                i17 = 2;
                                                if (i16 == 2) {
                                                    sb2.append("open ");
                                                }
                                            } else {
                                                i17 = 2;
                                                sb2.append("filled ");
                                            }
                                            if (i15 != 0) {
                                                sb2.append("none");
                                            } else if (i15 != 1) {
                                                sb2.append("circle");
                                            } else if (i15 != i17) {
                                                sb2.append("dot");
                                            } else if (i15 != 3) {
                                                sb2.append("unset");
                                            } else {
                                                sb2.append("sesame");
                                            }
                                            String string = sb2.toString();
                                            if (u9aVar.c != 2) {
                                                str12 = "over right";
                                            } else {
                                                str12 = "under left";
                                            }
                                            Object[] objArr5 = {string, str12};
                                            int i45 = iya.a;
                                            strH = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr5);
                                        } else {
                                            strH = null;
                                        }
                                    }
                                }
                                if (z2 && !(obj3 instanceof ForegroundColorSpan) && !(obj3 instanceof BackgroundColorSpan) && !(obj3 instanceof yk4) && !(obj3 instanceof AbsoluteSizeSpan) && !(obj3 instanceof RelativeSizeSpan) && !(obj3 instanceof u9a)) {
                                    if (obj3 instanceof TypefaceSpan) {
                                        str13 = ((TypefaceSpan) obj3).getFamily() != null ? "</span>" : null;
                                    } else {
                                        if (obj3 instanceof StyleSpan) {
                                            int style2 = ((StyleSpan) obj3).getStyle();
                                            if (style2 == 1) {
                                                str27 = "</b>";
                                            } else if (style2 == 2) {
                                                str27 = "</i>";
                                            } else if (style2 == 3) {
                                                str27 = "</i></b>";
                                            }
                                        } else if (obj3 instanceof c29) {
                                            str27 = "<rt>" + fr9.a(((c29) obj3).a) + "</rt></ruby>";
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            str27 = "</u>";
                                        }
                                        str13 = str27;
                                    }
                                }
                                spanStart = spanned.getSpanStart(obj3);
                                spanEnd = spanned.getSpanEnd(obj3);
                                if (strH != null) {
                                    str13.getClass();
                                    br9 br9Var = new br9(spanStart, spanEnd, strH, str13);
                                    dr9Var = (dr9) sparseArray.get(spanStart);
                                    if (dr9Var == null) {
                                        dr9Var = new dr9();
                                        sparseArray.put(spanStart, dr9Var);
                                    }
                                    dr9Var.a.add(br9Var);
                                    dr9Var2 = (dr9) sparseArray.get(spanEnd);
                                    if (dr9Var2 == null) {
                                        dr9Var2 = new dr9();
                                        sparseArray.put(spanEnd, dr9Var2);
                                    }
                                    dr9Var2.b.add(br9Var);
                                }
                                i9++;
                                str20 = str25;
                                str19 = str26;
                                spans = spans;
                            }
                            i14 = length2;
                            str13 = z2 ? "</span>" : "</span>";
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strH != null) {
                                str13.getClass();
                                br9 br9Var2 = new br9(spanStart, spanEnd, strH, str13);
                                dr9Var = (dr9) sparseArray.get(spanStart);
                                if (dr9Var == null) {
                                    dr9Var = new dr9();
                                    sparseArray.put(spanStart, dr9Var);
                                }
                                dr9Var.a.add(br9Var2);
                                dr9Var2 = (dr9) sparseArray.get(spanEnd);
                                if (dr9Var2 == null) {
                                    dr9Var2 = new dr9();
                                    sparseArray.put(spanEnd, dr9Var2);
                                }
                                dr9Var2.b.add(br9Var2);
                            }
                            i9++;
                            str20 = str25;
                            str19 = str26;
                            spans = spans;
                        }
                        str20 = str20;
                        str19 = str19;
                        sb = new StringBuilder(spanned.length());
                        i10 = 0;
                        i11 = 0;
                        while (i11 < sparseArray.size()) {
                            int iKeyAt = sparseArray.keyAt(i11);
                            sb.append(fr9.a(spanned.subSequence(i10, iKeyAt)));
                            dr9 dr9Var3 = (dr9) sparseArray.get(iKeyAt);
                            ArrayList arrayList3 = dr9Var3.b;
                            arrayList = dr9Var3.a;
                            SparseArray sparseArray2 = sparseArray;
                            Collections.sort(arrayList3, br9.f);
                            arrayList2 = dr9Var3.b;
                            size = arrayList2.size();
                            i12 = 0;
                            while (i12 < size) {
                                Object obj4 = arrayList2.get(i12);
                                i12++;
                                sb.append(((br9) obj4).d);
                                arrayList2 = arrayList2;
                            }
                            Collections.sort(arrayList, br9.e);
                            size2 = arrayList.size();
                            i13 = 0;
                            while (i13 < size2) {
                                Object obj5 = arrayList.get(i13);
                                i13++;
                                sb.append(((br9) obj5).c);
                            }
                            i11++;
                            i10 = iKeyAt;
                            sparseArray = sparseArray2;
                        }
                        sb.append(fr9.a(spanned.subSequence(i10, spanned.length())));
                        ah6Var = new ah6(16, sb.toString(), map);
                    } else {
                        ah6Var = new ah6(16, fr9.a(charSequence), ImmutableMap.of());
                    }
                    str14 = (String) ah6Var.b;
                    for (String str28 : map2.keySet()) {
                        str18 = (String) map2.put(str28, (String) map2.get(str28));
                        if (str18 != null || str18.equals(map2.get(str28))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        jna.h(z3);
                    }
                    Integer numValueOf = Integer.valueOf(i38);
                    Float fValueOf2 = Float.valueOf(f6);
                    Integer numValueOf2 = Integer.valueOf(i37);
                    Integer numValueOf3 = Integer.valueOf(i33);
                    f3 = bx1Var.q;
                    if (f3 != 0.0f) {
                        if (i31 != 2 || i31 == 1) {
                            str17 = "skewY";
                        } else {
                            str17 = "skewX";
                        }
                        Object[] objArr6 = {str17, Float.valueOf(f3)};
                        int i46 = iya.a;
                        str15 = String.format(Locale.US, "%s(%.2fdeg)", objArr6);
                    } else {
                        str15 = str9;
                    }
                    sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf, obj2, fValueOf2, str7, str2, str24, str21, obj, str22, strB2, strW6, numValueOf2, numValueOf3, str15));
                    sb3.append("<span class='default_bg'>");
                    alignment2 = bx1Var.c;
                    if (alignment2 != null) {
                        i19 = yqb.a[alignment2.ordinal()];
                        if (i19 != 1) {
                            i23 = 2;
                            if (i19 != 2) {
                                str16 = TtmlNode.CENTER;
                            } else {
                                str16 = str11;
                            }
                        } else {
                            i23 = 2;
                            str16 = str10;
                        }
                        sb3.append("<span style='display:inline-block; text-align:" + str16 + ";'>");
                        sb3.append(str14);
                        sb3.append("</span>");
                    } else {
                        i23 = 2;
                        sb3.append(str14);
                    }
                    sb3.append("</span></div>");
                    i30 = i38 + 1;
                    f4 = f7;
                    str20 = str20;
                    str19 = str19;
                    i20 = 0;
                    i24 = 1;
                    webViewSubtitleOutput = this;
                }
                str11 = TtmlNode.END;
                str14 = (String) ah6Var.b;
                while (r3.hasNext()) {
                    str18 = (String) map2.put(str28, (String) map2.get(str28));
                    if (str18 != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    jna.h(z3);
                }
                Integer numValueOf4 = Integer.valueOf(i38);
                Float fValueOf3 = Float.valueOf(f6);
                Integer numValueOf5 = Integer.valueOf(i37);
                Integer numValueOf6 = Integer.valueOf(i33);
                f3 = bx1Var.q;
                if (f3 != 0.0f) {
                    if (i31 != 2) {
                        str17 = "skewY";
                    } else {
                        str17 = "skewY";
                    }
                    Object[] objArr7 = {str17, Float.valueOf(f3)};
                    int i47 = iya.a;
                    str15 = String.format(Locale.US, "%s(%.2fdeg)", objArr7);
                } else {
                    str15 = str9;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf4, obj2, fValueOf3, str7, str2, str24, str21, obj, str22, strB2, strW6, numValueOf5, numValueOf6, str15));
                sb3.append("<span class='default_bg'>");
                alignment2 = bx1Var.c;
                if (alignment2 != null) {
                    i19 = yqb.a[alignment2.ordinal()];
                    if (i19 != 1) {
                        i23 = 2;
                        if (i19 != 2) {
                            str16 = TtmlNode.CENTER;
                        } else {
                            str16 = str11;
                        }
                    } else {
                        i23 = 2;
                        str16 = str10;
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str16 + ";'>");
                    sb3.append(str14);
                    sb3.append("</span>");
                } else {
                    i23 = 2;
                    sb3.append(str14);
                }
                sb3.append("</span></div>");
                i30 = i38 + 1;
                f4 = f7;
                str20 = str20;
                str19 = str19;
                i20 = 0;
                i24 = 1;
                webViewSubtitleOutput = this;
            } else {
                str = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - webViewSubtitleOutput.f) * 100.0f));
            }
            str2 = str;
            i2 = 0;
            f = bx1Var.j;
            if (f != -8388609) {
                str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f * 100.0f));
            } else {
                str3 = "fit-content";
            }
            String str29 = str3;
            alignment = bx1Var.b;
            str4 = TtmlNode.END;
            if (alignment == null) {
                i5 = i24;
                obj = TtmlNode.CENTER;
                i4 = 2;
            } else {
                i3 = yqb.a[alignment.ordinal()];
                if (i3 != i24) {
                    i4 = 2;
                    if (i3 != 2) {
                        obj = TtmlNode.CENTER;
                    } else {
                        obj = TtmlNode.END;
                    }
                } else {
                    i4 = 2;
                    obj = "start";
                }
                i5 = 1;
            }
            if (i31 != i5) {
                str5 = "vertical-rl";
            } else if (i31 != i4) {
                str5 = "horizontal-tb";
            } else {
                str5 = "vertical-lr";
            }
            String str210 = str5;
            String strB3 = webViewSubtitleOutput.b(bx1Var.o, bx1Var.n);
            if (bx1Var.l) {
                i6 = bx1Var.m;
            } else {
                i6 = webViewSubtitleOutput.d.c;
            }
            String strW9 = w34.W(i6);
            str6 = TtmlNode.RIGHT;
            i7 = i2;
            if (i31 != 1) {
                if (i7 != 0) {
                    str6 = TtmlNode.LEFT;
                }
                str7 = str6;
                obj2 = "top";
            } else if (i31 != 2) {
                if (i7 != 0) {
                }
                obj2 = TtmlNode.LEFT;
                str7 = str23;
            } else {
                if (i7 == 0) {
                    str6 = TtmlNode.LEFT;
                }
                str7 = str6;
                obj2 = "top";
            }
            if (i31 != 2) {
                str8 = TJAdUnitConstants.String.HEIGHT;
                int i310 = i33;
                i33 = i34;
                i34 = i310;
            } else {
                str8 = TJAdUnitConstants.String.HEIGHT;
                int i311 = i33;
                i33 = i34;
                i34 = i311;
            }
            String str211 = str8;
            charSequence = bx1Var.a;
            f2 = webViewSubtitleOutput.getContext().getResources().getDisplayMetrics().density;
            Pattern pattern2 = fr9.a;
            int i312 = i34;
            int i313 = i30;
            str9 = "";
            if (charSequence == null) {
                str10 = "start";
                ah6Var = new ah6(16, "", ImmutableMap.of());
            } else {
                str10 = "start";
                if (charSequence instanceof Spanned) {
                    ah6Var = new ah6(16, fr9.a(charSequence), ImmutableMap.of());
                } else {
                    str9 = "";
                    spanned = (Spanned) charSequence;
                    hashSet = new HashSet();
                    backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                    length = backgroundColorSpanArr.length;
                    i8 = 0;
                    while (i8 < length) {
                        hashSet.add(Integer.valueOf(backgroundColorSpanArr[i8].getBackgroundColor()));
                        i8++;
                        backgroundColorSpanArr = backgroundColorSpanArr;
                    }
                    map = new HashMap();
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                        int iIntValue2 = ((Integer) it.next()).intValue();
                        String strH3 = dv9.h("bg_", iIntValue2);
                        Iterator it3 = it;
                        String strI2 = jl5.i(".", strH3, ",.", strH3, " *");
                        String strW10 = w34.W(iIntValue2);
                        int i314 = iya.a;
                        Locale locale8 = Locale.US;
                        map.put(strI2, str19 + strW10 + str20);
                        it = it3;
                        str4 = str4;
                    }
                    str11 = str4;
                    sparseArray = new SparseArray();
                    spans = spanned.getSpans(0, spanned.length(), Object.class);
                    i9 = 0;
                    while (i9 < length2) {
                        String str212 = str20;
                        obj3 = spans[i9];
                        String str213 = str19;
                        z = obj3 instanceof StrikethroughSpan;
                        String str214 = null;
                        if (z) {
                            z2 = z;
                            strH = "<span style='text-decoration:line-through;'>";
                        } else {
                            z2 = z;
                            if (obj3 instanceof ForegroundColorSpan) {
                                String strW11 = w34.W(((ForegroundColorSpan) obj3).getForegroundColor());
                                int i48 = iya.a;
                                Locale locale9 = Locale.US;
                                strH = yz0.h("<span style='color:", strW11, ";'>");
                            } else {
                                spans = spans;
                                if (obj3 instanceof BackgroundColorSpan) {
                                    int backgroundColor2 = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                    int i49 = iya.a;
                                    Locale locale10 = Locale.US;
                                    i14 = length2;
                                    strH = ij6.k(backgroundColor2, "<span class='bg_", "'>");
                                } else {
                                    i14 = length2;
                                    if (obj3 instanceof yk4) {
                                        strH = "<span style='text-combine-upright:all;'>";
                                    } else if (obj3 instanceof AbsoluteSizeSpan) {
                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                        if (absoluteSizeSpan.getDip()) {
                                            size3 = absoluteSizeSpan.getSize();
                                        } else {
                                            size3 = absoluteSizeSpan.getSize() / f2;
                                        }
                                        Object[] objArr8 = {Float.valueOf(size3)};
                                        int i410 = iya.a;
                                        strH = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr8);
                                    } else if (obj3 instanceof RelativeSizeSpan) {
                                        Object[] objArr9 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                        int i411 = iya.a;
                                        strH = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr9);
                                    } else if (obj3 instanceof TypefaceSpan) {
                                        family = ((TypefaceSpan) obj3).getFamily();
                                        if (family != null) {
                                            int i412 = iya.a;
                                            Locale locale11 = Locale.US;
                                            strH = yz0.h("<span style='font-family:\"", family, "\";'>");
                                        } else {
                                            strH = null;
                                        }
                                    } else if (obj3 instanceof StyleSpan) {
                                        style = ((StyleSpan) obj3).getStyle();
                                        if (style != 1) {
                                            strH = "<b>";
                                        } else if (style != 2) {
                                            strH = "<i>";
                                        } else if (style != 3) {
                                            strH = null;
                                        } else {
                                            strH = "<b><i>";
                                        }
                                    } else if (obj3 instanceof c29) {
                                        i18 = ((c29) obj3).b;
                                        if (i18 != -1) {
                                            strH = "<ruby style='ruby-position:unset;'>";
                                        } else if (i18 != 1) {
                                            strH = "<ruby style='ruby-position:over;'>";
                                        } else if (i18 != 2) {
                                            strH = null;
                                        } else {
                                            strH = "<ruby style='ruby-position:under;'>";
                                        }
                                    } else if (obj3 instanceof UnderlineSpan) {
                                        strH = "<u>";
                                    } else if (obj3 instanceof u9a) {
                                        u9aVar = (u9a) obj3;
                                        i15 = u9aVar.a;
                                        i16 = u9aVar.b;
                                        sb2 = new StringBuilder();
                                        if (i16 != 1) {
                                            i17 = 2;
                                            if (i16 == 2) {
                                                sb2.append("open ");
                                            }
                                        } else {
                                            i17 = 2;
                                            sb2.append("filled ");
                                        }
                                        if (i15 != 0) {
                                            sb2.append("none");
                                        } else if (i15 != 1) {
                                            sb2.append("circle");
                                        } else if (i15 != i17) {
                                            sb2.append("dot");
                                        } else if (i15 != 3) {
                                            sb2.append("unset");
                                        } else {
                                            sb2.append("sesame");
                                        }
                                        String string2 = sb2.toString();
                                        if (u9aVar.c != 2) {
                                            str12 = "over right";
                                        } else {
                                            str12 = "under left";
                                        }
                                        Object[] objArr10 = {string2, str12};
                                        int i413 = iya.a;
                                        strH = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr10);
                                    } else {
                                        strH = null;
                                    }
                                }
                            }
                            if (z2) {
                            }
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strH != null) {
                                str13.getClass();
                                br9 br9Var3 = new br9(spanStart, spanEnd, strH, str13);
                                dr9Var = (dr9) sparseArray.get(spanStart);
                                if (dr9Var == null) {
                                    dr9Var = new dr9();
                                    sparseArray.put(spanStart, dr9Var);
                                }
                                dr9Var.a.add(br9Var3);
                                dr9Var2 = (dr9) sparseArray.get(spanEnd);
                                if (dr9Var2 == null) {
                                    dr9Var2 = new dr9();
                                    sparseArray.put(spanEnd, dr9Var2);
                                }
                                dr9Var2.b.add(br9Var3);
                            }
                            i9++;
                            str20 = str212;
                            str19 = str213;
                            spans = spans;
                        }
                        i14 = length2;
                        if (z2) {
                        }
                        spanStart = spanned.getSpanStart(obj3);
                        spanEnd = spanned.getSpanEnd(obj3);
                        if (strH != null) {
                            str13.getClass();
                            br9 br9Var4 = new br9(spanStart, spanEnd, strH, str13);
                            dr9Var = (dr9) sparseArray.get(spanStart);
                            if (dr9Var == null) {
                                dr9Var = new dr9();
                                sparseArray.put(spanStart, dr9Var);
                            }
                            dr9Var.a.add(br9Var4);
                            dr9Var2 = (dr9) sparseArray.get(spanEnd);
                            if (dr9Var2 == null) {
                                dr9Var2 = new dr9();
                                sparseArray.put(spanEnd, dr9Var2);
                            }
                            dr9Var2.b.add(br9Var4);
                        }
                        i9++;
                        str20 = str212;
                        str19 = str213;
                        spans = spans;
                    }
                    str20 = str20;
                    str19 = str19;
                    sb = new StringBuilder(spanned.length());
                    i10 = 0;
                    i11 = 0;
                    while (i11 < sparseArray.size()) {
                        int iKeyAt2 = sparseArray.keyAt(i11);
                        sb.append(fr9.a(spanned.subSequence(i10, iKeyAt2)));
                        dr9 dr9Var4 = (dr9) sparseArray.get(iKeyAt2);
                        ArrayList arrayList4 = dr9Var4.b;
                        arrayList = dr9Var4.a;
                        SparseArray sparseArray3 = sparseArray;
                        Collections.sort(arrayList4, br9.f);
                        arrayList2 = dr9Var4.b;
                        size = arrayList2.size();
                        i12 = 0;
                        while (i12 < size) {
                            Object obj6 = arrayList2.get(i12);
                            i12++;
                            sb.append(((br9) obj6).d);
                            arrayList2 = arrayList2;
                        }
                        Collections.sort(arrayList, br9.e);
                        size2 = arrayList.size();
                        i13 = 0;
                        while (i13 < size2) {
                            Object obj7 = arrayList.get(i13);
                            i13++;
                            sb.append(((br9) obj7).c);
                        }
                        i11++;
                        i10 = iKeyAt2;
                        sparseArray = sparseArray3;
                    }
                    sb.append(fr9.a(spanned.subSequence(i10, spanned.length())));
                    ah6Var = new ah6(16, sb.toString(), map);
                }
                str14 = (String) ah6Var.b;
                while (r3.hasNext()) {
                    str18 = (String) map2.put(str28, (String) map2.get(str28));
                    if (str18 != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    jna.h(z3);
                }
                Integer numValueOf7 = Integer.valueOf(i313);
                Float fValueOf4 = Float.valueOf(f6);
                Integer numValueOf8 = Integer.valueOf(i312);
                Integer numValueOf9 = Integer.valueOf(i33);
                f3 = bx1Var.q;
                if (f3 != 0.0f) {
                    if (i31 != 2) {
                        str17 = "skewY";
                    } else {
                        str17 = "skewY";
                    }
                    Object[] objArr11 = {str17, Float.valueOf(f3)};
                    int i414 = iya.a;
                    str15 = String.format(Locale.US, "%s(%.2fdeg)", objArr11);
                } else {
                    str15 = str9;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf7, obj2, fValueOf4, str7, str2, str211, str29, obj, str210, strB3, strW9, numValueOf8, numValueOf9, str15));
                sb3.append("<span class='default_bg'>");
                alignment2 = bx1Var.c;
                if (alignment2 != null) {
                    i19 = yqb.a[alignment2.ordinal()];
                    if (i19 != 1) {
                        i23 = 2;
                        if (i19 != 2) {
                            str16 = TtmlNode.CENTER;
                        } else {
                            str16 = str11;
                        }
                    } else {
                        i23 = 2;
                        str16 = str10;
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str16 + ";'>");
                    sb3.append(str14);
                    sb3.append("</span>");
                } else {
                    i23 = 2;
                    sb3.append(str14);
                }
                sb3.append("</span></div>");
                i30 = i313 + 1;
                f4 = f7;
                str20 = str20;
                str19 = str19;
                i20 = 0;
                i24 = 1;
                webViewSubtitleOutput = this;
            }
            str11 = TtmlNode.END;
            str14 = (String) ah6Var.b;
            while (r3.hasNext()) {
                str18 = (String) map2.put(str28, (String) map2.get(str28));
                if (str18 != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                jna.h(z3);
            }
            Integer numValueOf10 = Integer.valueOf(i313);
            Float fValueOf5 = Float.valueOf(f6);
            Integer numValueOf11 = Integer.valueOf(i312);
            Integer numValueOf12 = Integer.valueOf(i33);
            f3 = bx1Var.q;
            if (f3 != 0.0f) {
                if (i31 != 2) {
                    str17 = "skewY";
                } else {
                    str17 = "skewY";
                }
                Object[] objArr12 = {str17, Float.valueOf(f3)};
                int i415 = iya.a;
                str15 = String.format(Locale.US, "%s(%.2fdeg)", objArr12);
            } else {
                str15 = str9;
            }
            sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf10, obj2, fValueOf5, str7, str2, str211, str29, obj, str210, strB3, strW9, numValueOf11, numValueOf12, str15));
            sb3.append("<span class='default_bg'>");
            alignment2 = bx1Var.c;
            if (alignment2 != null) {
                i19 = yqb.a[alignment2.ordinal()];
                if (i19 != 1) {
                    i23 = 2;
                    if (i19 != 2) {
                        str16 = TtmlNode.CENTER;
                    } else {
                        str16 = str11;
                    }
                } else {
                    i23 = 2;
                    str16 = str10;
                }
                sb3.append("<span style='display:inline-block; text-align:" + str16 + ";'>");
                sb3.append(str14);
                sb3.append("</span>");
            } else {
                i23 = 2;
                sb3.append(str14);
            }
            sb3.append("</span></div>");
            i30 = i313 + 1;
            f4 = f7;
            str20 = str20;
            str19 = str19;
            i20 = 0;
            i24 = 1;
            webViewSubtitleOutput = this;
        }
        sb3.append("</div></body></html>");
        StringBuilder sb5 = new StringBuilder("<html><head><style>");
        for (String str30 : map2.keySet()) {
            sb5.append(str30);
            sb5.append("{");
            sb5.append((String) map2.get(str30));
            sb5.append("}");
        }
        sb5.append("</style></head>");
        sb3.insert(0, sb5.toString());
        this.b.loadData(Base64.encodeToString(sb3.toString().getBytes(w51.c), 1), "text/html", "base64");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (!z || this.c.isEmpty()) {
            return;
        }
        c();
    }
}
