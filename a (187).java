package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.ah6;
import defpackage.ck6;
import defpackage.eo;
import defpackage.fo;
import defpackage.jg8;
import defpackage.lo;
import defpackage.m55;
import defpackage.s7a;
import defpackage.zs9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final ah6 a;
    public final Object b;
    public final fo c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final c f;
    public final lo g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final lo f107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final lo f108i;
    public final lo j;

    public a(Object obj, ah6 ah6Var, Object obj2) {
        ah6Var.getClass();
        this.a = ah6Var;
        this.b = obj2;
        this.c = new fo(ah6Var, obj, null, Long.MIN_VALUE, Long.MIN_VALUE, false);
        Boolean bool = Boolean.FALSE;
        ck6 ck6Var = ck6.e;
        this.d = androidx.compose.runtime.e.f(bool, ck6Var);
        this.e = androidx.compose.runtime.e.f(obj, ck6Var);
        this.f = new c();
        new zs9(obj2, 1500.0f);
        lo loVar = (lo) ((Function1) ah6Var.b).invoke(obj);
        int iB = loVar.b();
        for (int i2 = 0; i2 < iB; i2++) {
            loVar.e(Float.NEGATIVE_INFINITY, i2);
        }
        this.g = loVar;
        lo loVar2 = (lo) ((Function1) this.a.b).invoke(obj);
        int iB2 = loVar2.b();
        for (int i3 = 0; i3 < iB2; i3++) {
            loVar2.e(Float.POSITIVE_INFINITY, i3);
        }
        this.f107h = loVar2;
        this.f108i = loVar;
        this.j = loVar2;
    }

    public static final Object a(a aVar, Object obj) {
        ah6 ah6Var = aVar.a;
        lo loVar = aVar.j;
        lo loVar2 = aVar.f108i;
        if (!Intrinsics.b(loVar2, aVar.g) || !Intrinsics.b(loVar, aVar.f107h)) {
            lo loVar3 = (lo) ((Function1) ah6Var.b).invoke(obj);
            int iB = loVar3.b();
            boolean z = false;
            for (int i2 = 0; i2 < iB; i2++) {
                if (loVar3.a(i2) < loVar2.a(i2) || loVar3.a(i2) > loVar.a(i2)) {
                    loVar3.e(jg8.c(loVar3.a(i2), loVar2.a(i2), loVar.a(i2)), i2);
                    z = true;
                }
            }
            if (z) {
                return ((Function1) ah6Var.c).invoke(loVar3);
            }
        }
        return obj;
    }

    public static final void b(a aVar) {
        fo foVar = aVar.c;
        foVar.c.d();
        foVar.d = Long.MIN_VALUE;
        aVar.d.setValue(Boolean.FALSE);
    }

    public static Object c(a aVar, Object obj, eo eoVar, Continuation continuation) {
        Object objInvoke = ((Function1) aVar.a.c).invoke(aVar.c.c);
        Object objD = aVar.d();
        ah6 ah6Var = aVar.a;
        eoVar.getClass();
        ah6Var.getClass();
        return c.a(aVar.f, new Animatable$runAnimation$2(aVar, objInvoke, new s7a(eoVar, ah6Var, objD, obj, (lo) ((Function1) ah6Var.b).invoke(objInvoke)), aVar.c.d, null, null), continuation);
    }

    public final Object d() {
        return this.c.b.getValue();
    }

    public final Object e(Comparable comparable, SuspendLambda suspendLambda) {
        Object objA = c.a(this.f, new Animatable$snapTo$2(this, comparable, null), suspendLambda);
        return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
    }

    public final Object f(SuspendLambda suspendLambda) {
        Object objA = c.a(this.f, new Animatable$stop$2(this, null), suspendLambda);
        return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
    }
}
