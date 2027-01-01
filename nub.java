package defpackage;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.impl.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nub {
    public final a a;
    public final String b;
    public final ExistingWorkPolicy c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public xj6 f3759h;

    static {
        vy5.e("WorkContinuationImpl");
    }

    public nub(a aVar, String str, ExistingWorkPolicy existingWorkPolicy, List list, int i2) {
        this.a = aVar;
        this.b = str;
        this.c = existingWorkPolicy;
        this.d = list;
        this.e = new ArrayList(list.size());
        this.f = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (existingWorkPolicy == ExistingWorkPolicy.REPLACE && ((cvb) list.get(i3)).b.u != Long.MAX_VALUE) {
                zg0.p("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
                throw null;
            }
            String string = ((cvb) list.get(i3)).a.toString();
            string.getClass();
            this.e.add(string);
            this.f.add(string);
        }
    }

    public static HashSet b(nub nubVar) {
        HashSet hashSet = new HashSet();
        nubVar.getClass();
        return hashSet;
    }

    public final xj6 a() {
        if (this.g) {
            vy5 vy5VarC = vy5.c();
            TextUtils.join(", ", this.e);
            vy5VarC.getClass();
        } else {
            a aVar = this.a;
            this.f3759h = rv.W(aVar.b.n, "EnqueueRunnable_" + this.c.name(), ((vub) aVar.d).a, new eqb(this, 1));
        }
        return this.f3759h;
    }

    public nub(a aVar, List list) {
        this(aVar, null, ExistingWorkPolicy.KEEP, list, 0);
    }

    public nub(a aVar, String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        this(aVar, str, existingWorkPolicy, list, 0);
    }
}
