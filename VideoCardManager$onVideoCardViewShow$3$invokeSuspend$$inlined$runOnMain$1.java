package com.newleaf.app.android.victor.player.ad;

import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1", f = "VideoCardManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $audioFile$inlined;
    final /* synthetic */ String $audioUrl$inlined;
    final /* synthetic */ long $requestToken$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, File file, d dVar, String str, long j) {
        super(2, continuation);
        this.$audioFile$inlined = file;
        this.this$0 = dVar;
        this.$audioUrl$inlined = str;
        this.$requestToken$inlined = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1 videoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1 = new VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1(continuation, this.$audioFile$inlined, this.this$0, this.$audioUrl$inlined, this.$requestToken$inlined);
        videoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return videoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        File file = this.$audioFile$inlined;
        d dVar = this.this$0;
        String str = this.$audioUrl$inlined;
        if (file == null) {
            dVar.g(this.$requestToken$inlined, str);
        } else {
            long j = this.$requestToken$inlined;
            if (dVar.s(j, str)) {
                BaseVideoCardView baseVideoCardView = dVar.n;
                if (baseVideoCardView != null && Intrinsics.b(dVar.o, str) && !dVar.y && baseVideoCardView.isAttachedToWindow()) {
                    dVar.g(j, str);
                    String absolutePath = file.getAbsolutePath();
                    dVar.p = absolutePath;
                    absolutePath.getClass();
                    dVar.w(baseVideoCardView, str, absolutePath);
                } else {
                    dVar.g(j, str);
                }
            }
        }
        if (this.this$0.x == this.$requestToken$inlined) {
            this.this$0.t = null;
        }
        return Unit.a;
    }
}
