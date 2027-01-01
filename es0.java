package defpackage;

import android.app.Application;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.interop.InteropModuleRegistry;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class es0 extends ReactApplicationContext {
    public final ReactHostImpl a;
    public final AtomicReference b;
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es0(Application application, ReactHostImpl reactHostImpl) {
        super(application);
        application.getClass();
        this.a = reactHostImpl;
        this.b = new AtomicReference();
        this.c = es0.class.getSimpleName();
        if (d12.c.useFabricInterop()) {
            initializeInteropModules();
        }
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void emitDeviceEvent(String str, Object obj) {
        str.getClass();
        this.a.a("RCTDeviceEventEmitter", "emit", Arguments.fromJavaArgs(new Object[]{str, obj}));
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final CatalystInstance getCatalystInstance() {
        return new bs0(this.a);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final UIManager getFabricUIManager() {
        ReactInstance reactInstance = this.a.j;
        if (reactInstance != null) {
            return reactInstance.f;
        }
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final CallInvokerHolder getJSCallInvokerHolder() {
        ReactHostImpl reactHostImpl = this.a;
        ReactInstance reactInstance = reactHostImpl.j;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        reactHostImpl.i(null, "getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready");
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final JavaScriptModule getJSModule(Class cls) {
        JavaScriptModule interopModule;
        cls.getClass();
        InteropModuleRegistry interopModuleRegistry = this.mInteropModuleRegistry;
        if (interopModuleRegistry == null || (interopModule = interopModuleRegistry.getInteropModule(cls)) == null) {
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ds0(this.a, cls));
            objNewProxyInstance.getClass();
            return (JavaScriptModule) objNewProxyInstance;
        }
        if (cls.equals(RCTEventEmitter.class)) {
            ReactSoftExceptionLogger.logSoftException(this.c, new IllegalArgumentException("getJSModule(RCTEventEmitter) is not recommended in the new architecture and will stop working with interop disabled. Please use UIManagerHelper.getEventDispatcher or UIManagerHelper.getEventDispatcherForReactTag instead"));
        }
        return interopModule;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final JavaScriptContextHolder getJavaScriptContextHolder() {
        ReactInstance reactInstance = this.a.j;
        if (reactInstance != null) {
            return reactInstance.g;
        }
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final NativeModule getNativeModule(String str) {
        str.getClass();
        ReactHostImpl reactHostImpl = this.a;
        reactHostImpl.getClass();
        ReactInstance reactInstance = reactHostImpl.j;
        if (reactInstance != null) {
            return reactInstance.d(str);
        }
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final Collection getNativeModules() {
        Collection<NativeModule> modules;
        ReactInstance reactInstance = this.a.j;
        return (reactInstance == null || (modules = reactInstance.b.getModules()) == null) ? EmptyList.INSTANCE : modules;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final String getSourceURL() {
        return (String) this.b.get();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void handleException(Exception exc) {
        exc.getClass();
        this.a.g(exc);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasActiveCatalystInstance() {
        return this.a.j != null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasActiveReactInstance() {
        return this.a.j != null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasCatalystInstance() {
        return false;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasNativeModule(Class cls) {
        cls.getClass();
        return this.a.h(cls);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasReactInstance() {
        return this.a.j != null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean isBridgeless() {
        return true;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void registerSegment(int i2, String str, Callback callback) {
        str.getClass();
        callback.getClass();
        ReactHostImpl reactHostImpl = this.a;
        reactHostImpl.getClass();
        String str2 = "registerSegment(segmentId = \"" + i2 + "\", path = \"" + str + "\")";
        reactHostImpl.n.e(str2, "Schedule");
        eg4 eg4Var = new eg4(reactHostImpl, str2, i2, str, callback);
        b8a b8aVar = b8a.g;
        ((b8a) reactHostImpl.f937i.a()).g(new si8(reactHostImpl, str2, eg4Var, 1), jr0.f3418h);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void destroy() {
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final NativeModule getNativeModule(Class cls) {
        cls.getClass();
        return this.a.d(cls);
    }
}
