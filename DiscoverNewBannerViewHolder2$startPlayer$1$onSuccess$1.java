package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import defpackage.qq2;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1", f = "DiscoverNewBannerViewHolder2.kt", i = {1, 1, 1, 1, 1, 1, 1}, l = {195, 579}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {196, 580}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
final class DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallBannerInfo $data;
    final /* synthetic */ File $file;
    final /* synthetic */ ExoTextureView $playView;
    final /* synthetic */ int $shelfId;
    final /* synthetic */ HallBannerInfo $tagData;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ qq2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1(qq2 qq2Var, ExoTextureView exoTextureView, File file, HallBannerInfo hallBannerInfo, int i2, HallBannerInfo hallBannerInfo2, Continuation<? super DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = qq2Var;
        this.$playView = exoTextureView;
        this.$file = file;
        this.$data = hallBannerInfo;
        this.$shelfId = i2;
        this.$tagData = hallBannerInfo2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1(this.this$0, this.$playView, this.$file, this.$data, this.$shelfId, this.$tagData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x0134  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:54:0x014a  */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
    
        if (defpackage.lb0.d0(r5, r6, r11, r10, r9, r14) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
