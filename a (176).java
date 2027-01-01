package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import defpackage.bxb;
import defpackage.oz6;
import defpackage.rv;
import defpackage.uh3;
import defpackage.wq8;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final ClassLoader a;
    public final oz6 b;
    public final androidx.window.a c;

    public a(ClassLoader classLoader, oz6 oz6Var) {
        this.a = classLoader;
        this.b = oz6Var;
        this.c = new androidx.window.a(classLoader);
    }

    public final WindowLayoutComponent a() {
        boolean zB = false;
        if (this.c.a() && bxb.Q("WindowExtensions#getWindowLayoutComponent is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.c.a.loadClass("androidx.window.extensions.WindowExtensions");
                clsLoadClass.getClass();
                Method method = clsLoadClass.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass2 = this.this$0.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass2.getClass();
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(clsLoadClass2));
            }
        }) && bxb.Q("FoldingFeature class is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0083  */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                boolean z;
                Class<?> clsLoadClass = this.this$0.a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                clsLoadClass.getClass();
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                method.getClass();
                if (method.getReturnType().equals(rv.H(wq8.a(Rect.class))) && Modifier.isPublic(method.getModifiers())) {
                    method2.getClass();
                    Class cls = Integer.TYPE;
                    if (method2.getReturnType().equals(rv.H(wq8.a(cls))) && Modifier.isPublic(method2.getModifiers())) {
                        method3.getClass();
                        if (method3.getReturnType().equals(rv.H(wq8.a(cls))) && Modifier.isPublic(method3.getModifiers())) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })) {
            int iA = uh3.a();
            if (iA == 1) {
                zB = b();
            } else if (2 <= iA && iA <= Integer.MAX_VALUE && b()) {
                if (bxb.Q("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerWindowConsumerValid$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0041  */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                        boolean z;
                        Class<?> clsLoadClass = this.this$0.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                        clsLoadClass.getClass();
                        Method method = clsLoadClass.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                        Method method2 = clsLoadClass.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                        method.getClass();
                        if (Modifier.isPublic(method.getModifiers())) {
                            method2.getClass();
                            if (Modifier.isPublic(method2.getModifiers())) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                })) {
                    zB = true;
                }
            }
        }
        if (!zB) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean b() {
        return bxb.Q("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new Function0<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerJavaConsumerValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0057  */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass;
                boolean z;
                try {
                    clsLoadClass = ((ClassLoader) this.this$0.b.b).loadClass("java.util.function.Consumer");
                    clsLoadClass.getClass();
                } catch (ClassNotFoundException unused) {
                    clsLoadClass = null;
                }
                if (clsLoadClass == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass2 = this.this$0.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                clsLoadClass2.getClass();
                Method method = clsLoadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, clsLoadClass);
                Method method2 = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsLoadClass);
                method.getClass();
                if (Modifier.isPublic(method.getModifiers())) {
                    method2.getClass();
                    if (Modifier.isPublic(method2.getModifiers())) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }
}
