package io.ktor.http.cio;

import defpackage.j2b;
import defpackage.m55;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.MutableRange;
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
@DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", i = {0}, l = {106}, m = "parseHeaders", n = {"builder"}, s = {"L$0"})
final class HttpParserKt$parseHeaders$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public HttpParserKt$parseHeaders$1(Continuation<? super HttpParserKt$parseHeaders$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        CharArrayBuilder charArrayBuilder;
        this.result = obj;
        int i2 = this.label | Integer.MIN_VALUE;
        this.label = i2;
        Set set = HttpParserKt.a;
        this.label = i2 - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(0);
            this.L$0 = charArrayBuilder2;
            this.label = 1;
            Object objC = HttpParserKt.c(null, charArrayBuilder2, new MutableRange(), this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objC;
            charArrayBuilder = charArrayBuilder2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = (CharArrayBuilder) this.L$0;
            kotlin.b.b(obj);
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) obj;
        return httpHeadersMap == null ? new HttpHeadersMap(charArrayBuilder) : httpHeadersMap;
    }
}
