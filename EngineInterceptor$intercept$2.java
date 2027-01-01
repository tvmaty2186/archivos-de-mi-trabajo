package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.memory.MemoryCache$Key;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.d2a;
import defpackage.d94;
import defpackage.i;
import defpackage.j2b;
import defpackage.j93;
import defpackage.kh7;
import defpackage.ln8;
import defpackage.m55;
import defpackage.o35;
import defpackage.oc3;
import defpackage.rg6;
import defpackage.si5;
import defpackage.vt4;
import defpackage.ws1;
import java.util.LinkedHashMap;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Ld2a;", "<anonymous>", "(Lws1;)Ld2a;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", i = {}, l = {Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE}, m = "invokeSuspend", n = {}, s = {})
final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<ws1, Continuation<? super d2a>, Object> {
    final /* synthetic */ MemoryCache$Key $cacheKey;
    final /* synthetic */ o35 $chain;
    final /* synthetic */ oc3 $eventListener;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ kh7 $options;
    final /* synthetic */ vt4 $request;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(a aVar, vt4 vt4Var, Object obj, kh7 kh7Var, oc3 oc3Var, MemoryCache$Key memoryCache$Key, o35 o35Var, Continuation<? super EngineInterceptor$intercept$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$request = vt4Var;
        this.$mappedData = obj;
        this.$options = kh7Var;
        this.$eventListener = oc3Var;
        this.$cacheKey = memoryCache$Key;
        this.$chain = o35Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EngineInterceptor$intercept$2(this.this$0, this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super d2a> continuation) {
        return ((EngineInterceptor$intercept$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        EngineInterceptor$intercept$2 engineInterceptor$intercept$2;
        rg6 rg6Var;
        Bitmap bitmap;
        boolean z;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            a aVar = this.this$0;
            vt4 vt4Var = this.$request;
            Object obj2 = this.$mappedData;
            kh7 kh7Var = this.$options;
            oc3 oc3Var = this.$eventListener;
            this.label = 1;
            engineInterceptor$intercept$2 = this;
            obj = a.b(aVar, vt4Var, obj2, kh7Var, oc3Var, engineInterceptor$intercept$2);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            engineInterceptor$intercept$2 = this;
        }
        j93 j93Var = (j93) obj;
        si5 si5Var = engineInterceptor$intercept$2.this$0.c;
        MemoryCache$Key memoryCache$Key = engineInterceptor$intercept$2.$cacheKey;
        if (!engineInterceptor$intercept$2.$request.n.getWriteEnabled() || (rg6Var = (rg6) ((coil.b) si5Var.b).f469h.getValue()) == null || memoryCache$Key == null) {
            z = false;
        } else {
            Drawable drawable = j93Var.a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                z = false;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(j93Var.b));
                String str = j93Var.d;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                ((ln8) rg6Var).a.h(MemoryCache$Key.copy$default(memoryCache$Key, null, d94.T(memoryCache$Key.getExtras()), 1, null), bitmap, d94.T(linkedHashMap));
                z = true;
            }
        }
        Drawable drawable2 = j93Var.a;
        vt4 vt4Var2 = engineInterceptor$intercept$2.$request;
        DataSource dataSource = j93Var.c;
        MemoryCache$Key memoryCache$Key2 = z ? engineInterceptor$intercept$2.$cacheKey : null;
        String str2 = j93Var.d;
        boolean z2 = j93Var.b;
        o35 o35Var = engineInterceptor$intercept$2.$chain;
        Bitmap.Config[] configArr = i.a;
        return new d2a(drawable2, vt4Var2, dataSource, memoryCache$Key2, str2, z2, (o35Var instanceof b) && ((b) o35Var).g);
    }
}
