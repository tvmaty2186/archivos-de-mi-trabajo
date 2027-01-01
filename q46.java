package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Printer;
import defpackage.ez9;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLongArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q46 implements AutoCloseable {
    public static final Lazy x = a.b(new jx5(24));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f3935i;
    public volatile String j;
    public volatile long k;
    public volatile long l;
    public volatile boolean m;
    public p46 o;
    public int p;
    public int r;
    public long s;
    public long t;
    public volatile String u;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final AtomicLongArray b = new AtomicLongArray(256);
    public final long[] c = new long[256];
    public final long[] d = new long[256];
    public final int[] e = new int[256];
    public final long[] f = new long[256];
    public final long[] g = new long[256];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String[] f3934h = new String[256];
    public volatile String n = "unavailable";
    public volatile boolean q = true;
    public final Lazy v = a.b(new jx5(23));
    public final rv5 w = new rv5(this, 5);

    @Override // java.lang.AutoCloseable
    public final void close() {
        i(new o46(this, 0));
    }

    public final void d() {
        if (this.o != null) {
            try {
                px8 px8Var = Result.Companion;
                if (((Field) this.v.getValue()).get(Looper.getMainLooper()) == this.o) {
                    Looper mainLooper = Looper.getMainLooper();
                    p46 p46Var = this.o;
                    mainLooper.setMessageLogging(p46Var != null ? p46Var.a : null);
                }
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    public final void h() {
        try {
            Object obj = ((Field) this.v.getValue()).get(Looper.getMainLooper());
            Printer printer = obj instanceof Printer ? (Printer) obj : null;
            p46 p46Var = this.o;
            if (printer != p46Var || p46Var == null) {
                this.o = printer instanceof p46 ? (p46) printer : new p46(this, printer);
                this.n = printer == null ? "own" : "chained";
                Looper.getMainLooper().setMessageLogging(this.o);
            }
        } catch (Exception unused) {
            this.n = "unavailable";
        }
    }

    public final void i(Function0 function0) {
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            this.a.post(new oc(23, function0));
        }
    }

    public final void k(long j, long j2, String str, int i2, boolean z, long j3) {
        long j4 = this.f3935i;
        if (!z) {
            j4++;
        }
        int i3 = (int) (j4 % 256);
        long j5 = this.b.get(i3);
        this.b.set(i3, 1 + j5);
        this.c[i3] = j;
        this.d[i3] = j2;
        this.f3934h[i3] = str;
        this.e[i3] = i2;
        this.f[i3] = j3;
        this.g[i3] = j4;
        this.b.set(i3, j5 + 2);
        this.f3935i = j4;
    }

    public final void m(long j, String str) {
        String str2;
        str.getClass();
        Character chValueOf = str.length() == 0 ? null : Character.valueOf(str.charAt(0));
        if (chValueOf != null && chValueOf.charValue() == '>') {
            this.l++;
            this.j = str;
            this.k = j;
            this.l++;
            return;
        }
        if (chValueOf == null || chValueOf.charValue() != '<' || (str2 = this.j) == null) {
            return;
        }
        long j2 = this.k;
        this.l++;
        this.j = null;
        this.l++;
        String str3 = this.u;
        if (str3 == null || !StringsKt.M(str2, str3, false)) {
            long j3 = j - j2;
            if (j3 >= 16) {
                this.r = 0;
                if (j3 < 0) {
                    j3 = 0;
                }
                k(j2, j, str2, 1, false, j3);
                return;
            }
            int i2 = this.r;
            if (i2 == 0) {
                this.s = j2;
                this.t = 0L;
            }
            int i3 = i2 + 1;
            this.r = i3;
            long j4 = this.t;
            if (j3 < 0) {
                j3 = 0;
            }
            long j5 = j4 + j3;
            this.t = j5;
            k(this.s, j, null, i3, i3 > 1, j5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d6 A[LOOP:0: B:5:0x0022->B:25:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0124  */
    /* JADX WARN: Code duplicated, block: B:48:0x0177  */
    /* JADX WARN: Code duplicated, block: B:49:0x0179  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4 A[EDGE_INSN: B:55:0x00e4->B:27:0x00e4 BREAK  A[LOOP:0: B:5:0x0022->B:25:0x00d6], SYNTHETIC] */
    public final LinkedHashMap n() {
        long j;
        long j2;
        Map mapH;
        final ArrayList arrayList;
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        long j3 = this.f3935i;
        long jMax = Math.max(1L, j3 - 255);
        int i2 = 1024;
        long j4 = 2;
        long j5 = 0;
        if (jMax <= j3) {
            int i3 = 40960;
            while (true) {
                int i4 = (int) (j3 % 256);
                long j6 = this.b.get(i4);
                if (j6 % j4 == j5) {
                    long j7 = this.g[i4];
                    long j8 = this.f[i4];
                    long j9 = this.c[i4];
                    long j10 = this.d[i4];
                    int i5 = this.e[i4];
                    j = j4;
                    String str = this.f3934h[i4];
                    if (j6 == this.b.get(i4) && j7 == j3) {
                        String strK = str != null ? ez9.K(i2, str) : null;
                        int length = ((strK != null ? strK.length() : 0) * 6) + 192;
                        if (length <= i3) {
                            i3 -= length;
                            arrayList2.add(b.g(new Pair("seq", Long.valueOf(j3)), new Pair("start_uptime_ms", Long.valueOf(j9)), new Pair("end_uptime_ms", Long.valueOf(j10)), new Pair("wall_ms", Long.valueOf(j8)), new Pair("aggregated", Integer.valueOf(i5)), new Pair("text", strK)));
                        }
                    }
                    if (j3 != jMax) {
                        break;
                    }
                    j3--;
                    j5 = j5;
                    j4 = j;
                    i2 = 1024;
                } else {
                    j = j4;
                }
                if (j3 != jMax) {
                    break;
                    break;
                }
                j3--;
                j5 = j5;
                j4 = j;
                i2 = 1024;
            }
            j2 = this.l;
            String str2 = this.j;
            long j11 = this.k;
            if (j2 % j == j5 || j2 != this.l || str2 == null) {
                mapH = null;
            } else {
                Pair pair = new Pair("text", ez9.K(1024, str2));
                long jUptimeMillis = SystemClock.uptimeMillis() - j11;
                mapH = b.h(pair, new Pair("elapsed_ms", Long.valueOf(jUptimeMillis < j5 ? j5 : jUptimeMillis)));
            }
            arrayList = new ArrayList();
            if (this.m && this.q) {
                try {
                    px8 px8Var = Result.Companion;
                    Looper.getMainLooper().dump(new Printer() { // from class: com.crazymaple.apm.runtime.monitor.a
                        @Override // android.util.Printer
                        public final void println(String str3) {
                            ArrayList arrayList3 = arrayList;
                            if (arrayList3.size() >= 50) {
                                throw new RuntimeException() { // from class: com.crazymaple.apm.runtime.monitor.MainLooperHistory$DumpLimit
                                    @Override // java.lang.Throwable
                                    @NotNull
                                    public Throwable fillInStackTrace() {
                                        return this;
                                    }
                                };
                            }
                            str3.getClass();
                            arrayList3.add(ez9.K(48, str3));
                        }
                    }, "");
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
            jd1.B(arrayList2);
            Pair pair2 = new Pair("printer_status", this.n);
            Pair pair3 = new Pair("current", mapH);
            Pair pair4 = new Pair("history", arrayList2);
            Pair pair5 = new Pair("pending", arrayList);
            if (arrayList.size() >= 50) {
                z = true;
            } else {
                z = false;
            }
            return b.g(pair2, pair3, pair4, pair5, new Pair("pending_truncated", Boolean.valueOf(z)));
        }
        j = 2;
        j5 = j5;
        j2 = this.l;
        String str3 = this.j;
        long j12 = this.k;
        if (j2 % j == j5) {
            mapH = null;
        } else {
            mapH = null;
        }
        arrayList = new ArrayList();
        if (this.m) {
            px8 px8Var3 = Result.Companion;
            Looper.getMainLooper().dump(new Printer() { // from class: com.crazymaple.apm.runtime.monitor.a
                @Override // android.util.Printer
                public final void println(String str4) {
                    ArrayList arrayList3 = arrayList;
                    if (arrayList3.size() >= 50) {
                        throw new RuntimeException() { // from class: com.crazymaple.apm.runtime.monitor.MainLooperHistory$DumpLimit
                            @Override // java.lang.Throwable
                            @NotNull
                            public Throwable fillInStackTrace() {
                                return this;
                            }
                        };
                    }
                    str4.getClass();
                    arrayList3.add(ez9.K(48, str4));
                }
            }, "");
            Result.m806constructorimpl(Unit.a);
        }
        jd1.B(arrayList2);
        Pair pair6 = new Pair("printer_status", this.n);
        Pair pair7 = new Pair("current", mapH);
        Pair pair8 = new Pair("history", arrayList2);
        Pair pair9 = new Pair("pending", arrayList);
        if (arrayList.size() >= 50) {
            z = true;
        } else {
            z = false;
        }
        return b.g(pair6, pair7, pair8, pair9, new Pair("pending_truncated", Boolean.valueOf(z)));
    }
}
