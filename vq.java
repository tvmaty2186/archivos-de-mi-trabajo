package defpackage;

import com.newleaf.app.android.victor.VictorApplication;
import java.io.File;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vq {
    public final VictorApplication a;
    public final gq b;
    public final ts c;
    public final zs d;
    public final File e;
    public final yb7 f;
    public final Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yg6 f4404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v46 f4405i;
    public final us j;
    public final kw4 k;
    public final cs5 l;

    public vq(VictorApplication victorApplication, gq gqVar, ts tsVar, zs zsVar, File file, yb7 yb7Var, Function0 function0, yg6 yg6Var, v46 v46Var, us usVar, kw4 kw4Var) {
        gqVar.getClass();
        v46Var.getClass();
        this.a = victorApplication;
        this.b = gqVar;
        this.c = tsVar;
        this.d = zsVar;
        this.e = file;
        this.f = yb7Var;
        this.g = function0;
        this.f4404h = yg6Var;
        this.f4405i = v46Var;
        this.j = usVar;
        this.k = kw4Var;
        WeakHashMap weakHashMap = cs5.f2568i;
        this.l = l8c.t(victorApplication);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vq) {
            vq vqVar = (vq) obj;
            return this.a == vqVar.a && Intrinsics.b(this.b, vqVar.b) && this.c.equals(vqVar.c) && this.d == vqVar.d && this.e.equals(vqVar.e) && this.f.equals(vqVar.f) && this.g.equals(vqVar.g) && this.f4404h == vqVar.f4404h && Intrinsics.b(this.f4405i, vqVar.f4405i) && this.j == vqVar.j && this.k == vqVar.k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode() + ((this.j.hashCode() + ((this.f4405i.hashCode() + ((this.f4404h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ApmContext(application=" + this.a + ", client=" + this.b + ", stabilityOptions=" + this.c + ", journal=" + this.d + ", directory=" + this.e + ", installConfig=" + this.f + ", page=" + this.g + ", memory=" + this.f4404h + ", mainThread=" + this.f4405i + ", ledger=" + this.j + ", incidentSink=" + this.k + ')';
    }
}
