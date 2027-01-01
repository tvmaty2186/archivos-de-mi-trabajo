package io.ktor.http.cio;

import defpackage.j2b;
import defpackage.m55;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {81, 90}, m = "parseResponse", n = {"input", "builder", "range", "builder", "version", "statusText", "statusCode"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
final class HttpParserKt$parseResponse$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public HttpParserKt$parseResponse$1(Continuation<? super HttpParserKt$parseResponse$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ae A[Catch: all -> 0x002e, TryCatch #2 {all -> 0x002e, blocks: (B:7:0x0029, B:30:0x00aa, B:32:0x00ae, B:33:0x00b3), top: B:43:0x0029 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        CharArrayBuilder charArrayBuilder;
        MutableRange mutableRange;
        Object objS;
        ByteReadChannel byteReadChannel;
        Throwable th;
        CharArrayBuilder charArrayBuilder2;
        CharSequence charSequence;
        CharSequence charSequence2;
        HttpHeadersMap httpHeadersMap;
        this.result = obj;
        int i2 = this.label | Integer.MIN_VALUE;
        this.label = i2;
        Set set = HttpParserKt.a;
        this.label = i2 - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            charArrayBuilder = new CharArrayBuilder(0);
            mutableRange = new MutableRange();
            try {
                int i4 = HttpParserKt.b;
                this.L$0 = null;
                this.L$1 = charArrayBuilder;
                this.L$2 = mutableRange;
                this.label = 1;
                objS = ByteReadChannelOperationsKt.s(null, charArrayBuilder, 8192, i4, this);
                if (objS != coroutine_suspended) {
                    byteReadChannel = null;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                CharArrayBuilder charArrayBuilder3 = charArrayBuilder;
                th = th2;
                charArrayBuilder2 = charArrayBuilder3;
                charArrayBuilder2.e();
                throw th;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charSequence2 = (CharSequence) this.L$2;
            charSequence = (CharSequence) this.L$1;
            charArrayBuilder2 = (CharArrayBuilder) this.L$0;
            try {
                kotlin.b.b(obj);
                httpHeadersMap = (HttpHeadersMap) obj;
                if (httpHeadersMap == null) {
                    httpHeadersMap = new HttpHeadersMap(charArrayBuilder2);
                }
                charSequence.getClass();
                charSequence2.getClass();
                charArrayBuilder2.getClass();
                return new Response(httpHeadersMap, charArrayBuilder2);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder2.e();
                throw th;
            }
        }
        mutableRange = (MutableRange) this.L$2;
        CharArrayBuilder charArrayBuilder4 = (CharArrayBuilder) this.L$1;
        byteReadChannel = (ByteReadChannel) this.L$0;
        try {
            kotlin.b.b(obj);
            objS = obj;
            charArrayBuilder = charArrayBuilder4;
        } catch (Throwable th4) {
            th = th4;
            charArrayBuilder2 = charArrayBuilder4;
            charArrayBuilder2.e();
            throw th;
        }
        if (!((Boolean) objS).booleanValue()) {
            return null;
        }
        mutableRange.b = charArrayBuilder.g;
        String strF = HttpParserKt.f(charArrayBuilder, mutableRange);
        int iE = HttpParserKt.e(charArrayBuilder, mutableRange);
        TokenizerKt.b(charArrayBuilder, mutableRange);
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(mutableRange.a, mutableRange.b);
        mutableRange.a = mutableRange.b;
        this.L$0 = charArrayBuilder;
        this.L$1 = strF;
        this.L$2 = charSequenceSubSequence;
        this.I$0 = iE;
        this.label = 2;
        Object objC = HttpParserKt.c(byteReadChannel, charArrayBuilder, mutableRange, this);
        if (objC != coroutine_suspended) {
            CharArrayBuilder charArrayBuilder5 = charArrayBuilder;
            obj = objC;
            charArrayBuilder2 = charArrayBuilder5;
            charSequence = strF;
            charSequence2 = charSequenceSubSequence;
            httpHeadersMap = (HttpHeadersMap) obj;
            if (httpHeadersMap == null) {
                httpHeadersMap = new HttpHeadersMap(charArrayBuilder2);
            }
            charSequence.getClass();
            charSequence2.getClass();
            charArrayBuilder2.getClass();
            return new Response(httpHeadersMap, charArrayBuilder2);
        }
        return coroutine_suspended;
    }
}
