package defpackage;

import androidx.compose.ui.text.a;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l9a {
    public final so a;
    public final xaa b;
    public final int c;
    public final boolean d;
    public final int e;
    public final xe2 f;
    public final tu3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f3549i;
    public LayoutDirection j;

    public l9a(so soVar, xaa xaaVar, int i2, boolean z, int i3, xe2 xe2Var, tu3 tu3Var) {
        EmptyList emptyList = EmptyList.INSTANCE;
        this.a = soVar;
        this.b = xaaVar;
        this.c = i2;
        this.d = z;
        this.e = i3;
        this.f = xe2Var;
        this.g = tu3Var;
        this.f3548h = emptyList;
        if (i2 > 0) {
            return;
        }
        j2b.h("Check failed.");
        throw null;
    }
}
