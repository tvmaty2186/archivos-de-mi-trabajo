package defpackage;

import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class e6a {
    public static final Unsafe a;
    public static final boolean b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final jm g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicInteger f2661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicLong f2662i;

    static {
        String property;
        Unsafe unsafe = lva.a;
        a = unsafe;
        try {
            boolean z = b("com.ibm.misc.JarVersion") && (property = System.getProperty("java.class.version", "45")) != null && property.length() >= 2 && "52".compareTo(property.substring(0, 2)) > 0;
            boolean zB = b("android.util.DisplayMetrics") ? true : b("org.robovm.rt.bro.Bro");
            b = zB;
            if (zB) {
                c = 0L;
                d = 0L;
                e = 0L;
                f = 0L;
            } else {
                c = unsafe.objectFieldOffset(Thread.class.getDeclaredField("threadLocals"));
                d = unsafe.objectFieldOffset(Thread.class.getDeclaredField("inheritableThreadLocals"));
                e = unsafe.objectFieldOffset(Thread.class.getDeclaredField(z ? "accessControlContext" : "inheritedAccessControlContext"));
                f = unsafe.objectFieldOffset(Thread.class.getDeclaredField("contextClassLoader"));
            }
            g = new jm(4);
            f2661h = new AtomicInteger();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = (jCurrentTimeMillis ^ (jCurrentTimeMillis >>> 33)) * (-49064778989728563L);
            long j2 = (j ^ (j >>> 33)) * (-4265267296055464877L);
            long jNanoTime = System.nanoTime();
            long j3 = (jNanoTime ^ (jNanoTime >>> 33)) * (-49064778989728563L);
            long j4 = ((j3 >>> 33) ^ j3) * (-4265267296055464877L);
            f2662i = new AtomicLong((j2 ^ (j2 >>> 33)) ^ (j4 ^ (j4 >>> 33)));
            if (((Boolean) AccessController.doPrivileged(new oi3(2))).booleanValue()) {
                byte[] seed = SecureRandom.getSeed(8);
                long j5 = ((long) seed[0]) & 255;
                for (int i2 = 1; i2 < 8; i2++) {
                    j5 = (j5 << 8) | (((long) seed[i2]) & 255);
                }
                f2662i.set(j5);
            }
        } catch (Exception e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    public static final void a(wi3 wi3Var) {
        if (b) {
            return;
        }
        Unsafe unsafe = a;
        unsafe.putObject(wi3Var, c, (Object) null);
        unsafe.putObject(wi3Var, d, (Object) null);
    }

    public static boolean b(String str) {
        Class<?> cls;
        try {
            cls = Class.forName(str, false, e6a.class.getClassLoader());
        } catch (Throwable unused) {
            cls = null;
        }
        return cls != null;
    }

    public static final int c() {
        int i2;
        jm jmVar = g;
        int i3 = ((d6a) jmVar.get()).b;
        if (i3 != 0) {
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >>> 17);
            i2 = i5 ^ (i5 << 5);
        } else {
            long andAdd = f2662i.getAndAdd(-4942790177534073029L);
            long j = (andAdd ^ (andAdd >>> 33)) * (-49064778989728563L);
            i2 = (int) (((j ^ (j >>> 33)) * (-4265267296055464877L)) >>> 32);
            if (i2 == 0) {
                i2 = 1;
            }
        }
        ((d6a) jmVar.get()).b = i2;
        return i2;
    }

    public static final void d(wi3 wi3Var, ClassLoader classLoader) {
        if (b) {
            return;
        }
        a.putObject(wi3Var, f, classLoader);
    }

    public static final void e(wi3 wi3Var, AccessControlContext accessControlContext) {
        if (b) {
            return;
        }
        a.putOrderedObject(wi3Var, e, accessControlContext);
    }
}
