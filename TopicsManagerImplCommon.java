package androidx.privacysandbox.ads.adservices.topics;

import defpackage.k84;
import defpackage.l84;
import defpackage.m55;
import defpackage.nfa;
import kotlin.b;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TopicsManagerImplCommon extends nfa {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object d(TopicsManagerImplCommon topicsManagerImplCommon, k84 k84Var, Continuation<? super l84> continuation) {
        TopicsManagerImplCommon$getTopics$1 topicsManagerImplCommon$getTopics$1;
        if (continuation instanceof TopicsManagerImplCommon$getTopics$1) {
            topicsManagerImplCommon$getTopics$1 = (TopicsManagerImplCommon$getTopics$1) continuation;
            int i2 = topicsManagerImplCommon$getTopics$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                topicsManagerImplCommon$getTopics$1.label = i2 - Integer.MIN_VALUE;
            } else {
                topicsManagerImplCommon$getTopics$1 = new TopicsManagerImplCommon$getTopics$1(topicsManagerImplCommon, continuation);
            }
        } else {
            topicsManagerImplCommon$getTopics$1 = new TopicsManagerImplCommon$getTopics$1(topicsManagerImplCommon, continuation);
        }
        Object obj = topicsManagerImplCommon$getTopics$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = topicsManagerImplCommon$getTopics$1.label;
        if (i3 == 0) {
            b.b(obj);
            topicsManagerImplCommon.b(k84Var);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        TopicsManagerImplCommon topicsManagerImplCommon2 = (TopicsManagerImplCommon) topicsManagerImplCommon$getTopics$1.L$0;
        b.b(obj);
        if (obj != null) {
            throw new ClassCastException();
        }
        topicsManagerImplCommon2.c();
        throw null;
    }

    public abstract void b(k84 k84Var);

    public abstract l84 c();
}
