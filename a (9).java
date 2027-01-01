package coil.fetch;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.network.HttpException;
import coil.request.CachePolicy;
import defpackage.aw0;
import defpackage.aw2;
import defpackage.cg6;
import defpackage.cr1;
import defpackage.ex8;
import defpackage.ey0;
import defpackage.fm3;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.h20;
import defpackage.hn8;
import defpackage.i;
import defpackage.in8;
import defpackage.j2b;
import defpackage.jn8;
import defpackage.kh7;
import defpackage.kn8;
import defpackage.kv2;
import defpackage.kx8;
import defpackage.lb0;
import defpackage.lt0;
import defpackage.lx0;
import defpackage.m55;
import defpackage.mu8;
import defpackage.nd3;
import defpackage.nq9;
import defpackage.ou8;
import defpackage.ph6;
import defpackage.qq9;
import defpackage.qx0;
import defpackage.rk3;
import defpackage.rx0;
import defpackage.sa2;
import defpackage.sl3;
import defpackage.ul7;
import defpackage.zh4;
import defpackage.zz0;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okio.ByteString;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements rk3 {
    public static final lx0 f = new lx0(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);
    public static final lx0 g = new lx0(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);
    public final String a;
    public final kh7 b;
    public final Lazy c;
    public final Lazy d;
    public final boolean e;

    public a(String str, kh7 kh7Var, Lazy lazy, Lazy lazy2, boolean z) {
        this.a = str;
        this.b = kh7Var;
        this.c = lazy;
        this.d = lazy2;
        this.e = z;
    }

    public static String d(String str, cg6 cg6Var) {
        String strB;
        String str2 = cg6Var != null ? cg6Var.a : null;
        if ((str2 == null || d.y(str2, "text/plain", false)) && (strB = i.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return StringsKt.q0(';', str2, str2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e9 A[Catch: Exception -> 0x0218, TryCatch #4 {Exception -> 0x0218, blocks: (B:87:0x01e2, B:89:0x01e9, B:91:0x020f, B:93:0x0214, B:92:0x0212, B:97:0x021d, B:98:0x0222), top: B:118:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x020f A[Catch: Exception -> 0x0218, TryCatch #4 {Exception -> 0x0218, blocks: (B:87:0x01e2, B:89:0x01e9, B:91:0x020f, B:93:0x0214, B:92:0x0212, B:97:0x021d, B:98:0x0222), top: B:118:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0212 A[Catch: Exception -> 0x0218, TryCatch #4 {Exception -> 0x0218, blocks: (B:87:0x01e2, B:89:0x01e9, B:91:0x020f, B:93:0x0214, B:92:0x0212, B:97:0x021d, B:98:0x0222), top: B:118:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x021d A[Catch: Exception -> 0x0218, TryCatch #4 {Exception -> 0x0218, blocks: (B:87:0x01e2, B:89:0x01e9, B:91:0x020f, B:93:0x0214, B:92:0x0212, B:97:0x021d, B:98:0x0222), top: B:118:0x01e2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v20 */
    @Override // defpackage.rk3
    public final Object a(Continuation continuation) throws Exception {
        HttpUriFetcher$fetch$1 httpUriFetcher$fetch$1;
        jn8 jn8Var;
        rx0 rx0VarA;
        Object objB;
        kv2 kv2Var;
        Exception e;
        jn8 jn8Var2;
        fx8 fx8Var;
        a aVar;
        fx8 fx8Var2;
        kx8 kx8Var;
        DataSource dataSource;
        if (continuation instanceof HttpUriFetcher$fetch$1) {
            httpUriFetcher$fetch$1 = (HttpUriFetcher$fetch$1) continuation;
            int i2 = httpUriFetcher$fetch$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$fetch$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, continuation);
            }
        } else {
            httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, continuation);
        }
        Object obj = httpUriFetcher$fetch$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r2 = httpUriFetcher$fetch$1.label;
        try {
            if (r2 == 0) {
                b.b(obj);
                kh7 kh7Var = this.b;
                boolean readEnabled = kh7Var.l.getReadEnabled();
                String str = this.a;
                if (!readEnabled || (kv2Var = (kv2) this.d.getValue()) == null) {
                    jn8Var = null;
                } else {
                    kh7Var.getClass();
                    coil.disk.a aVar2 = ((kn8) kv2Var).b;
                    ByteString.Companion.getClass();
                    aw2 aw2VarC = aVar2.c(aw0.c(str).sha256().hex());
                    if (aw2VarC != null) {
                        jn8Var = new jn8(aw2VarC);
                    } else {
                        jn8Var = null;
                    }
                }
                if (jn8Var != null) {
                    fm3 fm3VarC = c();
                    aw2 aw2Var = jn8Var.a;
                    if (aw2Var.b) {
                        throw new IllegalStateException("snapshot is closed");
                    }
                    Long l = (Long) fm3VarC.h((ul7) aw2Var.a.c.get(0)).e;
                    if (l != null && l.longValue() == 0) {
                        return new qq9(g(jn8Var), d(str, null), DataSource.DISK);
                    }
                    if (!this.e) {
                        sl3 sl3VarG = g(jn8Var);
                        coil.network.a aVarF = f(jn8Var);
                        return new qq9(sl3VarG, d(str, aVarF != null ? (cg6) aVarF.b.getValue() : null), DataSource.DISK);
                    }
                    rx0VarA = new qx0(e(), f(jn8Var)).a();
                    coil.network.a aVar3 = rx0VarA.b;
                    if (rx0VarA.a == null && aVar3 != null) {
                        return new qq9(g(jn8Var), d(str, (cg6) aVar3.b.getValue()), DataSource.DISK);
                    }
                } else {
                    rx0VarA = new qx0(e(), null).a();
                }
                ou8 ou8Var = rx0VarA.a;
                ou8Var.getClass();
                httpUriFetcher$fetch$1.L$0 = this;
                httpUriFetcher$fetch$1.L$1 = jn8Var;
                httpUriFetcher$fetch$1.L$2 = rx0VarA;
                httpUriFetcher$fetch$1.label = 1;
                objB = b(ou8Var, httpUriFetcher$fetch$1);
                if (objB == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fx8Var = (fx8) httpUriFetcher$fetch$1.L$2;
                jn8Var2 = (jn8) httpUriFetcher$fetch$1.L$1;
                aVar = (a) httpUriFetcher$fetch$1.L$0;
                try {
                    b.b(obj);
                    fx8Var2 = (fx8) obj;
                    try {
                        aVar.getClass();
                        kx8Var = fx8Var2.g;
                        if (kx8Var != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        lt0 lt0VarSource = kx8Var.source();
                        Context context = aVar.b.a;
                        Bitmap.Config[] configArr = i.a;
                        File cacheDir = context.getCacheDir();
                        cacheDir.mkdirs();
                        nq9 nq9Var = new nq9(lt0VarSource, cacheDir, null);
                        String strD = d(aVar.a, kx8Var.contentType());
                        if (fx8Var2.f2806h != null) {
                            dataSource = DataSource.NETWORK;
                        } else {
                            dataSource = DataSource.DISK;
                        }
                        return new qq9(nq9Var, strD, dataSource);
                    } catch (Exception e2) {
                        e = e2;
                        fx8Var = fx8Var2;
                        try {
                            i.a(fx8Var);
                            throw e;
                        } catch (Exception e3) {
                            e = e3;
                            r2 = jn8Var2;
                            if (r2 != 0) {
                                i.a(r2);
                            }
                            throw e;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i.a(fx8Var);
                    throw e;
                }
            }
            rx0 rx0Var = (rx0) httpUriFetcher$fetch$1.L$2;
            jn8Var = (jn8) httpUriFetcher$fetch$1.L$1;
            a aVar4 = (a) httpUriFetcher$fetch$1.L$0;
            b.b(obj);
            rx0VarA = rx0Var;
            this = aVar4;
            objB = obj;
            fx8 fx8Var3 = (fx8) objB;
            this.getClass();
            kx8 kx8Var2 = fx8Var3.g;
            if (kx8Var2 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                String str2 = this.a;
                try {
                    jn8 jn8VarH = this.h(jn8Var, rx0VarA.a, fx8Var3, rx0VarA.b);
                    try {
                        if (jn8VarH != null) {
                            sl3 sl3VarG2 = this.g(jn8VarH);
                            coil.network.a aVarF2 = this.f(jn8VarH);
                            return new qq9(sl3VarG2, d(str2, aVarF2 != null ? (cg6) aVarF2.b.getValue() : null), DataSource.NETWORK);
                        }
                        if (kx8Var2.contentLength() > 0) {
                            lt0 lt0VarSource2 = kx8Var2.source();
                            Context context2 = this.b.a;
                            Bitmap.Config[] configArr2 = i.a;
                            File cacheDir2 = context2.getCacheDir();
                            cacheDir2.mkdirs();
                            return new qq9(new nq9(lt0VarSource2, cacheDir2, null), d(str2, kx8Var2.contentType()), fx8Var3.f2806h != null ? DataSource.NETWORK : DataSource.DISK);
                        }
                        i.a(fx8Var3);
                        ou8 ou8VarE = this.e();
                        httpUriFetcher$fetch$1.L$0 = this;
                        httpUriFetcher$fetch$1.L$1 = jn8VarH;
                        httpUriFetcher$fetch$1.L$2 = fx8Var3;
                        httpUriFetcher$fetch$1.label = 2;
                        Object objB2 = this.b(ou8VarE, httpUriFetcher$fetch$1);
                        if (objB2 != coroutine_suspended) {
                            jn8Var2 = jn8VarH;
                            obj = objB2;
                            aVar = this;
                            fx8Var = fx8Var3;
                            fx8Var2 = (fx8) obj;
                            aVar.getClass();
                            kx8Var = fx8Var2.g;
                            if (kx8Var != null) {
                                throw new IllegalStateException("response body == null");
                            }
                            lt0 lt0VarSource3 = kx8Var.source();
                            Context context3 = aVar.b.a;
                            Bitmap.Config[] configArr3 = i.a;
                            File cacheDir3 = context3.getCacheDir();
                            cacheDir3.mkdirs();
                            nq9 nq9Var2 = new nq9(lt0VarSource3, cacheDir3, null);
                            String strD2 = d(aVar.a, kx8Var.contentType());
                            if (fx8Var2.f2806h != null) {
                                dataSource = DataSource.NETWORK;
                            } else {
                                dataSource = DataSource.DISK;
                            }
                            return new qq9(nq9Var2, strD2, dataSource);
                        }
                        return coroutine_suspended;
                    } catch (Exception e5) {
                        jn8Var2 = jn8VarH;
                        e = e5;
                        fx8Var = fx8Var3;
                        i.a(fx8Var);
                        throw e;
                    }
                } catch (Exception e6) {
                    e = e6;
                    jn8Var2 = jn8Var;
                    fx8Var = fx8Var3;
                    i.a(fx8Var);
                    throw e;
                }
            } catch (Exception e7) {
                e = e7;
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ou8 ou8Var, ContinuationImpl continuationImpl) {
        HttpUriFetcher$executeNetworkRequest$1 httpUriFetcher$executeNetworkRequest$1;
        fx8 fx8VarExecute;
        if (continuationImpl instanceof HttpUriFetcher$executeNetworkRequest$1) {
            httpUriFetcher$executeNetworkRequest$1 = (HttpUriFetcher$executeNetworkRequest$1) continuationImpl;
            int i2 = httpUriFetcher$executeNetworkRequest$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$executeNetworkRequest$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuationImpl);
            }
        } else {
            httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuationImpl);
        }
        Object objS = httpUriFetcher$executeNetworkRequest$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpUriFetcher$executeNetworkRequest$1.label;
        if (i3 == 0) {
            b.b(objS);
            Bitmap.Config[] configArr = i.a;
            boolean zB = Intrinsics.b(Looper.myLooper(), Looper.getMainLooper());
            Lazy lazy = this.c;
            if (!zB) {
                fy0 fy0VarA = ((ey0) lazy.getValue()).a(ou8Var);
                httpUriFetcher$executeNetworkRequest$1.label = 1;
                zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(httpUriFetcher$executeNetworkRequest$1));
                zz0Var.v();
                cr1 cr1Var = new cr1(0, fy0VarA, zz0Var);
                fy0VarA.enqueue(cr1Var);
                zz0Var.y(cr1Var);
                objS = zz0Var.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(httpUriFetcher$executeNetworkRequest$1);
                }
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (this.b.m.getReadEnabled()) {
                    throw new NetworkOnMainThreadException();
                }
                fx8VarExecute = ((ey0) lazy.getValue()).a(ou8Var).execute();
            }
            if (!fx8VarExecute.s() || fx8VarExecute.d == 304) {
                return fx8VarExecute;
            }
            kx8 kx8Var = fx8VarExecute.g;
            if (kx8Var != null) {
                i.a(kx8Var);
            }
            throw new HttpException(fx8VarExecute);
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(objS);
        fx8VarExecute = (fx8) objS;
        if (fx8VarExecute.s()) {
        }
        return fx8VarExecute;
    }

    public final fm3 c() {
        Object value = this.d.getValue();
        value.getClass();
        return ((kn8) ((kv2) value)).a;
    }

    public final ou8 e() {
        mu8 mu8Var = new mu8();
        mu8Var.h(this.a);
        kh7 kh7Var = this.b;
        zh4 zh4Var = kh7Var.f3489h;
        CachePolicy cachePolicy = kh7Var.l;
        zh4Var.getClass();
        mu8Var.c = zh4Var.i();
        for (Map.Entry entry : kh7Var.f3490i.a.entrySet()) {
            Object key = entry.getKey();
            key.getClass();
            mu8Var.g((Class) key, entry.getValue());
        }
        boolean readEnabled = cachePolicy.getReadEnabled();
        boolean readEnabled2 = kh7Var.m.getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            mu8Var.c(lx0.o);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                mu8Var.c(g);
            }
        } else if (cachePolicy.getWriteEnabled()) {
            mu8Var.c(lx0.n);
        } else {
            mu8Var.c(f);
        }
        return mu8Var.b();
    }

    public final coil.network.a f(jn8 jn8Var) throws Throwable {
        coil.network.a aVar;
        try {
            fm3 fm3VarC = c();
            aw2 aw2Var = jn8Var.a;
            if (aw2Var.b) {
                throw new IllegalStateException("snapshot is closed");
            }
            in8 in8VarD = sa2.d(fm3VarC.l((ul7) aw2Var.a.c.get(0)));
            try {
                aVar = new coil.network.a(in8VarD);
                th = null;
            } catch (Throwable th) {
                th = th;
                aVar = null;
            }
            try {
                in8VarD.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    nd3.a(th, th2);
                }
            }
            if (th != null) {
                throw th;
            }
            aVar.getClass();
            return aVar;
        } catch (IOException unused) {
            return null;
        }
    }

    public final sl3 g(jn8 jn8Var) {
        aw2 aw2Var = jn8Var.a;
        if (aw2Var.b) {
            j2b.h("snapshot is closed");
            return null;
        }
        ul7 ul7Var = (ul7) aw2Var.a.c.get(1);
        fm3 fm3VarC = c();
        this.b.getClass();
        return new sl3(ul7Var, fm3VarC, this.a, jn8Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    public final jn8 h(jn8 jn8Var, ou8 ou8Var, fx8 fx8Var, coil.network.a aVar) {
        ph6 ph6Var;
        Unit unit;
        Long lValueOf;
        Unit unit2;
        h20 h20VarB;
        Throwable th = null;
        if (this.b.l.getWriteEnabled() && (!this.e || (!ou8Var.a().b && !fx8Var.h().b && !Intrinsics.b(fx8Var.f.c("Vary"), Marker.ANY_MARKER)))) {
            int i2 = 13;
            if (jn8Var != null) {
                aw2 aw2Var = jn8Var.a;
                coil.disk.a aVar2 = aw2Var.c;
                synchronized (aVar2) {
                    aw2Var.close();
                    h20VarB = aVar2.b(aw2Var.a.a);
                }
                if (h20VarB != null) {
                    ph6Var = new ph6(h20VarB, i2);
                } else {
                    ph6Var = null;
                }
            } else {
                kv2 kv2Var = (kv2) this.d.getValue();
                if (kv2Var != null) {
                    this.b.getClass();
                    String str = this.a;
                    coil.disk.a aVar3 = ((kn8) kv2Var).b;
                    ByteString.Companion.getClass();
                    h20 h20VarB2 = aVar3.b(aw0.c(str).sha256().hex());
                    if (h20VarB2 != null) {
                        ph6Var = new ph6(h20VarB2, i2);
                    } else {
                        ph6Var = null;
                    }
                } else {
                    ph6Var = null;
                }
            }
            if (ph6Var != null) {
                try {
                    try {
                        if (fx8Var.d != 304 || aVar == null) {
                            hn8 hn8VarC = sa2.c(c().k(((h20) ph6Var.b).g(0)));
                            try {
                                new coil.network.a(fx8Var).a(hn8VarC);
                                unit = Unit.a;
                                th = null;
                            } catch (Throwable th2) {
                                th = th2;
                                unit = null;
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
                            hn8 hn8VarC2 = sa2.c(c().k(((h20) ph6Var.b).g(1)));
                            try {
                                kx8 kx8Var = fx8Var.g;
                                kx8Var.getClass();
                                lValueOf = Long.valueOf(kx8Var.source().q0(hn8VarC2));
                            } catch (Throwable th4) {
                                th = th4;
                                lValueOf = null;
                            }
                            try {
                                hn8VarC2.close();
                            } catch (Throwable th5) {
                                if (th == null) {
                                    th = th5;
                                } else {
                                    nd3.a(th, th5);
                                }
                            }
                            if (th != null) {
                                throw th;
                            }
                            lValueOf.getClass();
                        } else {
                            ex8 ex8VarY = fx8Var.Y();
                            ex8VarY.f = lb0.i(aVar.f, fx8Var.f).i();
                            fx8 fx8VarC = ex8VarY.c();
                            hn8 hn8VarC3 = sa2.c(c().k(((h20) ph6Var.b).g(0)));
                            try {
                                new coil.network.a(fx8VarC).a(hn8VarC3);
                                unit2 = Unit.a;
                            } catch (Throwable th6) {
                                th = th6;
                                unit2 = null;
                            }
                            try {
                                hn8VarC3.close();
                            } catch (Throwable th7) {
                                if (th == null) {
                                    th = th7;
                                } else {
                                    nd3.a(th, th7);
                                }
                            }
                            if (th != null) {
                                throw th;
                            }
                            unit2.getClass();
                        }
                        jn8 jn8VarF = ph6Var.f();
                        i.a(fx8Var);
                        return jn8VarF;
                    } catch (Exception e) {
                        Bitmap.Config[] configArr = i.a;
                        try {
                            ((h20) ph6Var.b).c(false);
                        } catch (Exception unused) {
                        }
                        throw e;
                    }
                } catch (Throwable th8) {
                    i.a(fx8Var);
                    throw th8;
                }
            }
        } else if (jn8Var != null) {
            i.a(jn8Var);
        }
        return null;
    }
}
