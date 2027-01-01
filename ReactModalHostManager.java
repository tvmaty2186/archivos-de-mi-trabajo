package com.facebook.react.views.modal;

import android.content.DialogInterface;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import defpackage.bl8;
import defpackage.cd;
import defpackage.dk8;
import defpackage.h13;
import defpackage.iab;
import defpackage.jr0;
import defpackage.mj8;
import defpackage.nl;
import defpackage.oab;
import defpackage.pj8;
import defpackage.pv9;
import defpackage.qba;
import defpackage.t76;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0019\u0010\u0015J!\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u001a\u0010\u0012J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001b\u0010\u0015J!\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u001fH\u0017¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\"\u0010\u0015J!\u0010#\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b#\u0010\u0012J\u001f\u0010$\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b*\u0010\u000fJ)\u0010/\u001a\u0004\u0018\u00010'2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020\u000201H\u0014¢\u0006\u0004\b2\u00103R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/facebook/react/views/modal/ReactModalHostManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/modal/ReactModalHostView;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lqba;", "reactContext", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/modal/ReactModalHostView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onDropViewInstance", "(Lcom/facebook/react/views/modal/ReactModalHostView;)V", "value", "setAnimationType", "(Lcom/facebook/react/views/modal/ReactModalHostView;Ljava/lang/String;)V", "", "setTransparent", "(Lcom/facebook/react/views/modal/ReactModalHostView;Z)V", "setStatusBarTranslucent", "setNavigationBarTranslucent", "setHardwareAccelerated", "setVisible", "setPresentationStyle", "setAnimated", "Lcom/facebook/react/bridge/ReadableArray;", "setSupportedOrientations", "(Lcom/facebook/react/views/modal/ReactModalHostView;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setIdentifier", "(Lcom/facebook/react/views/modal/ReactModalHostView;I)V", "setAllowSwipeDismissal", "setTestId", "addEventEmitters", "(Lqba;Lcom/facebook/react/views/modal/ReactModalHostView;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "Lbl8;", "props", "Lpv9;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/modal/ReactModalHostView;Lbl8;Lpv9;)Ljava/lang/Object;", "Liab;", "getDelegate", "()Liab;", "delegate", "Liab;", "Companion", "mj8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactModalHostManager.REACT_CLASS)
public final class ReactModalHostManager extends ViewGroupManager<ReactModalHostView> implements oab {

    @NotNull
    public static final mj8 Companion = new mj8();

    @NotNull
    public static final String REACT_CLASS = "RCTModalHostView";

    @NotNull
    private final iab delegate;

    public ReactModalHostManager() {
        super(null, 1, null);
        this.delegate = new nl(this, 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(EventDispatcher eventDispatcher, qba qbaVar, ReactModalHostView reactModalHostView, DialogInterface dialogInterface) {
        eventDispatcher.d(new h13(jr0.x(qbaVar), reactModalHostView.getId(), 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$1(EventDispatcher eventDispatcher, qba qbaVar, ReactModalHostView reactModalHostView, DialogInterface dialogInterface) {
        eventDispatcher.d(new h13(jr0.x(qbaVar), reactModalHostView.getId(), 6));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NotNull final qba reactContext, @NotNull final ReactModalHostView view) {
        reactContext.getClass();
        view.getClass();
        final EventDispatcher eventDispatcherS = jr0.s(reactContext, view.getId());
        if (eventDispatcherS != null) {
            view.setOnRequestCloseListener(new cd(eventDispatcherS, 19, reactContext, view));
            view.setOnShowListener(new DialogInterface.OnShowListener() { // from class: lj8
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$1(eventDispatcherS, reactContext, view, dialogInterface);
                }
            });
            view.setEventDispatcher(eventDispatcherS);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactModalHostView createViewInstance(@NotNull qba reactContext) {
        reactContext.getClass();
        return new ReactModalHostView(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public iab getMDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topRequestClose", t76.c(new Pair("registrationName", "onRequestClose")));
        exportedCustomDirectEventTypeConstants.put("topShow", t76.c(new Pair("registrationName", "onShow")));
        exportedCustomDirectEventTypeConstants.put("topDismiss", t76.c(new Pair("registrationName", "onDismiss")));
        exportedCustomDirectEventTypeConstants.put("topOrientationChange", t76.c(new Pair("registrationName", "onOrientationChange")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@NotNull ReactModalHostView view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        view.c();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(@NotNull ReactModalHostView view) {
        view.getClass();
        super.onDropViewInstance(view);
        view.b();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.pq4
    public /* bridge */ /* synthetic */ void removeAllViews(@NotNull View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setAllowSwipeDismissal(View view, boolean z) {
        setAllowSwipeDismissal((ReactModalHostView) view, z);
    }

    public /* bridge */ void setAnimated(View view, boolean z) {
        setAnimated((ReactModalHostView) view, z);
    }

    @dk8(name = "animationType")
    public void setAnimationType(@NotNull ReactModalHostView view, @Nullable String value) {
        view.getClass();
        if (value != null) {
            view.setAnimationType(value);
        }
    }

    @dk8(name = "hardwareAccelerated")
    public void setHardwareAccelerated(@NotNull ReactModalHostView view, boolean value) {
        view.getClass();
        view.setHardwareAccelerated(value);
    }

    public /* bridge */ void setIdentifier(View view, int i2) {
        setIdentifier((ReactModalHostView) view, i2);
    }

    @dk8(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(@NotNull ReactModalHostView view, boolean value) {
        view.getClass();
        view.setNavigationBarTranslucent(value);
    }

    public /* bridge */ void setPresentationStyle(View view, String str) {
        setPresentationStyle((ReactModalHostView) view, str);
    }

    @dk8(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(@NotNull ReactModalHostView view, boolean value) {
        view.getClass();
        view.setStatusBarTranslucent(value);
    }

    public /* bridge */ void setSupportedOrientations(View view, ReadableArray readableArray) {
        setSupportedOrientations((ReactModalHostView) view, readableArray);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTestId(@NotNull ReactModalHostView view, @Nullable String value) {
        view.getClass();
        super.setTestId(view, value);
        view.setDialogRootViewGroupTestId(value);
    }

    @dk8(name = TJAdUnitConstants.String.TRANSPARENT)
    public void setTransparent(@NotNull ReactModalHostView view, boolean value) {
        view.getClass();
        view.setTransparent(value);
    }

    public /* bridge */ void setVisible(View view, boolean z) {
        setVisible((ReactModalHostView) view, z);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Object updateState(@NotNull ReactModalHostView view, @NotNull bl8 props, @NotNull pv9 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper(stateWrapper);
        return null;
    }

    @dk8(name = "allowSwipeDismissal")
    public void setAllowSwipeDismissal(@NotNull ReactModalHostView view, boolean value) {
        view.getClass();
    }

    @dk8(name = "animated")
    public void setAnimated(@NotNull ReactModalHostView view, boolean value) {
        view.getClass();
    }

    @dk8(name = "identifier")
    public void setIdentifier(@NotNull ReactModalHostView view, int value) {
        view.getClass();
    }

    @dk8(name = "presentationStyle")
    public void setPresentationStyle(@NotNull ReactModalHostView view, @Nullable String value) {
        view.getClass();
    }

    @dk8(name = "supportedOrientations")
    public void setSupportedOrientations(@NotNull ReactModalHostView view, @Nullable ReadableArray value) {
        view.getClass();
    }

    @dk8(name = TJAdUnitConstants.String.VISIBLE)
    public void setVisible(@NotNull ReactModalHostView view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setHardwareAccelerated(View view, boolean z) {
        setHardwareAccelerated((ReactModalHostView) view, z);
    }

    public /* bridge */ void setNavigationBarTranslucent(View view, boolean z) {
        setNavigationBarTranslucent((ReactModalHostView) view, z);
    }

    public /* bridge */ void setStatusBarTranslucent(View view, boolean z) {
        setStatusBarTranslucent((ReactModalHostView) view, z);
    }

    public /* bridge */ void setTransparent(View view, boolean z) {
        setTransparent((ReactModalHostView) view, z);
    }

    public /* bridge */ void setAnimationType(View view, String str) {
        setAnimationType((ReactModalHostView) view, str);
    }
}
