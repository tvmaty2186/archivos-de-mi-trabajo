package com.newleaf.app.android.victor.interackPlayer;

import android.text.TextUtils;
import com.aliyun.loader.MediaLoaderV2;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity$Companion$jumpToInteractPlayerActivity$1", f = "InteractPlayerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class InteractPlayerActivity$Companion$jumpToInteractPlayerActivity$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ StartPlay $startPlay;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayerActivity$Companion$jumpToInteractPlayerActivity$1(String str, String str2, StartPlay startPlay, Continuation<? super InteractPlayerActivity$Companion$jumpToInteractPlayerActivity$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$chapterId = str2;
        this.$startPlay = startPlay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractPlayerActivity$Companion$jumpToInteractPlayerActivity$1(this.$bookId, this.$chapterId, this.$startPlay, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractPlayerActivity$Companion$jumpToInteractPlayerActivity$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        CacheBookRepository companion = CacheBookRepository.INSTANCE.getInstance();
        String str = this.$bookId;
        if (str == null) {
            str = "";
        }
        if (ji1.s(companion.queryByBookId(str))) {
            if (TextUtils.isEmpty(this.$chapterId)) {
                StartPlay startPlay = this.$startPlay;
                if (!TextUtils.isEmpty(startPlay != null ? startPlay.getChapter_id() : null)) {
                    MediaLoaderV2 mediaLoaderV2 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                    StartPlay startPlay2 = this.$startPlay;
                    com.newleaf.app.android.victor.player.realPlayer.a.c("InteractPlayerActivity", startPlay2 != null ? startPlay2.getPlay_info() : null);
                }
            } else {
                MediaLoaderV2 mediaLoaderV3 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                StartPlay startPlay3 = this.$startPlay;
                com.newleaf.app.android.victor.player.realPlayer.a.c("InteractPlayerActivity", startPlay3 != null ? startPlay3.getPlay_info() : null);
            }
        }
        return Unit.a;
    }
}
