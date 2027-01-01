package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class rk5 extends pk5 {
    public final c j;
    public final List k;
    public final int l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk5(fj5 fj5Var, c cVar) {
        super(fj5Var, cVar, (String) null, 12);
        fj5Var.getClass();
        this.j = cVar;
        List listQ0 = CollectionsKt.q0(cVar.a.keySet());
        this.k = listQ0;
        this.l = listQ0.size() * 2;
        this.m = -1;
    }

    @Override // defpackage.pk5, defpackage.c1
    public final b F(String str) {
        str.getClass();
        return this.m % 2 == 0 ? rj5.c(str) : (b) kotlin.collections.b.e(str, this.j);
    }

    @Override // defpackage.pk5, defpackage.c1
    public final String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return (String) this.k.get(i2 / 2);
    }

    @Override // defpackage.pk5, defpackage.c1
    public final b T() {
        return this.j;
    }

    @Override // defpackage.pk5
    /* JADX INFO: renamed from: Y */
    public final c T() {
        return this.j;
    }

    @Override // defpackage.pk5, defpackage.c1, defpackage.jl1
    public final void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // defpackage.pk5, defpackage.jl1
    public final int t(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        int i2 = this.m;
        if (i2 >= this.l - 1) {
            return -1;
        }
        int i3 = i2 + 1;
        this.m = i3;
        return i3;
    }
}
