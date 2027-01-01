package defpackage;

import android.text.SpannableStringBuilder;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;
import com.facebook.react.views.text.TextTransform;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ch8 extends mp5 {
    public boolean B;
    public int C;
    public boolean D;
    public int E;
    public ReactAccessibilityDelegate$AccessibilityRole F;
    public ReactAccessibilityDelegate$Role G;
    public int K;
    public String N;
    public String O;
    public boolean Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public boolean W;
    public boolean X;
    public boolean Y;
    public HashMap Z;
    public final xl8 z;
    public final f9a A = new f9a();
    public int H = -1;
    public int I = 1;
    public int J = 0;
    public int L = -1;
    public int M = -1;
    public boolean P = true;
    public int V = 1426063360;

    public ch8(xl8 xl8Var) {
        this.z = xl8Var;
    }

    public final SpannableStringBuilder I(ch8 ch8Var, String str, boolean z, nx6 nx6Var) {
        int i2;
        f9a f9aVar = ch8Var.A;
        if (z && nx6Var == null) {
            j2b.h("nativeViewHierarchyOptimizer is required when inline views are supported");
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        HashMap map = z ? new HashMap() : null;
        if (str != null) {
            aba abaVar = TextTransform.Companion;
            TextTransform textTransform = f9aVar.f;
            abaVar.getClass();
            spannableStringBuilder.append((CharSequence) aba.a(str, textTransform));
        }
        f94.g(ch8Var, spannableStringBuilder, arrayList, null, z, map, 0);
        ch8Var.Y = false;
        ch8Var.Z = map;
        int size = arrayList.size();
        float f = Float.NaN;
        for (int i3 = 0; i3 < size; i3++) {
            wf9 wf9Var = (wf9) arrayList.get((arrayList.size() - i3) - 1);
            al8 al8Var = wf9Var.c;
            boolean z2 = al8Var instanceof caa;
            if (z2 || (al8Var instanceof daa)) {
                if (z2) {
                    i2 = ((t34) ((caa) al8Var)).j;
                    ch8Var.Y = true;
                } else {
                    daa daaVar = (daa) al8Var;
                    int i4 = daaVar.c;
                    if (map == null) {
                        j2b.h("Required value was null.");
                        return null;
                    }
                    yk8 yk8Var = (yk8) map.get(Integer.valueOf(daaVar.a));
                    if (yk8Var == null) {
                        j2b.h("Required value was null.");
                        return null;
                    }
                    if (nx6Var == null) {
                        j2b.h("Required value was null.");
                        return null;
                    }
                    zk8 zk8Var = (zk8) yk8Var;
                    if (zk8Var.j) {
                        nx6Var.h(yk8Var, null);
                    }
                    zk8Var.f4745i = ch8Var;
                    i2 = i4;
                }
                if (Float.isNaN(f) || i2 > f) {
                    f = i2;
                }
            }
            wf9Var.a(spannableStringBuilder, i3);
        }
        f9aVar.e = f;
        xl8 xl8Var = this.z;
        if (xl8Var != null) {
            xl8Var.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    @dk8(name = "adjustsFontSizeToFit")
    public final void setAdjustFontSizeToFit(boolean z) {
        if (z != this.Q) {
            this.Q = z;
            r();
        }
    }

    @dk8(defaultBoolean = true, name = "allowFontScaling")
    public final void setAllowFontScaling(boolean z) {
        f9a f9aVar = this.A;
        if (z != f9aVar.a) {
            f9aVar.a = z;
            r();
        }
    }

    @dk8(customType = "Color", name = TtmlNode.ATTR_TTS_COLOR)
    public final void setColor(@Nullable Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            this.B = true;
            this.C = iIntValue;
        }
        r();
    }

    @dk8(name = TtmlNode.ATTR_TTS_FONT_FAMILY)
    public final void setFontFamily(@Nullable String str) {
        this.N = str;
        r();
    }

    @dk8(defaultFloat = Float.NaN, name = TtmlNode.ATTR_TTS_FONT_SIZE)
    public final void setFontSize(float f) {
        this.A.b = f;
        r();
    }

    @dk8(name = TtmlNode.ATTR_TTS_FONT_STYLE)
    public final void setFontStyle(@Nullable String str) {
        int iP = iw6.P(str);
        if (iP != this.L) {
            this.L = iP;
            r();
        }
    }

    @dk8(name = "fontVariant")
    public final void setFontVariant(@Nullable ReadableArray readableArray) {
        String strQ = iw6.Q(readableArray);
        if (Intrinsics.b(strQ, this.O)) {
            return;
        }
        this.O = strQ;
        r();
    }

    @dk8(name = TtmlNode.ATTR_TTS_FONT_WEIGHT)
    public final void setFontWeight(@Nullable String str) {
        int iR = iw6.R(str);
        if (iR != this.M) {
            this.M = iR;
            r();
        }
    }

    @dk8(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(boolean z) {
        this.P = z;
    }

    @dk8(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(float f) {
        this.A.d = f;
        r();
    }

    @dk8(defaultFloat = Float.NaN, name = "lineHeight")
    public final void setLineHeight(float f) {
        this.A.c = f;
        r();
    }

    @dk8(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public final void setMaxFontSizeMultiplier(float f) {
        f9a f9aVar = this.A;
        if (f == f9aVar.g) {
            return;
        }
        f9aVar.e(f);
        r();
    }

    @dk8(name = "minimumFontScale")
    public final void setMinimumFontScale(float f) {
        if (f == this.R) {
            return;
        }
        this.R = f;
        r();
    }

    @dk8(defaultInt = -1, name = "numberOfLines")
    public final void setNumberOfLines(int i2) {
        if (i2 == 0) {
            i2 = -1;
        }
        this.H = i2;
        r();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
    
        if (r6.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT) == false) goto L27;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @defpackage.dk8(name = com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_TEXT_ALIGN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlign(@org.jetbrains.annotations.Nullable java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "justify"
            boolean r0 = r0.equals(r6)
            r1 = 3
            r2 = 1
            r3 = 26
            if (r0 == 0) goto L15
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r3) goto L12
            r5.J = r2
        L12:
            r5.K = r1
            goto L5b
        L15:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            if (r0 < r3) goto L1c
            r5.J = r4
        L1c:
            if (r6 == 0) goto L56
            int r0 = r6.hashCode()
            switch(r0) {
                case -1364013995: goto L43;
                case 3005871: goto L3a;
                case 3317767: goto L31;
                case 108511772: goto L26;
                default: goto L25;
            }
        L25:
            goto L4b
        L26:
            java.lang.String r0 = "right"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L2f
            goto L4b
        L2f:
            r1 = 5
            goto L59
        L31:
            java.lang.String r0 = "left"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L59
            goto L4b
        L3a:
            java.lang.String r0 = "auto"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L56
            goto L4b
        L43:
            java.lang.String r0 = "center"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L58
        L4b:
            java.lang.String r0 = "Invalid textAlign: "
            java.lang.String r6 = r0.concat(r6)
            java.lang.String r0 = "ReactNative"
            defpackage.xi3.o(r0, r6)
        L56:
            r1 = r4
            goto L59
        L58:
            r1 = r2
        L59:
            r5.K = r1
        L5b:
            r5.r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch8.setTextAlign(java.lang.String):void");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    @dk8(name = "textBreakStrategy")
    public void setTextBreakStrategy(@Nullable String str) {
        int i2 = 1;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1924829944) {
                if (iHashCode != -902286926) {
                    if (iHashCode != 336871677 || !str.equals("highQuality")) {
                        xi3.o("ReactNative", "Invalid textBreakStrategy: ".concat(str));
                    }
                } else if (str.equals("simple")) {
                    i2 = 0;
                } else {
                    xi3.o("ReactNative", "Invalid textBreakStrategy: ".concat(str));
                }
            } else if (str.equals("balanced")) {
                i2 = 2;
            } else {
                xi3.o("ReactNative", "Invalid textBreakStrategy: ".concat(str));
            }
        }
        this.I = i2;
        r();
    }

    @dk8(name = "textDecorationLine")
    public final void setTextDecorationLine(@Nullable String str) {
        Collection collectionL0;
        this.W = false;
        this.X = false;
        if (str != null) {
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 0, 6, null);
            if (listSplit$default.isEmpty()) {
                collectionL0 = EmptyList.INSTANCE;
                break;
            }
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collectionL0 = CollectionsKt.l0(listSplit$default, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    collectionL0 = EmptyList.INSTANCE;
                    break;
                }
            }
            for (String str2 : (String[]) collectionL0.toArray(new String[0])) {
                if (TtmlNode.UNDERLINE.equals(str2)) {
                    this.W = true;
                } else if ("line-through".equals(str2)) {
                    this.X = true;
                }
            }
        }
        r();
    }

    @dk8(customType = "Color", defaultInt = 1426063360, name = "textShadowColor")
    public final void setTextShadowColor(int i2) {
        if (i2 != this.V) {
            this.V = i2;
            r();
        }
    }

    @dk8(name = "textShadowOffset")
    public final void setTextShadowOffset(@Nullable ReadableMap readableMap) {
        this.S = 0.0f;
        this.T = 0.0f;
        if (readableMap != null) {
            if (readableMap.hasKey(TJAdUnitConstants.String.WIDTH) && !readableMap.isNull(TJAdUnitConstants.String.WIDTH)) {
                this.S = jr0.U((float) readableMap.getDouble(TJAdUnitConstants.String.WIDTH));
            }
            if (readableMap.hasKey(TJAdUnitConstants.String.HEIGHT) && !readableMap.isNull(TJAdUnitConstants.String.HEIGHT)) {
                this.T = jr0.U((float) readableMap.getDouble(TJAdUnitConstants.String.HEIGHT));
            }
        }
        r();
    }

    @dk8(defaultInt = 1, name = "textShadowRadius")
    public final void setTextShadowRadius(float f) {
        if (f == this.U) {
            return;
        }
        this.U = f;
        r();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    @dk8(name = "textTransform")
    public final void setTextTransform(@Nullable String str) {
        TextTransform textTransform;
        if (str != null) {
            switch (str) {
                case "capitalize":
                    textTransform = TextTransform.CAPITALIZE;
                    break;
                case "lowercase":
                    textTransform = TextTransform.LOWERCASE;
                    break;
                case "none":
                    textTransform = TextTransform.NONE;
                    break;
                case "uppercase":
                    textTransform = TextTransform.UPPERCASE;
                    break;
                default:
                    xi3.o("ReactNative", "Invalid textTransform: ".concat(str));
                    textTransform = TextTransform.UNSET;
                    break;
            }
        } else {
            textTransform = TextTransform.UNSET;
        }
        this.A.f = textTransform;
        r();
    }

    @dk8(name = "accessibilityRole")
    public final void setAccessibilityRole(@Nullable String str) {
    }

    @dk8(customType = "Color", name = "backgroundColor")
    public final void setBackgroundColor(@Nullable Integer num) {
    }

    @dk8(name = "role")
    public final void setRole(@Nullable String str) {
    }
}
