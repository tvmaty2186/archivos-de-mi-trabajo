package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.view.View;
import com.facebook.react.fabric.StateWrapperImpl;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.style.Overflow;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.abc;
import defpackage.bl8;
import defpackage.c68;
import defpackage.d7b;
import defpackage.dk8;
import defpackage.dv9;
import defpackage.ek8;
import defpackage.hw6;
import defpackage.il1;
import defpackage.ji7;
import defpackage.lu0;
import defpackage.mp5;
import defpackage.pj8;
import defpackage.pq4;
import defpackage.pv9;
import defpackage.qba;
import defpackage.qhc;
import defpackage.sq0;
import defpackage.t76;
import defpackage.ul8;
import defpackage.vl8;
import defpackage.vq5;
import defpackage.xl8;
import defpackage.y5a;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 Y2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u00042\u00020\u0005:\u0001ZB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0007¢\u0006\u0004\b,\u0010*J!\u0010/\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b7\u0010&J'\u00109\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00108\u001a\u000202H\u0007¢\u0006\u0004\b9\u00105J)\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010<\u001a\u00020'H\u0007¢\u0006\u0004\b=\u0010*J7\u0010B\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020-H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030DH\u0016¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u0010I\u001a\u00020H2\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020-2\u0006\u0010G\u001a\u00020\u0002H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020'H\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00112\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010X¨\u0006["}, d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Lmp5;", "Lpq4;", "Lxl8;", "reactTextViewManagerCallback", "<init>", "(Lxl8;)V", "Lqba;", "reactContext", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "prepareToRecycleView", "(Lqba;Lcom/facebook/react/views/text/PreparedLayoutTextView;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "getName", "()Ljava/lang/String;", "", "updateViewAccessibility", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)V", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "extraData", "updateExtraData", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Object;)V", "Lbl8;", "props", "Lpv9;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Lbl8;Lpv9;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "overflow", "setOverflow", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/String;)V", "", "accessible", "setAccessible", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Z)V", "isSelectable", "setSelectable", "", TtmlNode.ATTR_TTS_COLOR, "setSelectionColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Integer;)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IF)V", "borderStyle", "setBorderStyle", TJAdUnitConstants.String.WIDTH, "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;ILjava/lang/Integer;)V", "disabled", "setDisabled", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IIII)V", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "parent", "Landroid/view/View;", "child", "addView", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Landroid/view/View;I)V", "getChildAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)Landroid/view/View;", "removeViewAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)V", "getChildCount", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)I", "needsCustomLayoutForChildren", "()Z", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "Lxl8;", "Companion", "c68", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "RCTText")
public final class PreparedLayoutTextViewManager extends BaseViewManager<PreparedLayoutTextView, mp5> implements pq4, xl8 {

    @NotNull
    public static final c68 Companion = new c68();

    @NotNull
    public static final String REACT_CLASS = "RCTText";

    @Nullable
    private final xl8 reactTextViewManagerCallback;

