package com.newleaf.app.android.victor.manager;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.jgb;
import defpackage.m55;
import defpackage.rv;
import defpackage.s2b;
import defpackage.ws1;
import defpackage.xxa;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1", f = "VipLimitTimeDiscountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public VipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 vipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 = new VipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1(continuation);
        vipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return vipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int popupBundleSwitch;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        p.c--;
        Iterator it = p.b.entrySet().iterator();
        while (it.hasNext()) {
            ((jgb) ((Map.Entry) it.next()).getValue()).b.invoke(Boxing.boxInt(p.c));
        }
        if (p.c <= 0) {
            rv.S("VipLimitTimeDiscountManager", "--timerTask run  mCountDownValue <= 0 --");
            Integer num = com.newleaf.app.android.victor.marketing.a.d;
            if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
                UserInfo userInfoB = xxa.a.B();
                popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
            } else {
                popupBundleSwitch = num.intValue();
            }
            if (popupBundleSwitch != 1) {
                LiveEventBus.get(EventBusConfigKt.EVENT_SKU_COUNT_DOWN_INVALID).postDelay(Boxing.boxInt(-1), 1500L);
                try {
                    Lazy lazy = s2b.a;
                    s2b.a();
                    l lVar = xxa.a;
                    lVar.getClass();
                    try {
                        UserInfo userInfo = lVar.a;
                        if (userInfo != null) {
                            userInfo.setVipLimitTimePopup(null);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    rv.S("VipLimitTimeDiscountManager", "--countdown finish  clearVipDiscountCacheData--");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            p.a.w();
        }
        return Unit.a;
    }
}
