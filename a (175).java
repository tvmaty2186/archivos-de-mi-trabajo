package androidx.window;

import defpackage.bxb;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final ClassLoader a;

    public a(ClassLoader classLoader) {
        this.a = classLoader;
    }

    public final boolean a() {
        try {
            new Function0<Class<?>>() { // from class: androidx.window.SafeWindowExtensionsProvider$isWindowExtensionsPresent$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Class<?> invoke() throws ClassNotFoundException {
                    Class<?> clsLoadClass = this.this$0.a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                    clsLoadClass.getClass();
                    return clsLoadClass;
                }
            }.invoke();
            return bxb.Q("WindowExtensionsProvider#getWindowExtensions is not valid", new Function0<Boolean>() { // from class: androidx.window.SafeWindowExtensionsProvider$isWindowExtensionsValid$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                    Class<?> clsLoadClass = this.this$0.a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                    clsLoadClass.getClass();
                    Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                    Class<?> clsLoadClass2 = this.this$0.a.loadClass("androidx.window.extensions.WindowExtensions");
                    clsLoadClass2.getClass();
                    declaredMethod.getClass();
                    return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
                }
            });
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }
}
