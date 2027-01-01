package com.facebook.react.views.drawer;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.d7b;
import defpackage.dk8;
import defpackage.ff2;
import defpackage.iab;
import defpackage.ij6;
import defpackage.j13;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.l57;
import defpackage.nl;
import defpackage.oab;
import defpackage.pj8;
import defpackage.qba;
import defpackage.qh8;
import defpackage.rh8;
import defpackage.t76;
import defpackage.xi3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0012\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ!\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b \u0010\u0013J!\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b$\u0010#J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0*H\u0016¢\u0006\u0004\b+\u0010,J)\u00100\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010-\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002020*H\u0016¢\u0006\u0004\b3\u0010,J\u001b\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002020*H\u0016¢\u0006\u0004\b4\u0010,J'\u00109\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00022\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020!H\u0016¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0013R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/facebook/react/views/drawer/ReactDrawerLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/drawer/ReactDrawerLayout;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lqba;", "reactContext", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "addEventEmitters", "(Lqba;Lcom/facebook/react/views/drawer/ReactDrawerLayout;)V", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/drawer/ReactDrawerLayout;", "value", "setDrawerPosition", "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "drawerPosition", "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;Lcom/facebook/react/bridge/Dynamic;)V", "", TJAdUnitConstants.String.WIDTH, "setDrawerWidth", "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;F)V", "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;Ljava/lang/Float;)V", "setDrawerLockMode", ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER, "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;)V", ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER, "setKeyboardDismissMode", "", "setDrawerBackgroundColor", "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;Ljava/lang/Integer;)V", "setStatusBarBackgroundColor", "elevation", "setElevation", "", "needsCustomLayoutForChildren", "()Z", "", "getCommandsMap", "()Ljava/util/Map;", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;ILcom/facebook/react/bridge/ReadableArray;)V", "", "getExportedViewConstants", "getExportedCustomDirectEventTypeConstants", "parent", "Landroid/view/View;", "child", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "addView", "(Lcom/facebook/react/views/drawer/ReactDrawerLayout;Landroid/view/View;I)V", "Liab;", "getDelegate", "()Liab;", "setDrawerPositionInternal", "delegate", "Liab;", "Companion", "rh8", "qh8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactDrawerLayoutManager.REACT_CLASS)
public final class ReactDrawerLayoutManager extends ViewGroupManager<ReactDrawerLayout> implements oab {
    public static final int CLOSE_DRAWER = 2;

    @NotNull
    public static final String COMMAND_CLOSE_DRAWER = "closeDrawer";

    @NotNull
    public static final String COMMAND_OPEN_DRAWER = "openDrawer";

    @NotNull
    public static final qh8 Companion = new qh8();

    @NotNull
    private static final String DRAWER_POSITION = "DrawerPosition";

    @NotNull
    private static final String DRAWER_POSITION_LEFT = "Left";

    @NotNull
    private static final String DRAWER_POSITION_RIGHT = "Right";
    public static final int OPEN_DRAWER = 1;

    @NotNull
    public static final String REACT_CLASS = "AndroidDrawerLayout";

    @NotNull
    private final iab delegate;

    public ReactDrawerLayoutManager() {
        super(null, 1, null);
        this.delegate = new nl(this, 0);
    }

