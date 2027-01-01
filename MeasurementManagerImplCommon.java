package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import defpackage.abc;
import defpackage.aqb;
import defpackage.bqb;
import defpackage.m55;
import defpackage.oa6;
import defpackage.pq9;
import defpackage.se2;
import defpackage.sx;
import defpackage.zz0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MeasurementManagerImplCommon extends oa6 {
    public final MeasurementManager a;

    public MeasurementManagerImplCommon(MeasurementManager measurementManager) {
        measurementManager.getClass();
        this.a = measurementManager;
    }

    public static Object e(MeasurementManagerImplCommon measurementManagerImplCommon, se2 se2Var, Continuation<? super Unit> continuation) {
        new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation)).v();
        MeasurementManager measurementManager = measurementManagerImplCommon.a;
        throw null;
    }

    public static Object f(MeasurementManagerImplCommon measurementManagerImplCommon, Continuation<? super Integer> continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        measurementManagerImplCommon.a.getMeasurementApiStatus(new sx(1), androidx.core.os.a.a(zz0Var));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    public static /* synthetic */ Object h(MeasurementManagerImplCommon measurementManagerImplCommon, pq9 pq9Var, Continuation<? super Unit> continuation) {
        Object objV = abc.v(new MeasurementManagerImplCommon$registerSource$4(pq9Var, measurementManagerImplCommon, null), continuation);
        return objV == m55.getCOROUTINE_SUSPENDED() ? objV : Unit.a;
    }

    public static Object i(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        measurementManagerImplCommon.a.registerSource(uri, inputEvent, new sx(1), androidx.core.os.a.a(zz0Var));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static Object j(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, Continuation<? super Unit> continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        measurementManagerImplCommon.a.registerTrigger(uri, new sx(1), androidx.core.os.a.a(zz0Var));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static Object l(MeasurementManagerImplCommon measurementManagerImplCommon, aqb aqbVar, Continuation<? super Unit> continuation) {
        new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation)).v();
        MeasurementManager measurementManager = measurementManagerImplCommon.a;
        throw null;
    }

    public static Object n(MeasurementManagerImplCommon measurementManagerImplCommon, bqb bqbVar, Continuation<? super Unit> continuation) {
        new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation)).v();
        MeasurementManager measurementManager = measurementManagerImplCommon.a;
        throw null;
    }

    @Override // defpackage.oa6
    @Nullable
    public Object a(@NotNull Continuation<? super Integer> continuation) {
        return f(this, continuation);
    }

    @Override // defpackage.oa6
    @Nullable
    public Object b(@NotNull Uri uri, @Nullable InputEvent inputEvent, @NotNull Continuation<? super Unit> continuation) {
        return i(this, uri, inputEvent, continuation);
    }

    @Override // defpackage.oa6
    @Nullable
    public Object c(@NotNull Uri uri, @NotNull Continuation<? super Unit> continuation) {
        return j(this, uri, continuation);
    }

    @Nullable
    public Object d(@NotNull se2 se2Var, @NotNull Continuation<? super Unit> continuation) {
        return e(this, se2Var, continuation);
    }

    @Nullable
    public Object g(@NotNull pq9 pq9Var, @NotNull Continuation<? super Unit> continuation) {
        return h(this, pq9Var, continuation);
    }

    @Nullable
    public Object k(@NotNull aqb aqbVar, @NotNull Continuation<? super Unit> continuation) {
        return l(this, aqbVar, continuation);
    }

    @Nullable
    public Object m(@NotNull bqb bqbVar, @NotNull Continuation<? super Unit> continuation) {
        return n(this, bqbVar, continuation);
    }
}
