package com.newleaf.app.android.victor.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleDestroyedException;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import defpackage.b46;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.rv;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/common/ActivityExtKt$withOnResumedTryCatch$1"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1", f = "SubscribeSuccessDialog.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {468}, m = "invokeSuspend", n = {"$this$launch", "$this$tryCatch_u24default$iv", "it", "$this$withResumed$iv", "$completion$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "showErrMsg$iv", "$i$f$tryCatch", "$i$a$-tryCatch$default-ActivityExtKt$withOnResumedTryCatch$1$1", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {469}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "Z$0"}, v = 2)
public final class SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chapId$inlined;
    final /* synthetic */ Integer $chapOrderId$inlined;
    final /* synthetic */ DialogInterface.OnDismissListener $dismissListener$inlined;
    final /* synthetic */ String $location$inlined;
    final /* synthetic */ w $manager$inlined;
    final /* synthetic */ String $pageName$inlined;
    final /* synthetic */ SubScribeSuccessPopupInfo $popupInfo$inlined;
    final /* synthetic */ String $sceneName$inlined;
    final /* synthetic */ String $storyId$inlined;
    final /* synthetic */ ds5 $this_withOnResumedTryCatch;
    final /* synthetic */ String $traceId$inlined;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1(ds5 ds5Var, Continuation continuation, w wVar, DialogInterface.OnDismissListener onDismissListener, String str, String str2, String str3, String str4, Integer num, String str5, String str6, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo) {
        super(2, continuation);
        this.$this_withOnResumedTryCatch = ds5Var;
        this.$manager$inlined = wVar;
        this.$dismissListener$inlined = onDismissListener;
        this.$sceneName$inlined = str;
        this.$pageName$inlined = str2;
        this.$storyId$inlined = str3;
        this.$chapId$inlined = str4;
        this.$chapOrderId$inlined = num;
        this.$location$inlined = str5;
        this.$traceId$inlined = str6;
        this.$popupInfo$inlined = subScribeSuccessPopupInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1 subscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1 = new SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1(this.$this_withOnResumedTryCatch, continuation, this.$manager$inlined, this.$dismissListener$inlined, this.$sceneName$inlined, this.$pageName$inlined, this.$storyId$inlined, this.$chapId$inlined, this.$chapOrderId$inlined, this.$location$inlined, this.$traceId$inlined, this.$popupInfo$inlined);
        subscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1.L$0 = obj;
        return subscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d3 A[Catch: Exception -> 0x0036, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0031, B:13:0x0045, B:15:0x005c, B:17:0x0064, B:19:0x006e, B:21:0x009a, B:23:0x00a0, B:24:0x00cd, B:25:0x00d2, B:26:0x00d3, B:33:0x0135), top: B:44:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0141 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                qr5 lifecycle = this.$this_withOnResumedTryCatch.getLifecycle();
                Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a.e;
                boolean zS = yg4Var.s(getContext());
                if (zS) {
                    final w wVar = this.$manager$inlined;
                    final DialogInterface.OnDismissListener onDismissListener = this.$dismissListener$inlined;
                    final String str = this.$sceneName$inlined;
                    final String str2 = this.$pageName$inlined;
                    final String str3 = this.$storyId$inlined;
                    final String str4 = this.$chapId$inlined;
                    final Integer num = this.$chapOrderId$inlined;
                    try {
                        final String str5 = this.$location$inlined;
                        final String str6 = this.$traceId$inlined;
                        final SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = this.$popupInfo$inlined;
                        function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Unit invoke() {
                                SubscribeSuccessDialog subscribeSuccessDialog = new SubscribeSuccessDialog();
                                Bundle bundle = new Bundle();
                                bundle.putString("_scene_name", str);
                                bundle.putString("_page_name", str2);
                                bundle.putString("_story_id", str3);
                                bundle.putString("_chap_id", str4);
                                Integer num2 = num;
                                bundle.putInt("_chap_order_id", num2 != null ? num2.intValue() : 0);
                                bundle.putString("location_pop", str5);
                                bundle.putString("_trace_id", str6);
                                bundle.putSerializable("popup_info", subScribeSuccessPopupInfo);
                                subscribeSuccessDialog.setArguments(bundle);
                                subscribeSuccessDialog.p = onDismissListener;
                                subscribeSuccessDialog.show(wVar, "SubscribeSuccessDialog");
                                rv.S("SubscribeSuccessDialog", "show  dialog");
                                return Unit.a;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(lifecycle);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(lifecycle);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(yg4Var);
                        try {
                            this.I$0 = 1;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.I$4 = 0;
                            this.Z$0 = zS;
                            this.label = 1;
                            if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            if (z) {
                                e.printStackTrace();
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                    }
                } else {
                    if (lifecycle.b() == Lifecycle$State.DESTROYED) {
                        throw new LifecycleDestroyedException();
                    }
                    if (lifecycle.b().compareTo(lifecycle$State) >= 0) {
                        SubscribeSuccessDialog subscribeSuccessDialog = new SubscribeSuccessDialog();
                        Bundle bundle = new Bundle();
                        bundle.putString("_scene_name", this.$sceneName$inlined);
                        bundle.putString("_page_name", this.$pageName$inlined);
                        bundle.putString("_story_id", this.$storyId$inlined);
                        bundle.putString("_chap_id", this.$chapId$inlined);
                        Integer num2 = this.$chapOrderId$inlined;
                        bundle.putInt("_chap_order_id", num2 != null ? num2.intValue() : 0);
                        bundle.putString("location_pop", this.$location$inlined);
                        bundle.putString("_trace_id", this.$traceId$inlined);
                        bundle.putSerializable("popup_info", this.$popupInfo$inlined);
                        subscribeSuccessDialog.setArguments(bundle);
                        subscribeSuccessDialog.p = this.$dismissListener$inlined;
                        subscribeSuccessDialog.show(this.$manager$inlined, "SubscribeSuccessDialog");
                        rv.S("SubscribeSuccessDialog", "show  dialog");
                        Unit unit = Unit.a;
                    } else {
                        final w wVar2 = this.$manager$inlined;
                        final DialogInterface.OnDismissListener onDismissListener2 = this.$dismissListener$inlined;
                        final String str7 = this.$sceneName$inlined;
                        final String str8 = this.$pageName$inlined;
                        final String str9 = this.$storyId$inlined;
                        final String str10 = this.$chapId$inlined;
                        final Integer num3 = this.$chapOrderId$inlined;
                        final String str11 = this.$location$inlined;
                        final String str12 = this.$traceId$inlined;
                        final SubScribeSuccessPopupInfo subScribeSuccessPopupInfo2 = this.$popupInfo$inlined;
                        function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog$Companion$show$lambda$0$$inlined$withOnResumedTryCatch$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Unit invoke() {
                                SubscribeSuccessDialog subscribeSuccessDialog2 = new SubscribeSuccessDialog();
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("_scene_name", str7);
                                bundle2.putString("_page_name", str8);
                                bundle2.putString("_story_id", str9);
                                bundle2.putString("_chap_id", str10);
                                Integer num4 = num3;
                                bundle2.putInt("_chap_order_id", num4 != null ? num4.intValue() : 0);
                                bundle2.putString("location_pop", str11);
                                bundle2.putString("_trace_id", str12);
                                bundle2.putSerializable("popup_info", subScribeSuccessPopupInfo2);
                                subscribeSuccessDialog2.setArguments(bundle2);
                                subscribeSuccessDialog2.p = onDismissListener2;
                                subscribeSuccessDialog2.show(wVar2, "SubscribeSuccessDialog");
                                rv.S("SubscribeSuccessDialog", "show  dialog");
                                return Unit.a;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(lifecycle);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(lifecycle);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(yg4Var);
                        this.I$0 = 1;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.I$4 = 0;
                        this.Z$0 = zS;
                        this.label = 1;
                        if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i3 = this.I$0;
                kotlin.b.b(obj);
            }
        } catch (Exception e3) {
            e = e3;
        }
        return Unit.a;
    }
}
