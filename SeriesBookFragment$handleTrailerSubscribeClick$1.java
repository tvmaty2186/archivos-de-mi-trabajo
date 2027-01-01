package com.newleaf.app.android.victor.hall.series;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.SeriesBookFragment$handleTrailerSubscribeClick$1", f = "SeriesBookFragment.kt", i = {0}, l = {712}, m = "invokeSuspend", n = {"$this$launch"}, nl = {713}, s = {"L$0"}, v = 2)
final class SeriesBookFragment$handleTrailerSubscribeClick$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ BookDetailSeriesItem $item;
    final /* synthetic */ com.newleaf.app.android.victor.notice.c $noticeSubscribeManager;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SeriesBookFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesBookFragment$handleTrailerSubscribeClick$1(com.newleaf.app.android.victor.notice.c cVar, String str, BookDetailSeriesItem bookDetailSeriesItem, SeriesBookFragment seriesBookFragment, Continuation<? super SeriesBookFragment$handleTrailerSubscribeClick$1> continuation) {
        super(2, continuation);
        this.$noticeSubscribeManager = cVar;
        this.$bookId = str;
        this.$item = bookDetailSeriesItem;
        this.this$0 = seriesBookFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeriesBookFragment$handleTrailerSubscribeClick$1 seriesBookFragment$handleTrailerSubscribeClick$1 = new SeriesBookFragment$handleTrailerSubscribeClick$1(this.$noticeSubscribeManager, this.$bookId, this.$item, this.this$0, continuation);
        seriesBookFragment$handleTrailerSubscribeClick$1.L$0 = obj;
        return seriesBookFragment$handleTrailerSubscribeClick$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeriesBookFragment$handleTrailerSubscribeClick$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        final int i3 = 1;
        if (i2 == 0) {
            kotlin.b.b(obj);
            com.newleaf.app.android.victor.notice.c cVar = this.$noticeSubscribeManager;
            String str = this.$bookId;
            this.L$0 = ws1Var;
            this.label = 1;
            obj = cVar.m(str, this);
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
        boolean zBooleanValue = bool.booleanValue();
        com.newleaf.app.android.victor.notice.c cVar2 = this.$noticeSubscribeManager;
        final String str2 = this.$bookId;
        BookDetailSeriesItem bookDetailSeriesItem = this.$item;
        final SeriesBookFragment seriesBookFragment = this.this$0;
        try {
            if (zBooleanValue) {
                final int i4 = 0;
                Function1 function1 = new Function1() { // from class: ad9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i5 = i4;
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        switch (i5) {
                            case 0:
                                if (zBooleanValue2) {
                                    SeriesBookFragment.w(seriesBookFragment, str2, 0);
                                }
                                break;
                            case 1:
                                if (zBooleanValue2) {
                                    SeriesBookFragment.w(seriesBookFragment, str2, 1);
                                }
                                break;
                            default:
                                if (zBooleanValue2) {
                                    SeriesBookFragment.w(seriesBookFragment, str2, 1);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                cVar2.getClass();
                str2.getClass();
                if (com.newleaf.app.android.victor.notice.c.f.add(str2)) {
                    cVar2.d = com.newleaf.app.android.victor.notice.c.s(str2, function1);
                    cVar2.f(str2);
                } else {
                    function1.invoke(Boolean.FALSE);
                }
            } else {
                HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                long online_at = book_info != null ? book_info.getOnline_at() : 0L;
                if (online_at <= 0) {
                    final int i5 = 2;
                    cVar2.p(str2, new Function1() { // from class: ad9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i6 = i5;
                            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                            switch (i6) {
                                case 0:
                                    if (zBooleanValue2) {
                                        SeriesBookFragment.w(seriesBookFragment, str2, 0);
                                    }
                                    break;
                                case 1:
                                    if (zBooleanValue2) {
                                        SeriesBookFragment.w(seriesBookFragment, str2, 1);
                                    }
                                    break;
                                default:
                                    if (zBooleanValue2) {
                                        SeriesBookFragment.w(seriesBookFragment, str2, 1);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                } else if (System.currentTimeMillis() / 1000 > online_at) {
                    rea.j(seriesBookFragment.getString(R.string.book_already_online));
                } else {
                    cVar2.k(str2, new Function1() { // from class: ad9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i6 = i3;
                            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                            switch (i6) {
                                case 0:
                                    if (zBooleanValue2) {
                                        SeriesBookFragment.w(seriesBookFragment, str2, 0);
                                    }
                                    break;
                                case 1:
                                    if (zBooleanValue2) {
                                        SeriesBookFragment.w(seriesBookFragment, str2, 1);
                                    }
                                    break;
                                default:
                                    if (zBooleanValue2) {
                                        SeriesBookFragment.w(seriesBookFragment, str2, 1);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
