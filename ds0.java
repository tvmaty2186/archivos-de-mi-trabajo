package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JavaScriptModuleRegistry;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ds0 implements InvocationHandler {
    public final ReactHostImpl a;
    public final Class b;

    public ds0(ReactHostImpl reactHostImpl, Class cls) {
        reactHostImpl.getClass();
        this.a = reactHostImpl;
        this.b = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        obj.getClass();
        method.getClass();
        objArr.getClass();
        WritableNativeArray writableNativeArrayFromJavaArgs = Arguments.fromJavaArgs(objArr);
        String jSModuleName = JavaScriptModuleRegistry.INSTANCE.getJSModuleName(this.b);
        String name = method.getName();
        name.getClass();
        this.a.a(jSModuleName, name, writableNativeArrayFromJavaArgs);
        return null;
    }
}
