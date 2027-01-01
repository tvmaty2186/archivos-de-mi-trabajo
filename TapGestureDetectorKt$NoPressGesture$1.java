package androidx.compose.foundation.gestures;

import defpackage.d68;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import defpackage.vc7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld68;", "Lvc7;", "it", "", "<anonymous>", "(Ld68;Lvc7;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TapGestureDetectorKt$NoPressGesture$1 extends SuspendLambda implements u44 {
    int label;

    public TapGestureDetectorKt$NoPressGesture$1(Continuation<? super TapGestureDetectorKt$NoPressGesture$1> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.u44
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m39invoked4ec7I((d68) obj, ((vc7) obj2).a, (Continuation) obj3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final Object m39invoked4ec7I(@NotNull d68 d68Var, long j, @Nullable Continuation<? super Unit> continuation) {
        return new TapGestureDetectorKt$NoPressGesture$1(continuation).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            kotlin.b.b(obj);
            return Unit.a;
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
