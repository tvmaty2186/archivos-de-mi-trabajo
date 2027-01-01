package io.adjoe.core.net;

import defpackage.ij6;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wd extends Lambda implements Function0 {
    public final /* synthetic */ fe a;
    public final /* synthetic */ Set b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(fe feVar, Set set) {
        super(0);
        this.a = feVar;
        this.b = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((sd) this.a.a.getValue()).getWritableDatabase().delete("AppList", ij6.i(')', CollectionsKt.U(this.b, ",", null, null, vd.a, 30), new StringBuilder("package_name IN (")), (String[]) this.b.toArray(new String[0]));
        return Unit.a;
    }
}
