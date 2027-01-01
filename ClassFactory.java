package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.l2c;
import defpackage.zg0;
import io.adjoe.joshi.internal.Util;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b \u0018\u0000 \u0006*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0006B\u0005¢\u0006\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/adjoe/joshi/ClassFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "()V", "newInstance", "()Ljava/lang/Object;", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ClassFactory<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final <T> ClassFactory<T> get(@NotNull Class<?> cls) {
        return INSTANCE.get(cls);
    }

    public abstract T newInstance();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/joshi/ClassFactory$Companion;", "", "()V", "get", "Lio/adjoe/joshi/ClassFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "rawType", "Ljava/lang/Class;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final <T> ClassFactory<T> get(@NotNull final Class<?> rawType) {
            rawType.getClass();
            try {
                try {
                    try {
                        try {
                            final Constructor<?> declaredConstructor = rawType.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$1
                                @Override // io.adjoe.joshi.ClassFactory
                                public final T newInstance() {
                                    return (T) declaredConstructor.newInstance(null);
                                }

                                public final String toString() {
                                    return rawType.getName();
                                }
                            };
                        } catch (NoSuchMethodException unused) {
                            Class<?> cls = Class.forName("sun.misc.Unsafe");
                            Field declaredField = cls.getDeclaredField("theUnsafe");
                            declaredField.setAccessible(true);
                            final Object obj = declaredField.get(null);
                            final Method method = cls.getMethod("allocateInstance", Class.class);
                            return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$2
                                @Override // io.adjoe.joshi.ClassFactory
                                public final T newInstance() {
                                    return (T) method.invoke(obj, rawType);
                                }

                                public final String toString() {
                                    return rawType.getName();
                                }
                            };
                        }
                    } catch (Exception unused2) {
                        zg0.p("cannot construct instances of ".concat(rawType.getName()));
                        return null;
                    }
                } catch (IllegalAccessException unused3) {
                    l2c.o();
                    return null;
                } catch (NoSuchMethodException unused4) {
                    final Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$4
                        @Override // io.adjoe.joshi.ClassFactory
                        public final T newInstance() {
                            return (T) declaredMethod.invoke(null, rawType, Object.class);
                        }

                        public final String toString() {
                            return rawType.getName();
                        }
                    };
                } catch (InvocationTargetException e) {
                    Util.rethrowCause(e);
                    throw null;
                }
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused5) {
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod2.setAccessible(true);
                Object objInvoke = declaredMethod2.invoke(null, Object.class);
                objInvoke.getClass();
                final int iIntValue = ((Integer) objInvoke).intValue();
                final Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod3.setAccessible(true);
                return new ClassFactory<T>() { // from class: io.adjoe.joshi.ClassFactory$Companion$get$3
                    @Override // io.adjoe.joshi.ClassFactory
                    public final T newInstance() {
                        return (T) declaredMethod3.invoke(null, rawType, Integer.valueOf(iIntValue));
                    }

                    public final String toString() {
                        return rawType.getName();
                    }
                };
            } catch (IllegalAccessException unused6) {
                l2c.o();
                return null;
            }
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
