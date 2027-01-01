package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class oub {
    public static WorkDatabase a(Context context, Executor executor, ta1 ta1Var, boolean z) {
        sz8 sz8VarY;
        context.getClass();
        executor.getClass();
        ta1Var.getClass();
        if (z) {
            sz8VarY = new sz8(context, WorkDatabase.class, null);
            sz8VarY.f4156i = true;
        } else {
            sz8VarY = xz8.y(context, WorkDatabase.class, "androidx.work.workdb");
            sz8VarY.f4155h = new st0(context);
        }
        sz8VarY.f = executor;
        sz8VarY.d.add(new n81(ta1Var));
        sz8VarY.a(ok6.f);
        sz8VarY.a(new vv8(context, 2, 3));
        sz8VarY.a(ok6.g);
        sz8VarY.a(ok6.f3815h);
        sz8VarY.a(new vv8(context, 5, 6));
        sz8VarY.a(ok6.f3816i);
        sz8VarY.a(ok6.j);
        sz8VarY.a(ok6.k);
        sz8VarY.a(new vv8(context));
        sz8VarY.a(new vv8(context, 10, 11));
        sz8VarY.a(ok6.b);
        sz8VarY.a(ok6.c);
        sz8VarY.a(ok6.d);
        sz8VarY.a(ok6.e);
        sz8VarY.a(new vv8(context, 21, 22));
        sz8VarY.p = false;
        sz8VarY.q = true;
        return (WorkDatabase) sz8VarY.b();
    }
}
