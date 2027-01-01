package com.newleaf.app.android.victor.dialog;

import android.content.Context;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.goa;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qt4;
import defpackage.rv;
import defpackage.ws1;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$prepareResources$2$1$1", f = "NegativeFeedBackTipsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NegativeFeedBackTipsManager$prepareResources$2$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String[] $imageResultsArray;
    final /* synthetic */ String $imageUrl;
    final /* synthetic */ int $index;
    final /* synthetic */ CountDownLatch $latch;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NegativeFeedBackTipsManager$prepareResources$2$1$1(String str, Context context, String[] strArr, int i2, CountDownLatch countDownLatch, Continuation<? super NegativeFeedBackTipsManager$prepareResources$2$1$1> continuation) {
        super(2, continuation);
        this.$imageUrl = str;
        this.$context = context;
        this.$imageResultsArray = strArr;
        this.$index = i2;
        this.$latch = countDownLatch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NegativeFeedBackTipsManager$prepareResources$2$1$1(this.$imageUrl, this.$context, this.$imageResultsArray, this.$index, this.$latch, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NegativeFeedBackTipsManager$prepareResources$2$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            try {
                List list = qt4.a;
                String strA = qt4.a(this.$imageUrl, new ImageProcessOptions(Boxing.boxInt(goa.e(120.0f)), null, null, 6, null));
                com.bumptech.glide.a.d(this.$context).m().S(strA).U().get();
                this.$imageResultsArray[this.$index] = strA;
            } catch (Exception e) {
                rv.C("NegativeFeedBackTipsManager", "图片下载失败: " + this.$imageUrl + ", error: " + e.getMessage());
                this.$imageResultsArray[this.$index] = "";
            }
            return Unit.a;
        } finally {
            this.$latch.countDown();
        }
    }
}
