package defpackage;

import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaNodeJNIBase;
import com.facebook.yoga.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ql8 implements c {
    public final /* synthetic */ rl8 a;

    public /* synthetic */ ql8(rl8 rl8Var) {
        this.a = rl8Var;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.facebook.yoga.c
    public long a(YogaNodeJNIBase yogaNodeJNIBase, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        float lineBottom;
        float fCeil = f;
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        rl8 rl8Var = this.a;
        SpannableStringBuilder spannableStringBuilder = rl8Var.a0;
        f9a f9aVar = rl8Var.A;
        if (spannableStringBuilder == null) {
            zg0.p("Spannable element has not been prepared in onBeforeLayout");
            return 0L;
        }
        Layout layoutJ = rl8Var.J(spannableStringBuilder, fCeil, yogaMeasureMode);
        int i2 = 0;
        if (rl8Var.Q) {
            int iA = f9aVar.a();
            int iA2 = f9aVar.a();
            float f3 = iA;
            int iMax = (int) Math.max(rl8Var.R * f3, jr0.U(4.0f));
            for (int i3 = -1; iA2 > iMax && ((rl8Var.H != i3 && layoutJ.getLineCount() > rl8Var.H) || (yogaMeasureMode2 != YogaMeasureMode.UNDEFINED && layoutJ.getHeight() > f2)); i3 = -1) {
                iA2 -= Math.max(1, (int) jr0.U(1.0f));
                float f4 = iA2 / f3;
                f1 f1VarM = mq5.M((ReactAbsoluteSizeSpan[]) spannableStringBuilder.getSpans(i2, spannableStringBuilder.length(), ReactAbsoluteSizeSpan.class));
                while (f1VarM.hasNext()) {
                    ReactAbsoluteSizeSpan reactAbsoluteSizeSpan = (ReactAbsoluteSizeSpan) f1VarM.next();
                    spannableStringBuilder.setSpan(new ReactAbsoluteSizeSpan((int) Math.max(reactAbsoluteSizeSpan.getSize() * f4, iMax)), spannableStringBuilder.getSpanStart(reactAbsoluteSizeSpan), spannableStringBuilder.getSpanEnd(reactAbsoluteSizeSpan), spannableStringBuilder.getSpanFlags(reactAbsoluteSizeSpan));
                    spannableStringBuilder.removeSpan(reactAbsoluteSizeSpan);
                    iA2 = iA2;
                    f4 = f4;
                }
                layoutJ = rl8Var.J(spannableStringBuilder, fCeil, yogaMeasureMode);
                i2 = 0;
            }
        }
        if (rl8Var.b0) {
            qba qbaVar = rl8Var.d;
            yzb.f(qbaVar);
            WritableArray writableArrayZ = sa2.z(spannableStringBuilder, layoutJ, qbaVar);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putArray("lines", writableArrayZ);
            if (qbaVar.a.hasActiveCatalystInstance()) {
                ((RCTEventEmitter) qbaVar.getJSModule(RCTEventEmitter.class)).receiveEvent(rl8Var.a, "topTextLayout", writableMapCreateMap);
            } else {
                ReactSoftExceptionLogger.logSoftException("ReactTextShadowNode", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
            }
        }
        int i4 = rl8Var.H;
        int lineCount = i4 == -1 ? layoutJ.getLineCount() : (int) Math.min(i4, layoutJ.getLineCount());
        if (yogaMeasureMode != YogaMeasureMode.EXACTLY) {
            float f5 = 0.0f;
            for (int i5 = 0; i5 < lineCount; i5++) {
                float lineWidth = (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(layoutJ.getLineEnd(i5) - 1) != '\n') ? layoutJ.getLineWidth(i5) : layoutJ.getLineMax(i5);
                if (lineWidth > f5) {
                    f5 = lineWidth;
                }
            }
            if (yogaMeasureMode != YogaMeasureMode.AT_MOST || f5 <= fCeil) {
                fCeil = f5;
            }
        }
        if (Build.VERSION.SDK_INT > 29) {
            fCeil = (float) Math.ceil(fCeil);
        }
        if (yogaMeasureMode2 != YogaMeasureMode.EXACTLY) {
            lineBottom = layoutJ.getLineBottom(lineCount - 1);
            if (yogaMeasureMode2 == YogaMeasureMode.AT_MOST && lineBottom > f2) {
                lineBottom = f2;
            }
        } else {
            lineBottom = f2;
        }
        return h1.u(fCeil, lineBottom);
    }
}
