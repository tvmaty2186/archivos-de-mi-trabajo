package defpackage;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zza {
    public static final WeakHashMap a = new WeakHashMap();

    public static synchronized yza a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            yza yzaVar = (yza) ((Map.Entry) it.next()).getKey();
            if (yzaVar.a.equals(str)) {
                return yzaVar;
            }
        }
    }
}
