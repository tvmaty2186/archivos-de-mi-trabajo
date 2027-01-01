package com.newleaf.app.android.victor.hall;

import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.manager.h;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.r32;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.y02;
import defpackage.yg4;
import java.io.File;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$showRewardGuideDialog$1", f = "MainFragment.kt", i = {0, 0, 0}, l = {2678}, m = "invokeSuspend", n = {"lottieResource1", "lottieResource2", "$i$f$runOnMain"}, nl = {2681}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class MainFragment$showRewardGuideDialog$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ TabType $type;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainFragment$showRewardGuideDialog$1(MainFragment mainFragment, TabType tabType, Continuation<? super MainFragment$showRewardGuideDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = mainFragment;
        this.$type = tabType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainFragment$showRewardGuideDialog$1(this.this$0, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$showRewardGuideDialog$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CharSequence charSequence;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            if (!r32.z().booleanValue()) {
                UserSysConfigInfo userSysConfigInfoT = k.k.t();
                String reward_guide_lottie = userSysConfigInfoT != null ? userSysConfigInfoT.getReward_guide_lottie() : null;
                if (reward_guide_lottie == null) {
                    return Unit.a;
                }
                Lazy lazy = h.a;
                File fileB = h.b(reward_guide_lottie.concat("/reward_guide_1.json"));
                ref$ObjectRefO.element = fileB != null ? fileB.getAbsolutePath() : 0;
                l lVar = xxa.a;
                if (!lVar.Y()) {
                    File fileB2 = h.b(reward_guide_lottie.concat("/reward_guide_2.json"));
                    ref$ObjectRef.element = fileB2 != null ? fileB2.getAbsolutePath() : 0;
                }
                CharSequence charSequence2 = (CharSequence) ref$ObjectRefO.element;
                if (charSequence2 == null || charSequence2.length() == 0 || (!lVar.Y() && ((charSequence = (CharSequence) ref$ObjectRef.element) == null || charSequence.length() == 0))) {
                    h.c(reward_guide_lottie);
                    return Unit.a;
                }
            }
            MainFragment mainFragment = this.this$0;
            TabType tabType = this.$type;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 mainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 = new MainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1(null, mainFragment, ref$ObjectRefO, ref$ObjectRef, tabType);
            this.L$0 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefO);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRef);
            this.I$0 = 0;
            this.label = 1;
            if (ki1.S(yg4Var, mainFragment$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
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
