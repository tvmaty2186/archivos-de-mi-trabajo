package defpackage;

import io.bidmachine.DataRestrictionsImpl;
import io.bidmachine.internal.i;
import io.bidmachine.internal.j;
import io.bidmachine.internal.k;
import io.bidmachine.internal.y;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b7c {
    public final String a;
    public final y b;
    public final n c;
    public final i d;
    public final List e;
    public final k f;
    public final DataRestrictionsImpl g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f322h;

    public b7c(String str, y yVar, n nVar, i iVar, List list, k kVar, DataRestrictionsImpl dataRestrictionsImpl, j jVar) {
        nVar.getClass();
        this.a = str;
        this.b = yVar;
        this.c = nVar;
        this.d = iVar;
        this.e = list;
        this.f = kVar;
        this.g = dataRestrictionsImpl;
        this.f322h = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b7c) {
            b7c b7cVar = (b7c) obj;
            return this.a.equals(b7cVar.a) && this.b == b7cVar.b && Intrinsics.b(this.c, b7cVar.c) && this.d.equals(b7cVar.d) && this.e.equals(b7cVar.e) && this.f.equals(b7cVar.f) && this.g == b7cVar.g && this.f322h == b7cVar.f322h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f322h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + dv9.a((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e)) * 31)) * 31);
    }
}
