package io.bidmachine.util.cache;

import defpackage.dd6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.wya;
import java.io.File;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileMetadataManager$trackUsage$2", f = "MediaFileMetadataManager.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
final class MediaFileMetadataManager$trackUsage$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $mediaFile;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileMetadataManager$trackUsage$2(b bVar, File file, Continuation<? super MediaFileMetadataManager$trackUsage$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$mediaFile = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaFileMetadataManager$trackUsage$2(this.this$0, this.$mediaFile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MediaFileMetadataManager$trackUsage$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            wya wyaVar = this.this$0.b;
            final File file = this.$mediaFile;
            wyaVar.a("MediaFileMetadataManager", new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileMetadataManager$trackUsage$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Track usage for " + file.getName();
                }
            });
            b bVar = this.this$0;
            File file2 = this.$mediaFile;
            this.label = 1;
            obj = bVar.c(file2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        dd6 dd6Var = (dd6) obj;
        if (dd6Var == null) {
            return null;
        }
        this.this$0.e(dd6.a(dd6Var, null, dd6Var.d + 1, 0L, 0L, new Date(), 183));
        return Unit.a;
    }
}
