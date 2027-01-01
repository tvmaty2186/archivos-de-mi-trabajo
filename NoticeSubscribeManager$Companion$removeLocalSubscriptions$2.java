package com.newleaf.app.android.victor.notice;

import android.app.Application;
import android.content.ContentResolver;
import android.provider.CalendarContract;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.database.NoticeDaoRepository;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$Companion$removeLocalSubscriptions$2", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NoticeSubscribeManager$Companion$removeLocalSubscriptions$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<String> $bookIds;
    final /* synthetic */ boolean $deleteAll;
    final /* synthetic */ String $userId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$Companion$removeLocalSubscriptions$2(String str, Set<String> set, boolean z, Continuation<? super NoticeSubscribeManager$Companion$removeLocalSubscriptions$2> continuation) {
        super(2, continuation);
        this.$userId = str;
        this.$bookIds = set;
        this.$deleteAll = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$Companion$removeLocalSubscriptions$2(this.$userId, this.$bookIds, this.$deleteAll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$Companion$removeLocalSubscriptions$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        NoticeDaoRepository companion = NoticeDaoRepository.INSTANCE.getInstance();
        List<NoticeSubscribeEntity> listQueryNoticesForRemoval = companion.queryNoticesForRemoval(this.$userId, this.$bookIds, this.$deleteAll);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listQueryNoticesForRemoval.iterator();
        while (it.hasNext()) {
            Long calendarEventId = ((NoticeSubscribeEntity) it.next()).getCalendarEventId();
            if (calendarEventId == null || calendarEventId.longValue() <= 0) {
                calendarEventId = null;
            }
            if (calendarEventId != null) {
                arrayList.add(calendarEventId);
            }
        }
        Iterator it2 = CollectionsKt.q0(CollectionsKt.s0(arrayList)).iterator();
        while (it2.hasNext()) {
            long jLongValue = ((Number) it2.next()).longValue();
            try {
                Application application = AppConfig.INSTANCE.getApplication();
                application.getClass();
                ContentResolver contentResolver = application.getContentResolver();
                contentResolver.getClass();
                contentResolver.delete(CalendarContract.Events.CONTENT_URI, "(_id = ?)", new String[]{String.valueOf(jLongValue)});
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                yz0.p("removeLocalSubscriptions(), delete calendar exception: ", e2);
            }
        }
        companion.deleteNoticesForRemoval(this.$userId, this.$bookIds, this.$deleteAll);
        return Unit.a;
    }
}
