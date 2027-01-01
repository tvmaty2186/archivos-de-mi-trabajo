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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnb9;", "", "", "<anonymous>", "(Lnb9;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.http.cio.HeadersData$headersStarts$1", f = "HttpHeadersMap.kt", i = {0, 0, 0, 0}, l = {264}, m = "invokeSuspend", n = {"$this$sequence", "arr", "joinedIndex", "localIndex"}, s = {"L$0", "L$2", "I$0", "I$1"})
final class HeadersData$headersStarts$1 extends RestrictedSuspendLambda implements Function2<nb9, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ HeadersData this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadersData$headersStarts$1(HeadersData headersData, Continuation<? super HeadersData$headersStarts$1> continuation) {
        super(2, continuation);
        this.this$0 = headersData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HeadersData$headersStarts$1 headersData$headersStarts$1 = new HeadersData$headersStarts$1(this.this$0, continuation);
        headersData$headersStarts$1.L$0 = obj;
        return headersData$headersStarts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(nb9 nb9Var, Continuation<? super Unit> continuation) {
        return ((HeadersData$headersStarts$1) create(nb9Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003d -> B:12:0x0047). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0051 -> B:21:0x0074). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006a -> B:20:0x006f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 != r3) goto L20
            int r1 = r9.I$1
            int r4 = r9.I$0
            java.lang.Object r5 = r9.L$2
            int[] r5 = (int[]) r5
            java.lang.Object r6 = r9.L$1
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r9.L$0
            nb9 r7 = (defpackage.nb9) r7
            kotlin.b.b(r10)
            goto L6f
        L20:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            r9 = 0
            return r9
        L27:
            kotlin.b.b(r10)
            java.lang.Object r10 = r9.L$0
            nb9 r10 = (defpackage.nb9) r10
            io.ktor.http.cio.HeadersData r1 = r9.this$0
            java.util.ArrayList r1 = r1.a
            java.util.Iterator r1 = r1.iterator()
            r4 = r2
        L37:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L7c
            java.lang.Object r5 = r1.next()
            int[] r5 = (int[]) r5
            r6 = r5
            r5 = r4
            r4 = r1
            r1 = r2
        L47:
            int r7 = r6.length
            if (r1 >= r7) goto L79
            io.ktor.http.cio.HeadersData r7 = r9.this$0
            int r7 = r7.a(r5)
            r8 = -1
            if (r7 == r8) goto L74
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            r9.L$0 = r10
            r9.L$1 = r4
            r9.L$2 = r6
            r9.I$0 = r5
            r9.I$1 = r1
            r9.label = r3
            java.lang.Object r7 = r10.b(r7, r9)
            if (r7 != r0) goto L6a
            return r0
        L6a:
            r7 = r6
            r6 = r4
            r4 = r5
            r5 = r7
            r7 = r10
        L6f:
            r10 = r5
            r5 = r4
            r4 = r6
            r6 = r10
            r10 = r7
        L74:
            int r1 = r1 + 6
            int r5 = r5 + 6
            goto L47
        L79:
            r1 = r4
            r4 = r5
            goto L37
        L7c:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HeadersData$headersStarts$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
