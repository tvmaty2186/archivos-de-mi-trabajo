package com.facebook.react.views.text;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextDirectionHeuristics;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.style.Overflow;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.bl8;
import defpackage.caa;
import defpackage.d12;
import defpackage.d7b;
import defpackage.dk8;
import defpackage.dv9;
import defpackage.hw6;
import defpackage.j56;
import defpackage.jm;
import defpackage.l2c;
import defpackage.lb0;
import defpackage.paa;
import defpackage.pj8;
import defpackage.pv9;
import defpackage.qaa;
import defpackage.qba;
import defpackage.qub;
import defpackage.rl8;
import defpackage.rq4;
import defpackage.sl8;
import defpackage.t76;
import defpackage.ul8;
import defpackage.vl8;
import defpackage.wl8;
import defpackage.xl8;
import defpackage.y5a;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001EB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010!\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b'\u0010\u001aJ\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J)\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J7\u0010;\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u00109\u001a\u0002062\u0006\u0010:\u001a\u000206H\u0016¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b>\u0010?R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0007¨\u0006F"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewManager;", "Lcom/facebook/react/views/text/ReactTextAnchorViewManager;", "Lrl8;", "Lrq4;", "Lxl8;", "reactTextViewManagerCallback", "<init>", "(Lxl8;)V", "Lcom/facebook/react/views/text/ReactTextView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lbl8;", "props", "Lj56;", "state", "", "getReactTextUpdate", "(Lcom/facebook/react/views/text/ReactTextView;Lbl8;Lj56;)Ljava/lang/Object;", "Lqba;", "reactContext", "prepareToRecycleView", "(Lqba;Lcom/facebook/react/views/text/ReactTextView;)Lcom/facebook/react/views/text/ReactTextView;", "", "getName", "()Ljava/lang/String;", "", "updateViewAccessibility", "(Lcom/facebook/react/views/text/ReactTextView;)V", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/text/ReactTextView;", "extraData", "updateExtraData", "(Lcom/facebook/react/views/text/ReactTextView;Ljava/lang/Object;)V", "createShadowNodeInstance", "()Lrl8;", "(Lxl8;)Lrl8;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "onAfterUpdateTransaction", "", "needsCustomLayoutForChildren", "()Z", "Lpv9;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/text/ReactTextView;Lbl8;Lpv9;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "(Lcom/facebook/react/views/text/ReactTextView;IIII)V", "overflow", "setOverflow", "(Lcom/facebook/react/views/text/ReactTextView;Ljava/lang/String;)V", "Lxl8;", "getReactTextViewManagerCallback", "()Lxl8;", "setReactTextViewManagerCallback", "Companion", "wl8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "RCTText")
public final class ReactTextViewManager extends ReactTextAnchorViewManager<rl8> implements rq4, xl8 {

    @NotNull
    public static final wl8 Companion = new wl8();

    @NotNull
    public static final String REACT_CLASS = "RCTText";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;

    @Nullable
    private xl8 reactTextViewManagerCallback;

