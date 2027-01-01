package io.bidmachine.analytics.internal.p009h;

import io.bidmachine.analytics.internal.p002a.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f extends Lambda implements Function0 {
    final /* synthetic */ a a;
    final /* synthetic */ String b;
    final /* synthetic */ Throwable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, String str, Throwable th) {
        super(0);
        this.a = aVar;
        this.b = str;
        this.c = th;
    }

    public final void a() {
        e.a.a(this.a, this.b, "", this.c);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.a;
    }
}
