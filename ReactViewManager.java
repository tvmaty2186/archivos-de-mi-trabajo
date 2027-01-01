package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BackgroundRepeatKeyword;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LinearGradient$Direction$KeywordType;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.style.RadialGradient$GradientSize$KeywordType;
import com.facebook.react.uimanager.style.RadialGradient$Shape;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJKeyValueStorageKt;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.tiktok.util.TTConst;
import defpackage.b72;
import defpackage.bm8;
import defpackage.cm8;
import defpackage.d12;
import defpackage.dk8;
import defpackage.e15;
import defpackage.e94;
import defpackage.ek8;
import defpackage.ff2;
import defpackage.h13;
import defpackage.j8c;
import defpackage.jr0;
import defpackage.l57;
import defpackage.lu0;
import defpackage.lz5;
import defpackage.nb0;
import defpackage.ob0;
import defpackage.oya;
import defpackage.pb0;
import defpackage.ph8;
import defpackage.pj8;
import defpackage.qb0;
import defpackage.qba;
import defpackage.rb0;
import defpackage.sb0;
import defpackage.sq0;
import defpackage.tb0;
import defpackage.us5;
import defpackage.ve9;
import defpackage.vq5;
import defpackage.vs5;
import defpackage.wf8;
import defpackage.ws5;
import defpackage.x18;
import defpackage.xf8;
import defpackage.xi3;
import defpackage.yf8;
import defpackage.za4;
import defpackage.zd1;
import defpackage.zf8;
import defpackage.zl8;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010%\n\u0002\b\u0012\b\u0017\u0018\u0000 k2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001lB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0010J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001a\u0010\u0014J!\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001c\u0010\u0014J!\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b#\u0010\"J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b$\u0010\"J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b%\u0010\"J\u001f\u0010&\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b&\u0010\"J'\u0010*\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(H\u0017¢\u0006\u0004\b*\u0010+J'\u0010*\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b*\u0010.J!\u00101\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010/H\u0017¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u00103\u001a\u00020(H\u0017¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010/H\u0017¢\u0006\u0004\b7\u00102J!\u0010:\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u000108H\u0017¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u000108H\u0017¢\u0006\u0004\b=\u0010;J\u001f\u0010?\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\rH\u0017¢\u0006\u0004\b?\u0010\u0010J'\u0010A\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020,H\u0017¢\u0006\u0004\bA\u0010.J)\u0010C\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001f2\b\u0010B\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\rH\u0017¢\u0006\u0004\bF\u0010\u0010J\u001f\u0010H\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\rH\u0017¢\u0006\u0004\bH\u0010\u0010J\u001f\u0010J\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\rH\u0017¢\u0006\u0004\bJ\u0010\u0010J!\u0010L\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010K\u001a\u0004\u0018\u00010/H\u0017¢\u0006\u0004\bL\u00102J\u001f\u0010N\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010M\u001a\u00020/H\u0017¢\u0006\u0004\bN\u00102J\u001f\u0010P\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010O\u001a\u00020,H\u0016¢\u0006\u0004\bP\u0010QJ+\u0010T\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u00112\b\u0010S\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020/H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00022\u0006\u0010X\u001a\u00020\u0005H\u0016¢\u0006\u0004\bY\u0010ZJ\u001b\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001f0[H\u0016¢\u0006\u0004\b\\\u0010]J)\u0010a\u001a\u00020\n2\u0006\u0010^\u001a\u00020\u00022\u0006\u0010_\u001a\u00020\u001f2\b\u0010`\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\ba\u0010bJ)\u0010a\u001a\u00020\n2\u0006\u0010^\u001a\u00020\u00022\u0006\u0010_\u001a\u00020/2\b\u0010`\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\ba\u0010cJ\u001b\u0010e\u001a\u00020\u001f*\u0002082\u0006\u0010d\u001a\u00020/H\u0002¢\u0006\u0004\be\u0010fJ!\u0010g\u001a\u00020\n2\u0006\u0010^\u001a\u00020\u00022\b\u0010`\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bg\u0010\u0014J!\u0010h\u001a\u00020\n2\u0006\u0010^\u001a\u00020\u00022\b\u0010`\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bh\u0010\u0014J\u0017\u0010i\u001a\u00020\n2\u0006\u0010^\u001a\u00020\u0002H\u0002¢\u0006\u0004\bi\u0010\fJ\u0017\u0010j\u001a\u00020\n2\u0006\u0010^\u001a\u00020\u0002H\u0002¢\u0006\u0004\bj\u0010\f¨\u0006m"}, d2 = {"Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lcom/facebook/react/views/view/ReactViewGroup;", "<init>", "()V", "Lqba;", "reactContext", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "prepareToRecycleView", "(Lqba;Lcom/facebook/react/views/view/ReactViewGroup;)Lcom/facebook/react/views/view/ReactViewGroup;", "", "onDropViewInstance", "(Lcom/facebook/react/views/view/ReactViewGroup;)V", "", "accessible", "setAccessible", "(Lcom/facebook/react/views/view/ReactViewGroup;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "nativeIds", "setAccessibilityOrder", "(Lcom/facebook/react/views/view/ReactViewGroup;Lcom/facebook/react/bridge/ReadableArray;)V", "hasTVPreferredFocus", "setTVPreferredFocus", "backgroundImage", "setBackgroundImage", "backgroundSize", "setBackgroundSize", "backgroundPosition", "setBackgroundPosition", "backgroundRepeat", "setBackgroundRepeat", "", "viewId", "nextFocusDown", "(Lcom/facebook/react/views/view/ReactViewGroup;I)V", "nextFocusForward", "nextFocusLeft", "nextFocusRight", "nextFocusUp", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "Lcom/facebook/react/bridge/Dynamic;", "rawBorderRadius", "setBorderRadius", "(Lcom/facebook/react/views/view/ReactViewGroup;ILcom/facebook/react/bridge/Dynamic;)V", "", "borderRadius", "(Lcom/facebook/react/views/view/ReactViewGroup;IF)V", "", "borderStyle", "setBorderStyle", "(Lcom/facebook/react/views/view/ReactViewGroup;Ljava/lang/String;)V", "hitSlop", "setHitSlop", "(Lcom/facebook/react/views/view/ReactViewGroup;Lcom/facebook/react/bridge/Dynamic;)V", "pointerEventsStr", "setPointerEvents", "Lcom/facebook/react/bridge/ReadableMap;", "background", "setNativeBackground", "(Lcom/facebook/react/views/view/ReactViewGroup;Lcom/facebook/react/bridge/ReadableMap;)V", "foreground", "setNativeForeground", "needsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", TJAdUnitConstants.String.WIDTH, "setBorderWidth", TtmlNode.ATTR_TTS_COLOR, "setBorderColor", "(Lcom/facebook/react/views/view/ReactViewGroup;ILjava/lang/Integer;)V", "collapsable", "setCollapsable", "collapsableChildren", "setCollapsableChildren", "focusable", "setFocusable", "overflow", "setOverflow", "backfaceVisibility", "setBackfaceVisibility", "opacity", "setOpacity", "(Lcom/facebook/react/views/view/ReactViewGroup;F)V", "transforms", "transformOrigin", "setTransformProperty", "(Lcom/facebook/react/views/view/ReactViewGroup;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/view/ReactViewGroup;", "", "getCommandsMap", "()Ljava/util/Map;", "root", "commandId", "args", "receiveCommand", "(Lcom/facebook/react/views/view/ReactViewGroup;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/view/ReactViewGroup;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", TJKeyValueStorageKt.KEY, "px", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I", "handleSetPressed", "handleHotspotUpdate", "handleFocus", "handleBlur", "Companion", "bm8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactViewManager.REACT_CLASS)
public class ReactViewManager extends ReactClippingViewManager<ReactViewGroup> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;

    @NotNull
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";

    @NotNull
    public static final String REACT_CLASS = "RCTView";

    @NotNull
    public static final bm8 Companion = new bm8();

    @NotNull
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    public ReactViewManager() {
        if (d12.c.enableViewRecyclingForView() && getClass().equals(ReactViewManager.class)) {
            setupViewRecycling();
        }
    }

    private final void handleBlur(ReactViewGroup root) {
        if (d12.c.enableImperativeFocus()) {
            root.d();
        }
    }

    private final void handleFocus(ReactViewGroup root) {
        if (d12.c.enableImperativeFocus()) {
            root.m();
        }
    }

    private final void handleHotspotUpdate(ReactViewGroup root, ReadableArray args) {
        if (args == null || args.size() != 2) {
            l57.y("Illegal number of arguments for 'updateHotspot' command");
        } else {
            root.drawableHotspotChanged(jr0.U((float) args.getDouble(0)), jr0.U((float) args.getDouble(1)));
        }
    }

    private final void handleSetPressed(ReactViewGroup root, ReadableArray args) {
        if (args == null || args.size() != 1) {
            l57.y("Illegal number of arguments for 'setPressed' command");
        } else {
            root.setPressed(args.getBoolean(0));
        }
    }

    private final int px(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return (int) jr0.U((float) readableMap.getDouble(str));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusable$lambda$2(ReactViewGroup reactViewGroup, View view) {
        Context context = reactViewGroup.getContext();
        context.getClass();
        EventDispatcher eventDispatcherS = jr0.s((ReactContext) context, reactViewGroup.getId());
        if (eventDispatcherS != null) {
            eventDispatcherS.d(new h13(jr0.x(reactViewGroup.getContext()), reactViewGroup.getId(), 7));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactViewGroup createViewInstance(@NotNull qba context) {
        context.getClass();
        return new ReactViewGroup(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Integer> getCommandsMap() {
        return b.i(new Pair(HOTSPOT_UPDATE_KEY, 1), new Pair("setPressed", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @dk8(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(@NotNull ReactViewGroup view, int viewId) {
        view.getClass();
        view.setNextFocusDownId(viewId);
    }

    @dk8(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(@NotNull ReactViewGroup view, int viewId) {
        view.getClass();
        view.setNextFocusForwardId(viewId);
    }

    @dk8(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(@NotNull ReactViewGroup view, int viewId) {
        view.getClass();
        view.setNextFocusLeftId(viewId);
    }

    @dk8(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(@NotNull ReactViewGroup view, int viewId) {
        view.getClass();
        view.setNextFocusRightId(viewId);
    }

    @dk8(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(@NotNull ReactViewGroup view, int viewId) {
        view.getClass();
        view.setNextFocusUpId(viewId);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(@NotNull ReactViewGroup view) {
        zl8 zl8Var;
        view.getClass();
        super.onDropViewInstance(view);
        Object systemService = view.getContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && (zl8Var = view.q) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(zl8Var);
        }
        view.q = null;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @Nullable
    public ReactViewGroup prepareToRecycleView(@NotNull qba reactContext, @NotNull ReactViewGroup view) {
        reactContext.getClass();
        view.getClass();
        view.setRemoveClippedSubviews(false);
        ReactViewGroup reactViewGroup = (ReactViewGroup) super.prepareToRecycleView(reactContext, view);
        if (reactViewGroup != null) {
            reactViewGroup.l();
        }
        return reactViewGroup;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(@NotNull ReactViewGroup root, @NotNull String commandId, @Nullable ReadableArray args) {
        root.getClass();
        commandId.getClass();
        switch (commandId.hashCode()) {
            case -1639565984:
                if (commandId.equals("setPressed")) {
                    handleSetPressed(root, args);
                    break;
                }
                break;
            case -399823752:
                if (commandId.equals(HOTSPOT_UPDATE_KEY)) {
                    handleHotspotUpdate(root, args);
                    break;
                }
                break;
            case 3027047:
                if (commandId.equals("blur")) {
                    handleBlur(root);
                    break;
                }
                break;
            case 97604824:
                if (commandId.equals("focus")) {
                    handleFocus(root);
                    break;
                }
                break;
        }
    }

    @dk8(name = "experimental_accessibilityOrder")
    public void setAccessibilityOrder(@NotNull ReactViewGroup view, @Nullable ReadableArray nativeIds) {
        view.getClass();
        if (d12.c.enableAccessibilityOrder()) {
            int childCount = view.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = view.getChildAt(i2);
                childAt.getClass();
                e94.l(childAt);
            }
            if (nativeIds == null) {
                view.setAxOrderList(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = nativeIds.size();
            for (int i3 = 0; i3 < size; i3++) {
                String string = nativeIds.getString(i3);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            view.setAxOrderList(arrayList);
        }
    }

    @dk8(name = "accessible")
    public void setAccessible(@NotNull ReactViewGroup view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @dk8(name = "backfaceVisibility")
    public void setBackfaceVisibility(@NotNull ReactViewGroup view, @NotNull String backfaceVisibility) {
        view.getClass();
        backfaceVisibility.getClass();
        view.setBackfaceVisibility(backfaceVisibility);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    /* JADX WARN: Code duplicated, block: B:197:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:71:0x0132  */
    /* JADX WARN: Code duplicated, block: B:87:0x016b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0190  */
    @dk8(customType = "BackgroundImage", name = "experimental_backgroundImage")
    public void setBackgroundImage(@NotNull ReactViewGroup view, @Nullable ReadableArray backgroundImage) {
        za4 ve9Var;
        ob0 ob0Var;
        RadialGradient$Shape radialGradient$Shape;
        Object obj;
        ve9 ve9Var2;
        ArrayList arrayList;
        vq5 vq5VarP;
        vq5 vq5VarP2;
        vq5 vq5VarP3;
        vq5 vq5VarP4;
        RadialGradient$GradientSize$KeywordType radialGradient$GradientSize$KeywordType;
        Object yf8Var;
        ReadableMap map;
        RadialGradient$Shape radialGradient$Shape2;
        Object vs5Var;
        ArrayList arrayList2;
        ReadableArray array;
        int size;
        int i2;
        ReadableMap map2;
        Integer color;
        LinearGradient$Direction$KeywordType linearGradient$Direction$KeywordType;
        view.getClass();
        if (e94.x(view.getId()) == 2) {
            if (backgroundImage == null || backgroundImage.size() <= 0) {
                nb0 nb0VarT = lu0.t(view);
                if (Intrinsics.b(nb0VarT.f3713h, null)) {
                    return;
                }
                nb0VarT.f3713h = null;
                nb0VarT.invalidateSelf();
                return;
            }
            ArrayList arrayList3 = new ArrayList(backgroundImage.size());
            int size2 = backgroundImage.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ReadableMap map3 = backgroundImage.getMap(i3);
                Context context = view.getContext();
                context.getClass();
                if (map3 != null) {
                    if (map3.hasKey("type") && map3.getType("type") == ReadableType.String) {
                        String string = map3.getString("type");
                        if (Intrinsics.b(string, "linear-gradient")) {
                            ReadableMap readableMap = map3.hasKey("direction") ? map3 : null;
                            if (readableMap == null) {
                                vs5Var = null;
                                if (!map3.hasKey("colorStops")) {
                                    map3 = null;
                                }
                                if (map3 != null) {
                                    array = map3.getArray("colorStops");
                                    if (array == null) {
                                        arrayList2 = new ArrayList(array.size());
                                        size = array.size();
                                        for (i2 = 0; i2 < size; i2++) {
                                            map2 = array.getMap(i2);
                                            if (map2 != null) {
                                                if (map2.hasKey(TtmlNode.ATTR_TTS_COLOR) || map2.isNull(TtmlNode.ATTR_TTS_COLOR)) {
                                                    color = null;
                                                } else {
                                                    color = map2.getType(TtmlNode.ATTR_TTS_COLOR) == ReadableType.Map ? ColorPropConverter.getColor(map2.getMap(TtmlNode.ATTR_TTS_COLOR), context) : Integer.valueOf(map2.getInt(TtmlNode.ATTR_TTS_COLOR));
                                                }
                                                arrayList2.add(new zd1(color, oya.p(map2.getDynamic(RequestParameters.POSITION), false)));
                                            }
                                        }
                                    }
                                } else {
                                    arrayList2 = null;
                                }
                                if (vs5Var == null && arrayList2 != null) {
                                    ve9Var = new b72(25, vs5Var, arrayList2);
                                }
                            } else {
                                ReadableMap map4 = readableMap.getMap("direction");
                                if (map4 != null) {
                                    String string2 = map4.getString("type");
                                    if (Intrinsics.b(string2, "angle")) {
                                        vs5Var = new us5(map4.getDouble("value"));
                                    } else if (Intrinsics.b(string2, "keyword")) {
                                        ws5 ws5Var = LinearGradient$Direction$KeywordType.Companion;
                                        String string3 = map4.getString("value");
                                        ws5Var.getClass();
                                        LinearGradient$Direction$KeywordType[] linearGradient$Direction$KeywordTypeArrValues = LinearGradient$Direction$KeywordType.values();
                                        int length = linearGradient$Direction$KeywordTypeArrValues.length;
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 >= length) {
                                                linearGradient$Direction$KeywordType = null;
                                                break;
                                            }
                                            LinearGradient$Direction$KeywordType linearGradient$Direction$KeywordType2 = linearGradient$Direction$KeywordTypeArrValues[i4];
                                            if (Intrinsics.b(linearGradient$Direction$KeywordType2.getValue(), string3)) {
                                                linearGradient$Direction$KeywordType = linearGradient$Direction$KeywordType2;
                                                break;
                                            }
                                            i4++;
                                        }
                                        if (linearGradient$Direction$KeywordType != null) {
                                            vs5Var = new vs5(linearGradient$Direction$KeywordType);
                                        } else {
                                            vs5Var = null;
                                        }
                                    } else {
                                        vs5Var = null;
                                    }
                                    if (!map3.hasKey("colorStops")) {
                                        map3 = null;
                                    }
                                    if (map3 != null) {
                                        array = map3.getArray("colorStops");
                                        if (array == null) {
                                            arrayList2 = new ArrayList(array.size());
                                            size = array.size();
                                            while (i2 < size) {
                                                map2 = array.getMap(i2);
                                                if (map2 != null) {
                                                    if (map2.hasKey(TtmlNode.ATTR_TTS_COLOR)) {
                                                        color = null;
                                                    } else {
                                                        color = null;
                                                    }
                                                    arrayList2.add(new zd1(color, oya.p(map2.getDynamic(RequestParameters.POSITION), false)));
                                                }
                                            }
                                        }
                                    } else {
                                        arrayList2 = null;
                                    }
                                    if (vs5Var == null) {
                                    }
                                }
                            }
                            ve9Var = null;
                        } else if (Intrinsics.b(string, "radial-gradient")) {
                            ReadableMap readableMap2 = map3.hasKey("shape") ? map3 : null;
                            if (readableMap2 != null) {
                                String string4 = readableMap2.getString("shape");
                                if (string4 != null) {
                                    RadialGradient$Shape.Companion.getClass();
                                    if (string4.equals("circle")) {
                                        radialGradient$Shape2 = RadialGradient$Shape.CIRCLE;
                                    } else if (string4.equals("ellipse")) {
                                        radialGradient$Shape2 = RadialGradient$Shape.ELLIPSE;
                                    } else {
                                        radialGradient$Shape2 = null;
                                    }
                                } else {
                                    radialGradient$Shape2 = null;
                                }
                                radialGradient$Shape = radialGradient$Shape2;
                            } else {
                                radialGradient$Shape = null;
                            }
                            ReadableMap readableMap3 = map3.hasKey(TJAdUnitConstants.String.SIZE) ? map3 : null;
                            if (readableMap3 != null) {
                                int i5 = wf8.$EnumSwitchMapping$0[readableMap3.getType(TJAdUnitConstants.String.SIZE).ordinal()];
                                if (i5 == 1) {
                                    zf8 zf8Var = RadialGradient$GradientSize$KeywordType.Companion;
                                    String string5 = readableMap3.getString(TJAdUnitConstants.String.SIZE);
                                    zf8Var.getClass();
                                    RadialGradient$GradientSize$KeywordType[] radialGradient$GradientSize$KeywordTypeArrValues = RadialGradient$GradientSize$KeywordType.values();
                                    int length2 = radialGradient$GradientSize$KeywordTypeArrValues.length;
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= length2) {
                                            radialGradient$GradientSize$KeywordType = null;
                                            break;
                                        }
                                        radialGradient$GradientSize$KeywordType = radialGradient$GradientSize$KeywordTypeArrValues[i6];
                                        if (Intrinsics.b(radialGradient$GradientSize$KeywordType.getValue(), string5)) {
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    }
                                    if (radialGradient$GradientSize$KeywordType != null) {
                                        yf8Var = new yf8(radialGradient$GradientSize$KeywordType);
                                    } else {
                                        yf8Var = null;
                                    }
                                } else if (i5 == 2 && (map = readableMap3.getMap(TJAdUnitConstants.String.SIZE)) != null) {
                                    if (!map.hasKey("x") || !map.hasKey("y")) {
                                        map = null;
                                    }
                                    if (map != null) {
                                        vq5 vq5VarP5 = oya.p(map.getDynamic("x"), false);
                                        vq5 vq5VarP6 = oya.p(map.getDynamic("y"), false);
                                        if (vq5VarP5 == null || vq5VarP6 == null) {
                                            yf8Var = null;
                                        } else {
                                            yf8Var = new xf8(vq5VarP5, vq5VarP6);
                                        }
                                    } else {
                                        yf8Var = null;
                                    }
                                } else {
                                    yf8Var = null;
                                }
                                obj = yf8Var;
                            } else {
                                obj = null;
                            }
                            ReadableMap readableMap4 = map3.hasKey(RequestParameters.POSITION) ? map3 : null;
                            if (readableMap4 != null) {
                                ReadableMap map5 = readableMap4.getMap(RequestParameters.POSITION);
                                if (map5 != null) {
                                    if (map5.hasKey("top")) {
                                        vq5VarP2 = oya.p(map5.getDynamic("top"), false);
                                        vq5VarP = null;
                                    } else if (map5.hasKey("bottom")) {
                                        vq5VarP = oya.p(map5.getDynamic("bottom"), false);
                                        vq5VarP2 = null;
                                    }
                                    if (map5.hasKey(TtmlNode.LEFT)) {
                                        vq5VarP4 = oya.p(map5.getDynamic(TtmlNode.LEFT), false);
                                        vq5VarP3 = null;
                                    } else if (map5.hasKey(TtmlNode.RIGHT)) {
                                        vq5VarP3 = oya.p(map5.getDynamic(TtmlNode.RIGHT), false);
                                        vq5VarP4 = null;
                                    }
                                    ve9Var2 = new ve9(vq5VarP2, vq5VarP4, vq5VarP3, vq5VarP, 18);
                                }
                                ve9Var = null;
                            } else {
                                ve9Var2 = null;
                            }
                            if (!map3.hasKey("colorStops")) {
                                map3 = null;
                            }
                            if (map3 != null) {
                                ReadableArray array2 = map3.getArray("colorStops");
                                if (array2 == null) {
                                    ve9Var = null;
                                } else {
                                    ArrayList arrayList4 = new ArrayList(array2.size());
                                    int size3 = array2.size();
                                    for (int i7 = 0; i7 < size3; i7++) {
                                        ReadableMap map6 = array2.getMap(i7);
                                        if (map6 != null) {
                                            arrayList4.add(new zd1((!map6.hasKey(TtmlNode.ATTR_TTS_COLOR) || map6.isNull(TtmlNode.ATTR_TTS_COLOR)) ? null : map6.getType(TtmlNode.ATTR_TTS_COLOR) == ReadableType.Map ? ColorPropConverter.getColor(map6.getMap(TtmlNode.ATTR_TTS_COLOR), context) : Integer.valueOf(map6.getInt(TtmlNode.ATTR_TTS_COLOR)), oya.p(map6.getDynamic(RequestParameters.POSITION), false)));
                                        }
                                    }
                                    arrayList = arrayList4;
                                }
                            } else {
                                arrayList = null;
                            }
                            if (radialGradient$Shape == null || obj == null || ve9Var2 == null || arrayList == null) {
                                ve9Var = null;
                            } else {
                                ve9Var = new ve9(radialGradient$Shape, obj, ve9Var2, arrayList, 19);
                            }
                        } else {
                            ve9Var = null;
                        }
                    } else {
                        ve9Var = null;
                    }
                    if (ve9Var == null) {
                        ob0Var = null;
                    } else {
                        ob0Var = new ob0();
                        ob0Var.a = ve9Var;
                    }
                } else {
                    ob0Var = null;
                }
                if (ob0Var != null) {
                    arrayList3.add(ob0Var);
                }
            }
            nb0 nb0VarT2 = lu0.t(view);
            if (Intrinsics.b(nb0VarT2.f3713h, arrayList3)) {
                return;
            }
            nb0VarT2.f3713h = arrayList3;
            nb0VarT2.invalidateSelf();
        }
    }

    @dk8(customType = "BackgroundPosition", name = "experimental_backgroundPosition")
    public void setBackgroundPosition(@NotNull ReactViewGroup view, @Nullable ReadableArray backgroundPosition) {
        view.getClass();
        if (e94.x(view.getId()) == 2) {
            if (backgroundPosition == null || backgroundPosition.size() <= 0) {
                nb0 nb0VarT = lu0.t(view);
                if (Intrinsics.b(nb0VarT.j, null)) {
                    return;
                }
                nb0VarT.j = null;
                nb0VarT.invalidateSelf();
                return;
            }
            ArrayList arrayList = new ArrayList(backgroundPosition.size());
            int size = backgroundPosition.size();
            for (int i2 = 0; i2 < size; i2++) {
                ReadableMap map = backgroundPosition.getMap(i2);
                pb0 pb0Var = map == null ? null : new pb0((!map.hasKey("top") || map.getType("top") == ReadableType.Null) ? null : oya.p(map.getDynamic("top"), true), (!map.hasKey(TtmlNode.LEFT) || map.getType(TtmlNode.LEFT) == ReadableType.Null) ? null : oya.p(map.getDynamic(TtmlNode.LEFT), true), (!map.hasKey(TtmlNode.RIGHT) || map.getType(TtmlNode.RIGHT) == ReadableType.Null) ? null : oya.p(map.getDynamic(TtmlNode.RIGHT), true), (!map.hasKey("bottom") || map.getType("bottom") == ReadableType.Null) ? null : oya.p(map.getDynamic("bottom"), true));
                if (pb0Var != null) {
                    arrayList.add(pb0Var);
                }
            }
            nb0 nb0VarT2 = lu0.t(view);
            if (Intrinsics.b(nb0VarT2.j, arrayList)) {
                return;
            }
            nb0VarT2.j = arrayList;
            nb0VarT2.invalidateSelf();
        }
    }

    @dk8(customType = "BackgroundRepeat", name = "experimental_backgroundRepeat")
    public void setBackgroundRepeat(@NotNull ReactViewGroup view, @Nullable ReadableArray backgroundRepeat) {
        qb0 qb0Var;
        view.getClass();
        if (e94.x(view.getId()) == 2) {
            if (backgroundRepeat == null || backgroundRepeat.size() <= 0) {
                nb0 nb0VarT = lu0.t(view);
                if (Intrinsics.b(nb0VarT.k, null)) {
                    return;
                }
                nb0VarT.k = null;
                nb0VarT.invalidateSelf();
                return;
            }
            ArrayList arrayList = new ArrayList(backgroundRepeat.size());
            int size = backgroundRepeat.size();
            for (int i2 = 0; i2 < size; i2++) {
                ReadableMap map = backgroundRepeat.getMap(i2);
                if (map == null) {
                    qb0Var = null;
                } else {
                    BackgroundRepeatKeyword backgroundRepeatKeywordF = jr0.F(map, "x");
                    if (backgroundRepeatKeywordF == null) {
                        backgroundRepeatKeywordF = BackgroundRepeatKeyword.Repeat;
                    }
                    BackgroundRepeatKeyword backgroundRepeatKeywordF2 = jr0.F(map, "y");
                    if (backgroundRepeatKeywordF2 == null) {
                        backgroundRepeatKeywordF2 = BackgroundRepeatKeyword.Repeat;
                    }
                    qb0Var = new qb0(backgroundRepeatKeywordF, backgroundRepeatKeywordF2);
                }
                if (qb0Var != null) {
                    arrayList.add(qb0Var);
                }
            }
            nb0 nb0VarT2 = lu0.t(view);
            if (Intrinsics.b(nb0VarT2.k, arrayList)) {
                return;
            }
            nb0VarT2.k = arrayList;
            nb0VarT2.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    @dk8(customType = "BackgroundSize", name = "experimental_backgroundSize")
    public void setBackgroundSize(@NotNull ReactViewGroup view, @Nullable ReadableArray backgroundSize) {
        ReadableMap readableMapAsMap;
        vq5 vq5VarP;
        vq5 vq5VarP2;
        sb0 sb0Var;
        view.getClass();
        if (e94.x(view.getId()) != 2) {
            nb0 nb0VarT = lu0.t(view);
            if (Intrinsics.b(nb0VarT.f3714i, null)) {
                return;
            }
            nb0VarT.f3714i = null;
            nb0VarT.invalidateSelf();
            return;
        }
        if (backgroundSize == null || backgroundSize.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundSize.size());
        int size = backgroundSize.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Dynamic dynamic = backgroundSize.getDynamic(i2);
            if (dynamic == null) {
                sb0Var = null;
            } else if (rb0.$EnumSwitchMapping$0[dynamic.getType().ordinal()] != 1 || (readableMapAsMap = dynamic.asMap()) == null) {
                sb0Var = null;
            } else {
                if (!readableMapAsMap.hasKey("x") || readableMapAsMap.getType("x") == ReadableType.Null) {
                    vq5VarP = null;
                } else {
                    int i3 = tb0.$EnumSwitchMapping$0[readableMapAsMap.getType("x").ordinal()];
                    if (i3 == 1) {
                        vq5VarP = oya.p(readableMapAsMap.getDynamic("x"), false);
                    } else if (i3 != 2) {
                        vq5VarP = null;
                    } else {
                        String string = readableMapAsMap.getString("x");
                        if (Intrinsics.b(string, TTConst.TRACK_TYPE_AUTO) || string == null || !d.o(string, "%", false)) {
                            vq5VarP = null;
                        } else {
                            vq5VarP = oya.p(readableMapAsMap.getDynamic("x"), false);
                        }
                    }
                }
                if (!readableMapAsMap.hasKey("y") || readableMapAsMap.getType("y") == ReadableType.Null) {
                    vq5VarP2 = null;
                } else {
                    int i4 = tb0.$EnumSwitchMapping$0[readableMapAsMap.getType("y").ordinal()];
                    if (i4 == 1) {
                        vq5VarP2 = oya.p(readableMapAsMap.getDynamic("y"), false);
                    } else if (i4 != 2) {
                        vq5VarP2 = null;
                    } else {
                        String string2 = readableMapAsMap.getString("y");
                        if (Intrinsics.b(string2, TTConst.TRACK_TYPE_AUTO) || string2 == null || !d.o(string2, "%", false)) {
                            vq5VarP2 = null;
                        } else {
                            vq5VarP2 = oya.p(readableMapAsMap.getDynamic("y"), false);
                        }
                    }
                }
                sb0Var = new sb0(new j8c(vq5VarP, vq5VarP2, z));
            }
            if (sb0Var != null) {
                arrayList.add(sb0Var);
            }
        }
        nb0 nb0VarT2 = lu0.t(view);
        if (Intrinsics.b(nb0VarT2.f3714i, arrayList)) {
            return;
        }
        nb0VarT2.f3714i = arrayList;
        nb0VarT2.invalidateSelf();
    }

    @ek8(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public void setBorderColor(@NotNull ReactViewGroup view, int index, @Nullable Integer color) {
        view.getClass();
        lz5 lz5Var = LogicalEdge.Companion;
        int i2 = SPACING_TYPES[index];
        lz5Var.getClass();
        lu0.o0(view, lz5.a(i2), color);
    }

    @ek8(names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius", "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"})
    public void setBorderRadius(@NotNull ReactViewGroup view, int index, @NotNull Dynamic rawBorderRadius) {
        view.getClass();
        rawBorderRadius.getClass();
        vq5 vq5VarP = oya.p(rawBorderRadius, false);
        if (e94.x(view.getId()) != 2 && vq5VarP != null && vq5VarP.b == LengthPercentageType.PERCENT) {
            vq5VarP = null;
        }
        lu0.p0(view, BorderRadiusProp.values()[index], vq5VarP);
    }

    @dk8(name = "borderStyle")
    public void setBorderStyle(@NotNull ReactViewGroup view, @Nullable String borderStyle) {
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
    public void setBorderWidth(@NotNull ReactViewGroup view, int index, float width) {
        view.getClass();
        lu0.r0(view, LogicalEdge.values()[index], Float.valueOf(width));
    }

    @dk8(name = "collapsable")
    public void setCollapsable(@NotNull ReactViewGroup view, boolean collapsable) {
        view.getClass();
    }

    @dk8(name = "collapsableChildren")
    public void setCollapsableChildren(@NotNull ReactViewGroup view, boolean collapsableChildren) {
        view.getClass();
    }

    @dk8(name = "focusable")
    public void setFocusable(@NotNull ReactViewGroup view, boolean focusable) {
        view.getClass();
        if (focusable) {
            view.setOnClickListener(new e15(view, 26));
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    @dk8(name = "hitSlop")
    public void setHitSlop(@NotNull ReactViewGroup view, @NotNull Dynamic hitSlop) {
        view.getClass();
        hitSlop.getClass();
        int i2 = cm8.$EnumSwitchMapping$0[hitSlop.getType().ordinal()];
        if (i2 == 1) {
            ReadableMap readableMapAsMap = hitSlop.asMap();
            if (readableMapAsMap == null) {
                view.setHitSlopRect(null);
                return;
            } else {
                view.setHitSlopRect(new Rect(px(readableMapAsMap, TtmlNode.LEFT), px(readableMapAsMap, "top"), px(readableMapAsMap, TtmlNode.RIGHT), px(readableMapAsMap, "bottom")));
                return;
            }
        }
        if (i2 == 2) {
            int iU = (int) jr0.U((float) hitSlop.asDouble());
            view.setHitSlopRect(new Rect(iU, iU, iU, iU));
        } else {
            if (i2 == 3) {
                view.setHitSlopRect(null);
                return;
            }
            xi3.o("ReactNative", "Invalid type for 'hitSlop' value " + hitSlop.getType());
            view.setHitSlopRect(null);
        }
    }

    @dk8(name = "nativeBackgroundAndroid")
    public void setNativeBackground(@NotNull ReactViewGroup view, @Nullable ReadableMap background) {
        Drawable drawableA;
        view.getClass();
        if (background != null) {
            Context context = view.getContext();
            context.getClass();
            drawableA = ph8.a(context, background);
        } else {
            drawableA = null;
        }
        lu0.u0(view, drawableA);
    }

    @dk8(name = "nativeForegroundAndroid")
    public void setNativeForeground(@NotNull ReactViewGroup view, @Nullable ReadableMap foreground) {
        Drawable drawableA;
        view.getClass();
        if (foreground != null) {
            Context context = view.getContext();
            context.getClass();
            drawableA = ph8.a(context, foreground);
        } else {
            drawableA = null;
        }
        view.setForeground(drawableA);
    }

    @dk8(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(@NotNull ReactViewGroup view, boolean needsOffscreenAlphaCompositing) {
        view.getClass();
        view.setNeedsOffscreenAlphaCompositing(needsOffscreenAlphaCompositing);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setOpacity(@NotNull ReactViewGroup view, float opacity) {
        view.getClass();
        view.setOpacityIfPossible(opacity);
    }

    @dk8(name = "overflow")
    public void setOverflow(@NotNull ReactViewGroup view, @Nullable String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @dk8(name = "pointerEvents")
    public void setPointerEvents(@NotNull ReactViewGroup view, @Nullable String pointerEventsStr) {
        view.getClass();
        PointerEvents.Companion.getClass();
        view.setPointerEvents(x18.a(pointerEventsStr));
    }

    @dk8(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(@NotNull ReactViewGroup view, boolean hasTVPreferredFocus) {
        view.getClass();
        if (hasTVPreferredFocus) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransformProperty(@NotNull ReactViewGroup view, @Nullable ReadableArray transforms, @Nullable ReadableArray transformOrigin) {
        view.getClass();
        super.setTransformProperty(view, transforms, transformOrigin);
        view.n();
    }

    @ff2
    public void setBorderRadius(@NotNull ReactViewGroup view, int index, float borderRadius) {
        view.getClass();
        setBorderRadius(view, index, new DynamicFromObject(Float.valueOf(borderRadius)));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @ff2
    public void receiveCommand(@NotNull ReactViewGroup root, int commandId, @Nullable ReadableArray args) {
        root.getClass();
        if (commandId == 1) {
            handleHotspotUpdate(root, args);
        } else {
            if (commandId != 2) {
                return;
            }
            handleSetPressed(root, args);
        }
    }
}
