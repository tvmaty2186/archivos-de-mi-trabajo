package com.newleaf.app.android.victor.notification;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.util.g;
import defpackage.cd1;
import defpackage.g58;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.notification.ForegroundServiceManager$getForegroundServiceConfig$1", f = "ForegroundServiceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ForegroundServiceManager$getForegroundServiceConfig$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public ForegroundServiceManager$getForegroundServiceConfig$1(Continuation<? super ForegroundServiceManager$getForegroundServiceConfig$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ForegroundServiceManager$getForegroundServiceConfig$1 foregroundServiceManager$getForegroundServiceConfig$1 = new ForegroundServiceManager$getForegroundServiceConfig$1(continuation);
        foregroundServiceManager$getForegroundServiceConfig$1.L$0 = obj;
        return foregroundServiceManager$getForegroundServiceConfig$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((ForegroundServiceManager$getForegroundServiceConfig$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (a.d == null) {
            k.k.getClass();
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if (!g58Var.a("close_android_front_service", false).booleanValue()) {
                a.d = new ForegroundServiceConfig(cd1.k(new ForegroundServiceItem(MBridgeConstans.ENDCARD_URL_TYPE_PL, 1, 1, 1, 4, null, null, null, null)));
                rv.S("ForegroundService", "create default foregroundServiceConfig " + errException);
            }
        }
        a.d();
        return Unit.a;
    }
}
