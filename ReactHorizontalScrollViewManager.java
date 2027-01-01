package com.facebook.react.views.scroll;

import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.bl8;
import defpackage.d12;
import defpackage.d7b;
import defpackage.d94;
import defpackage.dk8;
import defpackage.ek8;
import defpackage.ff2;
import defpackage.hi8;
import defpackage.ii8;
import defpackage.jr0;
import defpackage.kk8;
import defpackage.lk8;
import defpackage.lu0;
import defpackage.mk8;
import defpackage.pj8;
import defpackage.pv9;
import defpackage.qba;
import defpackage.r6b;
import defpackage.rj8;
import defpackage.sq0;
import defpackage.sy3;
import defpackage.te6;
import defpackage.vk8;
import defpackage.vq5;
import defpackage.x18;
import defpackage.x46;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 k2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001lB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u001aH\u0007¢\u0006\u0004\b%\u0010\u001eJ\u001f\u0010'\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010&\u001a\u00020 H\u0007¢\u0006\u0004\b'\u0010#J!\u0010)\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u001aH\u0007¢\u0006\u0004\b0\u0010\u001eJ\u001f\u00102\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u001aH\u0007¢\u0006\u0004\b2\u0010\u001eJ\u001f\u00104\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u001aH\u0007¢\u0006\u0004\b4\u0010\u001eJ\u001f\u00106\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u001aH\u0007¢\u0006\u0004\b6\u0010\u001eJ!\u00108\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b8\u0010*J\u001f\u0010:\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u001aH\u0007¢\u0006\u0004\b:\u0010\u001eJ!\u0010;\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b;\u0010*J!\u0010<\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b<\u0010\u001eJ)\u0010A\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>2\b\u0010@\u001a\u0004\u0018\u00010+H\u0017¢\u0006\u0004\bA\u0010BJ)\u0010A\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\bA\u0010CJ\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\u0002H\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\u00022\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\u00022\u0006\u0010G\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010M\u001a\u00020>H\u0007¢\u0006\u0004\bN\u0010OJ)\u0010R\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010P\u001a\u00020>2\u0006\u0010Q\u001a\u00020 H\u0007¢\u0006\u0004\bR\u0010SJ#\u0010U\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010T\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bU\u0010*J)\u0010W\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010P\u001a\u00020>2\u0006\u0010V\u001a\u00020 H\u0007¢\u0006\u0004\bW\u0010SJ)\u0010X\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010P\u001a\u00020>2\b\u0010M\u001a\u0004\u0018\u00010>H\u0007¢\u0006\u0004\bX\u0010YJ!\u0010[\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b[\u0010*J\u001f\u0010\\\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\\\u0010\u001eJ\u001f\u0010^\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020]H\u0007¢\u0006\u0004\b^\u0010_J!\u0010a\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010`H\u0007¢\u0006\u0004\ba\u0010bJ!\u0010c\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010`H\u0007¢\u0006\u0004\bc\u0010bJ!\u0010e\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\be\u0010*J\u001f\u0010g\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010f\u001a\u00020>H\u0007¢\u0006\u0004\bg\u0010OJ!\u0010i\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010h\u001a\u00020\u001aH\u0007¢\u0006\u0004\bi\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010j¨\u0006m"}, d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;", "Lkk8;", "Lsy3;", "fpsListener", "<init>", "(Lsy3;)V", "Lqba;", "reactContext", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "prepareToRecycleView", "(Lqba;Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;)Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;", "", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;", "Lbl8;", "props", "Lpv9;", "stateWrapper", "", "updateState", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Lbl8;Lpv9;)Ljava/lang/Object;", "", "value", "", "setScrollEnabled", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Z)V", "setShowsHorizontalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "snapToInterval", "setSnapToInterval", "alignment", "setSnapToAlignment", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Lcom/facebook/react/bridge/ReadableArray;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "setOverScrollMode", "setNestedScrollEnabled", "scrollView", "", "commandId", "args", "receiveCommand", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;)V", "Llk8;", "data", "scrollTo", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Llk8;)V", "Lmk8;", "scrollToEnd", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Lmk8;)V", TtmlNode.ATTR_TTS_COLOR, "setBottomFillColor", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;I)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;IF)V", "borderStyle", "setBorderStyle", TJAdUnitConstants.String.WIDTH, "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;ILjava/lang/Integer;)V", "overflow", "setOverflow", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Lcom/facebook/react/views/scroll/ReactHorizontalScrollView;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "Lsy3;", "Companion", "hi8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactHorizontalScrollViewManager.REACT_CLASS)
public class ReactHorizontalScrollViewManager extends ViewGroupManager<ReactHorizontalScrollView> implements kk8 {

