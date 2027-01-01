package androidx.credentials;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.exceptions.ClearCredentialProviderConfigurationException;
import defpackage.jw1;
import defpackage.lw1;
import defpackage.m55;
import defpackage.opb;
import defpackage.q81;
import defpackage.sx;
import defpackage.w74;
import defpackage.wt9;
import defpackage.z51;
import defpackage.zz0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    default Object a(q81 q81Var, Continuation continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final CancellationSignal cancellationSignal = new CancellationSignal();
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: androidx.credentials.CredentialManager$clearCredentialState$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }

            public final void invoke(@Nullable Throwable th) {
                cancellationSignal.cancel();
            }
        });
        wt9 wt9Var = new wt9(zz0Var, 15);
        sx sxVar = new sx(1);
        lw1 lw1VarA = z51.a(new z51(((jw1) this).a));
        if (lw1VarA == null) {
            wt9Var.onError(new ClearCredentialProviderConfigurationException("clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            lw1VarA.onClearCredential(q81Var, cancellationSignal, sxVar, wt9Var);
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    default Object b(Context context, w74 w74Var, Continuation continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final CancellationSignal cancellationSignal = new CancellationSignal();
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: androidx.credentials.CredentialManager$getCredential$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }

            public final void invoke(@Nullable Throwable th) {
                cancellationSignal.cancel();
            }
        });
        jw1 jw1Var = (jw1) this;
        jw1Var.c(context, w74Var, cancellationSignal, new sx(1), new opb(zz0Var, 16));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }
}
