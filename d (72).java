package androidx.compose.foundation.text;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import defpackage.kd1;
import defpackage.l9a;
import defpackage.raa;
import defpackage.s62;
import defpackage.vc7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public l9a a;
    public Function1 b = new Function1<raa, Unit>() { // from class: androidx.compose.foundation.text.TextState$onTextLayout$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((raa) obj);
            return Unit.a;
        }

        public final void invoke(@NotNull raa raaVar) {
            raaVar.getClass();
        }
    };
    public raa c;
    public final ParcelableSnapshotMutableState d;

    public d(l9a l9aVar, long j) {
        this.a = l9aVar;
        int i2 = vc7.e;
        int i3 = kd1.j;
        this.d = e.f(Unit.a, s62.c);
    }
}