    @NotNull
    public static final hi8 Companion = new hi8();

    @NotNull
    public static final String REACT_CLASS = "AndroidHorizontalScrollView";

    @Nullable
    private final sy3 fpsListener;

    public ReactHorizontalScrollViewManager(@Nullable sy3 sy3Var) {
        super(null, 1, null);
        if (d12.c.enableViewRecyclingForScrollView()) {
            setupViewRecycling();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactHorizontalScrollView createViewInstance(@NotNull qba context) {
        context.getClass();
        return new ReactHorizontalScrollView(context);
    }

    @Override // defpackage.kk8
    public void flashScrollIndicators(@NotNull ReactHorizontalScrollView scrollView) {
        scrollView.getClass();
        scrollView.i();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @Nullable
    public ReactHorizontalScrollView prepareToRecycleView(@NotNull qba reactContext, @NotNull ReactHorizontalScrollView view) {
        reactContext.getClass();
        view.getClass();
        ReactHorizontalScrollView reactHorizontalScrollView = (ReactHorizontalScrollView) super.prepareToRecycleView(reactContext, view);
        if (reactHorizontalScrollView != null) {
            reactHorizontalScrollView.n();
            if (reactHorizontalScrollView.getParent() != null) {
                ((ViewGroup) reactHorizontalScrollView.getParent()).removeView(reactHorizontalScrollView);
            }
        }
        return reactHorizontalScrollView;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(@NotNull ReactHorizontalScrollView scrollView, @NotNull String commandId, @Nullable ReadableArray args) {
        scrollView.getClass();
        commandId.getClass();
        te6.x0(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.pq4
    public /* bridge */ /* synthetic */ void removeAllViews(@NotNull View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.kk8
    public void scrollTo(@NotNull ReactHorizontalScrollView scrollView, @NotNull lk8 data) {
        scrollView.getClass();
        data.getClass();
        OverScroller overScroller = scrollView.c;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        boolean z = data.c;
        int i2 = data.b;
        int i3 = data.a;
        if (z) {
            scrollView.b(i3, i2);
        } else {
            scrollView.scrollTo(i3, i2);
        }
    }

    @Override // defpackage.kk8
    public void scrollToEnd(@NotNull ReactHorizontalScrollView scrollView, @NotNull mk8 data) {
        scrollView.getClass();
        data.getClass();
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on HorizontalScrollView without child");
        }
        int paddingRight = scrollView.getPaddingRight() + childAt.getWidth();
        OverScroller overScroller = scrollView.c;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.a) {
            scrollView.b(paddingRight, scrollView.getScrollY());
        } else {
            scrollView.scrollTo(paddingRight, scrollView.getScrollY());
        }
    }

    @ek8(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(@NotNull ReactHorizontalScrollView view, int index, @Nullable Integer color) {
        view.getClass();
        lu0.o0(view, LogicalEdge.ALL, color);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(@Nullable ReactHorizontalScrollView view, int index, float borderRadius) {
        if (view != null) {
            lu0.p0(view, (BorderRadiusProp) BorderRadiusProp.getEntries().get(index), Float.isNaN(borderRadius) ? null : new vq5(borderRadius, LengthPercentageType.POINT));
        }
    }

    @dk8(name = "borderStyle")
    public final void setBorderStyle(@Nullable ReactHorizontalScrollView view, @Nullable String borderStyle) {
        BorderStyle borderStyleA;
        if (view != null) {
            if (borderStyle == null) {
                borderStyleA = null;
            } else {
                BorderStyle.Companion.getClass();
                borderStyleA = sq0.a(borderStyle);
            }
            lu0.q0(view, borderStyleA);
        }
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(@Nullable ReactHorizontalScrollView view, int index, float width) {
        if (view != null) {
            lu0.r0(view, (LogicalEdge) LogicalEdge.getEntries().get(index), Float.valueOf(width));
        }
    }

    @dk8(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(@NotNull ReactHorizontalScrollView view, int color) {
        view.getClass();
        view.setEndFillColor(color);
    }

    @dk8(name = "contentOffset")
    public final void setContentOffset(@NotNull ReactHorizontalScrollView view, @Nullable ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.scrollTo((int) jr0.U((float) (value.hasKey("x") ? value.getDouble("x") : 0.0d)), (int) jr0.U((float) (value.hasKey("y") ? value.getDouble("y") : 0.0d)));
        } else {
            view.scrollTo(0, 0);
        }
    }

    @dk8(name = "decelerationRate")
    public final void setDecelerationRate(@NotNull ReactHorizontalScrollView view, float decelerationRate) {
        view.getClass();
        view.setDecelerationRate(decelerationRate);
    }

    @dk8(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(@NotNull ReactHorizontalScrollView view, boolean disableIntervalMomentum) {
        view.getClass();
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @dk8(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(@NotNull ReactHorizontalScrollView view, @NotNull Dynamic value) {
        ReadableMap readableMapAsMap;
        view.getClass();
        value.getClass();
        int i2 = ii8.$EnumSwitchMapping$0[value.getType().ordinal()];
        if (i2 == 1) {
            view.setFadingEdgeLengthStart(value.asInt());
            view.setFadingEdgeLengthEnd(value.asInt());
        } else if (i2 == 2 && (readableMapAsMap = value.asMap()) != null) {
            int i3 = (!readableMapAsMap.hasKey("start") || readableMapAsMap.getInt("start") <= 0) ? 0 : readableMapAsMap.getInt("start");
            int i4 = (!readableMapAsMap.hasKey(TtmlNode.END) || readableMapAsMap.getInt(TtmlNode.END) <= 0) ? 0 : readableMapAsMap.getInt(TtmlNode.END);
            view.setFadingEdgeLengthStart(i3);
            view.setFadingEdgeLengthEnd(i4);
        }
        if (view.getFadingEdgeLengthStart() > 0 || view.getFadingEdgeLengthEnd() > 0) {
            view.setHorizontalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(jr0.U(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setHorizontalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @dk8(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(@NotNull ReactHorizontalScrollView view, @Nullable ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.setMaintainVisibleContentPosition(new x46(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null));
        } else {
            view.setMaintainVisibleContentPosition(null);
        }
    }

    @dk8(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(@Nullable ReactHorizontalScrollView view, boolean value) {
        if (view != null) {
            WeakHashMap weakHashMap = d7b.a;
            r6b.t(view, value);
        }
    }

    @dk8(name = "overScrollMode")
    public void setOverScrollMode(@NotNull ReactHorizontalScrollView view, @Nullable String value) {
        view.getClass();
        view.setOverScrollMode(vk8.j(value));
    }

    @dk8(name = "overflow")
    public final void setOverflow(@NotNull ReactHorizontalScrollView view, @Nullable String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @dk8(name = "pagingEnabled")
    public final void setPagingEnabled(@NotNull ReactHorizontalScrollView view, boolean pagingEnabled) {
        view.getClass();
        view.setPagingEnabled(pagingEnabled);
    }

    @dk8(name = "persistentScrollbar")
    public final void setPersistentScrollbar(@NotNull ReactHorizontalScrollView view, boolean value) {
        view.getClass();
        view.setScrollbarFadingEnabled(!value);
    }

    @dk8(name = "pointerEvents")
    public final void setPointerEvents(@NotNull ReactHorizontalScrollView view, @Nullable String pointerEventsStr) {
        view.getClass();
        PointerEvents.Companion.getClass();
        view.setPointerEvents(x18.a(pointerEventsStr));
    }

    @dk8(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(@NotNull ReactHorizontalScrollView view, boolean removeClippedSubviews) {
        view.getClass();
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @dk8(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(@NotNull ReactHorizontalScrollView view, boolean value) {
        view.getClass();
        view.setScrollEnabled(value);
    }

    @dk8(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(@NotNull ReactHorizontalScrollView view, int scrollEventThrottle) {
        view.getClass();
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @dk8(name = "scrollPerfTag")
    public final void setScrollPerfTag(@NotNull ReactHorizontalScrollView view, @Nullable String scrollPerfTag) {
        view.getClass();
        view.setScrollPerfTag(scrollPerfTag);
    }

    @dk8(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(@NotNull ReactHorizontalScrollView view, boolean sendMomentumEvents) {
        view.getClass();
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @dk8(defaultBoolean = true, name = "showsHorizontalScrollIndicator")
    public final void setShowsHorizontalScrollIndicator(@NotNull ReactHorizontalScrollView view, boolean value) {
        view.getClass();
        view.setHorizontalScrollBarEnabled(value);
    }

    @dk8(name = "snapToAlignment")
    public final void setSnapToAlignment(@NotNull ReactHorizontalScrollView view, @Nullable String alignment) {
        view.getClass();
        view.setSnapToAlignment(vk8.k(alignment));
    }

    @dk8(name = "snapToEnd")
    public final void setSnapToEnd(@NotNull ReactHorizontalScrollView view, boolean snapToEnd) {
        view.getClass();
        view.setSnapToEnd(snapToEnd);
    }

    @dk8(name = "snapToInterval")
    public final void setSnapToInterval(@NotNull ReactHorizontalScrollView view, float snapToInterval) {
        view.getClass();
        view.setSnapInterval((int) (snapToInterval * d94.v().density));
    }

    @dk8(name = "snapToOffsets")
    public final void setSnapToOffsets(@NotNull ReactHorizontalScrollView view, @Nullable ReadableArray snapToOffsets) {
        view.getClass();
        if (snapToOffsets == null || snapToOffsets.size() == 0) {
            view.setSnapOffsets(null);
            return;
        }
        float f = d94.v().density;
        ArrayList arrayList = new ArrayList();
        int size = snapToOffsets.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(Integer.valueOf((int) (snapToOffsets.getDouble(i2) * ((double) f))));
        }
        view.setSnapOffsets(arrayList);
    }

    @dk8(name = "snapToStart")
    public final void setSnapToStart(@NotNull ReactHorizontalScrollView view, boolean snapToStart) {
        view.getClass();
        view.setSnapToStart(snapToStart);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Object updateState(@NotNull ReactHorizontalScrollView view, @NotNull bl8 props, @NotNull pv9 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper(stateWrapper);
        rj8 rj8Var = d12.c;
        if (!rj8Var.enableViewCulling() && !rj8Var.useTraitHiddenOnAndroid()) {
            return null;
        }
        vk8.h(view, stateWrapper);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @ff2
    public void receiveCommand(@NotNull ReactHorizontalScrollView scrollView, int commandId, @Nullable ReadableArray args) {
        scrollView.getClass();
        te6.w0(this, scrollView, commandId, args);
    }

    public /* synthetic */ ReactHorizontalScrollViewManager(sy3 sy3Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : sy3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactHorizontalScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @dk8(name = "horizontal")
    public final void setHorizontal(@Nullable ReactHorizontalScrollView view, boolean horizontal) {
    }
}
