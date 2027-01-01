package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vj implements uj {
    public static volatile vj c;
    public final yw a;
    public final ConcurrentHashMap b;

    public vj(yw ywVar) {
        Preconditions.checkNotNull(ywVar);
        this.a = ywVar;
        this.b = new ConcurrentHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Bundle bundle, String str, String str2) {
        boolean z;
        E e;
        if (mcc.c.contains(str)) {
            return;
        }
        boolean z2 = false;
        if (!mcc.b.contains(str2)) {
            ImmutableList immutableList = mcc.d;
            int size = immutableList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z = true;
                    break;
                }
                E e2 = immutableList.get(i2);
                i2++;
                if (bundle.containsKey((String) e2)) {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            if (!"_cmp".equals(str2)) {
                z2 = true;
            } else if (!mcc.c.contains(str)) {
                ImmutableList immutableList2 = mcc.d;
                int size2 = immutableList2.size();
                int i3 = 0;
                do {
                    if (i3 < size2) {
                        e = immutableList2.get(i3);
                        i3++;
                    } else {
                        switch (str) {
                            case "fcm":
                                bundle.putString("_cis", "fcm_integration");
                                break;
                            case "fdl":
                                bundle.putString("_cis", "fdl_integration");
                                break;
                            case "fiam":
                                bundle.putString("_cis", "fiam_integration");
                                break;
                        }
                        z2 = true;
                    }
                } while (!bundle.containsKey((String) e));
            }
            if (z2) {
                if ("clx".equals(str) && "_ae".equals(str2)) {
                    bundle.putLong("_r", 1L);
                }
                this.a.a.zzb(str, str2, bundle);
            }
        }
    }

    public final fi4 b(String str, py5 py5Var) {
        Object obj;
        qp9 qp9Var;
        byb bybVar;
        Preconditions.checkNotNull(py5Var);
        if (!mcc.c.contains(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                yw ywVar = this.a;
                if (zEquals) {
                    bybVar = new byb(ywVar, py5Var);
                } else if ("clx".equals(str)) {
                    qp9Var = new qp9();
                    qp9Var.a = py5Var;
                    ywVar.a.zza(new ddc(qp9Var));
                } else {
                    obj = null;
                }
                if (obj != null) {
                    obj = qp9Var;
                    obj = bybVar;
                    concurrentHashMap.put(str, obj);
                    return new fi4(9);
                }
            }
        }
        obj = qp9Var;
        obj = bybVar;
        return null;
    }
}
