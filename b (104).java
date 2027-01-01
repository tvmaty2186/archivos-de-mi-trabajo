package androidx.work.impl.workers;

import defpackage.bs3;
import defpackage.evb;
import defpackage.j2b;
import defpackage.jo1;
import defpackage.m55;
import defpackage.to1;
import defpackage.vy5;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final String a = vy5.e("ConstraintTrkngWrkr");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(androidx.work.impl.constraints.b bVar, evb evbVar, ContinuationImpl continuationImpl) {
        ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1 constraintTrackingWorkerKt$awaitConstraintsNotMet$1;
        if (continuationImpl instanceof ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1) {
            constraintTrackingWorkerKt$awaitConstraintsNotMet$1 = (ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1) continuationImpl;
            int i2 = constraintTrackingWorkerKt$awaitConstraintsNotMet$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorkerKt$awaitConstraintsNotMet$1.label = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorkerKt$awaitConstraintsNotMet$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1(continuationImpl);
            }
        } else {
            constraintTrackingWorkerKt$awaitConstraintsNotMet$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$1(continuationImpl);
        }
        Object objJ = constraintTrackingWorkerKt$awaitConstraintsNotMet$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = constraintTrackingWorkerKt$awaitConstraintsNotMet$1.label;
        if (i3 == 0) {
            kotlin.b.b(objJ);
            jo1 jo1Var = new jo1(new bs3(bVar.b(evbVar), new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$2(evbVar, null), 1), 0);
            constraintTrackingWorkerKt$awaitConstraintsNotMet$1.label = 1;
            objJ = e.j(jo1Var, constraintTrackingWorkerKt$awaitConstraintsNotMet$1);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objJ);
        }
        return Boxing.boxInt(((to1) objJ).a);
    }
}
