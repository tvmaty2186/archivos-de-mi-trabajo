package io.bidmachine.util.cache;

import defpackage.dd6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.tm3;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileMetadataManager$saveMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MediaFileMetadataManager$saveMediaFileMetadata$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ dd6 $mediaFileMetadata;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileMetadataManager$saveMediaFileMetadata$2(b bVar, dd6 dd6Var, Continuation<? super MediaFileMetadataManager$saveMediaFileMetadata$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$mediaFileMetadata = dd6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MediaFileMetadataManager$saveMediaFileMetadata$2 mediaFileMetadataManager$saveMediaFileMetadata$2 = new MediaFileMetadataManager$saveMediaFileMetadata$2(this.this$0, this.$mediaFileMetadata, continuation);
        mediaFileMetadataManager$saveMediaFileMetadata$2.L$0 = obj;
        return mediaFileMetadataManager$saveMediaFileMetadata$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MediaFileMetadataManager$saveMediaFileMetadata$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        b bVar = this.this$0;
        dd6 dd6Var = this.$mediaFileMetadata;
        try {
            File file = dd6Var.a;
            bVar.getClass();
            File fileD = b.d(file);
            String string = b.a(bVar, dd6Var).toString(2);
            string.getClass();
            tm3.g(fileD, string, Charsets.UTF_8);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
        return Unit.a;
    }
}
