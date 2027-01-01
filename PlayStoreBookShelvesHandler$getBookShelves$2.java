package com.newleaf.app.android.victor.deeplink;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.s42;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.PlayStoreBookShelvesHandler$getBookShelves$2", f = "PlayStoreBookShelvesHandler.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, nl = {47}, s = {}, v = 2)
final class PlayStoreBookShelvesHandler$getBookShelves$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ s42 $param;
    final /* synthetic */ Function1<s42, Unit> $successCallback;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.deeplink.PlayStoreBookShelvesHandler$getBookShelves$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.PlayStoreBookShelvesHandler$getBookShelves$2$1", f = "PlayStoreBookShelvesHandler.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, nl = {35}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ s42 $param;
        final /* synthetic */ Function1<s42, Unit> $successCallback;
        int label;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, s42 s42Var, Function1<? super s42, Unit> function1, g gVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bookId = str;
            this.$param = s42Var;
            this.$successCallback = function1;
            this.this$0 = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bookId, this.$param, this.$successCallback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                n3b n3bVar = (n3b) ji1.n(n3b.class);
                String str = this.$bookId;
                if (str == null) {
                    str = "";
                }
                String str2 = this.$param.t;
                this.label = 1;
                obj = n3bVar.w0(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            BaseResp baseResp = (BaseResp) obj;
            if (!baseResp.isResponceOk()) {
                g.a(this.this$0, this.$param, -1);
            } else if (((PlayStoreBookShelvesHandler$Shelves) baseResp.data).is_on_shelves()) {
                Function1<s42, Unit> function1 = this.$successCallback;
                g gVar = this.this$0;
                T t = baseResp.data;
                t.getClass();
                s42 s42Var = this.$param;
                gVar.getClass();
                PlayStoreBookShelvesHandler$BookInfo book_info = ((PlayStoreBookShelvesHandler$Shelves) t).getBook_info();
                if (book_info != null) {
                    String book_id = book_info.getBook_id();
                    if (book_id != null && book_id.length() != 0) {
                        s42Var.c = book_info.getBook_id();
                    }
                    String chapter_id = book_info.getChapter_id();
                    if (chapter_id != null && chapter_id.length() != 0) {
                        s42Var.e = book_info.getChapter_id();
                    }
                    if (book_info.getBook_type() > 0) {
                        s42Var.d = book_info.getBook_type();
                    }
                }
                function1.invoke(s42Var);
            } else {
                g.a(this.this$0, this.$param, 5);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayStoreBookShelvesHandler$getBookShelves$2(g gVar, s42 s42Var, String str, Function1<? super s42, Unit> function1, Continuation<? super PlayStoreBookShelvesHandler$getBookShelves$2> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$param = s42Var;
        this.$bookId = str;
        this.$successCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStoreBookShelvesHandler$getBookShelves$2(this.this$0, this.$param, this.$bookId, this.$successCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayStoreBookShelvesHandler$getBookShelves$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bookId, this.$param, this.$successCallback, this.this$0, null);
                this.label = 1;
                Object objJ = kotlinx.coroutines.c.j(3000L, anonymousClass1, this);
                this = objJ;
                if (objJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                this = this;
            }
        } catch (TimeoutCancellationException unused) {
            g.a(this.this$0, this.$param, 2);
        }
        return Unit.a;
    }
}
