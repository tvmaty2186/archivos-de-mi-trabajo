package io.ktor.network.sockets;

import defpackage.dd1;
import defpackage.t76;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.SocketOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/network/sockets/SocketOptionsPlatformCapabilities;", "", "<init>", "()V", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocketOptionsPlatformCapabilities {
    public static final Map a;

    static {
        Map mapD;
        new SocketOptionsPlatformCapabilities();
        try {
            Field[] fields = Class.forName("java.net.StandardSocketOptions").getFields();
            if (fields != null) {
                ArrayList arrayList = new ArrayList();
                for (Field field : fields) {
                    int modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && Modifier.isPublic(modifiers)) {
                        arrayList.add(field);
                    }
                }
                int iB = t76.b(dd1.o(arrayList, 10));
                if (iB < 16) {
                    iB = 16;
                }
                mapD = new LinkedHashMap(iB);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    String name = ((Field) obj).getName();
                    name.getClass();
                    mapD.put(name, obj);
                }
            } else {
                mapD = b.d();
            }
        } catch (Throwable unused) {
            mapD = b.d();
        }
        a = mapD;
        try {
            Class<?> cls = Class.forName("java.nio.channels.SocketChannel");
            Method[] methods = cls.getMethods();
            methods.getClass();
            for (Method method : methods) {
                int modifiers2 = method.getModifiers();
                if (Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2) && Intrinsics.b(method.getName(), "setOption") && method.getParameterTypes().length == 2 && Intrinsics.b(method.getReturnType(), cls) && Intrinsics.b(method.getParameterTypes()[0], SocketOption.class) && Intrinsics.b(method.getParameterTypes()[1], Object.class)) {
                    break;
                }
            }
        } catch (Throwable unused2) {
            break;
        }
        try {
            Class<?> cls2 = Class.forName("java.nio.channels.ServerSocketChannel");
            Method[] methods2 = cls2.getMethods();
            methods2.getClass();
            for (Method method2 : methods2) {
                int modifiers3 = method2.getModifiers();
                if (Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3) && Intrinsics.b(method2.getName(), "setOption") && method2.getParameterTypes().length == 2 && Intrinsics.b(method2.getReturnType(), cls2) && Intrinsics.b(method2.getParameterTypes()[0], SocketOption.class) && Intrinsics.b(method2.getParameterTypes()[1], Object.class)) {
                    break;
                }
            }
        } catch (Throwable unused3) {
            break;
        }
        try {
            Class<?> cls3 = Class.forName("java.nio.channels.DatagramChannel");
            Method[] methods3 = cls3.getMethods();
            methods3.getClass();
            for (Method method3 : methods3) {
                int modifiers4 = method3.getModifiers();
                if (Modifier.isPublic(modifiers4) && !Modifier.isStatic(modifiers4) && Intrinsics.b(method3.getName(), "setOption") && method3.getParameterTypes().length == 2 && Intrinsics.b(method3.getReturnType(), cls3) && Intrinsics.b(method3.getParameterTypes()[0], SocketOption.class) && Intrinsics.b(method3.getParameterTypes()[1], Object.class)) {
                    return;
                }
            }
        } catch (Throwable unused4) {
        }
    }

    private SocketOptionsPlatformCapabilities() {
    }
}
