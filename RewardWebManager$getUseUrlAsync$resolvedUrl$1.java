package com.newleaf.app.android.victor.webReward;

import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.RewardWebManager$getUseUrlAsync$resolvedUrl$1", f = "RewardWebManager.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, nl = {237}, s = {}, v = 2)
final class RewardWebManager$getUseUrlAsync$resolvedUrl$1 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
    final /* synthetic */ String $appEntry;
    final /* synthetic */ String $h5Id;
    final /* synthetic */ String $h5Url;
    final /* synthetic */ boolean $statusBarHeightParams;
    final /* synthetic */ String $version;
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.webReward.RewardWebManager$getUseUrlAsync$resolvedUrl$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.webReward.RewardWebManager$getUseUrlAsync$resolvedUrl$1$1", f = "RewardWebManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
        final /* synthetic */ String $appEntry;
        final /* synthetic */ String $h5Id;
        final /* synthetic */ String $h5Url;
        final /* synthetic */ boolean $statusBarHeightParams;
        final /* synthetic */ String $version;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, String str, String str2, String str3, String str4, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bVar;
            this.$h5Id = str;
            this.$h5Url = str2;
            this.$version = str3;
            this.$appEntry = str4;
            this.$statusBarHeightParams = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$h5Id, this.$h5Url, this.$version, this.$appEntry, this.$statusBarHeightParams, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            b bVar = this.this$0;
            String str = this.$h5Id;
            String str2 = this.$h5Url;
            String str3 = this.$version;
            String str4 = this.$appEntry;
            boolean z = this.$statusBarHeightParams;
            CoroutineContext context = getContext();
            Lazy lazy = b.d;
            return bVar.t(str, str2, str3, str4, z, context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardWebManager$getUseUrlAsync$resolvedUrl$1(b bVar, String str, String str2, String str3, String str4, boolean z, Continuation<? super RewardWebManager$getUseUrlAsync$resolvedUrl$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$h5Id = str;
        this.$h5Url = str2;
        this.$version = str3;
        this.$appEntry = str4;
        this.$statusBarHeightParams = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardWebManager$getUseUrlAsync$resolvedUrl$1(this.this$0, this.$h5Id, this.$h5Url, this.$version, this.$appEntry, this.$statusBarHeightParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
        return ((RewardWebManager$getUseUrlAsync$resolvedUrl$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        pa2 pa2Var = ow2.a;
        u82 u82Var = u82.b;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$h5Id, this.$h5Url, this.$version, this.$appEntry, this.$statusBarHeightParams, null);
        this.label = 1;
        Object objS = ki1.S(u82Var, anonymousClass1, this);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}
