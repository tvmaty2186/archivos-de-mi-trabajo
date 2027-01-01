package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z0b extends b1b implements Iterable, bl5 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f4679i;
    public final List j;

    public z0b(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.f4678h = f7;
        this.f4679i = list;
        this.j = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof z0b)) {
            z0b z0bVar = (z0b) obj;
            return Intrinsics.b(this.a, z0bVar.a) && this.b == z0bVar.b && this.c == z0bVar.c && this.d == z0bVar.d && this.e == z0bVar.e && this.f == z0bVar.f && this.g == z0bVar.g && this.f4678h == z0bVar.f4678h && Intrinsics.b(this.f4679i, z0bVar.f4679i) && Intrinsics.b(this.j, z0bVar.j);
        }
        return false;
    }

    public final int hashCode() {
        return this.j.hashCode() + dv9.a(js1.a(this.f4678h, js1.a(this.g, js1.a(this.f, js1.a(this.e, js1.a(this.d, js1.a(this.c, js1.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f4679i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new l1(this);
    }
}
