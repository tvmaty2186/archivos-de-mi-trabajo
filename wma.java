package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wma extends qhc {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Class f4505i;
    public static final Constructor j;
    public static final Method k;
    public static final Method l;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        j = constructor;
        f4505i = cls;
        k = method2;
        l = method;
    }

    public static boolean g0(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) k.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface h0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f4505i, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) l.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.qhc
    public final Typeface r(Context context, iv3 iv3Var, Resources resources, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (jv3 jv3Var : iv3Var.a) {
                int i3 = jv3Var.f;
                File fileH = hya.H(context);
                if (fileH != null) {
                    try {
                        if (hya.v(fileH, resources, i3)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileH);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileH.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileH.delete();
                        }
                        if (map != null && g0(objNewInstance, map, jv3Var.e, jv3Var.b, jv3Var.c)) {
                        }
                    } catch (Throwable th3) {
                        fileH.delete();
                        throw th3;
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return h0(objNewInstance);
        }
        return null;
    }

    @Override // defpackage.qhc
    public final Typeface s(Context context, qv3[] qv3VarArr, int i2) {
        Object objNewInstance;
        try {
            objNewInstance = j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            int i3 = 0;
            hl9 hl9Var = new hl9(0);
            int length = qv3VarArr.length;
            while (true) {
                if (i3 < length) {
                    qv3 qv3Var = qv3VarArr[i3];
                    Uri uri = qv3Var.a;
                    ByteBuffer byteBufferV = (ByteBuffer) hl9Var.get(uri);
                    if (byteBufferV == null) {
                        byteBufferV = hya.V(context, uri);
                        hl9Var.put(uri, byteBufferV);
                    }
                    if (byteBufferV == null || !g0(objNewInstance, byteBufferV, qv3Var.b, qv3Var.c, qv3Var.d)) {
                        break;
                    }
                    i3++;
                } else {
                    Typeface typefaceH0 = h0(objNewInstance);
                    if (typefaceH0 == null) {
                        break;
                    }
                    return Typeface.create(typefaceH0, i2);
                }
            }
        }
        return null;
    }
}
