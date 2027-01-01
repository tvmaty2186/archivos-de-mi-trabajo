package com.crazymaple.reelshort.comic.read.fragment;

import android.util.LruCache;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import defpackage.bg1;
import defpackage.cg1;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment$checkPreloadComicResource$1$1", f = "ComicReadFragment.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, nl = {519}, s = {}, v = 2)
final class ComicReadFragment$checkPreloadComicResource$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ComicReadFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicReadFragment$checkPreloadComicResource$1$1(ComicReadFragment comicReadFragment, Continuation<? super ComicReadFragment$checkPreloadComicResource$1$1> continuation) {
        super(2, continuation);
        this.this$0 = comicReadFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicReadFragment$checkPreloadComicResource$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicReadFragment$checkPreloadComicResource$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        Object obj3 = null;
        if (i2 == 0) {
            b.b(obj);
            this.label = 1;
            if (l8c.e(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        int iFindFirstVisibleItemPosition = this.this$0.x().findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != -1) {
            BookChapterEntity bookChapterEntityK = this.this$0.z().k();
            if (bookChapterEntityK != null) {
                ComicReadFragment comicReadFragment = this.this$0;
                LruCache lruCache = comicReadFragment.z().V;
                String prev_chapter_id = bookChapterEntityK.getPrev_chapter_id();
                if (prev_chapter_id == null) {
                    prev_chapter_id = "";
                }
                obj3 = lruCache.get(prev_chapter_id);
                LruCache lruCache2 = comicReadFragment.z().V;
                String next_chapter_id = bookChapterEntityK.getNext_chapter_id();
                obj2 = lruCache2.get(next_chapter_id != null ? next_chapter_id : "");
            } else {
                obj2 = null;
            }
            cg1 cg1Var = (cg1) this.this$0.f800h.getValue();
            List listQ = this.this$0.z().Q();
            List list = (List) obj3;
            List list2 = (List) obj2;
            cg1Var.getClass();
            listQ.getClass();
            if (!cg1Var.a().isShutdown()) {
                cg1Var.a().execute(new bg1(cg1Var, iFindFirstVisibleItemPosition, listQ.size(), listQ, list2, list));
            }
        }
        return Unit.a;
    }
}
