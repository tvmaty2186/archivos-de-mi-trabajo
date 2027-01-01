package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a26 {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static t26 a(final String str, Callable callable, Runnable runnable) {
        v16 v16VarA = str == null ? null : w16.b.a(str);
        t26 t26Var = v16VarA != null ? new t26(v16VarA) : null;
        HashMap map = a;
        if (str != null && map.containsKey(str)) {
            t26Var = (t26) map.get(str);
        }
        if (t26Var != null) {
            if (runnable != null) {
                runnable.run();
            }
            return t26Var;
        }
        final int i2 = 0;
        t26 t26Var2 = new t26(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            t26Var2.b(new n26() { // from class: y16
                @Override // defpackage.n26
                public final void onResult(Object obj) {
                    int i3 = i2;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (i3) {
                        case 0:
                            HashMap map2 = a26.a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                a26.k();
                            }
                            break;
                        default:
                            HashMap map3 = a26.a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                a26.k();
                            }
                            break;
                    }
                }
            });
            final int i3 = 1;
            t26Var2.a(new n26() { // from class: y16
                @Override // defpackage.n26
                public final void onResult(Object obj) {
                    int i4 = i3;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (i4) {
                        case 0:
                            HashMap map2 = a26.a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                a26.k();
                            }
                            break;
                        default:
                            HashMap map3 = a26.a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                a26.k();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, t26Var2);
                if (map.size() == 1) {
                    k();
                }
            }
        }
        return t26Var2;
    }

    public static r26 b(Context context, String str, String str2) {
        v16 v16VarA = str2 == null ? null : w16.b.a(str2);
        if (v16VarA != null) {
            return new r26(v16VarA);
        }
        try {
            return c(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new r26(e);
        }
    }

    public static r26 c(Context context, InputStream inputStream, String str) {
        v16 v16VarA = str == null ? null : w16.b.a(str);
        if (v16VarA != null) {
            return new r26(v16VarA);
        }
        try {
            in8 in8Var = new in8(sa2.T(inputStream));
            int i2 = 1;
            if (j(in8Var, c).booleanValue()) {
                return h(context, new ZipInputStream(new ys0(in8Var, i2)), str);
            }
            if (j(in8Var, d).booleanValue()) {
                return e(new GZIPInputStream(new ys0(in8Var, i2)), str);
            }
            String[] strArr = a.e;
            return f(new c(in8Var), str, true);
        } catch (IOException e) {
            return new r26(e);
        }
    }

    public static t26 d(InputStream inputStream, String str) {
        return a(str, new ll(5, inputStream, str), new lw3(inputStream, 17));
    }

    public static r26 e(InputStream inputStream, String str) {
        in8 in8Var = new in8(sa2.T(inputStream));
        String[] strArr = a.e;
        return f(new c(in8Var), str, true);
    }

    public static r26 f(c cVar, String str, boolean z) {
        try {
            v16 v16VarA = str == null ? null : w16.b.a(str);
            if (v16VarA != null) {
                return new r26(v16VarA);
            }
            v16 v16VarA2 = b26.a(cVar);
            if (str != null) {
                w16.b.a.put(str, v16VarA2);
            }
            return new r26(v16VarA2);
        } catch (Exception e) {
            return new r26(e);
        } finally {
            if (z) {
                tya.b(cVar);
            }
        }
    }

    public static r26 g(Context context, int i2, String str) {
        v16 v16VarA = str == null ? null : w16.b.a(str);
        if (v16VarA != null) {
            return new r26(v16VarA);
        }
        try {
            in8 in8Var = new in8(sa2.T(context.getResources().openRawResource(i2)));
            int i3 = 1;
            if (j(in8Var, c).booleanValue()) {
                return h(context, new ZipInputStream(new ys0(in8Var, i3)), str);
            }
            if (!j(in8Var, d).booleanValue()) {
                String[] strArr = a.e;
                return f(new c(in8Var), str, true);
            }
            try {
                return e(new GZIPInputStream(new ys0(in8Var, i3)), str);
            } catch (IOException e) {
                return new r26(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new r26(e2);
        }
    }

    public static r26 h(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return i(context, zipInputStream, str);
        } finally {
            tya.b(zipInputStream);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0146 A[Catch: IOException -> 0x02b6, TryCatch #0 {IOException -> 0x02b6, blocks: (B:7:0x0017, B:9:0x001d, B:12:0x0026, B:14:0x0032, B:73:0x0176, B:15:0x0037, B:17:0x0043, B:18:0x0048, B:20:0x0054, B:21:0x006c, B:24:0x0076, B:26:0x007e, B:28:0x0086, B:31:0x0090, B:33:0x0098, B:36:0x00a1, B:37:0x00a6, B:39:0x00b8, B:41:0x00d9, B:68:0x013c, B:70:0x0146, B:71:0x0163, B:67:0x011b, B:72:0x0167, B:5:0x000f, B:42:0x00e2, B:53:0x0103, B:66:0x011a, B:65:0x0117), top: B:125:0x000f, inners: #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0146, please report this as an issue */
    public static r26 i(Context context, ZipInputStream zipInputStream, String str) {
        v16 v16VarA;
        m26 m26Var;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            v16VarA = null;
        } else {
            try {
                v16VarA = w16.b.a(str);
            } catch (IOException e) {
                return new r26(e);
            }
        }
        if (v16VarA != null) {
            return new r26(v16VarA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        v16 v16Var = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                in8 in8Var = new in8(sa2.T(zipInputStream));
                String[] strArr = a.e;
                v16Var = f(new c(in8Var), null, false).a;
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new r26(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = zipInputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i2);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable unused) {
                    dz5.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ");
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        dz5.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile);
                    nextEntry = zipInputStream.getNextEntry();
                }
                Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                if (!file.delete()) {
                    dz5.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile2);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (v16Var == null) {
            return new r26(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) v16Var.c()).values().iterator();
            do {
                if (!it.hasNext()) {
                    m26Var = null;
                    break;
                }
                m26Var = (m26) it.next();
            } while (!m26Var.d.equals(str4));
            if (m26Var != null) {
                m26Var.f = tya.d((Bitmap) entry.getValue(), m26Var.a, m26Var.b);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (pu3 pu3Var : v16Var.f.values()) {
                if (pu3Var.a.equals(entry2.getKey())) {
                    pu3Var.d = (Typeface) entry2.getValue();
                    z = true;
                }
            }
            if (!z) {
                dz5.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) v16Var.c()).entrySet().iterator();
            while (it2.hasNext()) {
                m26 m26Var2 = (m26) ((Map.Entry) it2.next()).getValue();
                if (m26Var2 == null) {
                    return null;
                }
                String str5 = m26Var2.d;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        m26Var2.f = tya.d(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), m26Var2.a, m26Var2.b);
                    } catch (IllegalArgumentException unused2) {
                        dz5.c("data URL did not have correct base64 format.");
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            w16.b.a.put(str, v16Var);
        }
        return new r26(v16Var);
    }

    public static Boolean j(in8 in8Var, byte[] bArr) {
        try {
            in8 in8VarPeek = in8Var.peek();
            for (byte b2 : bArr) {
                if (in8VarPeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            in8VarPeek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            dz5.a.getClass();
            AsyncUpdates asyncUpdates = um5.a;
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void k() {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() > 0) {
            throw dv9.d(0, arrayList);
        }
    }

    public static String l(int i2, Context context) {
        return jl5.j(new StringBuilder("rawRes"), (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", i2);
    }
}
