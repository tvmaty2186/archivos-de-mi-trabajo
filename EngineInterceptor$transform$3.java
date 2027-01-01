package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import defpackage.abc;
import defpackage.i;
import defpackage.j2b;
import defpackage.j93;
import defpackage.jm9;
import defpackage.kh7;
import defpackage.m55;
import defpackage.n39;
import defpackage.oc3;
import defpackage.oz;
import defpackage.vt4;
import defpackage.ws1;
import java.util.List;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lj93;", "<anonymous>", "(Lws1;)Lj93;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "coil.intercept.EngineInterceptor$transform$3", f = "EngineInterceptor.kt", i = {0, 0, 0}, l = {242}, m = "invokeSuspend", n = {"$this$withContext", "$this$foldIndices$iv", "i$iv"}, s = {"L$0", "L$1", "I$0"})
final class EngineInterceptor$transform$3 extends SuspendLambda implements Function2<ws1, Continuation<? super j93>, Object> {
    final /* synthetic */ oc3 $eventListener;
    final /* synthetic */ kh7 $options;
    final /* synthetic */ vt4 $request;
    final /* synthetic */ j93 $result;
    final /* synthetic */ List<Object> $transformations;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$transform$3(a aVar, j93 j93Var, kh7 kh7Var, List<Object> list, oc3 oc3Var, vt4 vt4Var, Continuation<? super EngineInterceptor$transform$3> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$result = j93Var;
        this.$options = kh7Var;
        this.$transformations = list;
        this.$eventListener = oc3Var;
        this.$request = vt4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        EngineInterceptor$transform$3 engineInterceptor$transform$3 = new EngineInterceptor$transform$3(this.this$0, this.$result, this.$options, this.$transformations, this.$eventListener, this.$request, continuation);
        engineInterceptor$transform$3.L$0 = obj;
        return engineInterceptor$transform$3;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super j93> continuation) {
        return ((EngineInterceptor$transform$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ws1 ws1Var;
        Bitmap bitmapF;
        List<Object> list;
        kh7 kh7Var;
        int size;
        int i2;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            ws1Var = (ws1) this.L$0;
            a aVar = this.this$0;
            Drawable drawable = this.$result.a;
            kh7 kh7Var2 = this.$options;
            aVar.getClass();
            if (drawable instanceof BitmapDrawable) {
                bitmapF = ((BitmapDrawable) drawable).getBitmap();
                Bitmap.Config config = bitmapF.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (!oz.u(i.a, config)) {
                    bitmapF = n39.f(drawable, kh7Var2.b, kh7Var2.c, kh7Var2.d, kh7Var2.e);
                }
            } else {
                bitmapF = n39.f(drawable, kh7Var2.b, kh7Var2.c, kh7Var2.d, kh7Var2.e);
            }
            this.$eventListener.getClass();
            list = this.$transformations;
            kh7Var = this.$options;
            size = list.size();
            i2 = 0;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            size = this.I$1;
            int i4 = this.I$0;
            kh7Var = (kh7) this.L$2;
            list = (List) this.L$1;
            ws1Var = (ws1) this.L$0;
            kotlin.b.b(obj);
            bitmapF = (Bitmap) obj;
            abc.x(ws1Var);
            i2 = i4 + 1;
        }
        if (i2 >= size) {
            this.$eventListener.getClass();
            j93 j93Var = this.$result;
            return new j93(new BitmapDrawable(this.$request.a.getResources(), bitmapF), j93Var.b, j93Var.c, j93Var.d);
        }
        if (list.get(i2) != null) {
            j2b.c();
            return null;
        }
        jm9 jm9Var = kh7Var.c;
        this.L$0 = ws1Var;
        this.L$1 = list;
        this.L$2 = kh7Var;
        this.I$0 = i2;
        this.I$1 = size;
        this.label = 1;
        throw null;
    }
}
