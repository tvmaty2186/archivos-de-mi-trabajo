package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class s92 implements ve6 {
    public final xl0 a;
    public final j8c b;
    public nl4 c;
    public final long d;
    public final long e;
    public final long f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4102i;

    public s92(Context context, a82 a82Var) {
        ad7 ad7Var = new ad7(4);
        j8c j8cVar = new j8c();
        j8cVar.a = context.getApplicationContext();
        j8cVar.b = ad7Var;
        this.b = j8cVar;
        nl4 nl4Var = new nl4(7);
        this.c = nl4Var;
        xl0 xl0Var = new xl0(a82Var, nl4Var);
        this.a = xl0Var;
        if (j8cVar != ((j8c) xl0Var.e)) {
            xl0Var.e = j8cVar;
            ((HashMap) xl0Var.c).clear();
            ((HashMap) xl0Var.d).clear();
        }
        this.d = C.TIME_UNSET;
        this.e = C.TIME_UNSET;
        this.f = C.TIME_UNSET;
        this.g = -3.4028235E38f;
        this.f4101h = -3.4028235E38f;
        this.f4102i = true;
    }

    public static ve6 e(Class cls, z12 z12Var) {
        try {
            return (ve6) cls.getConstructor(z12.class).newInstance(z12Var);
        } catch (Exception e) {
            gha.q(e);
            return null;
        }
    }

    @Override // defpackage.ve6
    public final void a(boolean z) {
        this.f4102i = z;
        xl0 xl0Var = this.a;
        xl0Var.a = z;
        a82 a82Var = (a82) xl0Var.b;
        synchronized (a82Var) {
            a82Var.b = z;
        }
        Iterator it = ((HashMap) xl0Var.d).values().iterator();
        while (it.hasNext()) {
            ((ve6) it.next()).a(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ve6
    public final af0 b(ud6 ud6Var) {
        ud6 ud6Var2;
        List list;
        Uri uri;
        String str;
        String str2;
        long j;
        ImmutableList immutableList;
        ud6Var.b.getClass();
        String scheme = ud6Var.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean zEquals = Objects.equals(ud6Var.b.b, "application/x-image-uri");
        nd6 nd6Var = ud6Var.b;
        if (zEquals) {
            long j2 = nd6Var.f;
            int i2 = jya.a;
            throw null;
        }
        int iH = jya.H(nd6Var.a, nd6Var.b);
        int i3 = 1;
        if (ud6Var.b.f != C.TIME_UNSET) {
            a82 a82Var = (a82) this.a.b;
            synchronized (a82Var) {
                a82Var.d = 1;
            }
        }
        try {
            xl0 xl0Var = this.a;
            HashMap map = (HashMap) xl0Var.d;
            ve6 ve6Var = (ve6) map.get(Integer.valueOf(iH));
            if (ve6Var == null) {
                ve6Var = (ve6) xl0Var.a(iH).get();
                ve6Var.c((nl4) xl0Var.f);
                ve6Var.a(xl0Var.a);
                ve6Var.d();
                map.put(Integer.valueOf(iH), ve6Var);
            }
            kd6 kd6VarA = ud6Var.c.a();
            ld6 ld6Var = ud6Var.c;
            if (ld6Var.a == C.TIME_UNSET) {
                kd6VarA.a = this.d;
            }
            if (ld6Var.d == -3.4028235E38f) {
                kd6VarA.d = this.g;
            }
            if (ld6Var.e == -3.4028235E38f) {
                kd6VarA.e = this.f4101h;
            }
            if (ld6Var.b == C.TIME_UNSET) {
                kd6VarA.b = this.e;
            }
            if (ld6Var.c == C.TIME_UNSET) {
                kd6VarA.c = this.f;
            }
            ld6 ld6Var2 = new ld6(kd6VarA);
            if (ld6Var2.equals(ud6Var.c)) {
                i3 = 1;
                ud6Var2 = ud6Var;
            } else {
                new ds8();
                List list2 = Collections.EMPTY_LIST;
                ImmutableList immutableListOf = ImmutableList.of();
                pd6 pd6Var = pd6.a;
                id6 id6Var = ud6Var.e;
                sp3 sp3Var = new sp3(false);
                sp3Var.b = id6Var.a;
                String str3 = ud6Var.a;
                ce6 ce6Var = ud6Var.d;
                ud6Var.c.a();
                pd6 pd6Var2 = ud6Var.f;
                nd6 nd6Var2 = ud6Var.b;
                if (nd6Var2 != null) {
                    String str4 = nd6Var2.d;
                    String str5 = nd6Var2.b;
                    Uri uri2 = nd6Var2.a;
                    List list3 = nd6Var2.c;
                    ImmutableList immutableList2 = nd6Var2.e;
                    new ds8();
                    str2 = str4;
                    j = nd6Var2.f;
                    uri = uri2;
                    list = list3;
                    immutableList = immutableList2;
                    str = str5;
                } else {
                    list = list2;
                    uri = null;
                    str = null;
                    str2 = null;
                    j = -9223372036854775807L;
                    immutableList = immutableListOf;
                }
                kd6 kd6VarA2 = ld6Var2.a();
                nd6 nd6Var3 = uri != null ? new nd6(uri, str, null, list, str2, immutableList, j) : null;
                if (str3 == null) {
                    str3 = "";
                }
                String str6 = str3;
                id6 id6Var2 = new id6(sp3Var);
                ld6 ld6Var3 = new ld6(kd6VarA2);
                if (ce6Var == null) {
                    ce6Var = ce6.B;
                }
                ud6Var2 = new ud6(str6, id6Var2, nd6Var3, ld6Var3, ce6Var, pd6Var2);
            }
            af0 af0VarB = ve6Var.b(ud6Var2);
            ImmutableList immutableList3 = ud6Var2.b.e;
            if (!immutableList3.isEmpty()) {
                af0[] af0VarArr = new af0[immutableList3.size() + 1];
                af0VarArr[0] = af0VarB;
                if (immutableList3.size() > 0) {
                    if (!this.f4102i) {
                        this.b.getClass();
                        rd6 rd6Var = (rd6) immutableList3.get(0);
                        int i4 = i3;
                        new ArrayList(i4);
                        new HashSet(i4);
                        new CopyOnWriteArrayList();
                        new CopyOnWriteArrayList();
                        ImmutableMap.of();
                        ImmutableList.of();
                        List list4 = Collections.EMPTY_LIST;
                        ImmutableList.of();
                        pd6 pd6Var3 = pd6.a;
                        Uri uri3 = Uri.EMPTY;
                        rd6Var.getClass();
                        throw null;
                    }
                    mx3 mx3Var = new mx3();
                    ((rd6) immutableList3.get(0)).getClass();
                    ArrayList arrayList = rk6.a;
                    mx3Var.m = null;
                    ((rd6) immutableList3.get(0)).getClass();
                    mx3Var.d = null;
                    ((rd6) immutableList3.get(0)).getClass();
                    mx3Var.e = 0;
                    ((rd6) immutableList3.get(0)).getClass();
                    mx3Var.f = 0;
                    ((rd6) immutableList3.get(0)).getClass();
                    mx3Var.b = null;
                    ((rd6) immutableList3.get(0)).getClass();
                    mx3Var.a = null;
                    b bVar = new b(mx3Var);
                    if (this.c.c(bVar)) {
                        mx3 mx3VarA = bVar.a();
                        mx3VarA.m = rk6.p("application/x-media3-cues");
                        mx3VarA.j = bVar.n;
                        mx3VarA.I = this.c.l(bVar);
                        new b(mx3VarA);
                    }
                    ((rd6) immutableList3.get(0)).getClass();
                    throw null;
                }
                af0VarB = new vi6(af0VarArr);
            }
            id6 id6Var3 = ud6Var2.e;
            if (id6Var3.a != Long.MIN_VALUE) {
                ma1 ma1Var = new ma1(af0VarB);
                bxb.m(!ma1Var.d);
                long j3 = id6Var3.a;
                bxb.m(!ma1Var.d);
                ma1Var.b = j3;
                bxb.m(!ma1Var.d);
                ma1Var.c = true;
                bxb.m(!ma1Var.d);
                bxb.m(!ma1Var.d);
                ma1Var.d = true;
                af0VarB = new pa1(ma1Var);
            }
            ud6Var2.b.getClass();
            ud6Var2.b.getClass();
            return af0VarB;
        } catch (ClassNotFoundException e) {
            gha.q(e);
            return null;
        }
    }

    @Override // defpackage.ve6
    public final void c(nl4 nl4Var) {
        this.c = nl4Var;
        xl0 xl0Var = this.a;
        xl0Var.f = nl4Var;
        a82 a82Var = (a82) xl0Var.b;
        synchronized (a82Var) {
            a82Var.c = nl4Var;
        }
        Iterator it = ((HashMap) xl0Var.d).values().iterator();
        while (it.hasNext()) {
            ((ve6) it.next()).c(nl4Var);
        }
    }

    @Override // defpackage.ve6
    public final void d() {
        xl0 xl0Var = this.a;
        xl0Var.getClass();
        synchronized (((a82) xl0Var.b)) {
        }
    }
}