    private final void setDrawerPositionInternal(ReactDrawerLayout view, String drawerPosition) {
        if (Intrinsics.b(drawerPosition, TtmlNode.LEFT)) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        if (Intrinsics.b(drawerPosition, TtmlNode.RIGHT)) {
            view.setDrawerPosition$ReactAndroid_release(8388613);
            return;
        }
        xi3.o("ReactNative", "drawerPosition must be 'left' or 'right', received" + drawerPosition);
        view.setDrawerPosition$ReactAndroid_release(8388611);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NotNull qba reactContext, @NotNull ReactDrawerLayout view) {
        reactContext.getClass();
        view.getClass();
        EventDispatcher eventDispatcherS = jr0.s(reactContext, view.getId());
        if (eventDispatcherS == null) {
            return;
        }
        view.a(new rh8(view, eventDispatcherS));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(@NotNull ReactDrawerLayout parent, @NotNull View child, int index) {
        parent.getClass();
        child.getClass();
        if (getChildCount(parent) >= 2) {
            l57.y("The Drawer cannot have more than two children");
        } else if (index != 0 && index != 1) {
            l57.y(ij6.k(index, "The only valid indices for drawer's child are 0 or 1. Got ", " instead."));
        } else {
            parent.addView(child, index);
            parent.u();
        }
    }

    public void closeDrawer(@NotNull ReactDrawerLayout view) {
        view.getClass();
        view.s();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactDrawerLayout createViewInstance(@NotNull qba context) {
        context.getClass();
        ReactDrawerLayout reactDrawerLayout = new ReactDrawerLayout(context, null);
        reactDrawerLayout.F = 8388611;
        reactDrawerLayout.G = -1;
        d7b.o(reactDrawerLayout, new j13(5));
        return reactDrawerLayout;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Integer> getCommandsMap() {
        return b.h(new Pair(COMMAND_OPEN_DRAWER, 1), new Pair(COMMAND_CLOSE_DRAWER, 2));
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
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topDrawerSlide", t76.c(new Pair("registrationName", "onDrawerSlide")));
        exportedCustomDirectEventTypeConstants.put("topDrawerOpen", t76.c(new Pair("registrationName", "onDrawerOpen")));
        exportedCustomDirectEventTypeConstants.put("topDrawerClose", t76.c(new Pair("registrationName", "onDrawerClose")));
        exportedCustomDirectEventTypeConstants.put("topDrawerStateChanged", t76.c(new Pair("registrationName", "onDrawerStateChanged")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedViewConstants() {
        return t76.c(new Pair(DRAWER_POSITION, b.h(new Pair(DRAWER_POSITION_LEFT, 8388611), new Pair(DRAWER_POSITION_RIGHT, 8388613))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.rq4
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    public void openDrawer(@NotNull ReactDrawerLayout view) {
        view.getClass();
        view.t();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @ff2
    public void receiveCommand(@NotNull ReactDrawerLayout view, int commandId, @Nullable ReadableArray args) {
        view.getClass();
        if (commandId == 1) {
            view.t();
        } else {
            if (commandId != 2) {
                return;
            }
            view.s();
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.pq4
    public /* bridge */ /* synthetic */ void removeAllViews(@NotNull View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setDrawerBackgroundColor(View view, Integer num) {
        setDrawerBackgroundColor((ReactDrawerLayout) view, num);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r4.equals("unlocked") != false) goto L25;
     */
    @defpackage.dk8(name = "drawerLockMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setDrawerLockMode(@org.jetbrains.annotations.NotNull com.facebook.react.views.drawer.ReactDrawerLayout r3, @org.jetbrains.annotations.Nullable java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            r2 = 0
            if (r4 == 0) goto L4d
            int r0 = r4.hashCode()
            r1 = -1292600945(0xffffffffb2f4798f, float:-2.8460617E-8)
            if (r0 == r1) goto L31
            r1 = -210949405(0xfffffffff36d2ae3, float:-1.8790347E31)
            if (r0 == r1) goto L28
            r1 = 168848173(0xa106b2d, float:6.953505E-33)
            if (r0 == r1) goto L1a
            goto L39
        L1a:
            java.lang.String r0 = "locked-open"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L23
            goto L39
        L23:
            r2 = 2
            r3.setDrawerLockMode(r2)
            return
        L28:
            java.lang.String r0 = "unlocked"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L39
            goto L4d
        L31:
            java.lang.String r0 = "locked-closed"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L48
        L39:
            java.lang.String r0 = "Unknown drawerLockMode "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            defpackage.xi3.o(r0, r4)
            r3.setDrawerLockMode(r2)
            return
        L48:
            r2 = 1
            r3.setDrawerLockMode(r2)
            return
        L4d:
            r3.setDrawerLockMode(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.drawer.ReactDrawerLayoutManager.setDrawerLockMode(com.facebook.react.views.drawer.ReactDrawerLayout, java.lang.String):void");
    }

    @dk8(name = "drawerPosition")
    public final void setDrawerPosition(@NotNull ReactDrawerLayout view, @NotNull Dynamic drawerPosition) {
        view.getClass();
        drawerPosition.getClass();
        if (drawerPosition.isNull()) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        if (drawerPosition.getType() == ReadableType.Number) {
            int iAsInt = drawerPosition.asInt();
            if (8388611 == iAsInt || 8388613 == iAsInt) {
                view.setDrawerPosition$ReactAndroid_release(iAsInt);
                return;
            }
            xi3.o("ReactNative", "Unknown drawerPosition " + iAsInt);
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        if (drawerPosition.getType() != ReadableType.String) {
            xi3.o("ReactNative", "drawerPosition must be a string or int");
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        String strAsString = drawerPosition.asString();
        if (strAsString != null) {
            setDrawerPositionInternal(view, strAsString);
        } else {
            j2b.h("Required value was null.");
        }
    }

    @dk8(defaultFloat = Float.NaN, name = "drawerWidth")
    public final void setDrawerWidth(@NotNull ReactDrawerLayout view, float width) {
        view.getClass();
        view.setDrawerWidth$ReactAndroid_release(Float.isNaN(width) ? -1 : Math.round(jr0.U(width)));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setElevation(@NotNull ReactDrawerLayout view, float elevation) {
        view.getClass();
        view.setDrawerElevation(jr0.U(elevation));
    }

    public /* bridge */ void setKeyboardDismissMode(View view, String str) {
        setKeyboardDismissMode((ReactDrawerLayout) view, str);
    }

    public /* bridge */ void setStatusBarBackgroundColor(View view, Integer num) {
        setStatusBarBackgroundColor((ReactDrawerLayout) view, num);
    }

    @dk8(customType = "Color", name = "drawerBackgroundColor")
    public void setDrawerBackgroundColor(@NotNull ReactDrawerLayout view, @Nullable Integer value) {
        view.getClass();
    }

    @dk8(name = "keyboardDismissMode")
    public void setKeyboardDismissMode(@NotNull ReactDrawerLayout view, @Nullable String value) {
        view.getClass();
    }

    @dk8(customType = "Color", name = "statusBarBackgroundColor")
    public void setStatusBarBackgroundColor(@NotNull ReactDrawerLayout view, @Nullable Integer value) {
        view.getClass();
    }

    public /* bridge */ void closeDrawer(View view) {
        closeDrawer((ReactDrawerLayout) view);
    }

    public /* bridge */ void openDrawer(View view) {
        openDrawer((ReactDrawerLayout) view);
    }

    public /* bridge */ void setDrawerWidth(View view, Float f) {
        setDrawerWidth((ReactDrawerLayout) view, f);
    }

    public void setDrawerWidth(@NotNull ReactDrawerLayout view, @Nullable Float value) {
        view.getClass();
        view.setDrawerWidth$ReactAndroid_release(value != null ? Math.round(jr0.U(value.floatValue())) : -1);
    }

    public /* bridge */ void setDrawerLockMode(View view, String str) {
        setDrawerLockMode((ReactDrawerLayout) view, str);
    }

    public void setDrawerPosition(@NotNull ReactDrawerLayout view, @Nullable String value) {
        view.getClass();
        if (value == null) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
        } else {
            setDrawerPositionInternal(view, value);
        }
    }

    public /* bridge */ void setDrawerPosition(View view, String str) {
        setDrawerPosition((ReactDrawerLayout) view, str);
    }
}
