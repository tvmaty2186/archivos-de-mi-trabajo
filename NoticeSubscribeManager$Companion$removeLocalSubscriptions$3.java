package com.newleaf.app.android.victor.notice;

import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ofa;
import defpackage.ws1;
import defpackage.xxa;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$Companion$removeLocalSubscriptions$3", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NoticeSubscribeManager$Companion$removeLocalSubscriptions$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<String> $bookIds;
    final /* synthetic */ boolean $deleteAll;
    final /* synthetic */ String $userId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$Companion$removeLocalSubscriptions$3(String str, Set<String> set, boolean z, Continuation<? super NoticeSubscribeManager$Companion$removeLocalSubscriptions$3> continuation) {
        super(2, continuation);
        this.$userId = str;
        this.$bookIds = set;
        this.$deleteAll = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$Companion$removeLocalSubscriptions$3(this.$userId, this.$bookIds, this.$deleteAll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$Companion$removeLocalSubscriptions$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (Intrinsics.b(String.valueOf(xxa.a.z()), this.$userId)) {
            Lazy lazy = a.d;
            a aVarS = ofa.s();
            Set<String> set = this.$bookIds;
            boolean z = this.$deleteAll;
            synchronized (aVarS) {
                try {
                    set.getClass();
                    for (Map.Entry entry : aVarS.a.entrySet()) {
                        String str = (String) entry.getKey();
                        NoticeSubscribeEntity noticeSubscribeEntity = (NoticeSubscribeEntity) entry.getValue();
                        if (z || set.contains(str)) {
                            noticeSubscribeEntity.setRemindStatus(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Unit.a;
    }
}
