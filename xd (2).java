package io.adjoe.core.net;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xd extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(fe feVar, int i2, String str) {
        super(0);
        this.a = feVar;
        this.b = i2;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((sd) this.a.a.getValue()).getWritableDatabase().delete("RewardLevel", "package_name = ? AND level > " + this.b, new String[]{this.c});
        return Unit.a;
    }
}
