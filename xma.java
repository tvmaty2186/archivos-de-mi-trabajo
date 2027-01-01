package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class xma extends vma {
    public final Class n;
    public final Constructor o;
    public final Method p;
    public final Method q;
    public final Method r;
    public final Method s;
    public final Method t;

    public xma() throws NoSuchMethodException {
        Method methodM0;
        Constructor<?> constructor;
        Method methodL0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodL0 = l0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodM0 = m0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodM0 = null;
            constructor = null;
            methodL0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.n = cls;
        this.o = constructor;
        this.p = methodL0;
        this.q = method;
        this.r = method2;
        this.s = method3;
        this.t = methodM0;
    }

    public static Method l0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public final boolean i0(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.p.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface j0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.n, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.t.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean k0(Object obj) {
        try {
            return ((Boolean) this.r.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method m0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // defpackage.vma, defpackage.qhc
    public final Typeface r(Context context, iv3 iv3Var, Resources resources, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (this.p == null) {
            return super.r(context, iv3Var, resources, i2);
        }
        try {
            objNewInstance = this.o.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            jv3[] jv3VarArr = iv3Var.a;
            int length = jv3VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    xma xmaVar = this;
                    if (!xmaVar.k0(objNewInstance)) {
                        break;
                    }
                    return xmaVar.j0(objNewInstance);
                }
                jv3 jv3Var = jv3VarArr[i3];
                String str = jv3Var.a;
                int i4 = jv3Var.e;
                int i5 = jv3Var.b;
                boolean z = jv3Var.c;
                FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(jv3Var.d);
                xma xmaVar2 = this;
                Context context2 = context;
                if (xmaVar2.i0(context2, objNewInstance, str, i4, i5, z ? 1 : 0, fontVariationAxisArrFromFontVariationSettings)) {
                    i3++;
                    this = xmaVar2;
                    context = context2;
                } else {
                    try {
                        xmaVar2.s.invoke(objNewInstance, null);
                        break;
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.vma, defpackage.qhc
    public final Typeface s(Context context, qv3[] qv3VarArr, int i2) throws IOException {
        Object objNewInstance;
        Typeface typefaceJ0;
        boolean zBooleanValue;
        if (qv3VarArr.length >= 1) {
            try {
                if (this.p != null) {
                    HashMap map = new HashMap();
                    for (qv3 qv3Var : qv3VarArr) {
                        if (qv3Var.e == 0) {
                            Uri uri = qv3Var.a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, hya.V(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.o.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = qv3VarArr.length;
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            Method method = this.s;
                            if (i3 >= length) {
                                if (!z) {
                                    method.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!k0(objNewInstance) || (typefaceJ0 = j0(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceJ0, i2);
                            }
                            qv3 qv3Var2 = qv3VarArr[i3];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(qv3Var2.a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.q.invoke(objNewInstance, byteBuffer, Integer.valueOf(qv3Var2.b), null, Integer.valueOf(qv3Var2.c), Integer.valueOf(qv3Var2.d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method.invoke(objNewInstance, null);
                                    break;
                                }
                                z = true;
                            }
                            i3++;
                            z = z;
                        }
                    }
                } else {
                    qv3 qv3VarY = qhc.y(qv3VarArr, i2);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(qv3VarY.a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(qv3VarY.c).setItalic(qv3VarY.d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // defpackage.qhc
    public final Typeface t(Context context, Resources resources, int i2, String str, int i3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (this.p == null) {
            return super.t(context, resources, i2, str, i3);
        }
        try {
            objNewInstance = this.o.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!i0(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.s.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (k0(objNewInstance)) {
                return j0(objNewInstance);
            }
        }
        return null;
    }
}
