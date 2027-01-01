package defpackage;

import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import com.newleaf.app.android.victor.cmsrn.engine.a;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ww0 {
    public static final Object a = new Object();
    public static final WeakHashMap b = new WeakHashMap();

    public static a a(CMSReactActivity cMSReactActivity, tw0 tw0Var) {
        a aVar;
        synchronized (a) {
            try {
                WeakHashMap weakHashMap = b;
                WeakReference weakReference = (WeakReference) weakHashMap.get(cMSReactActivity);
                if (weakReference == null || (aVar = (a) weakReference.get()) == null) {
                    a aVar2 = new a(cMSReactActivity, tw0Var);
                    weakHashMap.put(cMSReactActivity, new WeakReference(aVar2));
                    return aVar2;
                }
                if (aVar.b.equals(tw0Var)) {
                    return aVar;
                }
                throw new IllegalStateException(("CMSReactEngine config changed within one Activity: " + aVar.b + " -> " + tw0Var).toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
