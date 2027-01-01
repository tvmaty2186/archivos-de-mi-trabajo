package defpackage;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.util.SparseArray;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ci8 {
    public static final String[] c = {"", "_bold", "_italic", "_bold_italic"};
    public static final String[] d = {".ttf", ".otf"};
    public static final ci8 e = new ci8();
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    public final Typeface a(String str, bi8 bi8Var, AssetManager assetManager) {
        int i2;
        Typeface typefaceCreate;
        str.getClass();
        LinkedHashMap linkedHashMap = this.b;
        if (linkedHashMap.containsKey(str)) {
            return bi8Var.a((Typeface) linkedHashMap.get(str));
        }
        LinkedHashMap linkedHashMap2 = this.a;
        Object ai8Var = linkedHashMap2.get(str);
        if (ai8Var == null) {
            ai8Var = new ai8();
            linkedHashMap2.put(str, ai8Var);
        }
        SparseArray sparseArray = ((ai8) ai8Var).a;
        int i3 = bi8Var.b;
        boolean z = bi8Var.a;
        int i4 = 0;
        if (i3 < 700) {
            i2 = z ? 2 : 0;
        } else {
            i2 = z ? 3 : 1;
        }
        Typeface typeface = (Typeface) sparseArray.get(i2);
        if (typeface != null) {
            return typeface;
        }
        if (assetManager != null) {
            String str2 = c[i2];
            while (true) {
                if (i4 >= 2) {
                    break;
                }
                try {
                    typefaceCreate = Typeface.createFromAsset(assetManager, do3.j("fonts/", str, str2, d[i4]));
                    typefaceCreate.getClass();
                } catch (RuntimeException unused) {
                    i4++;
                }
            }
            typefaceCreate = Typeface.create(str, i2);
            typefaceCreate.getClass();
        } else {
            typefaceCreate = Typeface.create(str, i2);
            typefaceCreate.getClass();
        }
        sparseArray.put(i2, typefaceCreate);
        return typefaceCreate;
    }
}
