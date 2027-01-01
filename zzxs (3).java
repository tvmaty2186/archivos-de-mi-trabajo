package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzxs {
    public static final zzxs zzc;

    static {
        zzxs zzxrVar;
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    zzxrVar = new zzxo(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    zzxrVar = new zzxr();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                zzxrVar = new zzxq(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            zzxrVar = new zzxp(declaredMethod3, iIntValue);
        }
        zzc = zzxrVar;
    }

    public static /* synthetic */ void zzb(Class cls) {
        String strZza = zzwn.zza(cls);
        if (strZza == null) {
            return;
        }
        zg0.o("UnsafeAllocator is used for non-instantiable type: ".concat(strZza));
    }

    public abstract Object zza(Class cls) throws Exception;
}
