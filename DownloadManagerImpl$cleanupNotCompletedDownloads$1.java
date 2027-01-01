package io.bidmachine.util.download;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ofa;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1", f = "DownloadManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$cleanupNotCompletedDownloads$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadManagerImpl$cleanupNotCompletedDownloads$1(b bVar, Continuation<? super DownloadManagerImpl$cleanupNotCompletedDownloads$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadManagerImpl$cleanupNotCompletedDownloads$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((DownloadManagerImpl$cleanupNotCompletedDownloads$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        File file = this.this$0.a;
        Function1<File, Boolean> function1 = new Function1<File, Boolean>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull File file2) {
                file2.getClass();
                boolean zIsFile = file2.isFile();
                if (zIsFile) {
                    ref$IntRef.element++;
                }
                return Boolean.valueOf(zIsFile);
            }
        };
        if (file != null && ofa.k(file)) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null && ((Boolean) function1.invoke(file2)).booleanValue()) {
                            ofa.i(file2);
                        }
                    }
                    Unit unit = Unit.a;
                }
            } catch (Throwable unused) {
            }
        }
        this.this$0.d.a("DownloadManager", new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Cleanup unused files completed, removed count: " + ref$IntRef.element;
            }
        });
        return Unit.a;
    }
}
