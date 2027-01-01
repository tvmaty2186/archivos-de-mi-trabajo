package defpackage;

import androidx.compose.runtime.snapshots.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vo9 {
    public final /* synthetic */ Function2 a;

    public /* synthetic */ vo9(Function2 function2) {
        this.a = function2;
    }

    public final void a() {
        Function2 function2 = this.a;
        synchronized (c.c) {
            c.f122h = CollectionsKt.Y(c.f122h, function2);
            Unit unit = Unit.a;
        }
    }
}
