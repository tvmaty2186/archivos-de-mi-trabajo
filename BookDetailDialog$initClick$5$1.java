package com.newleaf.app.android.victor.hall.discover.dialog;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.WaitFreeEntity;
import defpackage.fp4;
import defpackage.j2b;
import defpackage.jp0;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog$initClick$5$1", f = "BookDetailDialog.kt", i = {0}, l = {348}, m = "invokeSuspend", n = {"$this$launch"}, nl = {349}, s = {"L$0"}, v = 2)
final class BookDetailDialog$initClick$5$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ PlayletEntity $bookInfo;
    final /* synthetic */ com.newleaf.app.android.victor.notice.c $noticeSubscribeManager;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BookDetailDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookDetailDialog$initClick$5$1(com.newleaf.app.android.victor.notice.c cVar, PlayletEntity playletEntity, BookDetailDialog bookDetailDialog, Continuation<? super BookDetailDialog$initClick$5$1> continuation) {
        super(2, continuation);
        this.$noticeSubscribeManager = cVar;
        this.$bookInfo = playletEntity;
        this.this$0 = bookDetailDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BookDetailDialog$initClick$5$1 bookDetailDialog$initClick$5$1 = new BookDetailDialog$initClick$5$1(this.$noticeSubscribeManager, this.$bookInfo, this.this$0, continuation);
        bookDetailDialog$initClick$5$1.L$0 = obj;
        return bookDetailDialog$initClick$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BookDetailDialog$initClick$5$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        final ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        final int i3 = 1;
        if (i2 == 0) {
            kotlin.b.b(obj);
            com.newleaf.app.android.victor.notice.c cVar = this.$noticeSubscribeManager;
            String book_id = this.$bookInfo.getBook_id();
            this.L$0 = ws1Var;
            this.label = 1;
            obj = cVar.m(book_id, this);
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
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            return Unit.a;
        }
        final int i4 = 2;
        final int i5 = 0;
        if (bool.booleanValue()) {
            com.newleaf.app.android.victor.notice.c cVar2 = this.$noticeSubscribeManager;
            String book_id2 = this.$bookInfo.getBook_id();
            final BookDetailDialog bookDetailDialog = this.this$0;
            fp4.a(cVar2, book_id2, null, new Function1() { // from class: gp0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Object objH;
                    Object objH2;
                    Object objH3;
                    int i6 = i5;
                    BookDetailDialog bookDetailDialog2 = bookDetailDialog;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    switch (i6) {
                        case 0:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var = Result.Companion;
                                    objH = Result.m806constructorimpl(bookDetailDialog2.requireContext());
                                } catch (Throwable th) {
                                    px8 px8Var2 = Result.Companion;
                                    objH = y02.h(th);
                                }
                                if (Result.m813isSuccessimpl(objH)) {
                                    ((cj2) bookDetailDialog2.o()).u.setImageResource(R.drawable.icon_notification);
                                    ((cj2) bookDetailDialog2.o()).L.setText(((Context) objH).getString(R.string.remind_me));
                                }
                            }
                            break;
                        case 1:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    objH2 = Result.m806constructorimpl(bookDetailDialog2.requireContext());
                                } catch (Throwable th2) {
                                    px8 px8Var4 = Result.Companion;
                                    objH2 = y02.h(th2);
                                }
                                if (Result.m813isSuccessimpl(objH2)) {
                                    ((cj2) bookDetailDialog2.o()).u.setImageResource(R.drawable.icon_already_reminder);
                                    ((cj2) bookDetailDialog2.o()).L.setText(((Context) objH2).getString(R.string.notice_reserved));
                                }
                            }
                            break;
                        default:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var5 = Result.Companion;
                                    objH3 = Result.m806constructorimpl(bookDetailDialog2.requireContext());
                                } catch (Throwable th3) {
                                    px8 px8Var6 = Result.Companion;
                                    objH3 = y02.h(th3);
                                }
                                if (Result.m813isSuccessimpl(objH3)) {
                                    ((cj2) bookDetailDialog2.o()).u.setImageResource(R.drawable.icon_already_reminder);
                                    ((cj2) bookDetailDialog2.o()).L.setText(((Context) objH3).getString(R.string.notice_reserved));
                                }
                            }
                            break;
                    }
                    return Unit.a;
                }
            }, 2);
        } else if (this.$bookInfo.getOnline_at() <= 0) {
            com.newleaf.app.android.victor.notice.c cVar3 = this.$noticeSubscribeManager;
            String book_id3 = this.$bookInfo.getBook_id();
            final BookDetailDialog bookDetailDialog2 = this.this$0;
            cVar3.p(book_id3, new Function1() { // from class: gp0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Object objH;
                    Object objH2;
                    Object objH3;
                    int i6 = i4;
                    BookDetailDialog bookDetailDialog3 = bookDetailDialog2;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    switch (i6) {
                        case 0:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var = Result.Companion;
                                    objH = Result.m806constructorimpl(bookDetailDialog3.requireContext());
                                } catch (Throwable th) {
                                    px8 px8Var2 = Result.Companion;
                                    objH = y02.h(th);
                                }
                                if (Result.m813isSuccessimpl(objH)) {
                                    ((cj2) bookDetailDialog3.o()).u.setImageResource(R.drawable.icon_notification);
                                    ((cj2) bookDetailDialog3.o()).L.setText(((Context) objH).getString(R.string.remind_me));
                                }
                            }
                            break;
                        case 1:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    objH2 = Result.m806constructorimpl(bookDetailDialog3.requireContext());
                                } catch (Throwable th2) {
                                    px8 px8Var4 = Result.Companion;
                                    objH2 = y02.h(th2);
                                }
                                if (Result.m813isSuccessimpl(objH2)) {
                                    ((cj2) bookDetailDialog3.o()).u.setImageResource(R.drawable.icon_already_reminder);
                                    ((cj2) bookDetailDialog3.o()).L.setText(((Context) objH2).getString(R.string.notice_reserved));
                                }
                            }
                            break;
                        default:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var5 = Result.Companion;
                                    objH3 = Result.m806constructorimpl(bookDetailDialog3.requireContext());
                                } catch (Throwable th3) {
                                    px8 px8Var6 = Result.Companion;
                                    objH3 = y02.h(th3);
                                }
                                if (Result.m813isSuccessimpl(objH3)) {
                                    ((cj2) bookDetailDialog3.o()).u.setImageResource(R.drawable.icon_already_reminder);
                                    ((cj2) bookDetailDialog3.o()).L.setText(((Context) objH3).getString(R.string.notice_reserved));
                                }
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            BookDetailDialog bookDetailDialog3 = this.this$0;
            String str = bookDetailDialog3.k;
            String str2 = bookDetailDialog3.g;
            String str3 = str2 == null ? "" : str2;
            String book_id4 = this.$bookInfo.getBook_id();
            String t_book_id = this.$bookInfo.getT_book_id();
            int i6 = this.this$0.f2011h;
            WaitFreeEntity waitFree = this.$bookInfo.getWaitFree();
            jp0.j("remind_me_click", str, str3, book_id4, i6, waitFree != null ? waitFree.getStatus() : 0, t_book_id, 2);
        } else if (System.currentTimeMillis() / 1000 > this.$bookInfo.getOnline_at()) {
            rea.j(this.this$0.getString(R.string.book_already_online));
        } else {
            com.newleaf.app.android.victor.notice.c cVar4 = this.$noticeSubscribeManager;
            String book_id5 = this.$bookInfo.getBook_id();
            final BookDetailDialog bookDetailDialog4 = this.this$0;
            cVar4.k(book_id5, new Function1() { // from class: gp0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Object objH;
                    Object objH2;
                    Object objH3;
                    int i7 = i3;
                    BookDetailDialog bookDetailDialog5 = bookDetailDialog4;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    switch (i7) {
                        case 0:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var = Result.Companion;
                                    objH = Result.m806constructorimpl(bookDetailDialog5.requireContext());
                                } catch (Throwable th) {
                                    px8 px8Var2 = Result.Companion;
                                    objH = y02.h(th);
                                }
                                if (Result.m813isSuccessimpl(objH)) {
                                    ((cj2) bookDetailDialog5.o()).u.setImageResource(R.drawable.icon_notification);
                                    ((cj2) bookDetailDialog5.o()).L.setText(((Context) objH).getString(R.string.remind_me));
                                }
                            }
                            break;
                        case 1:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    objH2 = Result.m806constructorimpl(bookDetailDialog5.requireContext());
                                } catch (Throwable th2) {
                                    px8 px8Var4 = Result.Companion;
                                    objH2 = y02.h(th2);
                                }
                                if (Result.m813isSuccessimpl(objH2)) {
                                    ((cj2) bookDetailDialog5.o()).u.setImageResource(R.drawable.icon_already_reminder);
                                    ((cj2) bookDetailDialog5.o()).L.setText(((Context) objH2).getString(R.string.notice_reserved));
                                }
                            }
                            break;
                        default:
                            if (zBooleanValue) {
                                try {
                                    px8 px8Var5 = Result.Companion;
                                    objH3 = Result.m806constructorimpl(bookDetailDialog5.requireContext());
                                } catch (Throwable th3) {
                                    px8 px8Var6 = Result.Companion;
                                    objH3 = y02.h(th3);
                                }
                                if (Result.m813isSuccessimpl(objH3)) {
                                    ((cj2) bookDetailDialog5.o()).u.setImageResource(R.drawable.icon_already_reminder);
                                    ((cj2) bookDetailDialog5.o()).L.setText(((Context) objH3).getString(R.string.notice_reserved));
                                }
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            BookDetailDialog bookDetailDialog5 = this.this$0;
            String str4 = bookDetailDialog5.k;
            String str5 = bookDetailDialog5.g;
            String str6 = str5 == null ? "" : str5;
            String book_id6 = this.$bookInfo.getBook_id();
            String t_book_id2 = this.$bookInfo.getT_book_id();
            int i7 = this.this$0.f2011h;
            WaitFreeEntity waitFree2 = this.$bookInfo.getWaitFree();
            jp0.j("remind_me_click", str4, str6, book_id6, i7, waitFree2 != null ? waitFree2.getStatus() : 0, t_book_id2, 2);
        }
        return Unit.a;
    }
}
