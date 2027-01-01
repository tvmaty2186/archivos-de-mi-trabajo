package androidx.room;

import defpackage.abc;
import defpackage.j2b;
import defpackage.l57;
import defpackage.m55;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final f0 a;

    public f(int i2) {
        this.a = abc.d(new int[i2]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(i iVar, ContinuationImpl continuationImpl) {
        ObservedTableVersions$collect$1 observedTableVersions$collect$1;
        if (continuationImpl instanceof ObservedTableVersions$collect$1) {
            observedTableVersions$collect$1 = (ObservedTableVersions$collect$1) continuationImpl;
            int i2 = observedTableVersions$collect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                observedTableVersions$collect$1.label = i2 - Integer.MIN_VALUE;
            } else {
                observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, continuationImpl);
            }
        } else {
            observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, continuationImpl);
        }
        Object obj = observedTableVersions$collect$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = observedTableVersions$collect$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            observedTableVersions$collect$1.label = 1;
            if (this.a.collect(iVar, observedTableVersions$collect$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        l57.j();
        return null;
    }
}
