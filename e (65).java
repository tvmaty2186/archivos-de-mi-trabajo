package com.tapjoy.internal;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.SystemClock;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static g a;

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    public static void a(Activity activity) {
        g2 g2Var;
        int taskId;
        Intent intent;
        Set<String> categories;
        ComponentName component;
        g gVar = a;
        if (gVar != null) {
            if (activity != null && (taskId = activity.getTaskId()) != -1 && (intent = activity.getIntent()) != null && (categories = intent.getCategories()) != null && categories.contains("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(intent.getAction()) && (component = intent.getComponent()) != null) {
                Integer num = (Integer) gVar.b.put(component.getClassName(), Integer.valueOf(taskId));
                if (num == null || num.intValue() != taskId) {
                    gVar.e.c();
                } else if (!gVar.d) {
                    g2Var = gVar.c;
                    g2Var.getClass();
                    if (SystemClock.elapsedRealtime() - g2Var.b > g2Var.a) {
                        gVar.e.c();
                    }
                }
            } else if (!gVar.d) {
                g2Var = gVar.c;
                g2Var.getClass();
                try {
                    if (SystemClock.elapsedRealtime() - g2Var.b > g2Var.a) {
                        gVar.e.c();
                    }
                } catch (NullPointerException unused) {
                }
            }
            gVar.d = true;
        }
    }
}
