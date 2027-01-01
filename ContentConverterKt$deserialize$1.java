package io.ktor.serialization;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import io.ktor.http.content.NullBody;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.reflect.KType;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.serialization.ContentConverterKt", f = "ContentConverter.kt", i = {0, 0}, l = {113}, m = "deserialize", n = {TtmlNode.TAG_BODY, "typeInfo"}, s = {"L$0", "L$1"})
final class ContentConverterKt$deserialize$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ContentConverterKt$deserialize$1(Continuation<? super ContentConverterKt$deserialize$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws ContentConvertException {
        ByteReadChannel byteReadChannel;
        TypeInfo typeInfo;
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            final f fVar = new f(null);
            gr3 gr3Var = new gr3() { // from class: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public final class AnonymousClass2<T> implements ir3 {
                    public final /* synthetic */ ir3 a;

                    /* JADX INFO: renamed from: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2", f = "ContentConverter.kt", i = {}, l = {51, 50}, m = "emit", n = {}, s = {})
                    public final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(ir3 ir3Var) {
                        this.a = ir3Var;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
                    
                        if (r6.emit(r8, r0) == r1) goto L21;
                     */
                    @Override // defpackage.ir3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                        /*
                            r6 = this;
                            boolean r0 = r8 instanceof io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r8
                            io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1$2$1
                            r0.<init>(r8)
                        L18:
                            java.lang.Object r8 = r0.result
                            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 0
                            r4 = 2
                            r5 = 1
                            if (r2 == 0) goto L3b
                            if (r2 == r5) goto L33
                            if (r2 != r4) goto L2d
                            kotlin.b.b(r8)
                            goto L58
                        L2d:
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            defpackage.j2b.h(r6)
                            return r3
                        L33:
                            java.lang.Object r6 = r0.L$0
                            ir3 r6 = (defpackage.ir3) r6
                            kotlin.b.b(r8)
                            goto L4d
                        L3b:
                            kotlin.b.b(r8)
                            io.ktor.serialization.ContentConverter r7 = (io.ktor.serialization.ContentConverter) r7
                            ir3 r6 = r6.a
                            r0.L$0 = r6
                            r0.label = r5
                            java.lang.Object r8 = r7.deserialize()
                            if (r8 != r1) goto L4d
                            goto L57
                        L4d:
                            r0.L$0 = r3
                            r0.label = r4
                            java.lang.Object r6 = r6.emit(r8, r0)
                            if (r6 != r1) goto L58
                        L57:
                            return r1
                        L58:
                            kotlin.Unit r6 = kotlin.Unit.a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.ContentConverterKt$deserialize$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // defpackage.gr3
                public final Object collect(ir3 ir3Var, Continuation continuation) {
                    Object objCollect = fVar.collect(new AnonymousClass2(ir3Var), continuation);
                    return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
                }
            };
            ContentConverterKt$deserialize$result$2 contentConverterKt$deserialize$result$2 = new ContentConverterKt$deserialize$result$2(null, null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            obj = e.m(gr3Var, contentConverterKt$deserialize$result$2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            byteReadChannel = null;
            typeInfo = null;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            typeInfo = (TypeInfo) this.L$1;
            byteReadChannel = (ByteReadChannel) this.L$0;
            b.b(obj);
        }
        if (obj != null) {
            return obj;
        }
        if (!byteReadChannel.i()) {
            return byteReadChannel;
        }
        KType kType = typeInfo.b;
        if (kType != null && kType.isMarkedNullable()) {
            return NullBody.a;
        }
        throw new ContentConvertException("No suitable converter found for " + typeInfo, null, 2, null);
    }
}
