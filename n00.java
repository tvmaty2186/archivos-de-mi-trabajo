package defpackage;

import coil.compose.e;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n00 implements rm9 {
    public final /* synthetic */ e a;

    public n00(e eVar) {
        this.a = eVar;
    }

    @Override // defpackage.rm9
    public final Object c(Continuation continuation) {
        return kotlinx.coroutines.flow.e.j(new m00(this.a.f471h, 0), continuation);
    }
}
