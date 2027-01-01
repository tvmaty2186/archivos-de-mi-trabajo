package com.crazymaple.reelshort.novel.read.activity;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel", f = "NovelViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1156}, m = "loadCacheDisplayContent", n = {"chapterId", "cachedChapter", "cacheData", "isNext", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX}, nl = {1163}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0"}, v = 2)
final class NovelViewModel$loadCacheDisplayContent$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$loadCacheDisplayContent$1(c cVar, Continuation<? super NovelViewModel$loadCacheDisplayContent$1> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return c.F(this.this$0, null, false, this);
    }
}
