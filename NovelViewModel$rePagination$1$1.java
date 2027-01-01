package com.crazymaple.reelshort.novel.read.activity;

import android.text.SpannableStringBuilder;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import defpackage.cd1;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ka7;
import defpackage.lj7;
import defpackage.m55;
import defpackage.tf0;
import defpackage.w97;
import defpackage.ws1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$rePagination$1$1", f = "NovelViewModel.kt", i = {0, 0}, l = {884}, m = "invokeSuspend", n = {"resultList", "pagePosition"}, nl = {892}, s = {"L$0", "I$0"}, v = 2)
final class NovelViewModel$rePagination$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookChapterEntity $chapterEntity;
    final /* synthetic */ int $pageStartIndex;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$rePagination$1$1(BookChapterEntity bookChapterEntity, int i2, c cVar, Continuation<? super NovelViewModel$rePagination$1$1> continuation) {
        super(2, continuation);
        this.$chapterEntity = bookChapterEntity;
        this.$pageStartIndex = i2;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$rePagination$1$1(this.$chapterEntity, this.$pageStartIndex, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$rePagination$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NovelViewModel$rePagination$1$1 novelViewModel$rePagination$1$1;
        int length;
        SpannableStringBuilder builder;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            boolean zIsReadEnable = this.$chapterEntity.isReadEnable();
            BookChapterEntity bookChapterEntity = this.$chapterEntity;
            ArrayList arrayListK = zIsReadEnable ? new lj7(bookChapterEntity).e : cd1.k(new ka7(js1.i(bookChapterEntity.getBook_id(), "_", this.$chapterEntity.getChapter_id()), this.$chapterEntity.getBuilder(), this.$chapterEntity, System.currentTimeMillis()));
            int size = arrayListK.size();
            int size2 = 0;
            while (true) {
                if (size2 >= size) {
                    size2 = -1;
                    break;
                }
                tf0 tf0Var = (tf0) CollectionsKt.R(size2, arrayListK);
                int i3 = tf0Var != null ? tf0Var.a : 0;
                int i4 = this.$pageStartIndex;
                int i5 = size2 + 1;
                tf0 tf0Var2 = (tf0) CollectionsKt.R(i5, arrayListK);
                if (tf0Var2 != null) {
                    length = tf0Var2.a;
                } else {
                    BookChapterEntity bookChapterEntityK = this.this$0.k();
                    length = (bookChapterEntityK == null || (builder = bookChapterEntityK.getBuilder()) == null) ? 0 : builder.length();
                }
                if (i4 < length && i3 <= this.$pageStartIndex) {
                    break;
                }
                size2 = i5;
            }
            if (size2 == -1) {
                size2 = arrayListK.size();
            }
            this.this$0.V.evictAll();
            this.this$0.V.put(this.$chapterEntity.getChapter_id(), arrayListK);
            this.this$0.n().postValue(this.$chapterEntity.getPrev_chapter_id());
            this.this$0.m().postValue(this.$chapterEntity.getNext_chapter_id());
            int i6 = size2;
            c cVar = this.this$0;
            w97 w97Var = new w97(null, Boxing.boxInt(i6), Boxing.boxInt(0), 1);
            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayListK);
            this.I$0 = i6;
            this.label = 1;
            novelViewModel$rePagination$1$1 = this;
            if (c.p0(cVar, arrayListK, null, w97Var, 0, novelViewModel$rePagination$1$1, 18) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            novelViewModel$rePagination$1$1 = this;
        }
        novelViewModel$rePagination$1$1.this$0.k0 = null;
        return Unit.a;
    }
}
