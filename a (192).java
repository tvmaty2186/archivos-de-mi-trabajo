package androidx.compose.ui.input.nestedscroll;

import defpackage.f1b;
import defpackage.j2b;
import defpackage.m55;
import defpackage.uq1;
import defpackage.ws1;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public Function0 a = new Function0<ws1>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$calculateNestedScrollScope$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final ws1 invoke() {
            return this.this$0.b;
        }
    };
    public uq1 b;
    public c c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j2, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$1;
        long j3;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPostFling$1) {
            nestedScrollDispatcher$dispatchPostFling$1 = (NestedScrollDispatcher$dispatchPostFling$1) continuationImpl;
            int i2 = nestedScrollDispatcher$dispatchPostFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPostFling$1.label = i2 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
        }
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$2 = nestedScrollDispatcher$dispatchPostFling$1;
        Object objE = nestedScrollDispatcher$dispatchPostFling$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = nestedScrollDispatcher$dispatchPostFling$2.label;
        if (i3 == 0) {
            kotlin.b.b(objE);
            c cVar = this.c;
            if (cVar != null) {
                nestedScrollDispatcher$dispatchPostFling$2.label = 1;
                objE = cVar.e(j, j2, nestedScrollDispatcher$dispatchPostFling$2);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                j3 = f1b.b;
            }
            return new f1b(j3);
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(objE);
        j3 = ((f1b) objE).a;
        return new f1b(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPreFling$1 nestedScrollDispatcher$dispatchPreFling$1;
        long j2;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPreFling$1) {
            nestedScrollDispatcher$dispatchPreFling$1 = (NestedScrollDispatcher$dispatchPreFling$1) continuationImpl;
            int i2 = nestedScrollDispatcher$dispatchPreFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPreFling$1.label = i2 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
        }
        Object objH = nestedScrollDispatcher$dispatchPreFling$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = nestedScrollDispatcher$dispatchPreFling$1.label;
        if (i3 == 0) {
            kotlin.b.b(objH);
            c cVar = this.c;
            if (cVar != null) {
                nestedScrollDispatcher$dispatchPreFling$1.label = 1;
                objH = cVar.h(j, nestedScrollDispatcher$dispatchPreFling$1);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                j2 = f1b.b;
            }
            return new f1b(j2);
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(objH);
        j2 = ((f1b) objH).a;
        return new f1b(j2);
    }
}
