package coil.compose;

import defpackage.e54;
import defpackage.ir3;
import defpackage.l00;
import defpackage.m55;
import defpackage.x44;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements ir3, e54 {
    public final /* synthetic */ e a;

    public c(e eVar) {
        this.a = eVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        Object objAccess$invokeSuspend$updateState = AsyncImagePainter$onRemembered$1.access$invokeSuspend$updateState(this.a, (l00) obj, continuation);
        return objAccess$invokeSuspend$updateState == m55.getCOROUTINE_SUSPENDED() ? objAccess$invokeSuspend$updateState : Unit.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ir3) && (obj instanceof e54)) {
            return getFunctionDelegate().equals(((e54) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.e54
    public final x44 getFunctionDelegate() {
        return new AdaptedFunctionReference(2, this.a, e.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
