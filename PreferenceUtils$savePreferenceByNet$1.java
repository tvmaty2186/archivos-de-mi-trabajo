package com.newleaf.app.android.victor.profile.preference;

import com.newleaf.app.android.victor.net.exception.ErrException;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.s2b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "error", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$1", f = "PreferenceUtils.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE}, m = "invokeSuspend", n = {"error", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {228}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class PreferenceUtils$savePreferenceByNet$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $errorAction;
    final /* synthetic */ Boolean $isErrorSaveParam;
    final /* synthetic */ String $params;
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreferenceUtils$savePreferenceByNet$1(Boolean bool, String str, Function1<? super Throwable, Unit> function1, Continuation<? super PreferenceUtils$savePreferenceByNet$1> continuation) {
        super(2, continuation);
        this.$isErrorSaveParam = bool;
        this.$params = str;
        this.$errorAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreferenceUtils$savePreferenceByNet$1 preferenceUtils$savePreferenceByNet$1 = new PreferenceUtils$savePreferenceByNet$1(this.$isErrorSaveParam, this.$params, this.$errorAction, continuation);
        preferenceUtils$savePreferenceByNet$1.L$0 = obj;
        return preferenceUtils$savePreferenceByNet$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((PreferenceUtils$savePreferenceByNet$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        String str;
        Function1<Throwable, Unit> function1;
        ErrException errException = (ErrException) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (Intrinsics.b(this.$isErrorSaveParam, Boxing.boxBoolean(true)) && !StringsKt.V(this.$params)) {
                    mutex = a.a;
                    String str2 = this.$params;
                    this.L$0 = errException;
                    this.L$1 = mutex;
                    this.L$2 = str2;
                    this.I$0 = 0;
                    this.label = 1;
                    if (mutex.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = str2;
                }
                function1 = this.$errorAction;
                if (function1 != null) {
                    function1.invoke(errException);
                }
                rv.C("PreferenceUtils", "savePreferenceByNet error:" + errException);
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) this.L$2;
            mutex = (Mutex) this.L$1;
            kotlin.b.b(obj);
            Lazy lazy = s2b.a;
            s2b.w(str);
            Unit unit = Unit.a;
            mutex.b(null);
            dv9.v("saveUserPreferenceFailedParams params:", this.$params, "PreferenceUtils");
            function1 = this.$errorAction;
            if (function1 != null) {
                function1.invoke(errException);
            }
            rv.C("PreferenceUtils", "savePreferenceByNet error:" + errException);
            return Unit.a;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }
}
