package androidx.lifecycle;

import defpackage.ds5;
import defpackage.ki1;
import defpackage.px8;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.zz0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements LifecycleEventObserver {
    public final /* synthetic */ Lifecycle$Event a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ ws1 c;
    public final /* synthetic */ Lifecycle$Event d;
    public final /* synthetic */ zz0 e;
    public final /* synthetic */ kotlinx.coroutines.sync.a f;
    public final /* synthetic */ Function2 g;

    public c(Lifecycle$Event lifecycle$Event, Ref$ObjectRef ref$ObjectRef, ws1 ws1Var, Lifecycle$Event lifecycle$Event2, zz0 zz0Var, kotlinx.coroutines.sync.a aVar, Function2 function2) {
        this.a = lifecycle$Event;
        this.b = ref$ObjectRef;
        this.c = ws1Var;
        this.d = lifecycle$Event2;
        this.e = zz0Var;
        this.f = aVar;
        this.g = function2;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, yt9] */
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        Lifecycle$Event lifecycle$Event2 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        if (lifecycle$Event == lifecycle$Event2) {
            ref$ObjectRef.element = ki1.C(this.c, null, null, new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1(this.f, this.g, null), 3);
            return;
        }
        if (lifecycle$Event == this.d) {
            xh5 xh5Var = (xh5) ref$ObjectRef.element;
            if (xh5Var != null) {
                xh5Var.h(null);
            }
            ref$ObjectRef.element = null;
        }
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            px8 px8Var = Result.Companion;
            this.e.resumeWith(Result.m806constructorimpl(Unit.a));
        }
    }
}
