package defpackage;

import android.text.TextUtils;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class xi5 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public static hx6 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (hx6 hx6Var : a) {
            hx6Var.getClass();
            if (str.startsWith("nativestorage://")) {
                return hx6Var;
            }
        }
        return null;
    }
}
