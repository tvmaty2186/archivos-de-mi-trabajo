package com.newleaf.app.android.victor.base.mvvm;

import com.google.gson.JsonSyntaxException;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.TimeOutException;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.base.mvvm.BaseViewModel$simpleLaunch$1$2$1", f = "BaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class BaseViewModel$simpleLaunch$1$2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<ErrException, Unit> $err;
    final /* synthetic */ String $flag;
    final /* synthetic */ Throwable $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseViewModel$simpleLaunch$1$2$1(Throwable th, Function1<? super ErrException, Unit> function1, String str, Continuation<? super BaseViewModel$simpleLaunch$1$2$1> continuation) {
        super(2, continuation);
        this.$it = th;
        this.$err = function1;
        this.$flag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseViewModel$simpleLaunch$1$2$1(this.$it, this.$err, this.$flag, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BaseViewModel$simpleLaunch$1$2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        Throwable th = this.$it;
        if ((th instanceof FileNotFoundException) || (th instanceof JsonSyntaxException)) {
            Function1<ErrException, Unit> function1 = this.$err;
            if (function1 != null) {
                function1.invoke(new ErrException("-5", ji1.o(R.string.common_load_fail_data_error), null, 4, null));
            }
        } else {
            boolean z = th instanceof TimeOutException;
            Function1<ErrException, Unit> function2 = this.$err;
            if (z) {
                if (function2 != null) {
                    function2.invoke(new ErrException("-2", ji1.o(R.string.network_exception_des), null, 4, null));
                }
            } else if (th instanceof ErrException) {
                if (function2 != null) {
                    function2.invoke(th);
                }
                String str = this.$flag;
                if (str != null) {
                    Throwable th2 = this.$it;
                    String string = Intrinsics.b(((ErrException) th2).getCode(), "-11") ? "User login failed" : th2.toString();
                    c cVar = lt8.a;
                    cVar.getClass();
                    c.s(cVar, "-1", string, str, "", "", 0, 0, "", "", null, 512);
                }
            } else {
                if (function2 != null) {
                    function2.invoke(new ErrException("-6", this.$it.getMessage(), null, 4, null));
                }
                String str2 = this.$flag;
                if (str2 != null) {
                    Throwable th3 = this.$it;
                    c cVar2 = lt8.a;
                    String string2 = th3.toString();
                    cVar2.getClass();
                    c.s(cVar2, "-1", string2, str2, "", "", 0, 0, "", "", null, 512);
                }
            }
        }
        return Unit.a;
    }
}
