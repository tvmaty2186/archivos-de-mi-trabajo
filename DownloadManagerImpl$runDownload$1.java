package io.bidmachine.util.download;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.d33;
import defpackage.ty2;
import defpackage.ws1;
import defpackage.wy2;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lkotlin/Result;", "Lty2;", "<anonymous>", "(Lws1;)Lkotlin/Result;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl$runDownload$1", f = "DownloadManagerImpl.kt", i = {}, l = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 120}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$runDownload$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Result<? extends ty2>>, Object> {
    final /* synthetic */ wy2 $downloadKey;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ d33 $timeout;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadManagerImpl$runDownload$1(b bVar, String str, File file, d33 d33Var, wy2 wy2Var, Continuation<? super DownloadManagerImpl$runDownload$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$url = str;
        this.$outputFile = file;
        this.$timeout = d33Var;
        this.$downloadKey = wy2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadManagerImpl$runDownload$1(this.this$0, this.$url, this.$outputFile, this.$timeout, this.$downloadKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Result<ty2>> continuation) {
        return ((DownloadManagerImpl$runDownload$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        if (r7 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L19
            kotlin.b.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.getValue()
            goto L57
        L19:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1f:
            kotlin.b.b(r7)
            goto L3c
        L23:
            kotlin.b.b(r7)
            io.bidmachine.util.download.b r7 = r6.this$0
            r6.label = r4
            nc2 r7 = r7.j
            java.lang.Object r7 = r7.m(r6)
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r7 != r1) goto L37
            goto L39
        L37:
            kotlin.Unit r7 = kotlin.Unit.a
        L39:
            if (r7 != r0) goto L3c
            goto L56
        L3c:
            io.bidmachine.util.download.b r7 = r6.this$0
            kotlin.Lazy r7 = r7.g
            java.lang.Object r7 = r7.getValue()
            vy2 r7 = (defpackage.vy2) r7
            java.lang.String r1 = r6.$url
            java.io.File r4 = r6.$outputFile
            d33 r5 = r6.$timeout
            r6.label = r3
            io.bidmachine.util.download.a r7 = (io.bidmachine.util.download.a) r7
            java.lang.Object r7 = r7.a(r1, r4, r5, r6)
            if (r7 != r0) goto L57
        L56:
            return r0
        L57:
            boolean r0 = kotlin.Result.m812isFailureimpl(r7)
            if (r0 == 0) goto L5e
            goto L5f
        L5e:
            r2 = r7
        L5f:
            ty2 r2 = (defpackage.ty2) r2
            io.bidmachine.util.download.b r0 = r6.this$0
            java.lang.Object r1 = r0.f3272h
            wy2 r3 = r6.$downloadKey
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r0.f3273i     // Catch: java.lang.Throwable -> L99
            java.lang.Object r0 = r0.remove(r3)     // Catch: java.lang.Throwable -> L99
            uy2 r0 = (defpackage.uy2) r0     // Catch: java.lang.Throwable -> L99
            monitor-exit(r1)
            if (r2 == 0) goto L78
            java.lang.Object r6 = kotlin.Result.m806constructorimpl(r2)
            goto L94
        L78:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to download content from url ("
            r1.<init>(r2)
            java.lang.String r6 = r6.$url
            r2 = 41
            java.lang.String r6 = defpackage.ij6.i(r2, r6, r1)
            java.lang.Throwable r7 = kotlin.Result.m809exceptionOrNullimpl(r7)
            r0.<init>(r6, r7)
            java.lang.Object r6 = defpackage.qub.d(r0)
        L94:
            kotlin.Result r6 = kotlin.Result.m805boximpl(r6)
            return r6
        L99:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$runDownload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
