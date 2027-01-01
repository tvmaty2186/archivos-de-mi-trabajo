package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ap8;
import defpackage.e53;
import defpackage.hf8;
import defpackage.jr0;
import defpackage.m39;
import defpackage.n39;
import defpackage.oab;
import defpackage.pj8;
import defpackage.qba;
import defpackage.u44;
import defpackage.yy4;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\b\u001a\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00000\u00000\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00110\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R0\u0010\u0019\u001a\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00000\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaProviderManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/th3rdwave/safeareacontext/SafeAreaProvider;", "", "<init>", "()V", "Lhf8;", "kotlin.jvm.PlatformType", "getDelegate", "()Lhf8;", "", "getName", "()Ljava/lang/String;", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/th3rdwave/safeareacontext/SafeAreaProvider;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "reactContext", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "addEventEmitters", "(Lqba;Lcom/th3rdwave/safeareacontext/SafeAreaProvider;)V", "mDelegate", "Lhf8;", "Companion", "m39", "react-native-safe-area-context_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = SafeAreaProviderManager.REACT_CLASS)
public final class SafeAreaProviderManager extends ViewGroupManager<SafeAreaProvider> implements oab {

    @NotNull
    public static final m39 Companion = new m39();

    @NotNull
    public static final String REACT_CLASS = "RNCSafeAreaProvider";

    @NotNull
    private final hf8 mDelegate;

    public SafeAreaProviderManager() {
        super(null, 1, null);
        this.mDelegate = new hf8(this);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NotNull qba reactContext, @NotNull SafeAreaProvider view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, view);
        view.setOnInsetsChangeHandler(AnonymousClass1.INSTANCE);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public SafeAreaProvider createViewInstance(@NotNull qba context) {
        context.getClass();
        return new SafeAreaProvider(context);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return b.i(new Pair("topInsetsChange", b.i(new Pair("registrationName", "onInsetsChange"))));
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

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public hf8 getMDelegate() {
        return this.mDelegate;
    }

    /* JADX INFO: renamed from: com.th3rdwave.safeareacontext.SafeAreaProviderManager$addEventEmitters$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements u44 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(3, n39.class, "handleOnInsetsChange", "handleOnInsetsChange(Lcom/th3rdwave/safeareacontext/SafeAreaProvider;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/Rect;)V", 1);
        }

        public final void invoke(SafeAreaProvider safeAreaProvider, e53 e53Var, ap8 ap8Var) {
            safeAreaProvider.getClass();
            e53Var.getClass();
            ap8Var.getClass();
            Context context = safeAreaProvider.getContext();
            context.getClass();
            ReactContext reactContext = (ReactContext) context;
            int id = safeAreaProvider.getId();
            EventDispatcher eventDispatcherS = jr0.s(reactContext, id);
            if (eventDispatcherS != null) {
                eventDispatcherS.d(new yy4(jr0.x(reactContext), id, e53Var, ap8Var));
            }
        }

        @Override // defpackage.u44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((SafeAreaProvider) obj, (e53) obj2, (ap8) obj3);
            return Unit.a;
        }
    }
}
