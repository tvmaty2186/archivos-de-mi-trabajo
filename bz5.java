package defpackage;

import android.text.TextUtils;
import android.util.Log;
import io.bidmachine.iab.utils.Logger$LogLevel;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bz5 {
    public static Logger$LogLevel c = Logger$LogLevel.error;
    public final String a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    public bz5(String str) {
        this.a = str;
    }

    public final void a(Logger$LogLevel logger$LogLevel, String str, String str2, Object... objArr) {
        int i2;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Logger$LogLevel logger$LogLevel2 = c;
        boolean z = logger$LogLevel2 != null && logger$LogLevel2.getValue() <= logger$LogLevel.getValue();
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        boolean zIsEmpty = copyOnWriteArrayList.isEmpty();
        if (z || !zIsEmpty) {
            String strJ = do3.j("[", str, "] ", str2);
            if (objArr.length != 0) {
                try {
                    strJ = String.format(strJ, objArr);
                } catch (Throwable unused) {
                }
            }
            if (z && (i2 = wy5.a[logger$LogLevel.ordinal()]) != 1 && i2 == 2) {
                Log.e(this.a, strJ);
            }
            if (zIsEmpty) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            if (it.hasNext()) {
                throw dv9.e(it);
            }
        }
    }
}
