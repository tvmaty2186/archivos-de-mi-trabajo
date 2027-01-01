package androidx.datastore.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.jm8;
import defpackage.m55;
import defpackage.p05;
import defpackage.wu9;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "locked", "Lkotlin/Pair;", "Lwu9;", "<anonymous>", "(Z)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", i = {0, 1}, l = {306, Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE}, m = "invokeSuspend", n = {"locked", "locked"}, s = {"Z$0", "Z$0"})
final class DataStoreImpl$readDataAndUpdateCache$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Pair<? extends wu9, ? extends Boolean>>, Object> {
    final /* synthetic */ int $cachedVersion;
    Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$4(f fVar, int i2, Continuation<? super DataStoreImpl$readDataAndUpdateCache$4> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$cachedVersion = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(this.this$0, this.$cachedVersion, continuation);
        dataStoreImpl$readDataAndUpdateCache$4.Z$0 = ((Boolean) obj).booleanValue();
        return dataStoreImpl$readDataAndUpdateCache$4;
    }

    @Nullable
    public final Object invoke(boolean z, @Nullable Continuation<? super Pair<? extends wu9, Boolean>> continuation) {
        return ((DataStoreImpl$readDataAndUpdateCache$4) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        int iIntValue;
        Throwable th;
        boolean z;
        wu9 jm8Var;
        ?? r1;
        ?? r2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r3 = this.label;
        try {
            if (r3 == 0) {
                kotlin.b.b(obj);
                boolean z2 = this.Z$0;
                f fVar = this.this$0;
                this.Z$0 = z2;
                this.label = 1;
                obj = f.f(fVar, z2, this);
                r3 = z2;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r3 != 1) {
                    if (r3 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = this.Z$0;
                    th = (Throwable) this.L$0;
                    kotlin.b.b(obj);
                    iIntValue = ((Number) obj).intValue();
                    r2 = z;
                    jm8Var = new jm8(th, iIntValue);
                    r1 = r2;
                    return new Pair(jm8Var, Boxing.boxBoolean(r1));
                }
                boolean z3 = this.Z$0;
                kotlin.b.b(obj);
                r3 = z3;
            }
            jm8Var = (wu9) obj;
            r1 = r3;
        } catch (Throwable th2) {
            if (r3 != 0) {
                p05 p05VarG = this.this$0.g();
                this.L$0 = th2;
                this.Z$0 = r3;
                this.label = 2;
                Integer numA = ((m) p05VarG).a();
                if (numA != coroutine_suspended) {
                    obj = numA;
                    th = th2;
                    z = r3 == true ? 1 : 0;
                }
                return coroutine_suspended;
            }
            iIntValue = this.$cachedVersion;
            th = th2;
            r2 = r3;
        }
        return new Pair(jm8Var, Boxing.boxBoolean(r1));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Pair<? extends wu9, Boolean>>) obj2);
    }
}
