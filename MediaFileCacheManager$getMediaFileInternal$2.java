package io.bidmachine.util.cache;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd6;
import defpackage.dd6;
import defpackage.j2b;
import defpackage.jna;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ty2;
import defpackage.ws1;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lkotlin/Result;", "Ljava/io/File;", "<anonymous>", "(Lws1;)Lkotlin/Result;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2", f = "MediaFileCacheManager.kt", i = {1, 2}, l = {Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 232, 235, 251}, m = "invokeSuspend", n = {"configuration", "configuration"}, s = {"L$0", "L$0"})
final class MediaFileCacheManager$getMediaFileInternal$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Result<? extends File>>, Object> {
    final /* synthetic */ List<String> $mediaUrlList;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lty2;", "downloadData", "", "<anonymous>", "(Lty2;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2$2", f = "MediaFileCacheManager.kt", i = {0}, l = {252}, m = "invokeSuspend", n = {"downloadData"}, s = {"L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ty2, Continuation<? super Unit>, Object> {
        final /* synthetic */ cd6 $remoteMediaFile;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(a aVar, cd6 cd6Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
            this.$remoteMediaFile = cd6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$remoteMediaFile, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ty2 ty2Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ty2Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:114:0x01db  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ty2 ty2Var;
            Object objC;
            int iS;
            int iS2;
            int iS3;
            int iS4;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            String strSubstring = null;
            if (i2 == 0) {
                kotlin.b.b(obj);
                ty2Var = (ty2) this.L$0;
                b bVarB = a.b(this.this$0);
                File file = ty2Var.b;
                this.L$0 = ty2Var;
                this.label = 1;
                objC = bVarB.c(file, this);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ty2 ty2Var2 = (ty2) this.L$0;
                kotlin.b.b(obj);
                objC = obj;
                ty2Var = ty2Var2;
            }
            dd6 dd6Var = (dd6) objC;
            if (dd6Var == null) {
                return Unit.a;
            }
            String str = dd6Var.b;
            int i3 = -1;
            if (!"video".equals((str == null || (iS4 = StringsKt.S(str, '/', 0, 6)) == -1) ? null : str.substring(0, iS4))) {
                if (!"image".equals((str == null || (iS3 = StringsKt.S(str, '/', 0, 6)) == -1) ? null : str.substring(0, iS3))) {
                    String str2 = this.$remoteMediaFile.c;
                    if ("video".equals((str2 == null || (iS2 = StringsKt.S(str2, '/', 0, 6)) == -1) ? null : str2.substring(0, iS2))) {
                        str = this.$remoteMediaFile.c;
                    } else {
                        if (str2 != null && (iS = StringsKt.S(str2, '/', 0, 6)) != -1) {
                            strSubstring = str2.substring(0, iS);
                        }
                        if ("image".equals(strSubstring)) {
                            str = this.$remoteMediaFile.c;
                        } else {
                            byte[] bArrCopyOf = new byte[16];
                            try {
                                FileInputStream fileInputStream = new FileInputStream(ty2Var.b);
                                try {
                                    int i4 = fileInputStream.read(bArrCopyOf);
                                    fileInputStream.close();
                                    i3 = i4;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        l8c.b(fileInputStream, th);
                                        throw th2;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            str = OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE;
                            if (i3 >= 4) {
                                if (i3 < 16) {
                                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                                }
                                if (jna.A(bArrCopyOf, 255, 216, 255)) {
                                    str = "image/jpeg";
                                } else if (jna.A(bArrCopyOf, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 80, 78, 71)) {
                                    str = "image/png";
                                } else if (jna.A(bArrCopyOf, 71, 73, 70)) {
                                    str = "image/gif";
                                } else if (jna.A(bArrCopyOf, 82, 73, 70, 70) && jna.z(bArrCopyOf, 87, 69, 66, 80)) {
                                    str = "image/webp";
                                } else if (jna.A(bArrCopyOf, 0, 0, 0, 24, 102, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 112, 109, 112, 52) || jna.A(bArrCopyOf, 0, 0, 0, 32, 102, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 112, 109, 112, 52)) {
                                    str = MimeTypes.VIDEO_MP4;
                                } else if (jna.A(bArrCopyOf, 26, 69, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 163)) {
                                    str = "video/webm";
                                } else if (jna.A(bArrCopyOf, 82, 73, 70, 70) && jna.z(bArrCopyOf, 65, 86, 73, 32)) {
                                    str = "video/avi";
                                } else if (jna.A(bArrCopyOf, 73, 68, 51) || jna.A(bArrCopyOf, 255, 251) || jna.A(bArrCopyOf, 255, 243)) {
                                    str = MimeTypes.AUDIO_MPEG;
                                } else if (jna.A(bArrCopyOf, 37, 80, 68, 70)) {
                                    str = "application/pdf";
                                } else if (jna.A(bArrCopyOf, 80, 75, 3, 4) || jna.A(bArrCopyOf, 80, 75, 5, 6) || jna.A(bArrCopyOf, 80, 75, 7, 8)) {
                                    str = "application/zip";
                                }
                            }
                        }
                    }
                }
            }
            a.b(this.this$0).e(dd6.a(dd6Var, str, 0L, this.$remoteMediaFile.b, ty2Var.a, null, 205));
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileCacheManager$getMediaFileInternal$2(List<String> list, a aVar, Continuation<? super MediaFileCacheManager$getMediaFileInternal$2> continuation) {
        super(2, continuation);
        this.$mediaUrlList = list;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaFileCacheManager$getMediaFileInternal$2(this.$mediaUrlList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Result<? extends File>> continuation) {
        return ((MediaFileCacheManager$getMediaFileInternal$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0162 A[PHI: r1 r13
      0x0162: PHI (r1v19 yc6) = (r1v18 yc6), (r1v26 yc6) binds: [B:64:0x015f, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r13v10 java.lang.Object) = (r13v9 java.lang.Object), (r13v0 java.lang.Object) binds: [B:64:0x015f, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:72:0x017d  */
    /* JADX WARN: Code duplicated, block: B:74:0x019a  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0115, code lost:
    
        if (r12 == r0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ba, code lost:
    
        if (r12 == r0) goto L76;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
