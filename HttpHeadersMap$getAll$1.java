package io.ktor.http.cio;

import defpackage.nb9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnb9;", "", "", "<anonymous>", "(Lnb9;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.http.cio.HttpHeadersMap$getAll$1", f = "HttpHeadersMap.kt", i = {0, 0}, l = {90}, m = "invokeSuspend", n = {"$this$sequence", "headerIndex"}, s = {"L$0", "I$0"})
final class HttpHeadersMap$getAll$1 extends RestrictedSuspendLambda implements Function2<nb9, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $name;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HttpHeadersMap this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpHeadersMap$getAll$1(HttpHeadersMap httpHeadersMap, String str, Continuation<? super HttpHeadersMap$getAll$1> continuation) {
        super(2, continuation);
        this.this$0 = httpHeadersMap;
        this.$name = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HttpHeadersMap$getAll$1 httpHeadersMap$getAll$1 = new HttpHeadersMap$getAll$1(this.this$0, this.$name, continuation);
        httpHeadersMap$getAll$1.L$0 = obj;
        return httpHeadersMap$getAll$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(nb9 nb9Var, Continuation<? super Unit> continuation) {
        return ((HttpHeadersMap$getAll$1) create(nb9Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007c A[LOOP:0: B:13:0x0044->B:23:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006a -> B:20:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = -1
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L16
            int r1 = r7.I$0
            java.lang.Object r4 = r7.L$0
            nb9 r4 = (defpackage.nb9) r4
            kotlin.b.b(r8)
            goto L6d
        L16:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            r7 = 0
            return r7
        L1d:
            kotlin.b.b(r8)
            java.lang.Object r8 = r7.L$0
            nb9 r8 = (defpackage.nb9) r8
            io.ktor.http.cio.HttpHeadersMap r1 = r7.this$0
            int r1 = r1.b
            if (r1 != 0) goto L2d
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L2d:
            java.lang.String r1 = r7.$name
            io.ktor.http.cio.internals.AsciiCharTree r4 = io.ktor.http.cio.internals.CharsKt.a
            r4 = 0
            int r5 = r1.length()
            int r1 = io.ktor.http.cio.internals.CharsKt.a(r1, r4, r5)
            int r1 = java.lang.Math.abs(r1)
            io.ktor.http.cio.HttpHeadersMap r4 = r7.this$0
            int r4 = r4.c
            int r1 = r1 % r4
            r4 = r8
        L44:
            io.ktor.http.cio.HttpHeadersMap r8 = r7.this$0
            io.ktor.http.cio.HeadersData r8 = r8.d
            int r5 = r1 * 6
            int r8 = r8.a(r5)
            if (r8 == r2) goto L82
            io.ktor.http.cio.HttpHeadersMap r8 = r7.this$0
            java.lang.String r6 = r7.$name
            boolean r8 = r8.b(r6, r5)
            io.ktor.http.cio.HttpHeadersMap r6 = r7.this$0
            if (r8 == 0) goto L7c
            java.lang.CharSequence r8 = r6.f(r5)
            r7.L$0 = r4
            r7.I$0 = r1
            r7.label = r3
            java.lang.Object r8 = r4.b(r8, r7)
            if (r8 != r0) goto L6d
            return r0
        L6d:
            io.ktor.http.cio.HttpHeadersMap r8 = r7.this$0
            io.ktor.http.cio.HeadersData r8 = r8.d
            int r1 = r1 * 6
            int r1 = r1 + 5
            int r1 = r8.a(r1)
            if (r1 == r2) goto L82
            goto L44
        L7c:
            int r1 = r1 + 1
            int r8 = r6.c
            int r1 = r1 % r8
            goto L44
        L82:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpHeadersMap$getAll$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
