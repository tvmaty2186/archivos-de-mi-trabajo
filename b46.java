package defpackage;

import android.os.Looper;
import java.util.Iterator;
import kotlin.sequences.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b46 {
    public static final yg4 a;

    static {
        String property;
        int i2 = v5a.a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        Iterator it = a.n(tb9.c(jl5.n())).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                ((ml) next).getClass();
                do {
                    ((ml) it.next()).getClass();
                } while (it.hasNext());
            }
        }
        if (((ml) next) == null) {
            j2b.h("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            return;
        }
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            a = new yg4(zg4.a(mainLooper));
        } else {
            j2b.h("The main looper is not available");
        }
    }
}
