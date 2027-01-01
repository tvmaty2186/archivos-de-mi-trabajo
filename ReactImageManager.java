package com.facebook.react.views.image;

import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.bj8;
import defpackage.dh8;
import defpackage.dk8;
import defpackage.ek8;
import defpackage.ff2;
import defpackage.jna;
import defpackage.lu0;
import defpackage.mq5;
import defpackage.pj8;
import defpackage.qba;
import defpackage.r34;
import defpackage.t0;
import defpackage.t76;
import defpackage.vq5;
import defpackage.xi3;
import defpackage.yt4;
import defpackage.z94;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000b\b\u0007\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001TB=\b\u0007\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB-\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rB7\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b)\u0010'J!\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010'J!\u0010-\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b0\u0010.J\u001f\u00102\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0007¢\u0006\u0004\b2\u0010$J'\u00105\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020!H\u0007¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b8\u0010'J!\u0010:\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b:\u0010'J\u001f\u0010<\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010;\u001a\u00020!H\u0007¢\u0006\u0004\b<\u0010$J!\u0010>\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b>\u0010.J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u0017H\u0007¢\u0006\u0004\b@\u0010\u001bJ\u001f\u0010B\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010A\u001a\u00020+H\u0007¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010\u001bJ!\u0010H\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010FH\u0007¢\u0006\u0004\bH\u0010IJ\u001b\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\bM\u0010NR&\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010R¨\u0006U"}, d2 = {"Lcom/facebook/react/views/image/ReactImageManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/facebook/react/views/image/ReactImageView;", "Lt0;", "draweeControllerBuilder", "Lz94;", "globalImageLoadListener", "Ldh8;", "callerContextFactory", "<init>", "(Lt0;Lz94;Ldh8;)V", "", "callerContext", "(Lt0;Ljava/lang/Object;)V", "(Lt0;Lz94;Ljava/lang/Object;)V", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/image/ReactImageView;", "", "getName", "()Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "accessible", "", "setAccessible", "(Lcom/facebook/react/views/image/ReactImageView;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "setSrc", "(Lcom/facebook/react/views/image/ReactImageView;Lcom/facebook/react/bridge/ReadableArray;)V", "setSource", "", "blurRadius", "setBlurRadius", "(Lcom/facebook/react/views/image/ReactImageView;F)V", "analyticTag", "setInternal_AnalyticsTag", "(Lcom/facebook/react/views/image/ReactImageView;Ljava/lang/String;)V", "source", "setDefaultSource", "setLoadingIndicatorSource", "", "borderColor", "setBorderColor", "(Lcom/facebook/react/views/image/ReactImageView;Ljava/lang/Integer;)V", "overlayColor", "setOverlayColor", "borderWidth", "setBorderWidth", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/image/ReactImageView;IF)V", "resizeMode", "setResizeMode", "resizeMethod", "setResizeMethod", "resizeMultiplier", "setResizeMultiplier", "tintColor", "setTintColor", TJAdUnitConstants.String.ENABLED, "setProgressiveRenderingEnabled", "durationMs", "setFadeDuration", "(Lcom/facebook/react/views/image/ReactImageView;I)V", "shouldNotifyLoadEvents", "setLoadHandlersRegistered", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "setHeaders", "(Lcom/facebook/react/views/image/ReactImageView;Lcom/facebook/react/bridge/ReadableMap;)V", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "(Lcom/facebook/react/views/image/ReactImageView;)V", "Lt0;", "Lz94;", "Ldh8;", "Ljava/lang/Object;", "Companion", "bj8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactImageManager.REACT_CLASS)
public final class ReactImageManager extends SimpleViewManager<ReactImageView> {

    @NotNull
    public static final bj8 Companion = new bj8();

    @NotNull
    private static final String ON_ERROR = "onError";

    @NotNull
    private static final String ON_LOAD = "onLoad";

    @NotNull
    private static final String ON_LOAD_END = "onLoadEnd";

    @NotNull
    private static final String ON_LOAD_START = "onLoadStart";

