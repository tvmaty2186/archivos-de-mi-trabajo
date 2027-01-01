package com.newleaf.app.android.victor.hall.series;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rea;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$3", f = "SeriesBookDialogHelper.kt", i = {0}, l = {69}, m = "invokeSuspend", n = {"it"}, nl = {Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE}, s = {"L$0"}, v = 2)
final class SeriesBookDialogHelper$show$3 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Ref$BooleanRef $isUserCanceled;
    final /* synthetic */ xw5 $loadingDialog;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.SeriesBookDialogHelper$show$3$1", f = "SeriesBookDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Ref$BooleanRef $isUserCanceled;
        final /* synthetic */ ErrException $it;
        final /* synthetic */ xw5 $loadingDialog;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(xw5 xw5Var, Ref$BooleanRef ref$BooleanRef, Context context, ErrException errException, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = xw5Var;
            this.$isUserCanceled = ref$BooleanRef;
            this.$context = context;
            this.$it = errException;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.$isUserCanceled, this.$context, this.$it, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.$loadingDialog.dismiss();
            if (!this.$isUserCanceled.element) {
                Context context = this.$context;
                ErrException errException = this.$it;
                if (!ji1.w(context) || Intrinsics.b(errException.getCode(), "-2")) {
                    rea.g(R.string.no_network_check_network);
                } else {
                    String message = errException.getMessage();
                    if (message == null) {
                        message = ji1.o(R.string.network_exception_des);
                    }
                    rea.j(message);
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesBookDialogHelper$show$3(xw5 xw5Var, Ref$BooleanRef ref$BooleanRef, Context context, Continuation<? super SeriesBookDialogHelper$show$3> continuation) {
        super(2, continuation);
        this.$loadingDialog = xw5Var;
        this.$isUserCanceled = ref$BooleanRef;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeriesBookDialogHelper$show$3 seriesBookDialogHelper$show$3 = new SeriesBookDialogHelper$show$3(this.$loadingDialog, this.$isUserCanceled, this.$context, continuation);
        seriesBookDialogHelper$show$3.L$0 = obj;
        return seriesBookDialogHelper$show$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((SeriesBookDialogHelper$show$3) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$loadingDialog, this.$isUserCanceled, this.$context, errException, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(errException);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
