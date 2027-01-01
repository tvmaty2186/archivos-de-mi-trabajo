package androidx.compose.foundation;

import defpackage.ax2;
import defpackage.kr6;
import defpackage.zr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements ax2 {
    public final /* synthetic */ zr6 a;
    public final /* synthetic */ kr6 b;

    public c(zr6 zr6Var, kr6 kr6Var) {
        this.a = zr6Var;
        this.b = kr6Var;
    }

    @Override // defpackage.ax2
    public final void dispose() {
        HoverableKt$hoverable$2.access$invoke$tryEmitExit(this.a, this.b);
    }
}
