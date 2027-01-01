package defpackage;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rl8 extends ch8 {
    public static final TextPaint c0 = new TextPaint(1);
    public SpannableStringBuilder a0;
    public boolean b0;

    public rl8(xl8 xl8Var) {
        super(xl8Var);
        ql8 ql8Var = new ql8(this);
        ql8 ql8Var2 = new ql8(this);
        C(ql8Var);
        e eVar = this.u;
        eVar.e = ql8Var2;
        YogaNative.jni_YGNodeSetHasBaselineFuncJNI(eVar.f, true);
    }

    public final Layout J(SpannableStringBuilder spannableStringBuilder, float f, YogaMeasureMode yogaMeasureMode) {
        Layout.Alignment alignment;
        float fCeil = f;
        float fA = this.A.a();
        TextPaint textPaint = c0;
        textPaint.setTextSize(fA);
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(spannableStringBuilder, textPaint);
        float desiredWidth = metricsIsBoring == null ? Layout.getDesiredWidth(spannableStringBuilder, textPaint) : Float.NaN;
        boolean z = yogaMeasureMode == YogaMeasureMode.UNDEFINED || fCeil < 0.0f;
        e eVar = this.u;
        YogaDirection yogaDirectionA = eVar.a();
        YogaDirection yogaDirection = YogaDirection.RTL;
        int i2 = this.K;
        if (yogaDirectionA == yogaDirection) {
            if (i2 == 3) {
                i2 = 5;
            } else if (i2 == 5) {
                i2 = 3;
            }
        }
        if (eVar.a() == yogaDirection) {
            if (i2 == 3) {
                i2 = 5;
            } else if (i2 == 5) {
                i2 = 3;
            }
        }
        if (i2 != 1) {
            alignment = (i2 == 3 || i2 != 5) ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        if (metricsIsBoring == null && (z || (!c0.t(desiredWidth) && desiredWidth <= fCeil))) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, (int) Math.ceil(desiredWidth)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(this.P).setBreakStrategy(this.I).setHyphenationFrequency(0);
            hyphenationFrequency.getClass();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26) {
                hyphenationFrequency.setJustificationMode(this.J);
            }
            if (i3 >= 28) {
                hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
            }
            StaticLayout staticLayoutBuild = hyphenationFrequency.build();
            staticLayoutBuild.getClass();
            return staticLayoutBuild;
        }
        if (metricsIsBoring != null && (z || metricsIsBoring.width <= fCeil)) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannableStringBuilder, textPaint, (int) Math.max(metricsIsBoring.width, 0.0d), alignment, 1.0f, 0.0f, metricsIsBoring, this.P);
            boringLayoutMake.getClass();
            return boringLayoutMake;
        }
        Layout.Alignment alignment2 = alignment;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 > 29) {
            fCeil = (float) Math.ceil(fCeil);
        }
        StaticLayout.Builder hyphenationFrequency2 = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, (int) fCeil).setAlignment(alignment2).setLineSpacing(0.0f, 1.0f).setIncludePad(this.P).setBreakStrategy(this.I).setHyphenationFrequency(0);
        hyphenationFrequency2.getClass();
        if (i4 >= 26) {
            hyphenationFrequency2.setJustificationMode(this.J);
        }
        if (i4 >= 28) {
            hyphenationFrequency2.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout staticLayoutBuild2 = hyphenationFrequency2.build();
        staticLayoutBuild2.getClass();
        return staticLayoutBuild2;
    }

    @Override // defpackage.zk8, defpackage.yk8
    public final ArrayList d() {
        HashMap map = this.Z;
        if (map != null && !map.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = this.a0;
            if (spannableStringBuilder != null) {
                daa[] daaVarArr = (daa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), daa.class);
                ArrayList arrayList = new ArrayList();
                f1 f1VarM = mq5.M(daaVarArr);
                while (f1VarM.hasNext()) {
                    daa daaVar = (daa) f1VarM.next();
                    HashMap map2 = this.Z;
                    yk8 yk8Var = map2 != null ? (yk8) map2.get(Integer.valueOf(daaVar.a)) : null;
                    if (yk8Var == null) {
                        j2b.h("Child is null");
                        return null;
                    }
                    ((zk8) yk8Var).h(Float.NaN, Float.NaN);
                    arrayList.add(yk8Var);
                }
                return arrayList;
            }
            j2b.h("Spannable element has not been prepared in onBeforeLayout");
        }
        return null;
    }

    @Override // defpackage.zk8, defpackage.yk8
    public final void e(nx6 nx6Var) {
        nx6Var.getClass();
        this.a0 = I(this, null, true, nx6Var);
        r();
    }

    @Override // defpackage.zk8
    public final void r() {
        super.r();
        i();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // defpackage.zk8
    public final void s(zoa zoaVar) {
        zoaVar.getClass();
        SpannableStringBuilder spannableStringBuilder = this.a0;
        if (spannableStringBuilder == null) {
            return;
        }
        boolean z = this.Y;
        float fN = n(4);
        int i2 = 1;
        float fN2 = n(1);
        float fN3 = n(5);
        int i3 = 3;
        float fN4 = n(3);
        e eVar = this.u;
        YogaDirection yogaDirectionA = eVar.a();
        YogaDirection yogaDirection = YogaDirection.RTL;
        int i4 = this.K;
        if (yogaDirectionA == yogaDirection) {
            if (i4 == 3) {
                i4 = 5;
            } else if (i4 == 5) {
                i4 = 3;
            }
        }
        if (eVar.a() != yogaDirection) {
            i3 = i4;
        } else if (i4 == 3) {
            i3 = 5;
        } else if (i4 != 5) {
            i3 = i4;
        }
        zoaVar.f4751h.add(new xoa(zoaVar, this.a, new sl8(spannableStringBuilder, -1, z, fN, fN2, fN3, fN4, i3, this.I, this.J), i2));
    }

    @dk8(name = "onTextLayout")
    public final void setShouldNotifyOnTextLayout(boolean z) {
        this.b0 = z;
    }
}
