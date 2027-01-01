package kotlinx.coroutines.flow;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c0 implements ir3 {
    public final /* synthetic */ Ref$BooleanRef a;
    public final /* synthetic */ ir3 b;

    public c0(Ref$BooleanRef ref$BooleanRef, ir3 ir3Var) {
        this.a = ref$BooleanRef;
        this.b = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i2, Continuation continuation) {
        StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
        if (continuation instanceof StartedLazily$command$1$1$emit$1) {
            startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) continuation;
            int i3 = startedLazily$command$1$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                startedLazily$command$1$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
            }
        } else {
            startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
        }
        Object obj = startedLazily$command$1$1$emit$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = startedLazily$command$1$1$emit$1.label;
        if (i4 == 0) {
            kotlin.b.b(obj);
            if (i2 > 0) {
                Ref$BooleanRef ref$BooleanRef = this.a;
                if (!ref$BooleanRef.element) {
                    ref$BooleanRef.element = true;
                    SharingCommand sharingCommand = SharingCommand.START;
                    startedLazily$command$1$1$emit$1.label = 1;
                    if (this.b.emit(sharingCommand, startedLazily$command$1$1$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.a;
        }
        if (i4 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        return Unit.a;
    }

    @Override // defpackage.ir3
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return a(((Number) obj).intValue(), continuation);
    }
}
