package defpackage;

import android.os.SystemClock;
import com.android.volley.AuthFailureError;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.vungle.ads.internal.protos.Sdk;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ei0 {
    public static final boolean c = vib.a;
    public final ql4 a;
    public final yu0 b;

    public ei0(ql4 ql4Var) {
        yu0 yu0Var = new yu0(0, false);
        this.a = ql4Var;
        this.b = yu0Var;
    }

    public static void a(String str, jz0 jz0Var, VolleyError volleyError) throws VolleyError {
        vz vzVar = jz0Var.l;
        int i2 = vzVar.b;
        try {
            int i3 = vzVar.c + 1;
            vzVar.c = i3;
            vzVar.b = ((int) (i2 * 1.0f)) + i2;
            if (i3 > 1) {
                throw volleyError;
            }
            jz0Var.a(str + "-retry [timeout=" + i2 + "]");
        } catch (VolleyError e) {
            jz0Var.a(str + "-timeout-giveup [timeout=" + i2 + "]");
            throw e;
        }
    }

    public static ArrayList b(List list, hx0 hx0Var) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(((th4) it.next()).a);
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List list2 = hx0Var.f2967h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (th4 th4Var : hx0Var.f2967h) {
                    if (!treeSet.contains(th4Var.a)) {
                        arrayList.add(th4Var);
                    }
                }
            }
        } else if (!hx0Var.g.isEmpty()) {
            for (Map.Entry entry : hx0Var.g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new th4((String) entry.getKey(), (String) entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    public static Map c(hx0 hx0Var) {
        if (hx0Var == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        String str = hx0Var.b;
        if (str != null) {
            map.put("If-None-Match", str);
        }
        long j = hx0Var.d;
        if (j > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            map.put("If-Modified-Since", simpleDateFormat.format(new Date(j)));
        }
        return map;
    }

    public static void e(long j, jz0 jz0Var, byte[] bArr, int i2) {
        if (c || j > 3000) {
            vib.a("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", jz0Var, Long.valueOf(j), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i2), Integer.valueOf(jz0Var.l.c));
        }
    }

    public final byte[] d(int i2, InputStream inputStream) throws IOException {
        yu0 yu0Var = this.b;
        i38 i38Var = new i38(yu0Var, i2);
        try {
            if (inputStream == null) {
                throw new ServerError();
            }
            byte[] bArrE = yu0Var.e(1024);
            while (true) {
                int i3 = inputStream.read(bArrE);
                if (i3 == -1) {
                    break;
                }
                i38Var.write(bArrE, 0, i3);
            }
            byte[] byteArray = i38Var.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused) {
                vib.c("Error occurred when closing InputStream", new Object[0]);
            }
            yu0Var.g(bArrE);
            i38Var.close();
            return byteArray;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    vib.c("Error occurred when closing InputStream", new Object[0]);
                }
            }
            yu0Var.g(null);
            i38Var.close();
            throw th;
        }
    }

    public final m07 f(jz0 jz0Var) throws Throwable {
        byte[] bArrD;
        String str = jz0Var.c;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            List listUnmodifiableList = Collections.EMPTY_LIST;
            yu0 yu0Var = null;
            try {
                try {
                    yu0 yu0VarY = this.a.y(jz0Var, c(jz0Var.m));
                    try {
                        int i2 = yu0VarY.a;
                        listUnmodifiableList = Collections.unmodifiableList((ArrayList) yu0VarY.c);
                        if (i2 == 304) {
                            hx0 hx0Var = jz0Var.m;
                            if (hx0Var == null) {
                                SystemClock.elapsedRealtime();
                                return new m07(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, null, true, listUnmodifiableList);
                            }
                            ArrayList arrayListB = b(listUnmodifiableList, hx0Var);
                            byte[] bArr = hx0Var.a;
                            SystemClock.elapsedRealtime();
                            return new m07(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, bArr, true, arrayListB);
                        }
                        InputStream inputStream = (InputStream) yu0VarY.d;
                        bArrD = inputStream != null ? d(yu0VarY.b, inputStream) : new byte[0];
                        try {
                            e(SystemClock.elapsedRealtime() - jElapsedRealtime, jz0Var, bArrD, i2);
                            if (i2 < 200 || i2 > 299) {
                                throw new IOException();
                            }
                            SystemClock.elapsedRealtime();
                            return new m07(i2, bArrD, false, listUnmodifiableList);
                        } catch (IOException e) {
                            e = e;
                            yu0Var = yu0VarY;
                            if (yu0Var == null) {
                                throw new NoConnectionError(e);
                            }
                            int i3 = yu0Var.a;
                            vib.b("Unexpected response code %d for %s", Integer.valueOf(i3), str);
                            if (bArrD != null) {
                                SystemClock.elapsedRealtime();
                                m07 m07Var = new m07(i3, bArrD, false, listUnmodifiableList);
                                if (i3 != 401 && i3 != 403) {
                                    if (i3 >= 400 && i3 <= 499) {
                                        throw new ClientError(m07Var);
                                    }
                                    if (i3 < 500 || i3 > 599) {
                                        throw new ServerError(m07Var);
                                    }
                                    throw new ServerError(m07Var);
                                }
                                a("auth", jz0Var, new AuthFailureError(m07Var));
                            } else {
                                a("network", jz0Var, new NetworkError());
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bArrD = null;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bArrD = null;
                }
            } catch (MalformedURLException e4) {
                gha.l(str, e4, "Bad URL ");
                return null;
            } catch (SocketTimeoutException unused) {
                a("socket", jz0Var, new TimeoutError());
            }
        }
    }
}
