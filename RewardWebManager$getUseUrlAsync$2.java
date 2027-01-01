package com.newleaf.app.android.victor.webReward;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.RewardWebManager$getUseUrlAsync$2", f = "RewardWebManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class RewardWebManager$getUseUrlAsync$2 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
    final /* synthetic */ String $appEntry;
    final /* synthetic */ String $h5Id;
    final /* synthetic */ String $h5Url;
    final /* synthetic */ boolean $statusBarHeightParams;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardWebManager$getUseUrlAsync$2(b bVar, String str, String str2, String str3, boolean z, Continuation<? super RewardWebManager$getUseUrlAsync$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$h5Id = str;
        this.$h5Url = str2;
        this.$appEntry = str3;
        this.$statusBarHeightParams = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardWebManager$getUseUrlAsync$2(this.this$0, this.$h5Id, this.$h5Url, this.$appEntry, this.$statusBarHeightParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
        return ((RewardWebManager$getUseUrlAsync$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        String str3 = this.$appEntry;
        boolean z = this.$statusBarHeightParams;
        bVar.getClass();
        return b.i(str, str2, str3, z);
    }
}
