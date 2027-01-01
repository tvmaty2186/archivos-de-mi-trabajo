package com.newleaf.app.android.victor.notice;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.database.NoticeDaoRepository;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribeDirectly$1", f = "NoticeSubscribeManager.kt", i = {0}, l = {384}, m = "invokeSuspend", n = {"queryEntity"}, nl = {TTAdConstant.DOWNLOAD_URL_CODE}, s = {"L$0"}, v = 2)
final class NoticeSubscribeManager$cancelSubscribeDirectly$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribeDirectly$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribeDirectly$1$1", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ NoticeSubscribeEntity $queryEntity;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NoticeSubscribeEntity noticeSubscribeEntity, c cVar, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$queryEntity = noticeSubscribeEntity;
            this.this$0 = cVar;
            this.$bookId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$queryEntity, this.this$0, this.$bookId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            NoticeSubscribeEntity noticeSubscribeEntity = this.$queryEntity;
            if (noticeSubscribeEntity != null) {
                c cVar = this.this$0;
                String str = this.$bookId;
                String noticeType = noticeSubscribeEntity.getNoticeType();
                if (noticeType != null) {
                    switch (noticeType.hashCode()) {
                        case 49:
                            if (noticeType.equals("1")) {
                                b bVar = c.e;
                                cVar.getClass();
                                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/user/setPreviewRemindMe", new NoticeSubscribeManager$cancelNotificationSubscribe$1(cVar, null), new NoticeSubscribeManager$cancelNotificationSubscribe$2(cVar, str, null));
                            }
                            break;
                        case 50:
                            if (noticeType.equals("2")) {
                                Long calendarEventId = noticeSubscribeEntity.getCalendarEventId();
                                calendarEventId.getClass();
                                long jLongValue = calendarEventId.longValue();
                                b bVar2 = c.e;
                                cVar.getClass();
                                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/user/setPreviewRemindMe", new NoticeSubscribeManager$cancelAllSubscribe$1(cVar, null), new NoticeSubscribeManager$cancelAllSubscribe$2(cVar, str, jLongValue, null));
                            }
                            break;
                        case 51:
                            if (noticeType.equals(ExtrasKt.KISS_TYPE_COMIC_STR)) {
                                Long calendarEventId2 = noticeSubscribeEntity.getCalendarEventId();
                                calendarEventId2.getClass();
                                long jLongValue2 = calendarEventId2.longValue();
                                b bVar3 = c.e;
                                cVar.getClass();
                                Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/user/setPreviewRemindMe", new NoticeSubscribeManager$cancelAllSubscribe$1(cVar, null), new NoticeSubscribeManager$cancelAllSubscribe$2(cVar, str, jLongValue2, null));
                            }
                            break;
                    }
                }
            }
            if (this.$queryEntity == null) {
                c cVar2 = this.this$0;
                String str2 = this.$bookId;
                b bVar4 = c.e;
                cVar2.getClass();
                Lazy lazy4 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "api/video/user/setPreviewRemindMe", new NoticeSubscribeManager$cancelNotificationSubscribe$1(cVar2, null), new NoticeSubscribeManager$cancelNotificationSubscribe$2(cVar2, str2, null));
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$cancelSubscribeDirectly$1(String str, c cVar, Continuation<? super NoticeSubscribeManager$cancelSubscribeDirectly$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$cancelSubscribeDirectly$1(this.$bookId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$cancelSubscribeDirectly$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NoticeSubscribeEntity noticeSubscribeEntityQueryNoticeWithBookId;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            try {
                noticeSubscribeEntityQueryNoticeWithBookId = NoticeDaoRepository.INSTANCE.getInstance().queryNoticeWithBookId(this.$bookId);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                noticeSubscribeEntityQueryNoticeWithBookId = null;
            }
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(noticeSubscribeEntityQueryNoticeWithBookId, this.this$0, this.$bookId, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(noticeSubscribeEntityQueryNoticeWithBookId);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
