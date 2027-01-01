package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;
import com.facebook.react.views.text.TextTransform;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactBackgroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactForegroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactStrikethroughSpan;
import com.facebook.react.views.text.internal.span.ReactUnderlineSpan;
import com.facebook.yoga.YogaMeasureMode;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qaa {
    public static final jm a = new jm(5);
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    public static final void a(Spannable spannable, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, float f3, int i2, boolean z, int i3, int i4, Layout.Alignment alignment, int i5, TextPaint textPaint) {
        Spannable spannable2 = spannable;
        TextPaint textPaint2 = textPaint;
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        alignment.getClass();
        textPaint2.getClass();
        BoringLayout.Metrics metricsK = k(spannable2, textPaint2);
        Layout layoutD = d(spannable2, metricsK, f, yogaMeasureMode, z, i3, i4, alignment, i5, null, -1, textPaint2);
        int iU = (int) (Float.isNaN(f3) ? jr0.U(4.0f) : f3);
        int i6 = 0;
        f1 f1VarM = mq5.M((ReactAbsoluteSizeSpan[]) spannable2.getSpans(0, spannable2.length(), ReactAbsoluteSizeSpan.class));
        int iMax = iU;
        while (f1VarM.hasNext()) {
            iMax = Math.max(iMax, ((ReactAbsoluteSizeSpan) f1VarM.next()).getSize());
        }
        int i7 = iMax;
        while (i7 > iU) {
            if ((i2 == -1 || i2 == 0 || layoutD.getLineCount() <= i2) && ((yogaMeasureMode2 == YogaMeasureMode.UNDEFINED || layoutD.getHeight() <= f2) && (spannable2.length() != 1 || layoutD.getLineWidth(i6) <= f))) {
                return;
            }
            int iMax2 = i7 - Math.max(1, (int) jr0.U(1.0f));
            float f4 = iMax2 / iMax;
            textPaint2.setTextSize(Math.max((int) (textPaint2.getTextSize() * f4), iU));
            f1 f1VarM2 = mq5.M((ReactAbsoluteSizeSpan[]) spannable2.getSpans(i6, spannable2.length(), ReactAbsoluteSizeSpan.class));
            while (f1VarM2.hasNext()) {
                ReactAbsoluteSizeSpan reactAbsoluteSizeSpan = (ReactAbsoluteSizeSpan) f1VarM2.next();
                spannable2.setSpan(new ReactAbsoluteSizeSpan(Math.max((int) (reactAbsoluteSizeSpan.getSize() * f4), iU)), spannable2.getSpanStart(reactAbsoluteSizeSpan), spannable2.getSpanEnd(reactAbsoluteSizeSpan), spannable2.getSpanFlags(reactAbsoluteSizeSpan));
                spannable2.removeSpan(reactAbsoluteSizeSpan);
            }
            if (metricsK != null) {
                metricsK = k(spannable2, textPaint2);
            }
            layoutD = d(spannable2, metricsK, f, yogaMeasureMode, z, i3, i4, alignment, i5, null, -1, textPaint2);
            spannable2 = spannable;
            textPaint2 = textPaint;
            i7 = iMax2;
            iMax = iMax;
            i6 = 0;
        }
    }

    public static float b(Layout layout, float f, YogaMeasureMode yogaMeasureMode, int i2) {
        if (yogaMeasureMode != YogaMeasureMode.EXACTLY) {
            float lineBottom = layout.getLineBottom(i2 - 1);
            if (yogaMeasureMode != YogaMeasureMode.AT_MOST || lineBottom <= f) {
                return lineBottom;
            }
        }
        return f;
    }

    public static int c(Layout layout, int i2) {
        return (i2 == -1 || i2 == 0) ? layout.getLineCount() : Math.min(i2, layout.getLineCount());
    }

    public static Layout d(Spannable spannable, BoringLayout.Metrics metrics, float f, YogaMeasureMode yogaMeasureMode, boolean z, int i2, int i3, Layout.Alignment alignment, int i4, TextUtils.TruncateAt truncateAt, int i5, TextPaint textPaint) {
        if (metrics != null && (yogaMeasureMode == YogaMeasureMode.UNDEFINED || metrics.width <= ((float) Math.floor(f)))) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannable, textPaint, yogaMeasureMode == YogaMeasureMode.EXACTLY ? (int) Math.floor(f) : metrics.width, alignment, 1.0f, 0.0f, metrics, z);
            boringLayoutMake.getClass();
            return boringLayoutMake;
        }
        int iCeil = (int) Math.ceil(Layout.getDesiredWidth(spannable, textPaint));
        int i6 = paa.$EnumSwitchMapping$1[yogaMeasureMode.ordinal()];
        if (i6 == 1) {
            iCeil = (int) Math.floor(f);
        } else if (i6 == 2) {
            iCeil = Math.min(iCeil, (int) Math.floor(f));
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, iCeil).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setBreakStrategy(i2).setHyphenationFrequency(i3);
        hyphenationFrequency.getClass();
        if (i5 != -1 && i5 != 0) {
            hyphenationFrequency.setEllipsize(truncateAt).setMaxLines(i5);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            hyphenationFrequency.setJustificationMode(i4);
        }
        if (i7 >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout staticLayoutBuild = hyphenationFrequency.build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    public static Layout e(Spannable spannable, TextPaint textPaint, j56 j56Var, j56 j56Var2, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        BoringLayout.Metrics metricsK = k(spannable, textPaint);
        String string = j56Var2.getString(2);
        int i2 = string.equals("simple") ? 0 : string.equals("balanced") ? 2 : 1;
        boolean z = j56Var2.h(4) ? j56Var2.getBoolean(4) : true;
        String string2 = j56Var2.getString(5);
        int i3 = string2.equals("none") ? 0 : string2.equals("normal") ? 1 : 2;
        boolean z2 = j56Var2.h(3) ? j56Var2.getBoolean(3) : false;
        int i4 = j56Var2.h(0) ? j56Var2.getInt(0) : -1;
        TextUtils.TruncateAt truncateAt = null;
        if (j56Var2.h(1)) {
            String string3 = j56Var2.getString(1);
            switch (string3.hashCode()) {
                case -1074341483:
                    if (string3.equals("middle")) {
                        truncateAt = TextUtils.TruncateAt.MIDDLE;
                    }
                    break;
                case 3056464:
                    string3.equals("clip");
                    break;
                case 3198432:
                    if (string3.equals(TtmlNode.TAG_HEAD)) {
                        truncateAt = TextUtils.TruncateAt.START;
                    }
                    break;
                case 3552336:
                    if (string3.equals("tail")) {
                        truncateAt = TextUtils.TruncateAt.END;
                    }
                    break;
            }
        }
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        String strJ = j(j56Var);
        Layout.Alignment alignmentI = i(j56Var, spannable, strJ);
        int i5 = Build.VERSION.SDK_INT < 26 ? -1 : (strJ == null || !strJ.equals("justified")) ? 0 : 1;
        if (z2) {
            int i6 = i4;
            a(spannable, f, YogaMeasureMode.EXACTLY, f2, yogaMeasureMode2, j56Var2.h(6) ? (float) j56Var2.getDouble(6) : Float.NaN, i6, z, i2, i3, alignmentI, i5, textPaint);
            i4 = i6;
        }
        return d(spannable, metricsK, f, yogaMeasureMode, z, i2, i3, alignmentI, i5, truncateAt2, i4, textPaint);
    }

    public static Layout f(Context context, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, xl8 xl8Var) {
        ReadableMapBuffer readableMapBuffer3;
        TextPaint textPaint;
        Spannable spannableH = h(context, readableMapBuffer, xl8Var);
        if (readableMapBuffer.h(3)) {
            textPaint = ((pl8[]) spannableH.getSpans(0, 0, pl8.class))[0].a;
            readableMapBuffer3 = readableMapBuffer;
        } else {
            e9a e9aVarO = f6c.o(readableMapBuffer.d(4));
            Object obj = a.get();
            if (obj == null) {
                j2b.h("Required value was null.");
                return null;
            }
            TextPaint textPaint2 = (TextPaint) obj;
            textPaint2.setTypeface(null);
            textPaint2.setTextSize(12.0f);
            textPaint2.setFakeBoldText(false);
            textPaint2.setTextSkewX(0.0f);
            n(textPaint2, e9aVarO, context);
            readableMapBuffer3 = readableMapBuffer;
            textPaint = textPaint2;
        }
        return e(spannableH, textPaint, readableMapBuffer3, readableMapBuffer2, f, yogaMeasureMode, f2, yogaMeasureMode2);
    }

    public static Spannable g(Context context, j56 j56Var, xl8 xl8Var, int[] iArr) {
        Integer num;
        Integer num2;
        j56 j56Var2 = j56Var;
        rj8 rj8Var = d12.c;
        int i2 = 5;
        int i3 = -1;
        int i4 = 2;
        int i5 = 3;
        int i6 = 0;
        int i7 = 1;
        if (!rj8Var.enableAndroidTextMeasurementOptimizations()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            ArrayList arrayList = new ArrayList();
            int c = j56Var2.getC();
            int i8 = 0;
            while (i8 < c) {
                j56 j56VarD = j56Var2.d(i8);
                int length = spannableStringBuilder.length();
                e9a e9aVarO = f6c.o(j56VarD.d(5));
                aba abaVar = TextTransform.Companion;
                String string = j56VarD.getString(0);
                TextTransform textTransform = e9aVarO.k;
                abaVar.getClass();
                spannableStringBuilder.append((CharSequence) aba.a(string, textTransform));
                int length2 = spannableStringBuilder.length();
                int i9 = j56VarD.h(i7) ? j56VarD.getInt(i7) : -1;
                if (j56VarD.h(i4) && j56VarD.getBoolean(i4)) {
                    arrayList.add(new wf9(spannableStringBuilder.length() - i7, spannableStringBuilder.length(), new daa(i9, (int) jr0.V(j56VarD.getDouble(i5)), (int) jr0.V(j56VarD.getDouble(4)))));
                } else {
                    if (length2 >= length) {
                        ReactAccessibilityDelegate$Role reactAccessibilityDelegate$Role = e9aVarO.o;
                        if (reactAccessibilityDelegate$Role == null ? e9aVarO.n == ReactAccessibilityDelegate$AccessibilityRole.LINK : reactAccessibilityDelegate$Role == ReactAccessibilityDelegate$Role.LINK) {
                            if (rj8Var.enablePreparedTextLayout()) {
                                arrayList.add(new wf9(length, length2, new jj8(i8)));
                            } else {
                                arrayList.add(new wf9(length, length2, new gh8(i9)));
                            }
                        }
                        if (e9aVarO.b && (num2 = e9aVarO.t) != null) {
                            arrayList.add(new wf9(length, length2, new ReactForegroundColorSpan(num2.intValue())));
                        }
                        if (e9aVarO.e && (num = e9aVarO.u) != null) {
                            arrayList.add(new wf9(length, length2, new ReactBackgroundColorSpan(num.intValue())));
                        }
                        if (!Float.isNaN(e9aVarO.f)) {
                            arrayList.add(new wf9(length, length2, new zj8(e9aVarO.f)));
                        }
                        if (!Float.isNaN(e9aVarO.a())) {
                            arrayList.add(new wf9(length, length2, new ey1(e9aVarO.a())));
                        }
                        arrayList.add(new wf9(length, length2, new ReactAbsoluteSizeSpan(e9aVarO.g)));
                        if (e9aVarO.p != -1 || e9aVarO.q != -1 || e9aVarO.r != null) {
                            int i10 = e9aVarO.p;
                            int i11 = e9aVarO.q;
                            String str = e9aVarO.s;
                            String str2 = e9aVarO.r;
                            AssetManager assets = context.getAssets();
                            assets.getClass();
                            arrayList.add(new wf9(length, length2, new my1(i10, i11, str, str2, assets)));
                        }
                        if (e9aVarO.l) {
                            arrayList.add(new wf9(length, length2, new ReactUnderlineSpan()));
                        }
                        if (e9aVarO.m) {
                            arrayList.add(new wf9(length, length2, new ReactStrikethroughSpan()));
                        }
                        if ((e9aVarO.v != 0.0f || e9aVarO.w != 0.0f || e9aVarO.x != 0.0f) && Color.alpha(e9aVarO.y) != 0) {
                            arrayList.add(new wf9(length, length2, new yg9(e9aVarO.y, e9aVarO.v, e9aVarO.w, e9aVarO.x)));
                        }
                        if (!Float.isNaN(e9aVarO.a)) {
                            arrayList.add(new wf9(length, length2, new fy1(e9aVarO.a)));
                        }
                        if (rj8Var.enablePreparedTextLayout()) {
                            arrayList.add(new wf9(length, length2, new di8(i8)));
                            if (iArr != null) {
                                iArr[i8] = i9;
                            }
                        } else {
                            arrayList.add(new wf9(length, length2, new fl8(i9)));
                        }
                    }
                    i8++;
                    j56Var2 = j56Var;
                    i7 = i7;
                    i4 = 2;
                    i5 = 3;
                }
                i7 = i7;
                i8++;
                j56Var2 = j56Var;
                i7 = i7;
                i4 = 2;
                i5 = 3;
            }
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((wf9) arrayList.get((arrayList.size() - i12) - 1)).a(spannableStringBuilder, i12);
            }
            if (xl8Var != null) {
                xl8Var.onPostProcessSpannable(spannableStringBuilder);
            }
            return spannableStringBuilder;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<oaa> arrayList2 = new ArrayList(j56Var2.getC());
        int c2 = j56Var2.getC();
        int i13 = 0;
        while (i13 < c2) {
            j56 j56VarD2 = j56Var2.d(i13);
            e9a e9aVarO2 = f6c.o(j56VarD2.d(i2));
            aba abaVar2 = TextTransform.Companion;
            String string2 = j56VarD2.getString(i6);
            TextTransform textTransform2 = e9aVarO2.k;
            abaVar2.getClass();
            String strA = aba.a(string2, textTransform2);
            sb.append(strA);
            int length3 = strA.length();
            int i14 = j56VarD2.h(1) ? j56VarD2.getInt(1) : -1;
            boolean z = j56VarD2.h(2) && j56VarD2.getBoolean(2);
            double d = Double.NaN;
            double d2 = j56VarD2.h(3) ? j56VarD2.getDouble(3) : Double.NaN;
            if (j56VarD2.h(4)) {
                d = j56VarD2.getDouble(4);
            }
            arrayList2.add(new oaa(e9aVarO2, length3, i14, z, d2, d));
            i13++;
            i2 = 5;
            i6 = 0;
        }
        SpannableString spannableString = new SpannableString(sb);
        int i15 = 0;
        int i16 = 0;
        for (oaa oaaVar : arrayList2) {
            int i17 = i16 + 1;
            int i18 = oaaVar.b;
            int i19 = oaaVar.c;
            e9a e9aVar = oaaVar.a;
            int i20 = i18 + i15;
            int i21 = i15 == 0 ? 18 : 34;
            if (oaaVar.d) {
                spannableString.setSpan(new daa(i19, (int) jr0.V(oaaVar.e), (int) jr0.V(oaaVar.f)), i15, i20, i21);
            } else {
                ReactAccessibilityDelegate$Role reactAccessibilityDelegate$Role2 = e9aVar.o;
                if (reactAccessibilityDelegate$Role2 == null ? e9aVar.n == ReactAccessibilityDelegate$AccessibilityRole.LINK : reactAccessibilityDelegate$Role2 == ReactAccessibilityDelegate$Role.LINK) {
                    if (rj8Var.enablePreparedTextLayout()) {
                        spannableString.setSpan(new jj8(i16), i15, i20, i21);
                    } else {
                        spannableString.setSpan(new gh8(i19), i15, i20, i21);
                    }
                }
                if (e9aVar.b) {
                    Integer num3 = e9aVar.t;
                    spannableString.setSpan(num3 != null ? new ReactForegroundColorSpan(num3.intValue()) : null, i15, i20, i21);
                }
                if (e9aVar.e) {
                    Integer num4 = e9aVar.u;
                    spannableString.setSpan(num4 != null ? new ReactBackgroundColorSpan(num4.intValue()) : null, i15, i20, i21);
                }
                if (!Float.isNaN(e9aVar.f)) {
                    spannableString.setSpan(new zj8(e9aVar.f), i15, i20, i21);
                }
                if (!Float.isNaN(e9aVar.a())) {
                    spannableString.setSpan(new ey1(e9aVar.a()), i15, i20, i21);
                }
                spannableString.setSpan(new ReactAbsoluteSizeSpan(e9aVar.g), i15, i20, i21);
                if (e9aVar.p != i3 || e9aVar.q != i3 || e9aVar.r != null) {
                    int i22 = e9aVar.p;
                    int i23 = e9aVar.q;
                    String str3 = e9aVar.s;
                    String str4 = e9aVar.r;
                    AssetManager assets2 = context.getAssets();
                    assets2.getClass();
                    spannableString.setSpan(new my1(i22, i23, str3, str4, assets2), i15, i20, i21);
                }
                if (e9aVar.l) {
                    spannableString.setSpan(new ReactUnderlineSpan(), i15, i20, i21);
                }
                if (e9aVar.m) {
                    spannableString.setSpan(new ReactStrikethroughSpan(), i15, i20, i21);
                }
                if ((e9aVar.v != 0.0f || e9aVar.w != 0.0f || e9aVar.x != 0.0f) && Color.alpha(e9aVar.y) != 0) {
                    spannableString.setSpan(new yg9(e9aVar.y, e9aVar.v, e9aVar.w, e9aVar.x), i15, i20, i21);
                }
                if (!Float.isNaN(e9aVar.a)) {
                    spannableString.setSpan(new fy1(e9aVar.a), i15, i20, i21);
                }
                if (rj8Var.enablePreparedTextLayout()) {
                    spannableString.setSpan(new di8(i16), i15, i20, i21);
                    if (iArr != null) {
                        iArr[i16] = i19;
                    }
                } else {
                    spannableString.setSpan(new fl8(i19), i15, i20, i21);
                }
            }
            i16 = i17;
            i15 = i20;
            i3 = -1;
        }
        if (xl8Var != null) {
            xl8Var.onPostProcessSpannable(spannableString);
        }
        return spannableString;
    }

    public static Spannable h(Context context, j56 j56Var, xl8 xl8Var) {
        context.getClass();
        j56Var.getClass();
        if (!j56Var.h(3)) {
            return g(context, j56Var.d(2), xl8Var, null);
        }
        Object obj = b.get(Integer.valueOf(j56Var.getInt(3)));
        if (obj != null) {
            return (Spannable) obj;
        }
        j2b.h("Required value was null.");
        return null;
    }

    public static Layout.Alignment i(j56 j56Var, Spannable spannable, String str) {
        boolean z = l(j56Var) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (str == null) {
            return alignment;
        }
        if (str.equals(TtmlNode.CENTER)) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (str.equals(TtmlNode.RIGHT)) {
            return z ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return alignment;
    }

    public static String j(j56 j56Var) {
        if (!j56Var.h(2)) {
            return null;
        }
        j56 j56VarD = j56Var.d(2);
        if (j56VarD.getC() == 0) {
            return null;
        }
        j56 j56VarD2 = j56VarD.d(0).d(5);
        if (j56VarD2.h(12)) {
            return j56VarD2.getString(12);
        }
        return null;
    }

    public static BoringLayout.Metrics k(Spannable spannable, TextPaint textPaint) {
        return Build.VERSION.SDK_INT < 33 ? BoringLayout.isBoring(spannable, textPaint) : BoringLayout.isBoring(spannable, textPaint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r3.equals("ltr") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r3.equals(com.google.android.gms.ads.AdError.UNDEFINED_DOMAIN) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean l(defpackage.j56 r3) {
        /*
            r3.getClass()
            r0 = 2
            boolean r1 = r3.h(r0)
            r2 = 0
            if (r1 != 0) goto Lc
            goto L5d
        Lc:
            j56 r3 = r3.d(r0)
            int r0 = r3.getC()
            if (r0 != 0) goto L17
            goto L5d
        L17:
            j56 r3 = r3.d(r2)
            r0 = 5
            j56 r3 = r3.d(r0)
            r0 = 23
            boolean r1 = r3.h(r0)
            if (r1 != 0) goto L29
            goto L5d
        L29:
            java.lang.String r3 = r3.getString(r0)
            int r0 = r3.hashCode()
            r1 = -1038130864(0xffffffffc21f6150, float:-39.84503)
            if (r0 == r1) goto L55
            r1 = 107498(0x1a3ea, float:1.50637E-40)
            if (r0 == r1) goto L4c
            r1 = 113258(0x1ba6a, float:1.58708E-40)
            if (r0 == r1) goto L41
            goto L5e
        L41:
            java.lang.String r0 = "rtl"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4a
            goto L5e
        L4a:
            r3 = 1
            return r3
        L4c:
            java.lang.String r0 = "ltr"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L5d
            goto L5e
        L55:
            java.lang.String r0 = "undefined"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L5e
        L5d:
            return r2
        L5e:
            java.lang.String r0 = "Invalid layoutDirection: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            defpackage.xi3.o(r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qaa.l(j56):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    public static int m(Layout layout, Spanned spanned, float f, int i2, int i3, float f2, b39 b39Var) {
        float lineRight;
        int iNextSpanTransition = spanned.nextSpanTransition(i3, spanned.length(), daa.class);
        daa[] daaVarArr = (daa[]) spanned.getSpans(i3, iNextSpanTransition, daa.class);
        if (daaVarArr.length == 0) {
            b39Var.a = false;
            return iNextSpanTransition;
        }
        yzb.d(daaVarArr.length == 1);
        daa daaVar = daaVarArr[0];
        int spanStart = spanned.getSpanStart(daaVar);
        int lineForOffset = layout.getLineForOffset(spanStart);
        boolean z = layout.getEllipsisCount(lineForOffset) > 0;
        if (lineForOffset > i2) {
            b39Var.b = Float.NaN;
            b39Var.c = Float.NaN;
        } else {
            if (z) {
                if (spanStart >= layout.getEllipsisStart(lineForOffset) + layout.getLineStart(lineForOffset)) {
                    b39Var.b = Float.NaN;
                    b39Var.c = Float.NaN;
                }
            }
            float f3 = daaVar.b;
            float f4 = daaVar.c;
            boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
            boolean z2 = layout.getParagraphDirection(lineForOffset) == -1;
            rj8 rj8Var = d12.c;
            if (rj8Var.disableOldAndroidAttachmentMetricsWorkarounds() || spanStart != spanned.length() - 1) {
                float primaryHorizontal = z2 == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart);
                lineRight = (rj8Var.disableOldAndroidAttachmentMetricsWorkarounds() || !z2 || zIsRtlCharAt) ? primaryHorizontal : f - (layout.getLineRight(lineForOffset) - primaryHorizontal);
                if (zIsRtlCharAt) {
                    lineRight -= f3;
                }
            } else {
                lineRight = z2 ? f - ((spanned.length() <= 0 || spanned.charAt(layout.getLineEnd(lineForOffset) - 1) != '\n') ? layout.getLineWidth(lineForOffset) : layout.getLineMax(lineForOffset)) : layout.getLineRight(lineForOffset) - f3;
            }
            b39Var.b = layout.getLineBaseline(lineForOffset) - f4;
            b39Var.c = lineRight;
        }
        b39Var.b += f2;
        b39Var.a = true;
        b39Var.d = daaVar.b;
        b39Var.e = daaVar.c;
        return iNextSpanTransition;
    }

    public static void n(TextPaint textPaint, e9a e9aVar, Context context) {
        int i2 = e9aVar.g;
        if (i2 != -1) {
            textPaint.setTextSize(i2);
        }
        int i3 = e9aVar.p;
        if (i3 == -1 && e9aVar.q == -1 && e9aVar.r == null) {
            return;
        }
        int i4 = e9aVar.q;
        String str = e9aVar.r;
        AssetManager assets = context.getAssets();
        assets.getClass();
        Typeface typefaceF = iw6.f(null, i3, i4, str, assets);
        textPaint.setTypeface(typefaceF);
        int i5 = e9aVar.p;
        if (i5 == -1 || i5 == typefaceF.getStyle()) {
            return;
        }
        int i6 = e9aVar.p & (~typefaceF.getStyle());
        textPaint.setFakeBoldText((i6 & 1) != 0);
        textPaint.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
    }
}