    public /* synthetic */ PreparedLayoutTextViewManager(xl8 xl8Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : xl8Var);
    }

    @Override // defpackage.pq4
    public void addView(@NotNull PreparedLayoutTextView parent, @NotNull View child, int index) {
        parent.getClass();
        child.getClass();
        parent.addView(child, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public PreparedLayoutTextView createViewInstance(@NotNull qba context) {
        context.getClass();
        PreparedLayoutTextView preparedLayoutTextView = new PreparedLayoutTextView(context);
        EmptyList emptyList = EmptyList.INSTANCE;
        preparedLayoutTextView.a = emptyList;
        preparedLayoutTextView.overflow = Overflow.HIDDEN;
        preparedLayoutTextView.a = emptyList;
        preparedLayoutTextView.b = null;
        preparedLayoutTextView.setPreparedLayout(null);
        preparedLayoutTextView.setWillNotDraw(false);
        return preparedLayoutTextView;
    }

    @Override // defpackage.pq4
    @Nullable
    public View getChildAt(@NotNull PreparedLayoutTextView parent, int index) {
        parent.getClass();
        return parent.getChildAt(index);
    }

    @Override // defpackage.pq4
    public int getChildCount(@NotNull PreparedLayoutTextView parent) {
        parent.getClass();
        return parent.getChildCount();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topTextLayout", t76.c(new Pair("registrationName", "onTextLayout")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return "RCTText";
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Class<? extends mp5> getShadowNodeClass() {
        return mp5.class;
    }

    @Override // defpackage.rq4
    public boolean needsCustomLayoutForChildren() {
        return false;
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
    public PreparedLayoutTextView prepareToRecycleView(@NotNull qba reactContext, @NotNull PreparedLayoutTextView view) {
        reactContext.getClass();
        view.getClass();
        PreparedLayoutTextView preparedLayoutTextView = (PreparedLayoutTextView) super.prepareToRecycleView(reactContext, view);
        if (preparedLayoutTextView != null) {
            preparedLayoutTextView.a = EmptyList.INSTANCE;
            preparedLayoutTextView.b = null;
            preparedLayoutTextView.setPreparedLayout(null);
            if (preparedLayoutTextView.getBackground() instanceof il1) {
                Drawable background = preparedLayoutTextView.getBackground();
                background.getClass();
                preparedLayoutTextView.setBackground(((il1) background).b);
            }
            preparedLayoutTextView.setOverflow(Overflow.HIDDEN);
        }
        return preparedLayoutTextView;
    }

    @Override // defpackage.pq4
    public /* bridge */ /* synthetic */ void removeAllViews(@NotNull View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.pq4
    public void removeViewAt(@NotNull PreparedLayoutTextView parent, int index) {
        parent.getClass();
        parent.removeViewAt(index);
    }

    @dk8(name = "accessible")
    public final void setAccessible(@NotNull PreparedLayoutTextView view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @ek8(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public final void setBorderColor(@NotNull PreparedLayoutTextView view, int index, @Nullable Integer color) {
        view.getClass();
        lu0.o0(view, LogicalEdge.values()[index], color);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(@NotNull PreparedLayoutTextView view, int index, float borderRadius) {
        view.getClass();
        lu0.p0(view, BorderRadiusProp.values()[index], Float.isNaN(borderRadius) ? null : new vq5(borderRadius, LengthPercentageType.POINT));
    }

    @dk8(name = "borderStyle")
    public final void setBorderStyle(@NotNull PreparedLayoutTextView view, @Nullable String borderStyle) {
        BorderStyle borderStyleA;
        view.getClass();
        if (borderStyle == null) {
            borderStyleA = null;
        } else {
            BorderStyle.Companion.getClass();
            borderStyleA = sq0.a(borderStyle);
        }
        lu0.q0(view, borderStyleA);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public final void setBorderWidth(@NotNull PreparedLayoutTextView view, int index, float width) {
        view.getClass();
        lu0.r0(view, LogicalEdge.values()[index], Float.valueOf(width));
    }

    @dk8(defaultBoolean = false, name = "disabled")
    public final void setDisabled(@NotNull PreparedLayoutTextView view, boolean disabled) {
        view.getClass();
        view.setEnabled(!disabled);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    @dk8(name = "overflow")
    public final void setOverflow(@NotNull PreparedLayoutTextView view, @Nullable String overflow) {
        Overflow overflowA;
        view.getClass();
        if (overflow != null) {
            Overflow.Companion.getClass();
            overflowA = ji7.a(overflow);
            if (overflowA == null) {
                overflowA = Overflow.HIDDEN;
            }
        } else {
            overflowA = Overflow.HIDDEN;
        }
        view.setOverflow(overflowA);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(@NotNull PreparedLayoutTextView view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    @dk8(defaultBoolean = false, name = "selectable")
    public final void setSelectable(@NotNull PreparedLayoutTextView view, boolean isSelectable) {
        view.getClass();
    }

    @dk8(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(@NotNull PreparedLayoutTextView view, @Nullable Integer color) {
        view.getClass();
        if (color != null) {
            view.setSelectionColor(color);
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setSelectionColor(Integer.valueOf(qhc.B(context)));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(@NotNull PreparedLayoutTextView view, @NotNull Object extraData) throws Exception {
        view.getClass();
        extraData.getClass();
        y5a y5aVar = new y5a("PreparedLayoutTextViewManager.updateExtraData");
        try {
            PreparedLayout preparedLayout = (PreparedLayout) extraData;
            Layout layout = preparedLayout.a;
            view.setPreparedLayout(preparedLayout);
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                text.getClass();
                ul8 ul8Var = new ul8((Spanned) text);
                if (ul8Var.a.size() <= 0) {
                    ul8Var = null;
                }
                view.setTag(R.id.accessibility_links, ul8Var);
                int i2 = vl8.y;
                d7b.o(view, new vl8(view, view.getImportantForAccessibility(), view.isFocusable()));
            }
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
    public Object updateState(@NotNull PreparedLayoutTextView view, @NotNull bl8 props, @NotNull pv9 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        StateWrapperImpl stateWrapperImpl = stateWrapper instanceof StateWrapperImpl ? (StateWrapperImpl) stateWrapper : null;
        if (stateWrapperImpl != null) {
            return stateWrapperImpl.getStateDataReference();
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(@NotNull PreparedLayoutTextView view) {
        view.getClass();
        int i2 = vl8.y;
        hw6.n0(view, view.getImportantForAccessibility(), view.isFocusable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreparedLayoutTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PreparedLayoutTextViewManager(@Nullable xl8 xl8Var) {
        this.reactTextViewManagerCallback = xl8Var;
        setupViewRecycling();
    }
}