    @NotNull
    private static final String ON_PROGRESS = "onProgress";

    @NotNull
    public static final String REACT_CLASS = "RCTImageView";

    @NotNull
    private static final String REGISTRATION_NAME = "registrationName";

    @Nullable
    private Object callerContext;

    @Nullable
    private final dh8 callerContextFactory;

    @Nullable
    private final t0 draweeControllerBuilder;

    @Nullable
    private final z94 globalImageLoadListener;

    public /* synthetic */ ReactImageManager(t0 t0Var, z94 z94Var, dh8 dh8Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : t0Var, (i2 & 2) != 0 ? null : z94Var, (i2 & 4) != 0 ? null : dh8Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactImageView createViewInstance(@NotNull qba context) {
        context.getClass();
        Object obj = this.callerContext;
        if (obj == null) {
            obj = null;
        }
        t0 t0VarA = this.draweeControllerBuilder;
        if (t0VarA == null) {
            t0VarA = r34.a.get();
        }
        return new ReactImageView(context, t0VarA, obj);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put(mq5.t(4), t76.c(new Pair(REGISTRATION_NAME, ON_LOAD_START)));
        exportedCustomDirectEventTypeConstants.put(mq5.t(5), t76.c(new Pair(REGISTRATION_NAME, ON_PROGRESS)));
        exportedCustomDirectEventTypeConstants.put("topLoad", t76.c(new Pair(REGISTRATION_NAME, ON_LOAD)));
        exportedCustomDirectEventTypeConstants.put("topError", t76.c(new Pair(REGISTRATION_NAME, ON_ERROR)));
        exportedCustomDirectEventTypeConstants.put("topLoadEnd", t76.c(new Pair(REGISTRATION_NAME, ON_LOAD_END)));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@NotNull ReactImageView view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        view.e();
    }

    @dk8(name = "accessible")
    public final void setAccessible(@NotNull ReactImageView view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @dk8(name = "blurRadius")
    public final void setBlurRadius(@NotNull ReactImageView view, float blurRadius) {
        view.getClass();
        view.setBlurRadius(blurRadius);
    }

    @dk8(customType = "Color", name = "borderColor")
    public final void setBorderColor(@NotNull ReactImageView view, @Nullable Integer borderColor) {
        view.getClass();
        lu0.o0(view, LogicalEdge.ALL, borderColor);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(@NotNull ReactImageView view, int index, float borderRadius) {
        view.getClass();
        lu0.p0(view, BorderRadiusProp.values()[index], Float.isNaN(borderRadius) ? null : new vq5(borderRadius, LengthPercentageType.POINT));
    }

    @dk8(name = "borderWidth")
    public final void setBorderWidth(@NotNull ReactImageView view, float borderWidth) {
        view.getClass();
        lu0.r0(view, LogicalEdge.ALL, Float.valueOf(borderWidth));
    }

    @dk8(name = "defaultSource")
    public final void setDefaultSource(@NotNull ReactImageView view, @Nullable String source) {
        view.getClass();
        view.setDefaultSource(source);
    }

    @dk8(name = "fadeDuration")
    public final void setFadeDuration(@NotNull ReactImageView view, int durationMs) {
        view.getClass();
        view.setFadeDuration(durationMs);
    }

    @dk8(name = "headers")
    public final void setHeaders(@NotNull ReactImageView view, @Nullable ReadableMap headers) {
        view.getClass();
        if (headers != null) {
            view.setHeaders(headers);
        }
    }

    @dk8(name = "internal_analyticTag")
    public final void setInternal_AnalyticsTag(@NotNull ReactImageView view, @Nullable String analyticTag) {
        view.getClass();
    }

    @dk8(name = "shouldNotifyLoadEvents")
    public final void setLoadHandlersRegistered(@NotNull ReactImageView view, boolean shouldNotifyLoadEvents) {
        view.getClass();
        view.setShouldNotifyLoadEvents(shouldNotifyLoadEvents);
    }

    @dk8(name = "loadingIndicatorSrc")
    public final void setLoadingIndicatorSource(@NotNull ReactImageView view, @Nullable String source) {
        view.getClass();
        view.setLoadingIndicatorSource(source);
    }

    @dk8(customType = "Color", name = "overlayColor")
    public final void setOverlayColor(@NotNull ReactImageView view, @Nullable Integer overlayColor) {
        view.getClass();
        if (overlayColor == null) {
            view.setOverlayColor(0);
        } else {
            view.setOverlayColor(overlayColor.intValue());
        }
    }

    @dk8(name = "progressiveRenderingEnabled")
    public final void setProgressiveRenderingEnabled(@NotNull ReactImageView view, boolean enabled) {
        view.getClass();
        view.setProgressiveRenderingEnabled(enabled);
    }

    @dk8(name = "resizeMethod")
    public final void setResizeMethod(@NotNull ReactImageView view, @Nullable String resizeMethod) {
        view.getClass();
        ImageResizeMethod.Companion.getClass();
        view.setResizeMethod(yt4.a(resizeMethod));
    }

    @dk8(name = "resizeMode")
    public final void setResizeMode(@NotNull ReactImageView view, @Nullable String resizeMode) {
        Shader.TileMode tileMode;
        view.getClass();
        view.setScaleType(jna.e0(resizeMode));
        if ("contain".equals(resizeMode) || "cover".equals(resizeMode) || "stretch".equals(resizeMode) || TtmlNode.CENTER.equals(resizeMode) || "none".equals(resizeMode)) {
            tileMode = Shader.TileMode.CLAMP;
        } else if ("repeat".equals(resizeMode)) {
            tileMode = Shader.TileMode.REPEAT;
        } else {
            if (resizeMode != null) {
                xi3.o("ReactNative", "Invalid resize mode: '" + resizeMode + "'");
            }
            tileMode = Shader.TileMode.CLAMP;
        }
        view.setTileMode(tileMode);
    }

    @dk8(name = "resizeMultiplier")
    public final void setResizeMultiplier(@NotNull ReactImageView view, float resizeMultiplier) {
        view.getClass();
        if (resizeMultiplier < 0.01f) {
            xi3.o("ReactNative", "Invalid resize multiplier: '" + resizeMultiplier + "'");
        }
        view.setResizeMultiplier(resizeMultiplier);
    }

    @dk8(name = "source")
    public final void setSource(@NotNull ReactImageView view, @Nullable ReadableArray sources) {
        view.getClass();
        view.setSource(sources);
    }

    @dk8(name = "src")
    public final void setSrc(@NotNull ReactImageView view, @Nullable ReadableArray sources) {
        view.getClass();
        setSource(view, sources);
    }

    @dk8(customType = "Color", name = "tintColor")
    public final void setTintColor(@NotNull ReactImageView view, @Nullable Integer tintColor) {
        view.getClass();
        if (tintColor == null) {
            view.clearColorFilter();
        } else {
            view.setColorFilter(tintColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    public ReactImageManager(@Nullable t0 t0Var) {
        this(t0Var, null, null, 6, null);
    }

    public ReactImageManager(@Nullable t0 t0Var, @Nullable z94 z94Var) {
        this(t0Var, z94Var, null, 4, null);
    }

    public ReactImageManager() {
        this(null, null, null, 7, null);
    }

    public ReactImageManager(@Nullable t0 t0Var, @Nullable z94 z94Var, @Nullable dh8 dh8Var) {
        this.draweeControllerBuilder = t0Var;
    }

    @ff2
    public ReactImageManager(@Nullable t0 t0Var, @Nullable Object obj) {
        this(t0Var, (z94) null, (dh8) null);
        this.callerContext = obj;
    }

    @ff2
    public ReactImageManager(@Nullable t0 t0Var, @Nullable z94 z94Var, @Nullable Object obj) {
        this(t0Var, z94Var, (dh8) null);
        this.callerContext = obj;
    }
}
