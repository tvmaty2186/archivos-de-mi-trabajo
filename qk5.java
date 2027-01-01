package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class qk5 extends c1 {
    public final a f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3976h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk5(fj5 fj5Var, a aVar) {
        super(fj5Var, null);
        fj5Var.getClass();
        this.f = aVar;
        this.g = aVar.a.size();
        this.f3976h = -1;
    }

    @Override // defpackage.c1
    public final b F(String str) {
        str.getClass();
        return (b) this.f.a.get(Integer.parseInt(str));
    }

    @Override // defpackage.c1
    public final String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return String.valueOf(i2);
    }

    @Override // defpackage.c1
    public final b T() {
        return this.f;
    }

    @Override // defpackage.jl1
    public final int t(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        int i2 = this.f3976h;
        if (i2 >= this.g - 1) {
            return -1;
        }
        int i3 = i2 + 1;
        this.f3976h = i3;
        return i3;
    }
}
