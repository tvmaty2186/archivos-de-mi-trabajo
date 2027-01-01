package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class lha {
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3561h;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3562i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public ImmutableList l = ImmutableList.of();
    public int m = 0;
    public ImmutableList n = ImmutableList.of();
    public int o = 0;
    public int p = Integer.MAX_VALUE;
    public int q = Integer.MAX_VALUE;
    public ImmutableList r = ImmutableList.of();
    public ImmutableList s = ImmutableList.of();
    public int t = 0;
    public int u = 0;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;
    public HashMap y = new HashMap();
    public HashSet z = new HashSet();

    public void a(int i2) {
        Iterator it = this.y.values().iterator();
        while (it.hasNext()) {
            if (((iha) it.next()).a.c == i2) {
                it.remove();
            }
        }
    }

    public final void b(mha mhaVar) {
        this.a = mhaVar.a;
        this.b = mhaVar.b;
        this.c = mhaVar.c;
        this.d = mhaVar.d;
        this.e = mhaVar.e;
        this.f = mhaVar.f;
        this.g = mhaVar.g;
        this.f3561h = mhaVar.f3639h;
        this.f3562i = mhaVar.f3640i;
        this.j = mhaVar.j;
        this.k = mhaVar.k;
        this.l = mhaVar.l;
        this.m = mhaVar.m;
        this.n = mhaVar.n;
        this.o = mhaVar.o;
        this.p = mhaVar.p;
        this.q = mhaVar.q;
        this.r = mhaVar.r;
        this.s = mhaVar.s;
        this.t = mhaVar.t;
        this.u = mhaVar.u;
        this.v = mhaVar.v;
        this.w = mhaVar.w;
        this.x = mhaVar.x;
        this.z = new HashSet(mhaVar.z);
        this.y = new HashMap(mhaVar.y);
    }

    public lha c(int i2, int i3) {
        this.f3562i = i2;
        this.j = i3;
        this.k = true;
        return this;
    }
}
