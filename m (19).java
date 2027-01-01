package androidx.compose.ui.platform;

import android.view.View;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import defpackage.aub;
import defpackage.ds5;
import defpackage.ki1;
import defpackage.px8;
import defpackage.uq1;
import defpackage.yn5;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements LifecycleEventObserver {
    public final /* synthetic */ uq1 a;
    public final /* synthetic */ androidx.compose.runtime.j b;
    public final /* synthetic */ androidx.compose.runtime.l c;
    public final /* synthetic */ Ref$ObjectRef d;
    public final /* synthetic */ View e;

    public m(uq1 uq1Var, androidx.compose.runtime.j jVar, androidx.compose.runtime.l lVar, Ref$ObjectRef ref$ObjectRef, View view) {
        this.a = uq1Var;
        this.b = jVar;
        this.c = lVar;
        this.d = ref$ObjectRef;
        this.e = view;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        boolean z;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        int i2 = aub.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
        if (i2 == 1) {
            ki1.C(this.a, null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.d, this.c, ds5Var, this, this.e, null), 1);
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                this.c.s();
                return;
            }
            androidx.compose.runtime.j jVar = this.b;
            if (jVar != null) {
                yn5 yn5Var = jVar.b;
                synchronized (yn5Var.a) {
                    yn5Var.d = false;
                    Unit unit = Unit.a;
                }
                return;
            }
            return;
        }
        androidx.compose.runtime.j jVar2 = this.b;
        if (jVar2 != null) {
            yn5 yn5Var2 = jVar2.b;
            synchronized (yn5Var2.a) {
                try {
                    synchronized (yn5Var2.a) {
                        z = yn5Var2.d;
                    }
                    if (z) {
                        return;
                    }
                    ArrayList arrayList = yn5Var2.b;
                    yn5Var2.b = yn5Var2.c;
                    yn5Var2.c = arrayList;
                    yn5Var2.d = true;
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Continuation continuation = (Continuation) arrayList.get(i3);
                        px8 px8Var = Result.Companion;
                        continuation.resumeWith(Result.m806constructorimpl(Unit.a));
                    }
                    arrayList.clear();
                    Unit unit2 = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
