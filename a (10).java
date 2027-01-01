package coil.disk;

import defpackage.abc;
import defpackage.aw2;
import defpackage.bw2;
import defpackage.e94;
import defpackage.fm3;
import defpackage.gha;
import defpackage.h20;
import defpackage.hn8;
import defpackage.ho3;
import defpackage.i;
import defpackage.ij6;
import defpackage.in8;
import defpackage.j2b;
import defpackage.jk3;
import defpackage.ki1;
import defpackage.nd3;
import defpackage.ns1;
import defpackage.rv;
import defpackage.sa2;
import defpackage.ul7;
import defpackage.uq1;
import defpackage.zg0;
import defpackage.zv2;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Closeable, Flushable {
    public static final Regex q = new Regex("[a-z0-9_-]{1,120}");
    public final ul7 a;
    public final long b;
    public final ul7 c;
    public final ul7 d;
    public final ul7 e;
    public final LinkedHashMap f;
    public final uq1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f474i;
    public hn8 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public final bw2 p;

    public a(long j, ns1 ns1Var, fm3 fm3Var, ul7 ul7Var) {
        this.a = ul7Var;
        this.b = j;
        if (j <= 0) {
            zg0.p("maxSize <= 0");
            throw null;
        }
        this.c = ul7Var.e("journal");
        this.d = ul7Var.e("journal.tmp");
        this.e = ul7Var.e("journal.bkp");
        this.f = new LinkedHashMap(0, 0.75f, true);
        this.g = abc.b(f.plus(rv.b(), ns1Var.h0(1)));
        this.p = new bw2(fm3Var);
    }

    public static void U(String str) {
        if (q.matches(str)) {
            return;
        }
        gha.i(ij6.h('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0119 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:15:0x0030, B:23:0x003e, B:26:0x0058, B:30:0x0071, B:32:0x0081, B:34:0x0088, B:27:0x005c, B:29:0x006a, B:38:0x00a8, B:40:0x00af, B:43:0x00b4, B:45:0x00c5, B:48:0x00ca, B:53:0x0105, B:55:0x0110, B:59:0x0119, B:49:0x00e2, B:51:0x00f7, B:52:0x0102, B:37:0x0098, B:62:0x011e, B:63:0x0125), top: B:66:0x0001 }] */
    public static final void a(a aVar, h20 h20Var, boolean z) {
        synchronized (aVar) {
            zv2 zv2Var = (zv2) h20Var.b;
            if (!Intrinsics.b(zv2Var.g, h20Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (z && !zv2Var.f) {
                int i2 = 0;
                while (true) {
                    if (i2 >= 2) {
                        for (int i3 = 0; i3 < 2; i3++) {
                            ul7 ul7Var = (ul7) zv2Var.d.get(i3);
                            ul7 ul7Var2 = (ul7) zv2Var.c.get(i3);
                            boolean zF = aVar.p.f(ul7Var);
                            bw2 bw2Var = aVar.p;
                            if (zF) {
                                bw2Var.b(ul7Var, ul7Var2);
                            } else {
                                ul7 ul7Var3 = (ul7) zv2Var.c.get(i3);
                                if (!bw2Var.f(ul7Var3)) {
                                    i.a(bw2Var.k(ul7Var3));
                                }
                            }
                            long j = zv2Var.b[i3];
                            Long l = (Long) aVar.p.h(ul7Var2).e;
                            long jLongValue = l != null ? l.longValue() : 0L;
                            zv2Var.b[i3] = jLongValue;
                            aVar.f473h = (aVar.f473h - j) + jLongValue;
                        }
                        break;
                    }
                    if (((boolean[]) h20Var.c)[i2] && !aVar.p.f((ul7) zv2Var.d.get(i2))) {
                        h20Var.c(false);
                        return;
                    }
                    i2++;
                }
            } else {
                for (int i4 = 0; i4 < 2; i4++) {
                    aVar.p.e((ul7) zv2Var.d.get(i4));
                }
            }
            zv2Var.g = null;
            if (zv2Var.f) {
                aVar.r(zv2Var);
                return;
            }
            aVar.f474i++;
            hn8 hn8Var = aVar.j;
            hn8Var.getClass();
            if (z || zv2Var.e) {
                zv2Var.e = true;
                hn8Var.writeUtf8("CLEAN");
                hn8Var.writeByte(32);
                hn8Var.writeUtf8(zv2Var.a);
                for (long j2 : zv2Var.b) {
                    hn8Var.writeByte(32);
                    hn8Var.writeDecimalLong(j2);
                }
                hn8Var.writeByte(10);
            } else {
                aVar.f.remove(zv2Var.a);
                hn8Var.writeUtf8("REMOVE");
                hn8Var.writeByte(32);
                hn8Var.writeUtf8(zv2Var.a);
                hn8Var.writeByte(10);
            }
            hn8Var.flush();
            if (aVar.f473h > aVar.b) {
                aVar.h();
            } else if (aVar.f474i >= 2000) {
                aVar.h();
            }
        }
    }

    public final synchronized void Y() {
        Unit unit;
        try {
            hn8 hn8Var = this.j;
            if (hn8Var != null) {
                hn8Var.close();
            }
            hn8 hn8VarC = sa2.c(this.p.k(this.d));
            Throwable th = null;
            try {
                hn8VarC.writeUtf8("libcore.io.DiskLruCache");
                hn8VarC.writeByte(10);
                hn8VarC.writeUtf8("1");
                hn8VarC.writeByte(10);
                hn8VarC.writeDecimalLong(1L);
                hn8VarC.writeByte(10);
                hn8VarC.writeDecimalLong(2L);
                hn8VarC.writeByte(10);
                hn8VarC.writeByte(10);
                for (zv2 zv2Var : this.f.values()) {
                    if (zv2Var.g != null) {
                        hn8VarC.writeUtf8("DIRTY");
                        hn8VarC.writeByte(32);
                        hn8VarC.writeUtf8(zv2Var.a);
                        hn8VarC.writeByte(10);
                    } else {
                        hn8VarC.writeUtf8("CLEAN");
                        hn8VarC.writeByte(32);
                        hn8VarC.writeUtf8(zv2Var.a);
                        for (long j : zv2Var.b) {
                            hn8VarC.writeByte(32);
                            hn8VarC.writeDecimalLong(j);
                        }
                        hn8VarC.writeByte(10);
                    }
                }
                unit = Unit.a;
            } catch (Throwable th2) {
                unit = null;
                th = th2;
            }
            try {
                hn8VarC.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    nd3.a(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
            unit.getClass();
            boolean zF = this.p.f(this.c);
            bw2 bw2Var = this.p;
            if (zF) {
                bw2Var.b(this.c, this.e);
                this.p.b(this.d, this.c);
                this.p.e(this.e);
            } else {
                bw2Var.b(this.d, this.c);
            }
            this.j = k();
            this.f474i = 0;
            this.k = false;
            this.o = false;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final synchronized h20 b(String str) {
        if (this.m) {
            throw new IllegalStateException("cache is closed");
        }
        U(str);
        d();
        zv2 zv2Var = (zv2) this.f.get(str);
        if ((zv2Var != null ? zv2Var.g : null) != null) {
            return null;
        }
        if (zv2Var != null && zv2Var.f4774h != 0) {
            return null;
        }
        if (!this.n && !this.o) {
            hn8 hn8Var = this.j;
            hn8Var.getClass();
            hn8Var.writeUtf8("DIRTY");
            hn8Var.writeByte(32);
            hn8Var.writeUtf8(str);
            hn8Var.writeByte(10);
            hn8Var.flush();
            if (this.k) {
                return null;
            }
            if (zv2Var == null) {
                zv2Var = new zv2(this, str);
                this.f.put(str, zv2Var);
            }
            h20 h20Var = new h20(this, zv2Var);
            zv2Var.g = h20Var;
            return h20Var;
        }
        h();
        return null;
    }

    public final synchronized aw2 c(String str) {
        aw2 aw2VarA;
        if (this.m) {
            throw new IllegalStateException("cache is closed");
        }
        U(str);
        d();
        zv2 zv2Var = (zv2) this.f.get(str);
        if (zv2Var != null && (aw2VarA = zv2Var.a()) != null) {
            boolean z = true;
            this.f474i++;
            hn8 hn8Var = this.j;
            hn8Var.getClass();
            hn8Var.writeUtf8("READ");
            hn8Var.writeByte(32);
            hn8Var.writeUtf8(str);
            hn8Var.writeByte(10);
            if (this.f474i < 2000) {
                z = false;
            }
            if (z) {
                h();
            }
            return aw2VarA;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.l && !this.m) {
                Object[] array = this.f.values().toArray(new zv2[0]);
                array.getClass();
                for (zv2 zv2Var : (zv2[]) array) {
                    h20 h20Var = zv2Var.g;
                    if (h20Var != null) {
                        zv2 zv2Var2 = (zv2) h20Var.b;
                        if (Intrinsics.b(zv2Var2.g, h20Var)) {
                            zv2Var2.f = true;
                        }
                    }
                }
                s();
                abc.m(this.g, null);
                hn8 hn8Var = this.j;
                hn8Var.getClass();
                hn8Var.close();
                this.j = null;
                this.m = true;
                return;
            }
            this.m = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        try {
            if (this.l) {
                return;
            }
            this.p.e(this.d);
            if (this.p.f(this.e)) {
                boolean zF = this.p.f(this.c);
                bw2 bw2Var = this.p;
                ul7 ul7Var = this.e;
                if (zF) {
                    bw2Var.e(ul7Var);
                } else {
                    bw2Var.b(ul7Var, this.c);
                }
            }
            if (this.p.f(this.c)) {
                try {
                    n();
                    m();
                    this.l = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        e94.q(this.p, this.a);
                        this.m = false;
                        Y();
                        this.l = true;
                    } catch (Throwable th) {
                        this.m = false;
                        throw th;
                    }
                }
            }
            Y();
            this.l = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.l) {
            if (this.m) {
                throw new IllegalStateException("cache is closed");
            }
            s();
            hn8 hn8Var = this.j;
            hn8Var.getClass();
            hn8Var.flush();
        }
    }

    public final void h() {
        ki1.C(this.g, null, null, new DiskLruCache$launchCleanup$1(this, null), 3);
    }

    public final hn8 k() {
        bw2 bw2Var = this.p;
        bw2Var.getClass();
        ul7 ul7Var = this.c;
        ul7Var.getClass();
        return new hn8(new jk3(bw2Var.b.a(ul7Var), new Function1<IOException, Unit>() { // from class: coil.disk.DiskLruCache$newJournalWriter$faultHidingSink$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IOException) obj);
                return Unit.a;
            }

            public final void invoke(@NotNull IOException iOException) {
                this.this$0.k = true;
            }
        }));
    }

    public final void m() {
        Iterator it = this.f.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            zv2 zv2Var = (zv2) it.next();
            int i2 = 0;
            if (zv2Var.g == null) {
                while (i2 < 2) {
                    j += zv2Var.b[i2];
                    i2++;
                }
            } else {
                zv2Var.g = null;
                while (i2 < 2) {
                    ul7 ul7Var = (ul7) zv2Var.c.get(i2);
                    bw2 bw2Var = this.p;
                    bw2Var.e(ul7Var);
                    bw2Var.e((ul7) zv2Var.d.get(i2));
                    i2++;
                }
                it.remove();
            }
        }
        this.f473h = j;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    public final void n() throws Throwable {
        Unit unit;
        in8 in8VarD = sa2.d(this.p.l(this.c));
        Throwable th = null;
        try {
            String utf8LineStrict = in8VarD.readUtf8LineStrict(Long.MAX_VALUE);
            String utf8LineStrict2 = in8VarD.readUtf8LineStrict(Long.MAX_VALUE);
            String utf8LineStrict3 = in8VarD.readUtf8LineStrict(Long.MAX_VALUE);
            String utf8LineStrict4 = in8VarD.readUtf8LineStrict(Long.MAX_VALUE);
            String utf8LineStrict5 = in8VarD.readUtf8LineStrict(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(utf8LineStrict) || !"1".equals(utf8LineStrict2) || !Intrinsics.b(String.valueOf(1), utf8LineStrict3) || !Intrinsics.b(String.valueOf(2), utf8LineStrict4) || utf8LineStrict5.length() > 0) {
                throw new IOException("unexpected journal header: [" + utf8LineStrict + ", " + utf8LineStrict2 + ", " + utf8LineStrict3 + ", " + utf8LineStrict4 + ", " + utf8LineStrict5 + ']');
            }
            int i2 = 0;
            while (true) {
                try {
                    p(in8VarD.readUtf8LineStrict(Long.MAX_VALUE));
                    i2++;
                } catch (EOFException unused) {
                    this.f474i = i2 - this.f.size();
                    if (in8VarD.exhausted()) {
                        this.j = k();
                    } else {
                        Y();
                    }
                    unit = Unit.a;
                    try {
                        in8VarD.close();
                    } catch (Throwable th2) {
                        if (th == null) {
                            th = th2;
                        } else {
                            nd3.a(th, th2);
                        }
                    }
                    if (th == null) {
                        throw th;
                    }
                    unit.getClass();
                }
            }
        } catch (Throwable th3) {
            th = th3;
            unit = null;
            in8VarD.close();
            if (th == null) {
                throw th;
            }
            unit.getClass();
        }
    }

    public final void p(String str) throws IOException {
        String strSubstring;
        int iS = StringsKt.S(str, ' ', 0, 6);
        if (iS == -1) {
            ho3.h("unexpected journal line: ".concat(str));
            return;
        }
        int i2 = iS + 1;
        int iS2 = StringsKt.S(str, ' ', i2, 4);
        LinkedHashMap linkedHashMap = this.f;
        if (iS2 == -1) {
            strSubstring = str.substring(i2);
            if (iS == 6 && d.y(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i2, iS2);
        }
        Object zv2Var = linkedHashMap.get(strSubstring);
        if (zv2Var == null) {
            zv2Var = new zv2(this, strSubstring);
            linkedHashMap.put(strSubstring, zv2Var);
        }
        zv2 zv2Var2 = (zv2) zv2Var;
        if (iS2 == -1 || iS != 5 || !d.y(str, "CLEAN", false)) {
            if (iS2 == -1 && iS == 5 && d.y(str, "DIRTY", false)) {
                zv2Var2.g = new h20(this, zv2Var2);
                return;
            } else {
                if (iS2 == -1 && iS == 4 && d.y(str, "READ", false)) {
                    return;
                }
                ho3.h("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listD0 = StringsKt.d0(str.substring(iS2 + 1), new char[]{' '}, 6);
        zv2Var2.e = true;
        zv2Var2.g = null;
        if (listD0.size() != 2) {
            j2b.g(listD0, "unexpected journal line: ");
            return;
        }
        try {
            int size = listD0.size();
            for (int i3 = 0; i3 < size; i3++) {
                zv2Var2.b[i3] = Long.parseLong((String) listD0.get(i3));
            }
        } catch (NumberFormatException unused) {
            j2b.g(listD0, "unexpected journal line: ");
        }
    }

    public final void r(zv2 zv2Var) {
        hn8 hn8Var;
        int i2 = zv2Var.f4774h;
        String str = zv2Var.a;
        if (i2 > 0 && (hn8Var = this.j) != null) {
            hn8Var.writeUtf8("DIRTY");
            hn8Var.writeByte(32);
            hn8Var.writeUtf8(str);
            hn8Var.writeByte(10);
            hn8Var.flush();
        }
        if (zv2Var.f4774h > 0 || zv2Var.g != null) {
            zv2Var.f = true;
            return;
        }
        for (int i3 = 0; i3 < 2; i3++) {
            this.p.e((ul7) zv2Var.c.get(i3));
            long j = this.f473h;
            long[] jArr = zv2Var.b;
            this.f473h = j - jArr[i3];
            jArr[i3] = 0;
        }
        this.f474i++;
        hn8 hn8Var2 = this.j;
        if (hn8Var2 != null) {
            hn8Var2.writeUtf8("REMOVE");
            hn8Var2.writeByte(32);
            hn8Var2.writeUtf8(str);
            hn8Var2.writeByte(10);
        }
        this.f.remove(str);
        if (this.f474i >= 2000) {
            h();
        }
    }

    public final void s() {
        while (this.f473h > this.b) {
            for (zv2 zv2Var : this.f.values()) {
                if (!zv2Var.f) {
                    r(zv2Var);
                }
            }
            return;
        }
        this.n = false;
    }
}
