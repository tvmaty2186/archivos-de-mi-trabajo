package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m03 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a() {
        a.clear();
    }

    public static Drawable b(Context context, int i2) {
        Drawable.ConstantState constantState;
        context.getClass();
        try {
            ConcurrentHashMap concurrentHashMap = a;
            WeakReference weakReference = (WeakReference) concurrentHashMap.get(Integer.valueOf(i2));
            Drawable.ConstantState constantState2 = weakReference != null ? (Drawable.ConstantState) weakReference.get() : null;
            if (constantState2 != null) {
                return constantState2.newDrawable(context.getResources());
            }
            Drawable drawable = pq1.getDrawable(context, i2);
            if (drawable != null && (constantState = drawable.getConstantState()) != null) {
                concurrentHashMap.put(Integer.valueOf(i2), new WeakReference(constantState));
            }
            return drawable;
        } catch (Exception unused) {
            return pq1.getDrawable(context, i2);
        }
    }
}
