package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.utils.ActivityTracker;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n7 {
    public final Context a;
    public final ActivityTracker b;
    public final o5 c;
    public final i6 d;

    public n7(Context context, ActivityTracker activityTracker, o5 o5Var, i6 i6Var) {
        context.getClass();
        activityTracker.getClass();
        o5Var.getClass();
        i6Var.getClass();
        this.a = context;
        this.b = activityTracker;
        this.c = o5Var;
        this.d = i6Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    public final void a(String str, String str2, Function1 function1) {
        Integer intOrNull;
        int iIntValue;
        function1.getClass();
        o5 o5Var = this.c;
        o5Var.getClass();
        m5[] m5VarArr = m5.a;
        Integer num = (Integer) o5Var.a.a.a("tg", Integer.TYPE, null);
        Integer num2 = (num == null || num.intValue() != -1) ? num : null;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            cf cfVar = o5Var.a.a;
            cfVar.getClass();
            String str3 = cfVar.a.get("config_ExperimentTestGroup");
            if (str3 != null && (intOrNull = StringsKt.toIntOrNull(str3)) != null && ((iIntValue = intOrNull.intValue()) == 0 || iIntValue2 == iIntValue)) {
                cf cfVar2 = o5Var.a.a;
                cfVar2.getClass();
                if ("useInlineInstalls".equals(cfVar2.a.get("config_ExperimentID"))) {
                    if (str != null) {
                        this.b.runWithActivity(new m7(str, this, function1, str2));
                        return;
                    }
                } else if (this.d.a.get("config_UseInlineInstalls", false)) {
                    if (str != null) {
                        this.b.runWithActivity(new m7(str, this, function1, str2));
                        return;
                    }
                }
            } else if (this.d.a.get("config_UseInlineInstalls", false)) {
                if (str != null && str.length() != 0) {
                    this.b.runWithActivity(new m7(str, this, function1, str2));
                    return;
                }
            }
        } else if (this.d.a.get("config_UseInlineInstalls", false)) {
            if (str != null) {
                this.b.runWithActivity(new m7(str, this, function1, str2));
                return;
            }
        }
        function1.invoke(Boolean.valueOf(yf.b(this.a, str2)));
    }
}
