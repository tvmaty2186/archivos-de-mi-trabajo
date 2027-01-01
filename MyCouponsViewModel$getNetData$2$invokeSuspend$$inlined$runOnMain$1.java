package com.newleaf.app.android.victor.profile.myprops.coupons;

import android.app.Activity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.library.bean.CouponBean;
import com.newleaf.app.android.victor.library.bean.CouponList;
import defpackage.c94;
import defpackage.ed8;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.o57;
import defpackage.os6;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "MyCouponsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class MyCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $page$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, String str, a aVar, BaseResp baseResp) {
        super(2, continuation);
        this.$page$inlined = str;
        this.this$0 = aVar;
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MyCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 myCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new MyCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$page$inlined, this.this$0, this.$resp$inlined);
        myCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return myCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyCouponsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        boolean zB = Intrinsics.b(this.$page$inlined, "");
        a aVar = this.this$0;
        if (zB) {
            aVar.f2267i.clear();
            Activity activityD = os6.a.d();
            activityD.getClass();
            if (!c94.b(activityD)) {
                this.this$0.f2267i.add(ed8.a);
            }
            this.this$0.l.setValue(UIStatus.STATE_HIDE_LOADING);
            this.this$0.k.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        } else {
            aVar.j.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
        }
        a aVar2 = this.this$0;
        List<CouponBean> list = ((CouponList) this.$resp$inlined.data).getList();
        int size = aVar2.f2267i.size();
        int i2 = 0;
        for (CouponBean couponBean : list) {
            int i3 = i2 + 1;
            lt8.a.t0("show", couponBean.getBook_id(), i2 + size + 1, couponBean.getRemain(), couponBean.getStartAt() > 0 ? "unavailable" : "available", String.valueOf(couponBean.getStartAt() > 0 ? (int) couponBean.getStartAt() : couponBean.getExpiredAt()), couponBean.getHave_trailer(), couponBean.getBookRange() == 3 ? "universal_movie_ticket" : "movie_ticket", "");
            i2 = i3;
        }
        this.this$0.f2267i.addAll(((CouponList) this.$resp$inlined.data).getList());
        a aVar3 = this.this$0;
        String offset = ((CouponList) this.$resp$inlined.data).getOffset();
        aVar3.getClass();
        offset.getClass();
        aVar3.f2266h = offset;
        int size2 = ((CouponList) this.$resp$inlined.data).getList().size();
        a aVar4 = this.this$0;
        if (size2 < aVar4.g && !aVar4.k()) {
            this.this$0.k.setValue(UIStatus.STATE_CLOSE_LOADMORE);
            this.this$0.f2267i.add(new o57(null, 3));
        }
        if (this.this$0.k()) {
            this.this$0.l.setValue(UIStatus.STATE_EMPTY_DATA);
            this.this$0.k.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        }
        this.this$0.m.setValue(Boxing.boxBoolean(true));
        return Unit.a;
    }
}
