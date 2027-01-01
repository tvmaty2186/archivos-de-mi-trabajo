package com.facebook.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import defpackage.a36;
import defpackage.ba6;
import defpackage.kw3;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {
    public static Handler b;
    public static final m0 a = new m0();
    public static final a36 c = new a36(8, 1);
    public static final a36 d = new a36(2, 1);
    public static final HashMap e = new HashMap();

    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(l0 l0Var) throws Throwable {
        HttpURLConnection httpURLConnection;
        ?? r0;
        Exception facebookException;
        InputStream inputStreamF;
        Bitmap bitmapDecodeStream;
        Uri uri = l0Var.a;
        ?? r2 = 0;
        InputStream inputStream = null;
        r2 = 0;
        Bitmap bitmap = null;
        boolean z = true;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
            uRLConnectionOpenConnection.getClass();
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        if (responseCode != 200) {
                            if (responseCode == 301 || responseCode == 302) {
                                try {
                                    String headerField = httpURLConnection.getHeaderField(RequestParameters.SUBRESOURCE_LOCATION);
                                    if (!g1.y(headerField)) {
                                        Uri uri2 = Uri.parse(headerField);
                                        d1.a(uri, uri2);
                                        k0 k0VarG = g(l0Var);
                                        if (k0VarG != null && !k0VarG.c) {
                                            n0 n0Var = k0VarG.a;
                                            uri2.getClass();
                                            l0 l0Var2 = new l0(uri2, l0Var.b);
                                            try {
                                                e(n0Var, l0Var2, d, new j0(l0Var2, false));
                                            } catch (IOException e2) {
                                                e = e2;
                                                z = false;
                                                r0 = 0;
                                                g1.d(r0);
                                                g1.k(httpURLConnection);
                                                facebookException = e;
                                            }
                                        }
                                    }
                                    z = false;
                                    bitmapDecodeStream = null;
                                    facebookException = null;
                                } catch (IOException e3) {
                                    e = e3;
                                }
                            } else {
                                inputStreamF = httpURLConnection.getErrorStream();
                                StringBuilder sb = new StringBuilder();
                                if (inputStreamF != null) {
                                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamF);
                                    char[] cArr = new char[128];
                                    while (true) {
                                        int i2 = inputStreamReader.read(cArr, 0, 128);
                                        if (i2 <= 0) {
                                            break;
                                        } else {
                                            sb.append(cArr, 0, i2);
                                        }
                                    }
                                    g1.d(inputStreamReader);
                                } else {
                                    sb.append("Unexpected error while downloading an image.");
                                }
                                facebookException = new FacebookException(sb.toString());
                                bitmapDecodeStream = null;
                            }
                            g1.d(inputStream);
                            g1.k(httpURLConnection);
                            bitmap = bitmapDecodeStream;
                            if (z) {
                                a.f(l0Var, facebookException, bitmap, false);
                            }
                        }
                        inputStreamF = p0.f(httpURLConnection);
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamF);
                        facebookException = null;
                        inputStream = inputStreamF;
                        g1.d(inputStream);
                        g1.k(httpURLConnection);
                        bitmap = bitmapDecodeStream;
                    } catch (IOException e4) {
                        e = e4;
                        r0 = uri;
                        g1.d(r0);
                        g1.k(httpURLConnection);
                        facebookException = e;
                    } catch (Throwable th) {
                        th = th;
                        r2 = uri;
                        g1.d(r2);
                        g1.k(httpURLConnection);
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e6) {
            e = e6;
            r0 = 0;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        if (z) {
            a.f(l0Var, facebookException, bitmap, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    public static final void b(l0 l0Var, boolean z) throws Throwable {
        BufferedInputStream bufferedInputStreamC;
        InputStreamReader inputStreamReader;
        Uri uri;
        Uri uri2 = l0Var.a;
        int i2 = 1;
        InputStreamReader inputStreamReader2 = null;
        boolean z2 = false;
        if (z) {
            String str = d1.a;
            String str2 = d1.b;
            if (uri2 == null) {
                uri = null;
            } else {
                String string = uri2.toString();
                string.getClass();
                HashSet hashSet = new HashSet();
                hashSet.add(string);
                try {
                    i0 i0VarB = d1.b();
                    BufferedInputStream bufferedInputStreamA = i0VarB.a(string, str2);
                    inputStreamReader = null;
                    boolean z3 = false;
                    String str3 = string;
                    while (true) {
                        if (bufferedInputStreamA != null) {
                            try {
                                try {
                                    InputStreamReader inputStreamReader3 = new InputStreamReader(bufferedInputStreamA);
                                    try {
                                        char[] cArr = new char[128];
                                        StringBuilder sb = new StringBuilder();
                                        for (int i3 = inputStreamReader3.read(cArr, 0, 128); i3 > 0; i3 = inputStreamReader3.read(cArr, 0, 128)) {
                                            sb.append(cArr, 0, i3);
                                        }
                                        g1.d(inputStreamReader3);
                                        String string2 = sb.toString();
                                        if (hashSet.contains(string2)) {
                                            if (string2.equals(str3)) {
                                                inputStreamReader = inputStreamReader3;
                                                z3 = true;
                                            } else {
                                                com.facebook.g gVar = t0.d;
                                                com.facebook.g.q(LoggingBehavior.CACHE, str, "A loop detected in UrlRedirectCache");
                                                g1.d(inputStreamReader3);
                                            }
                                            uri = null;
                                        } else {
                                            hashSet.add(string2);
                                            bufferedInputStreamA = i0VarB.a(string2, str2);
                                            str3 = string2;
                                            inputStreamReader = inputStreamReader3;
                                            z3 = true;
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        inputStreamReader = inputStreamReader3;
                                        com.facebook.g gVar2 = t0.d;
                                        com.facebook.g.q(LoggingBehavior.CACHE, str, "IOException when accessing cache: " + e.getMessage());
                                    } catch (Throwable th) {
                                        th = th;
                                        inputStreamReader2 = inputStreamReader3;
                                        g1.d(inputStreamReader2);
                                        throw th;
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStreamReader2 = inputStreamReader;
                            }
                        }
                        if (z3) {
                            uri = Uri.parse(str3);
                            g1.d(inputStreamReader);
                        } else {
                            g1.d(inputStreamReader);
                            uri = null;
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStreamReader = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (uri != null) {
                bufferedInputStreamC = p0.c(uri);
                if (bufferedInputStreamC != null) {
                    z2 = true;
                }
            } else {
                bufferedInputStreamC = null;
            }
        } else {
            bufferedInputStreamC = null;
        }
        if (!z2) {
            bufferedInputStreamC = p0.c(uri2);
        }
        if (bufferedInputStreamC != null) {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStreamC);
            g1.d(bufferedInputStreamC);
            a.f(l0Var, null, bitmapDecodeStream, z2);
            return;
        }
        k0 k0VarG = g(l0Var);
        n0 n0Var = k0VarG != null ? k0VarG.a : null;
        if (k0VarG == null || k0VarG.c || n0Var == null) {
            return;
        }
        e(n0Var, l0Var, c, new com.facebook.ads.d(l0Var, i2));
    }

    public static final void c(n0 n0Var) {
        n0Var.getClass();
        l0 l0Var = new l0((Uri) n0Var.c, n0Var.e);
        HashMap map = e;
        synchronized (map) {
            k0 k0Var = (k0) map.get(l0Var);
            if (k0Var != null) {
                n0 n0Var2 = k0Var.b;
                if (n0Var2 != null) {
                    a36 a36Var = (a36) n0Var2.e;
                    ReentrantLock reentrantLock = (ReentrantLock) a36Var.d;
                    reentrantLock.lock();
                    try {
                        if (n0Var2.a) {
                            Unit unit = Unit.a;
                            reentrantLock.unlock();
                            k0Var.c = true;
                        } else {
                            a36Var.e = n0Var2.b((n0) a36Var.e);
                            reentrantLock.unlock();
                            map.remove(l0Var);
                        }
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                } else {
                    k0Var.c = true;
                }
            }
            Unit unit2 = Unit.a;
        }
    }

    public static final void d(n0 n0Var) {
        l0 l0Var = new l0((Uri) n0Var.c, n0Var.e);
        HashMap map = e;
        synchronized (map) {
            try {
                k0 k0Var = (k0) map.get(l0Var);
                if (k0Var != null) {
                    k0Var.a = n0Var;
                    k0Var.c = false;
                    n0 n0Var2 = k0Var.b;
                    if (n0Var2 != null) {
                        a36 a36Var = (a36) n0Var2.e;
                        ReentrantLock reentrantLock = (ReentrantLock) a36Var.d;
                        reentrantLock.lock();
                        try {
                            if (!n0Var2.a) {
                                n0 n0VarB = n0Var2.b((n0) a36Var.e);
                                a36Var.e = n0VarB;
                                a36Var.e = n0Var2.a(n0VarB, true);
                            }
                            Unit unit = Unit.a;
                            reentrantLock.unlock();
                        } catch (Throwable th) {
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                } else {
                    e(n0Var, l0Var, d, new j0(l0Var, n0Var.a));
                    Unit unit2 = Unit.a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void e(n0 n0Var, l0 l0Var, a36 a36Var, Runnable runnable) {
        HashMap map = e;
        synchronized (map) {
            n0Var.getClass();
            k0 k0Var = new k0();
            k0Var.a = n0Var;
            map.put(l0Var, k0Var);
            a36Var.getClass();
            n0 n0Var2 = new n0(a36Var, runnable);
            ReentrantLock reentrantLock = (ReentrantLock) a36Var.d;
            reentrantLock.lock();
            try {
                a36Var.e = n0Var2.a((n0) a36Var.e, true);
                Unit unit = Unit.a;
                reentrantLock.unlock();
                a36Var.c(null);
                k0Var.b = n0Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public static k0 g(l0 l0Var) {
        k0 k0Var;
        HashMap map = e;
        synchronized (map) {
            k0Var = (k0) map.remove(l0Var);
        }
        return k0Var;
    }

    public final void f(l0 l0Var, Exception exc, Bitmap bitmap, boolean z) {
        Handler handler;
        k0 k0VarG = g(l0Var);
        if (k0VarG == null || k0VarG.c) {
            return;
        }
        n0 n0Var = k0VarG.a;
        kw3 kw3Var = n0Var != null ? (kw3) n0Var.d : null;
        if (kw3Var != null) {
            synchronized (this) {
                try {
                    if (b == null) {
                        b = new Handler(Looper.getMainLooper());
                    }
                    handler = b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (handler != null) {
                handler.post(new ba6(1, n0Var, exc, bitmap, kw3Var, z));
            }
        }
    }
}
