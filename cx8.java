package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class cx8 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static ColorStateList a(Resources resources, int i2, Resources.Theme theme) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        zw8 zw8Var;
        ax8 ax8Var = new ax8(resources, theme);
        synchronized (c) {
            try {
                SparseArray sparseArray = (SparseArray) b.get(ax8Var);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (zw8Var = (zw8) sparseArray.get(i2)) == null) {
                    colorStateList = null;
                } else {
                    if (zw8Var.b.equals(resources.getConfiguration())) {
                        if (theme != null || zw8Var.c != 0) {
                            if (theme == null || zw8Var.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = zw8Var.a;
                    }
                    sparseArray.remove(i2);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListA = yd1.a(resources, resources.getXml(i2), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateListA == null) {
            return yw8.b(resources, i2, theme);
        }
        synchronized (c) {
            try {
                WeakHashMap weakHashMap = b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(ax8Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(ax8Var, sparseArray2);
                }
                sparseArray2.append(i2, new zw8(colorStateListA, ax8Var.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static Typeface b(int i2, Context context) {
        if (context.isRestricted()) {
            return null;
        }
        return d(context, i2, new TypedValue(), 0, null, false, false);
    }

    public static Typeface c(Context context, int i2, TypedValue typedValue, int i3, vu vuVar) {
        if (context.isRestricted()) {
            return null;
        }
        return d(context, i2, typedValue, i3, vuVar, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    public static Typeface d(Context context, int i2, TypedValue typedValue, int i3, lu0 lu0Var, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i2) + "\" (" + Integer.toHexString(i2) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i4 = typedValue.assetCookie;
            d36 d36Var = uma.b;
            Typeface typeface = (Typeface) d36Var.get(uma.b(resources, i2, string, i4, i3));
            int i5 = 19;
            if (typeface != null) {
                if (lu0Var != null) {
                    new Handler(Looper.getMainLooper()).post(new fr7(i5, lu0Var, typeface));
                }
                typefaceA = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        hv3 hv3VarX = r34.x(resources.getXml(i2), resources);
                        if (hv3VarX == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (lu0Var != null) {
                                lu0Var.n(-3);
                            }
                        } else {
                            typefaceA = uma.a(context, hv3VarX, resources, i2, string, typedValue.assetCookie, i3, lu0Var, z);
                        }
                    } else {
                        int i6 = typedValue.assetCookie;
                        Typeface typefaceT = uma.a.t(context, resources, i2, string, i3);
                        if (typefaceT != null) {
                            d36Var.put(uma.b(resources, i2, string, i6, i3), typefaceT);
                        }
                        if (lu0Var != null) {
                            if (typefaceT != null) {
                                new Handler(Looper.getMainLooper()).post(new fr7(i5, lu0Var, typefaceT));
                            } else {
                                lu0Var.n(-3);
                            }
                        }
                        typefaceA = typefaceT;
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                    if (lu0Var != null) {
                        lu0Var.n(-3);
                    }
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e2);
                    if (lu0Var != null) {
                        lu0Var.n(-3);
                    }
                }
            }
        } else if (lu0Var != null) {
            lu0Var.n(-3);
        }
        if (typefaceA != null || lu0Var != null || z2) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i2) + " could not be retrieved.");
    }
}
