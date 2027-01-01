package androidx.work.impl.constraints;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.so1;
import defpackage.u44;
import defpackage.uo1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "Lir3;", "", "it", "", "<anonymous>", "(Lir3;Lkotlin/Array;)V", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", f = "WorkConstraintsTracker.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
public final class WorkConstraintsTracker$track$$inlined$combine$1$3 extends SuspendLambda implements u44 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public WorkConstraintsTracker$track$$inlined$combine$1$3(Continuation continuation) {
        super(3, continuation);
    }

    @Override // defpackage.u44
    @Nullable
    public final Object invoke(@NotNull ir3 ir3Var, @NotNull uo1[] uo1VarArr, @Nullable Continuation<? super Unit> continuation) {
        WorkConstraintsTracker$track$$inlined$combine$1$3 workConstraintsTracker$track$$inlined$combine$1$3 = new WorkConstraintsTracker$track$$inlined$combine$1$3(continuation);
        workConstraintsTracker$track$$inlined$combine$1$3.L$0 = ir3Var;
        workConstraintsTracker$track$$inlined$combine$1$3.L$1 = uo1VarArr;
        return workConstraintsTracker$track$$inlined$combine$1$3.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        uo1 uo1Var;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        uo1 uo1Var2 = null;
        if (i2 == 0) {
            kotlin.b.b(obj);
            ir3 ir3Var = (ir3) this.L$0;
            uo1[] uo1VarArr = (uo1[]) ((Object[]) this.L$1);
            int length = uo1VarArr.length;
            int i3 = 0;
            while (true) {
                uo1Var = so1.a;
                if (i3 >= length) {
                    break;
                }
                uo1 uo1Var3 = uo1VarArr[i3];
                if (!Intrinsics.b(uo1Var3, uo1Var)) {
                    uo1Var2 = uo1Var3;
                    break;
                }
                i3++;
            }
            if (uo1Var2 != null) {
                uo1Var = uo1Var2;
            }
            this.label = 1;
            if (ir3Var.emit(uo1Var, this) == coroutine_suspended) {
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
