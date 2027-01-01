package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import defpackage.jd8;
import defpackage.md8;
import defpackage.pd8;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ld8 implements LifecycleEventObserver {
    public final /* synthetic */ md8 a;

    public ld8(md8 md8Var) {
        this.a = md8Var;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        int i2 = kd8.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
        final md8 md8Var = this.a;
        if (i2 == 1) {
            od8.a.execute(new Runnable() { // from class: com.newleaf.app.android.victor.hall.discover.h
                @Override // java.lang.Runnable
                public final void run() {
                    md8 md8Var2 = md8Var;
                    jd8 jd8Var = md8Var2.d;
                    HashMap map = jd8Var.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!((pd8) entry.getValue()).v) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap.isEmpty() && jd8Var.b == null) {
                        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                        jd8Var.b = com.newleaf.app.android.victor.util.c.c(null, null, null, new PvHelper$PvData$insertDbDelay$2(md8Var2, null));
                    }
                }
            });
        } else {
            if (i2 != 2) {
                return;
            }
            ds5Var.getLifecycle().c(this);
            od8.a.execute(new fr7(13, md8Var, ds5Var));
        }
    }
}
