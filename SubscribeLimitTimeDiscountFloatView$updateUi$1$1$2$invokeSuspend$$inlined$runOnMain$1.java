package com.newleaf.app.android.victor.view.floatview;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountFloatInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.opensource.svgaplayer.SVGAImageView;
import defpackage.heb;
import defpackage.iy4;
import defpackage.j2b;
import defpackage.j72;
import defpackage.k3a;
import defpackage.m55;
import defpackage.ws1;
import defpackage.x94;
import defpackage.z69;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1", f = "SubscribeLimitTimeDiscountFloatView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ VipLimitTimeDiscountInfo $item$inlined;
    final /* synthetic */ int $level$inlined;
    final /* synthetic */ heb $this_run$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, int i2, heb hebVar) {
        super(2, continuation);
        this.$item$inlined = vipLimitTimeDiscountInfo;
        this.$level$inlined = i2;
        this.$this_run$inlined = hebVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1 subscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1 = new SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$item$inlined, this.$level$inlined, this.$this_run$inlined);
        subscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return subscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String image;
        String svg;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        VipLimitTimeDiscountFloatInfo susConfig = this.$item$inlined.getSusConfig();
        if (susConfig == null || (svg = susConfig.getSvg()) == null || svg.length() <= 0 || this.$level$inlined == 0) {
            VipLimitTimeDiscountFloatInfo susConfig2 = this.$item$inlined.getSusConfig();
            if (susConfig2 == null || (image = susConfig2.getImage()) == null || image.length() <= 0) {
                this.$this_run$inlined.r.setBackgroundResource(R.drawable.icon_vip_limit_time_discount_float);
            } else {
                Set set = x94.a;
                String image2 = this.$item$inlined.getSusConfig().getImage();
                SVGAImageView sVGAImageView = this.$this_run$inlined.r;
                sVGAImageView.getClass();
                x94.g(image2, sVGAImageView, Boxing.boxInt(R.drawable.icon_vip_limit_time_discount_float), Boxing.boxInt(R.drawable.icon_vip_limit_time_discount_float), null, new Pair(Boxing.boxInt(z69.a(64.0f)), Boxing.boxInt(z69.a(68.0f))), false, false, false, null, 8144);
            }
        } else {
            Set set2 = x94.a;
            String svg2 = this.$item$inlined.getSusConfig().getSvg();
            SVGAImageView sVGAImageView2 = this.$this_run$inlined.r;
            sVGAImageView2.getClass();
            iy4 iy4Var = new iy4(this.$this_run$inlined);
            svg2.getClass();
            try {
                AtomicBoolean atomicBoolean = k3a.a;
                Context context = sVGAImageView2.getContext();
                context.getClass();
                k3a.a(context);
                com.opensource.svgaplayer.c.d.g(new URL(svg2), new j72(18, iy4Var, sVGAImageView2));
            } catch (MalformedURLException e) {
                e.printStackTrace();
                ((heb) iy4Var.a).r.setBackgroundResource(R.drawable.icon_vip_limit_time_discount_float);
            }
        }
        return Unit.a;
    }
}
