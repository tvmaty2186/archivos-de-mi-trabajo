package coil;

import android.graphics.Bitmap;
import defpackage.j2b;
import defpackage.jm9;
import defpackage.m55;
import defpackage.oc3;
import defpackage.vt4;
import defpackage.ws1;
import defpackage.zt4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lzt4;", "<anonymous>", "(Lws1;)Lzt4;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "coil.RealImageLoader$executeMain$result$1", f = "RealImageLoader.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
final class RealImageLoader$executeMain$result$1 extends SuspendLambda implements Function2<ws1, Continuation<? super zt4>, Object> {
    final /* synthetic */ oc3 $eventListener;
    final /* synthetic */ Bitmap $placeholderBitmap;
    final /* synthetic */ vt4 $request;
    final /* synthetic */ jm9 $size;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$executeMain$result$1(vt4 vt4Var, b bVar, jm9 jm9Var, oc3 oc3Var, Bitmap bitmap, Continuation<? super RealImageLoader$executeMain$result$1> continuation) {
        super(2, continuation);
        this.$request = vt4Var;
        this.this$0 = bVar;
        this.$size = jm9Var;
        this.$eventListener = oc3Var;
        this.$placeholderBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RealImageLoader$executeMain$result$1(this.$request, this.this$0, this.$size, this.$eventListener, this.$placeholderBitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super zt4> continuation) {
        return ((RealImageLoader$executeMain$result$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        vt4 vt4Var = this.$request;
        coil.intercept.b bVar = new coil.intercept.b(vt4Var, this.this$0.k, 0, vt4Var, this.$size, this.$eventListener, this.$placeholderBitmap != null);
        this.label = 1;
        Object objB = bVar.b(vt4Var, this);
        return objB == coroutine_suspended ? coroutine_suspended : objB;
    }
}
