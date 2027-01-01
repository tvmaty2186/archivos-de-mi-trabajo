package io.adjoe.johttp;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "B", "", "Lio/adjoe/johttp/Request$PostBuilder;", "invoke", "io/adjoe/johttp/Request$Companion$postJson$2"}, k = 3, mv = {1, 9, 0}, xi = 176)
public final class Request$Companion$postJson$$inlined$postJson$1 extends Lambda implements Function1<Request.PostBuilder, Unit> {
    final /* synthetic */ Function1 $block;
    final /* synthetic */ Object $body;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Request$Companion$postJson$$inlined$postJson$1(Function1 function1, Object obj) {
        super(1);
        this.$block = function1;
        this.$body = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Request.PostBuilder) obj);
        return Unit.a;
    }

    /* JADX INFO: renamed from: io.adjoe.johttp.Request$Companion$postJson$$inlined$postJson$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "B", "", "Lio/adjoe/johttp/Request$BodyBuilder;", "invoke", "io/adjoe/johttp/Request$Companion$postJson$2$1"}, k = 3, mv = {1, 9, 0}, xi = 176)
    public static final class AnonymousClass1 extends Lambda implements Function1<Request.BodyBuilder, Unit> {
        final /* synthetic */ Object $body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Object obj) {
            super(1);
            this.$body = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Request.BodyBuilder) obj);
            return Unit.a;
        }

        public final void invoke(Request.BodyBuilder bodyBuilder) {
            bodyBuilder.getClass();
            Intrinsics.g();
            throw null;
        }
    }

    public final void invoke(Request.PostBuilder postBuilder) {
        postBuilder.getClass();
        Intrinsics.g();
        throw null;
    }
}