    public ReactTextViewManager(@Nullable xl8 xl8Var) {
        this.reactTextViewManagerCallback = xl8Var;
        if (d12.c.enableViewRecyclingForText()) {
            setupViewRecycling();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    private final Object getReactTextUpdate(ReactTextView view, bl8 props, j56 state) {
        int i2;
        int i3;
        int i4;
        j56 j56VarD = state.d(0);
        j56 j56VarD2 = state.d(1);
        jm jmVar = qaa.a;
        Context context = view.getContext();
        context.getClass();
        Spannable spannableH = qaa.h(context, j56VarD, this.reactTextViewManagerCallback);
        view.setSpanned(spannableH);
        view.setMinimumFontSize((float) j56VarD2.getDouble(6));
        String string = j56VarD2.getString(2);
        if (string.equals("simple")) {
            i2 = 0;
        } else {
            i2 = string.equals("balanced") ? 2 : 1;
        }
        int i5 = Build.VERSION.SDK_INT;
        int justificationMode = i5 < 26 ? 0 : view.getJustificationMode();
        Layout.Alignment alignmentI = qaa.i(j56VarD, spannableH, qaa.j(j56VarD));
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannableH, 0, spannableH.length());
        int i6 = paa.$EnumSwitchMapping$0[alignmentI.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    l2c.g();
                    return null;
                }
                i3 = 1;
            } else if (zIsRtl) {
                i3 = 3;
            } else {
                i3 = 5;
            }
        } else if (zIsRtl) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        props.getClass();
        ReadableMap readableMap = props.a;
        if (readableMap.hasKey(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
            i4 = (!"justify".equals(readableMap.getString(TtmlNode.ATTR_TTS_TEXT_ALIGN)) || i5 < 26) ? 0 : 1;
        } else {
            i4 = justificationMode;
        }
        return new sl8(spannableH, -1, false, -1.0f, -1.0f, -1.0f, -1.0f, i3, i2, i4);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public rl8 createShadowNodeInstance() {
        return new rl8(this.reactTextViewManagerCallback);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactTextView createViewInstance(@NotNull qba context) {
        context.getClass();
        ReactTextView reactTextView = new ReactTextView(context);
        reactTextView.r = Overflow.VISIBLE;
        reactTextView.i();
        return reactTextView;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(t76.c(new Pair("topTextLayout", qub.n("registrationName", "onTextLayout"))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return "RCTText";
    }

    @Nullable
    public final xl8 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Class<rl8> getShadowNodeClass() {
        return rl8.class;
    }

    @Override // defpackage.rq4
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@NotNull ReactTextView view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        view.setEllipsize((view.f948i == Integer.MAX_VALUE || view.k) ? null : view.j);
    }

    @Override // defpackage.xl8
    public void onPostProcessSpannable(@NotNull Spannable text) {
        text.getClass();
        xl8 xl8Var = this.reactTextViewManagerCallback;
        if (xl8Var != null) {
            xl8Var.onPostProcessSpannable(text);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @Nullable
    public ReactTextView prepareToRecycleView(@NotNull qba reactContext, @NotNull ReactTextView view) {
        reactContext.getClass();
        view.getClass();
        ReactTextView reactTextView = (ReactTextView) super.prepareToRecycleView(reactContext, view);
        if (reactTextView != null) {
            reactTextView.j();
            setSelectionColor$ReactAndroid_release(reactTextView, null);
        }
        return reactTextView;
    }

    @dk8(name = "overflow")
    public final void setOverflow(@NotNull ReactTextView view, @Nullable String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(@NotNull ReactTextView view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    public final void setReactTextViewManagerCallback(@Nullable xl8 xl8Var) {
        this.reactTextViewManagerCallback = xl8Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(@NotNull ReactTextView view, @NotNull Object extraData) throws Exception {
        view.getClass();
        extraData.getClass();
        y5a y5aVar = new y5a("ReactTextViewManager.updateExtraData");
        try {
            sl8 sl8Var = (sl8) extraData;
            Spannable spannable = sl8Var.a;
            if (sl8Var.c) {
                int i2 = caa.a;
                lb0.Q(spannable, view);
            }
            view.setText(sl8Var);
            ul8 ul8Var = new ul8(spannable);
            if (ul8Var.a.size() <= 0) {
                ul8Var = null;
            }
            view.setTag(R.id.accessibility_links, ul8Var);
            int i3 = vl8.y;
            d7b.o(view, new vl8(view, view.getImportantForAccessibility(), view.isFocusable()));
            Unit unit = Unit.a;
            dv9.u(y5aVar);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(y5aVar, th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Object updateState(@NotNull ReactTextView view, @NotNull bl8 props, @NotNull pv9 stateWrapper) throws Exception {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        y5a y5aVar = new y5a("ReactTextViewManager.updateState");
        try {
            ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
            Object reactTextUpdate = stateDataMapBuffer != null ? getReactTextUpdate(view, props, stateDataMapBuffer) : null;
            dv9.u(y5aVar);
            return reactTextUpdate;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(y5aVar, th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(@NotNull ReactTextView view) {
        view.getClass();
        int i2 = vl8.y;
        hw6.n0(view, view.getImportantForAccessibility(), view.isFocusable());
    }

    @NotNull
    public final rl8 createShadowNodeInstance(@Nullable xl8 reactTextViewManagerCallback) {
        return new rl8(reactTextViewManagerCallback);
    }

    public /* synthetic */ ReactTextViewManager(xl8 xl8Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : xl8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
