package com.facebook.react.views.swiperefresh;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import defpackage.dk8;
import defpackage.h13;
import defpackage.hf6;
import defpackage.iab;
import defpackage.jr0;
import defpackage.nl;
import defpackage.oab;
import defpackage.pj8;
import defpackage.qba;
import defpackage.r3a;
import defpackage.zg0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u0018\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u001e\u0010\u0011J\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u001fH\u0017¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u0011J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b)\u0010(J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014¢\u0006\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/facebook/react/views/swiperefresh/SwipeRefreshLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;", "<init>", "()V", "Lqba;", "reactContext", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;", "", "getName", "()Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "value", "", "setEnabled", "(Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "setColors", "(Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setProgressBackgroundColor", "(Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;Ljava/lang/Integer;)V", "setSize", "(Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;I)V", "(Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", TJAdUnitConstants.String.SIZE, "(Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;Lcom/facebook/react/bridge/Dynamic;)V", "setRefreshing", "", "setProgressViewOffset", "(Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;F)V", "setNativeRefreshing", "addEventEmitters", "(Lqba;Lcom/facebook/react/views/swiperefresh/ReactSwipeRefreshLayout;)V", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "Liab;", "getDelegate", "()Liab;", "delegate", "Liab;", "Companion", "r3a", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = SwipeRefreshLayoutManager.REACT_CLASS)
public class SwipeRefreshLayoutManager extends ViewGroupManager<ReactSwipeRefreshLayout> implements oab {

    @NotNull
    public static final r3a Companion = new r3a();

    @NotNull
    public static final String REACT_CLASS = "AndroidSwipeRefreshLayout";

    @NotNull
    private final iab delegate;

    public SwipeRefreshLayoutManager() {
        super(null, 1, null);
        this.delegate = new nl(this, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(qba qbaVar, ReactSwipeRefreshLayout reactSwipeRefreshLayout) {
        EventDispatcher eventDispatcherS = jr0.s(qbaVar, reactSwipeRefreshLayout.getId());
        if (eventDispatcherS != null) {
            eventDispatcherS.d(new h13(jr0.y(reactSwipeRefreshLayout), reactSwipeRefreshLayout.getId(), 4));
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NotNull qba reactContext, @NotNull ReactSwipeRefreshLayout view) {
        reactContext.getClass();
        view.getClass();
        view.setOnRefreshListener(new hf6(11, reactContext, view));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactSwipeRefreshLayout createViewInstance(@NotNull qba reactContext) {
        reactContext.getClass();
        return new ReactSwipeRefreshLayout(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public iab getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(b.i(new Pair("topRefresh", b.i(new Pair("registrationName", "onRefresh")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedViewConstants() {
        return b.i(new Pair("SIZE", b.i(new Pair("DEFAULT", 1), new Pair("LARGE", 0))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.pq4
    public /* bridge */ /* synthetic */ void removeAllViews(@NotNull View view) {
        super.removeAllViews(view);
    }

    @dk8(customType = "ColorArray", name = "colors")
    public void setColors(@NotNull ReactSwipeRefreshLayout view, @Nullable ReadableArray value) {
        view.getClass();
        if (value == null) {
            view.setColorSchemeColors(new int[0]);
            return;
        }
        int size = value.size();
        int[] iArr = new int[size];
        int size2 = value.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (value.getType(i2) == ReadableType.Map) {
                ReadableMap map = value.getMap(i2);
                Context context = view.getContext();
                context.getClass();
                iArr[i2] = ColorPropConverter.getColor(map, context, 0);
            } else {
                iArr[i2] = value.getInt(i2);
            }
        }
        view.setColorSchemeColors(Arrays.copyOf(iArr, size));
    }

    @dk8(defaultBoolean = true, name = TJAdUnitConstants.String.ENABLED)
    public void setEnabled(@NotNull ReactSwipeRefreshLayout view, boolean value) {
        view.getClass();
        view.setEnabled(value);
    }

    public void setNativeRefreshing(@NotNull ReactSwipeRefreshLayout view, boolean value) {
        view.getClass();
        setRefreshing(view, value);
    }

    @dk8(customType = "Color", name = "progressBackgroundColor")
    public void setProgressBackgroundColor(@NotNull ReactSwipeRefreshLayout view, @Nullable Integer value) {
        view.getClass();
        view.setProgressBackgroundColorSchemeColor(value != null ? value.intValue() : 0);
    }

    @dk8(defaultFloat = 0.0f, name = "progressViewOffset")
    public void setProgressViewOffset(@NotNull ReactSwipeRefreshLayout view, float value) {
        view.getClass();
        view.setProgressViewOffset(value);
    }

    @dk8(name = "refreshing")
    public void setRefreshing(@NotNull ReactSwipeRefreshLayout view, boolean value) {
        view.getClass();
        view.setRefreshing(value);
    }

    @dk8(name = TJAdUnitConstants.String.SIZE)
    public final void setSize(@NotNull ReactSwipeRefreshLayout view, @NotNull Dynamic size) {
        view.getClass();
        size.getClass();
        if (size.isNull()) {
            view.setSize(1);
            return;
        }
        if (size.getType() == ReadableType.Number) {
            view.setSize(size.asInt());
        } else if (size.getType() == ReadableType.String) {
            setSize(view, size.asString());
        } else {
            zg0.p("Size must be 'default' or 'large'");
        }
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((ReactSwipeRefreshLayout) view, z);
    }

    public /* bridge */ void setNativeRefreshing(View view, boolean z) {
        setNativeRefreshing((ReactSwipeRefreshLayout) view, z);
    }

    public /* bridge */ void setProgressViewOffset(View view, float f) {
        setProgressViewOffset((ReactSwipeRefreshLayout) view, f);
    }

    public /* bridge */ void setRefreshing(View view, boolean z) {
        setRefreshing((ReactSwipeRefreshLayout) view, z);
    }

    public /* bridge */ void setProgressBackgroundColor(View view, Integer num) {
        setProgressBackgroundColor((ReactSwipeRefreshLayout) view, num);
    }

    public final void setSize(@NotNull ReactSwipeRefreshLayout view, int value) {
        view.getClass();
        view.setSize(value);
    }

    public void setSize(@NotNull ReactSwipeRefreshLayout view, @Nullable String value) {
        view.getClass();
        if (value != null && !value.equals(BuildConfig.FLAVOR)) {
            if (value.equals("large")) {
                view.setSize(0);
                return;
            } else {
                zg0.p("Size must be 'default' or 'large', received: ".concat(value));
                return;
            }
        }
        view.setSize(1);
    }

    public /* bridge */ void setSize(View view, String str) {
        setSize((ReactSwipeRefreshLayout) view, str);
    }

    public /* bridge */ void setColors(View view, ReadableArray readableArray) {
        setColors((ReactSwipeRefreshLayout) view, readableArray);
    }
}
