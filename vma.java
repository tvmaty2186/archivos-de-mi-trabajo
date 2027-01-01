package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class vma extends qhc {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Class f4394i = null;
    public static Constructor j = null;
    public static Method k = null;
    public static Method l = null;
    public static boolean m = false;

    public static boolean g0(String str, boolean z, int i2, Object obj) throws NoSuchMethodException {
        h0();
        try {
            return ((Boolean) k.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            kd4.k(e);
            return false;
        }
    }

    public static void h0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (m) {
            return;
        }
        m = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        j = constructor;
        f4394i = cls;
        k = method2;
        l = method;
    }

    @Override // defpackage.qhc
    public Typeface r(Context context, iv3 iv3Var, Resources resources, int i2) throws NoSuchMethodException {
        h0();
        try {
            Object objNewInstance = j.newInstance(null);
            for (jv3 jv3Var : iv3Var.a) {
                File fileH = hya.H(context);
                if (fileH == null) {
                    return null;
                }
                try {
                    if (!hya.v(fileH, resources, jv3Var.f)) {
                        return null;
                    }
                    if (!g0(fileH.getPath(), jv3Var.c, jv3Var.b, objNewInstance)) {
                        return null;
                    }
                    fileH.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileH.delete();
                }
            }
            h0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f4394i, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) l.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                kd4.k(e);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            kd4.k(e2);
            return null;
        }
    }

    @Override // defpackage.qhc
    public Typeface s(Context context, qv3[] qv3VarArr, int i2) {
        File file;
        Typeface typefaceCreateFromFile;
        if (qv3VarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(qhc.y(qv3VarArr, i2).a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileH = hya.H(context);
                        if (fileH == null) {
                            typefaceCreateFromFile = null;
                        } else {
                            try {
                                if (hya.w(fileH, fileInputStream)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileH.getPath());
                                    fileH.delete();
                                } else {
                                    fileH.delete();
                                    typefaceCreateFromFile = null;
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th3) {
                                fileH.delete();
                                throw th3;
                            }
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}
