package androidx.datastore.core;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.gwb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lgwb;", "", "<anonymous>", "(Lgwb;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", i = {0}, l = {352, 353}, m = "invokeSuspend", n = {"$this$writeScope"}, s = {"L$0"})
final class DataStoreImpl$writeData$2 extends SuspendLambda implements Function2<gwb, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $newData;
    final /* synthetic */ Ref$IntRef $newVersion;
    final /* synthetic */ boolean $updateCache;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(Ref$IntRef ref$IntRef, f fVar, Object obj, boolean z, Continuation<? super DataStoreImpl$writeData$2> continuation) {
        super(2, continuation);
        this.$newVersion = ref$IntRef;
        this.this$0 = fVar;
        this.$newData = obj;
        this.$updateCache = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(this.$newVersion, this.this$0, this.$newData, this.$updateCache, continuation);
        dataStoreImpl$writeData$2.L$0 = obj;
        return dataStoreImpl$writeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull gwb gwbVar, @Nullable Continuation<? super Unit> continuation) {
        return ((DataStoreImpl$writeData$2) create(gwbVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        if (((androidx.datastore.core.j) r4).b(r8, r7) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r8)
            goto L69
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L19:
            java.lang.Object r1 = r7.L$1
            kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref$IntRef) r1
            java.lang.Object r4 = r7.L$0
            gwb r4 = (defpackage.gwb) r4
            kotlin.b.b(r8)
            goto L50
        L25:
            kotlin.b.b(r8)
            java.lang.Object r8 = r7.L$0
            gwb r8 = (defpackage.gwb) r8
            kotlin.jvm.internal.Ref$IntRef r1 = r7.$newVersion
            androidx.datastore.core.f r5 = r7.this$0
            p05 r5 = r5.g()
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r4
            androidx.datastore.core.m r5 = (androidx.datastore.core.m) r5
            aa4 r4 = r5.b
            java.lang.Object r4 = r4.b
            java.util.concurrent.atomic.AtomicInteger r4 = (java.util.concurrent.atomic.AtomicInteger) r4
            int r4 = r4.incrementAndGet()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            if (r4 != r0) goto L4d
            goto L68
        L4d:
            r6 = r4
            r4 = r8
            r8 = r6
        L50:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r1.element = r8
            java.lang.Object r8 = r7.$newData
            r7.L$0 = r2
            r7.L$1 = r2
            r7.label = r3
            androidx.datastore.core.j r4 = (androidx.datastore.core.j) r4
            java.lang.Object r8 = r4.b(r8, r7)
            if (r8 != r0) goto L69
        L68:
            return r0
        L69:
            boolean r8 = r7.$updateCache
            if (r8 == 0) goto L87
            androidx.datastore.core.f r8 = r7.this$0
            aa4 r8 = r8.f212h
            n02 r0 = new n02
            java.lang.Object r1 = r7.$newData
            if (r1 == 0) goto L7c
            int r2 = r1.hashCode()
            goto L7d
        L7c:
            r2 = 0
        L7d:
            kotlin.jvm.internal.Ref$IntRef r7 = r7.$newVersion
            int r7 = r7.element
            r0.<init>(r1, r2, r7)
            r8.q(r0)
        L87:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$writeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
