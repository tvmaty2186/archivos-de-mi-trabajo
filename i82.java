package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i82 implements gi4, hi4 {
    public final vk1 a;
    public final Context b;
    public final tb8 c;
    public final Set d;
    public final Executor e;

    public i82(Context context, String str, Set set, tb8 tb8Var, Executor executor) {
        this.a = new vk1(1, context, str);
        this.d = set;
        this.e = executor;
        this.c = tb8Var;
        this.b = context;
    }

    public final Task a() {
        if (!yxa.a(this.b)) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new h82(this, 0));
    }

    public final void b() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
        } else if (!yxa.a(this.b)) {
            Tasks.forResult(null);
        } else {
            Tasks.call(this.e, new h82(this, 1));
        }
    }
}
