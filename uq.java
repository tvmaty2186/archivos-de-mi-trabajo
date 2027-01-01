package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class uq {
    public final String a;
    public final String b;
    public final Function0 c;
    public final Function0 d;
    public final Function0 e;
    public final boolean f;
    public final tp g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u44 f4310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f4311i;
    public final Function0 j;

    public uq(String str, String str2, Function0 function0, Function0 function1, Function0 function2, boolean z, tp tpVar, u44 u44Var, Function0 function3, Function0 function4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = function0;
        this.d = function1;
        this.e = function2;
        this.f = z;
        this.g = tpVar;
        this.f4310h = u44Var;
        this.f4311i = function3;
        this.j = function4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq)) {
            return false;
        }
        uq uqVar = (uq) obj;
        return Intrinsics.b(this.a, uqVar.a) && Intrinsics.b(this.b, uqVar.b) && this.c.equals(uqVar.c) && this.d.equals(uqVar.d) && this.e.equals(uqVar.e) && this.f == uqVar.f && this.g.equals(uqVar.g) && this.f4310h.equals(uqVar.f4310h) && this.f4311i.equals(uqVar.f4311i) && this.j.equals(uqVar.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + ((this.f4311i.hashCode() + ((this.f4310h.hashCode() + ((this.g.hashCode() + qub.a((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31, 31, this.f)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ApmConnectionConfig(appId=" + this.a + ", baseUrl=" + this.b + ", credentials=" + this.c + ", clientMetadata=" + this.d + ", eventMetadata=" + this.e + ", debugJson=" + this.f + ", acknowledgementPolicy=" + this.g + ", onRequestResult=" + this.f4310h + ", pageProvider=" + this.f4311i + ", sessionMetadata=" + this.j + ')';
    }
}
