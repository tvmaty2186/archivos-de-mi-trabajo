package com.newleaf.app.android.victor.cmsrn.bundle;

import com.tapjoy.TJKeyValueStorageKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager", f = "BundleStorageManager.kt", i = {0, 1, 1, 1}, l = {215, 686}, m = "releaseLeaseInternal$app", n = {TJKeyValueStorageKt.KEY, TJKeyValueStorageKt.KEY, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {216, 687}, s = {"L$0", "L$0", "L$1", "I$0"}, v = 2)
final class BundleStorageManager$releaseLeaseInternal$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleStorageManager$releaseLeaseInternal$1(i iVar, Continuation<? super BundleStorageManager$releaseLeaseInternal$1> continuation) {
        super(continuation);
        this.this$0 = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(null, this);
    }
}
