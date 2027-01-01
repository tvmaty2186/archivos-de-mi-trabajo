package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class kha {
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int e = Integer.MAX_VALUE;
    public int f = Integer.MAX_VALUE;
    public boolean g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3494h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImmutableList f3495i = ImmutableList.of();
    public ImmutableList j = ImmutableList.of();
    public ImmutableList k = ImmutableList.of();
    public int l = Integer.MAX_VALUE;
    public int m = Integer.MAX_VALUE;
    public ImmutableList n = ImmutableList.of();
    public jha o = jha.a;
    public ImmutableList p = ImmutableList.of();
    public boolean q = true;
    public int r = 0;
    public HashMap s = new HashMap();
    public HashSet t = new HashSet();

    public void a(int i2) {
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            if (((hha) it.next()).a.c == i2) {
                it.remove();
            }
        }
    }

    public final void b(nha nhaVar) {
        this.a = nhaVar.a;
        this.b = nhaVar.b;
        this.c = nhaVar.c;
        this.d = nhaVar.d;
        this.e = nhaVar.e;
        this.f = nhaVar.f;
        this.g = nhaVar.g;
        this.f3494h = nhaVar.f3721h;
        this.f3495i = nhaVar.f3722i;
        this.j = nhaVar.j;
        this.k = nhaVar.k;
        this.l = nhaVar.l;
        this.m = nhaVar.m;
        this.n = nhaVar.n;
        this.o = nhaVar.o;
        this.p = nhaVar.p;
        this.q = nhaVar.q;
        this.r = nhaVar.r;
        this.t = new HashSet(nhaVar.t);
        this.s = new HashMap(nhaVar.s);
    }

    public kha c(String... strArr) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (String str : strArr) {
            str.getClass();
            ev4VarBuilder.d(jya.P(str));
        }
        this.p = ev4VarBuilder.b();
        this.q = false;
        return this;
    }
}
