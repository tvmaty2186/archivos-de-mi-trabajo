package com.newleaf.app.android.victor.hall.foryou.manage;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import defpackage.abc;
import defpackage.dt;
import defpackage.gdb;
import defpackage.gf8;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.qa8;
import defpackage.rja;
import defpackage.sa8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.manage.PromotionHelper$runActionBgAnimations$3$1$1", f = "PromotionHelper.kt", i = {0}, l = {MBSupportMuteAdType.INTERSTITIAL_VIDEO}, m = "invokeSuspend", n = {"$this$launch"}, nl = {288}, s = {"L$0"}, v = 2)
final class PromotionHelper$runActionBgAnimations$3$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdvertPopBean $data;
    final /* synthetic */ Function1<Boolean, Unit> $showAction;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PromotionHelper$runActionBgAnimations$3$1$1(c cVar, AdvertPopBean advertPopBean, Function1<? super Boolean, Unit> function1, Continuation<? super PromotionHelper$runActionBgAnimations$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$data = advertPopBean;
        this.$showAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PromotionHelper$runActionBgAnimations$3$1$1 promotionHelper$runActionBgAnimations$3$1$1 = new PromotionHelper$runActionBgAnimations$3$1$1(this.this$0, this.$data, this.$showAction, continuation);
        promotionHelper$runActionBgAnimations$3$1$1.L$0 = obj;
        return promotionHelper$runActionBgAnimations$3$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PromotionHelper$runActionBgAnimations$3$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            this.L$0 = ws1Var;
            this.label = 1;
            if (l8c.e(6000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        if (abc.C(ws1Var)) {
            c cVar = this.this$0;
            AdvertPopBean advertPopBean = this.$data;
            Function1<Boolean, Unit> function1 = this.$showAction;
            gdb gdbVar = cVar.b;
            if (gdbVar != null) {
                MotionLayout motionLayout = gdbVar.t;
                String ad_special_image = advertPopBean.getAd_special_image();
                if (ad_special_image == null || ad_special_image.length() == 0) {
                    rja.a(motionLayout, null);
                    motionLayout.H();
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(Color.parseColor("#33000000")), Integer.valueOf(Color.parseColor("#222222")));
                    valueAnimatorOfObject.setDuration(300L);
                    valueAnimatorOfObject.addUpdateListener(new dt(3, gdbVar, cVar));
                    valueAnimatorOfObject.addListener(new sa8(cVar, gdbVar, advertPopBean, function1, 0));
                    gf8.f(valueAnimatorOfObject, null, 3);
                    cVar.g = valueAnimatorOfObject;
                } else {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(motionLayout, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(300L);
                    objectAnimatorOfFloat.addListener(new qa8(cVar, 2, gdbVar, function1));
                    gf8.f(objectAnimatorOfFloat, null, 3);
                    cVar.g = objectAnimatorOfFloat;
                }
            }
        }
        return Unit.a;
    }
}
