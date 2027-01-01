package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fv3 {
    public static final d36 a = new d36(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final hl9 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new v29(4));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new hl9(0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static ev3 a(String str, Context context, oc2 oc2Var, int i2) {
        d36 d36Var = a;
        Typeface typeface = (Typeface) d36Var.get(str);
        if (typeface != null) {
            return new ev3(typeface);
        }
        try {
            m10 m10VarY = sa2.y(context, oc2Var);
            qv3[] qv3VarArr = (qv3[]) m10VarY.c;
            int i3 = m10VarY.b;
            int i4 = 1;
            if (i3 != 0) {
                if (i3 != 1) {
                    i4 = -3;
                    break;
                }
                i4 = -2;
            } else if (qv3VarArr != null && qv3VarArr.length != 0) {
                i4 = 0;
                for (qv3 qv3Var : qv3VarArr) {
                    int i5 = qv3Var.e;
                    if (i5 != 0) {
                        if (i5 >= 0) {
                            i4 = i5;
                            break;
                        }
                        i4 = -3;
                        break;
                    }
                }
            }
            if (i4 != 0) {
                return new ev3(i4);
            }
            Typeface typefaceS = uma.a.s(context, qv3VarArr, i2);
            if (typefaceS == null) {
                return new ev3(-3);
            }
            d36Var.put(str, typefaceS);
            return new ev3(typefaceS);
        } catch (PackageManager.NameNotFoundException unused) {
            return new ev3(-1);
        }
    }
}
