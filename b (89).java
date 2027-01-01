package androidx.room;

import android.content.Intent;
import defpackage.es3;
import defpackage.gr3;
import defpackage.l25;
import defpackage.m55;
import defpackage.uo4;
import defpackage.x39;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final RoomDatabase a;
    public final String[] b;
    public final k c;
    public final LinkedHashMap d;
    public final ReentrantLock e;
    public final uo4 f;
    public final uo4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f262i;
    public final Object j;

    public b(RoomDatabase roomDatabase, HashMap map, HashMap map2, String... strArr) {
        this.a = roomDatabase;
        this.b = strArr;
        k kVar = new k(roomDatabase, map, map2, strArr, roomDatabase.getUseTempTrackingTable$room_runtime(), new InvalidationTracker$implementation$1(this));
        this.c = kVar;
        this.d = new LinkedHashMap();
        this.e = new ReentrantLock();
        this.f = new uo4(this, 17);
        this.g = new uo4(this, 18);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.j = new Object();
        kVar.k = new l25(this, 1);
    }

    public final gr3 a(String[] strArr) {
        k kVar = this.c;
        Pair pairG = kVar.g(strArr);
        String[] strArr2 = (String[]) pairG.component1();
        int[] iArr = (int[]) pairG.component2();
        strArr2.getClass();
        iArr.getClass();
        x39 x39Var = new x39(new TriggerBasedInvalidationTracker$createFlow$1(kVar, iArr, true, strArr2, null));
        e eVar = this.f262i;
        es3 es3VarA = eVar != null ? eVar.a(strArr2) : null;
        return es3VarA != null ? kotlinx.coroutines.flow.e.q(x39Var, es3VarA) : x39Var;
    }

    public final void b() {
        this.c.e(this.f, this.g);
    }

    public final Object c(SuspendLambda suspendLambda) {
        Object objF = this.c.f(suspendLambda);
        return objF == m55.getCOROUTINE_SUSPENDED() ? objF : Unit.a;
    }
}
