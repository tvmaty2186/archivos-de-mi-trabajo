package com.newleaf.app.android.victor.upload;

import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import defpackage.ee6;
import defpackage.gb6;
import defpackage.i93;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.nl4;
import defpackage.ve9;
import defpackage.ws1;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lnl4;", "<anonymous>", "(Lws1;)Lnl4;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.upload.UploadManager$uploadLogFile$2", f = "UploadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class UploadManager$uploadLogFile$2 extends SuspendLambda implements Function2<ws1, Continuation<? super nl4>, Object> {
    final /* synthetic */ String $objectKey;
    final /* synthetic */ Function1<Boolean, Unit> $onComplete;
    final /* synthetic */ Function2<Long, Long, Unit> $onProgress;
    final /* synthetic */ File $zipFile;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UploadManager$uploadLogFile$2(File file, String str, b bVar, Function2<? super Long, ? super Long, Unit> function2, Function1<? super Boolean, Unit> function1, Continuation<? super UploadManager$uploadLogFile$2> continuation) {
        super(2, continuation);
        this.$zipFile = file;
        this.$objectKey = str;
        this.this$0 = bVar;
        this.$onProgress = function2;
        this.$onComplete = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadManager$uploadLogFile$2(this.$zipFile, this.$objectKey, this.this$0, this.$onProgress, this.$onComplete, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super nl4> continuation) {
        return ((UploadManager$uploadLogFile$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i93 i93Var;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$zipFile.isFile() && this.$zipFile.length() > 0 && !StringsKt.V(this.$objectKey) && (i93Var = this.this$0.c) != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
                String str = this.$objectKey;
                String absolutePath = this.$zipFile.getAbsolutePath();
                ve9 ve9Var = new ve9(this.this$0, this.$onProgress, atomicBoolean, this.$onComplete, 27);
                PutObjectRequest putObjectRequest = new PutObjectRequest((String) i93Var.c, str, absolutePath);
                putObjectRequest.setProgressCallback(new gb6(ve9Var));
                ((OSSClient) i93Var.b).asyncPutObject(putObjectRequest, new ee6(i93Var, 8, ve9Var, false)).getClass();
                return new nl4(17);
            } catch (Exception e) {
                jl5.t("uploadLogFile failed: ", e.getMessage(), this.this$0.a);
            }
        }
        return null;
    }
}
