package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.bl8;
import defpackage.dk8;
import defpackage.o39;
import defpackage.pj8;
import defpackage.pv9;
import defpackage.q39;
import defpackage.qba;
import defpackage.r39;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lqba;", "context", "Lcom/th3rdwave/safeareacontext/SafeAreaView;", "createViewInstance", "(Lqba;)Lcom/th3rdwave/safeareacontext/SafeAreaView;", "Lr39;", "createShadowNodeInstance", "()Lr39;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "mode", "", "setMode", "(Lcom/th3rdwave/safeareacontext/SafeAreaView;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "propList", "setEdges", "(Lcom/th3rdwave/safeareacontext/SafeAreaView;Lcom/facebook/react/bridge/ReadableMap;)V", "Lcom/facebook/react/views/view/ReactViewGroup;", "Lbl8;", "props", "Lpv9;", "stateWrapper", "", "updateState", "(Lcom/facebook/react/views/view/ReactViewGroup;Lbl8;Lpv9;)Ljava/lang/Object;", "Companion", "q39", "react-native-safe-area-context_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = SafeAreaViewManager.REACT_CLASS)
public final class SafeAreaViewManager extends ReactViewManager {

    @NotNull
    public static final q39 Companion = new q39();

    @NotNull
    public static final String REACT_CLASS = "RNCSafeAreaView";

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public r39 createShadowNodeInstance() {
        return new r39();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public SafeAreaView createViewInstance(@NotNull qba context) {
        context.getClass();
        SafeAreaView safeAreaView = new SafeAreaView(context);
        safeAreaView.v = SafeAreaViewMode.PADDING;
        return safeAreaView;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Class<r39> getShadowNodeClass() {
        return r39.class;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @dk8(name = "edges")
    public final void setEdges(@NotNull SafeAreaView view, @Nullable ReadableMap propList) {
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf;
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf2;
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf3;
        SafeAreaViewEdgeModes safeAreaViewEdgeModesValueOf4;
        view.getClass();
        if (propList != null) {
            String string = propList.getString("top");
            if (string != null) {
                String upperCase = string.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                safeAreaViewEdgeModesValueOf = SafeAreaViewEdgeModes.valueOf(upperCase);
                if (safeAreaViewEdgeModesValueOf == null) {
                    safeAreaViewEdgeModesValueOf = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf = SafeAreaViewEdgeModes.OFF;
            }
            String string2 = propList.getString(TtmlNode.RIGHT);
            if (string2 != null) {
                String upperCase2 = string2.toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                safeAreaViewEdgeModesValueOf2 = SafeAreaViewEdgeModes.valueOf(upperCase2);
                if (safeAreaViewEdgeModesValueOf2 == null) {
                    safeAreaViewEdgeModesValueOf2 = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf2 = SafeAreaViewEdgeModes.OFF;
            }
            String string3 = propList.getString("bottom");
            if (string3 != null) {
                String upperCase3 = string3.toUpperCase(Locale.ROOT);
                upperCase3.getClass();
                safeAreaViewEdgeModesValueOf3 = SafeAreaViewEdgeModes.valueOf(upperCase3);
                if (safeAreaViewEdgeModesValueOf3 == null) {
                    safeAreaViewEdgeModesValueOf3 = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf3 = SafeAreaViewEdgeModes.OFF;
            }
            String string4 = propList.getString(TtmlNode.LEFT);
            if (string4 != null) {
                String upperCase4 = string4.toUpperCase(Locale.ROOT);
                upperCase4.getClass();
                safeAreaViewEdgeModesValueOf4 = SafeAreaViewEdgeModes.valueOf(upperCase4);
                if (safeAreaViewEdgeModesValueOf4 == null) {
                    safeAreaViewEdgeModesValueOf4 = SafeAreaViewEdgeModes.OFF;
                }
            } else {
                safeAreaViewEdgeModesValueOf4 = SafeAreaViewEdgeModes.OFF;
            }
            view.setEdges(new o39(safeAreaViewEdgeModesValueOf, safeAreaViewEdgeModesValueOf2, safeAreaViewEdgeModesValueOf3, safeAreaViewEdgeModesValueOf4));
        }
    }

    @dk8(name = "mode")
    public final void setMode(@NotNull SafeAreaView view, @Nullable String mode) {
        view.getClass();
        if (Intrinsics.b(mode, "padding")) {
            view.setMode(SafeAreaViewMode.PADDING);
        } else if (Intrinsics.b(mode, "margin")) {
            view.setMode(SafeAreaViewMode.MARGIN);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Object updateState(@NotNull ReactViewGroup view, @Nullable bl8 props, @Nullable pv9 stateWrapper) {
        view.getClass();
        ((SafeAreaView) view).setStateWrapper(stateWrapper);
        return null;
    }
}
