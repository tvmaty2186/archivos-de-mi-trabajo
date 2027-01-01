package androidx.constraintlayout.core.widgets.analyzer;

import defpackage.bf2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class a implements bf2 {
    public final h d;
    public int f;
    public int g;
    public h a = null;
    public boolean b = false;
    public boolean c = false;
    public DependencyNode$Type e = DependencyNode$Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f174h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f175i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public a(h hVar) {
        this.d = hVar;
    }

    @Override // defpackage.bf2
    public final void a(bf2 bf2Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (!((a) obj).j) {
                return;
            }
        }
        this.c = true;
        h hVar = this.a;
        if (hVar != null) {
            hVar.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        int size2 = arrayList.size();
        a aVar = null;
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            a aVar2 = (a) obj2;
            if (!(aVar2 instanceof b)) {
                i2++;
                aVar = aVar2;
            }
        }
        if (aVar != null && i2 == 1 && aVar.j) {
            b bVar = this.f175i;
            if (bVar != null) {
                if (!bVar.j) {
                    return;
                } else {
                    this.f = this.f174h * bVar.g;
                }
            }
            d(aVar.g + this.f);
        }
        h hVar2 = this.a;
        if (hVar2 != null) {
            hVar2.a(this);
        }
    }

    public final void b(h hVar) {
        this.k.add(hVar);
        if (this.j) {
            hVar.a(hVar);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i2) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i2;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            bf2 bf2Var = (bf2) obj;
            bf2Var.a(bf2Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.k0);
        sb.append(":");
        sb.append(this.e);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
