package io.bidmachine.util.cache;

import defpackage.c33;
import defpackage.d33;
import defpackage.dd6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.tm3;
import defpackage.ws1;
import java.io.File;
import java.util.Date;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Ldd6;", "<anonymous>", "(Lws1;)Ldd6;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileMetadataManager$getMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MediaFileMetadataManager$getMediaFileMetadata$2 extends SuspendLambda implements Function2<ws1, Continuation<? super dd6>, Object> {
    final /* synthetic */ File $mediaFile;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileMetadataManager$getMediaFileMetadata$2(File file, b bVar, Continuation<? super MediaFileMetadataManager$getMediaFileMetadata$2> continuation) {
        super(2, continuation);
        this.$mediaFile = file;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MediaFileMetadataManager$getMediaFileMetadata$2 mediaFileMetadataManager$getMediaFileMetadata$2 = new MediaFileMetadataManager$getMediaFileMetadata$2(this.$mediaFile, this.this$0, continuation);
        mediaFileMetadataManager$getMediaFileMetadata$2.L$0 = obj;
        return mediaFileMetadataManager$getMediaFileMetadata$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super dd6> continuation) {
        return ((MediaFileMetadataManager$getMediaFileMetadata$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dd6 dd6VarF;
        dd6 dd6Var;
        m55.getCOROUTINE_SUSPENDED();
        dd6 dd6Var2 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (!this.$mediaFile.exists()) {
            return null;
        }
        b bVar = this.this$0;
        Object obj2 = bVar.c;
        File file = this.$mediaFile;
        synchronized (obj2) {
            dd6 dd6Var3 = (dd6) bVar.d.get(file.getName());
            if (dd6Var3 != null) {
                return dd6Var3;
            }
            try {
                File fileD = b.d(file);
                dd6VarF = (!fileD.exists() || fileD.length() == 0) ? null : b.f(new JSONObject(tm3.e(fileD, Charsets.UTF_8)));
            } catch (Throwable unused) {
            }
            if (dd6VarF != null) {
                LinkedHashMap linkedHashMap = bVar.d;
                String name = file.getName();
                name.getClass();
                linkedHashMap.put(name, dd6VarF);
                return dd6VarF;
            }
            try {
                long length = file.length();
                c33 c33Var = d33.b;
                DurationUnit durationUnit = DurationUnit.MILLISECONDS;
                dd6Var = new dd6(file, "", length, 0L, rv.p0(0, durationUnit), rv.p0(0, durationUnit), new Date(file.lastModified()), new Date(file.lastModified()));
            } catch (Throwable unused2) {
                dd6Var = null;
            }
            if (dd6Var != null) {
                bVar.e(dd6Var);
                dd6Var2 = dd6Var;
            }
            return dd6Var2;
        }
    }
}
