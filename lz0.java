package defpackage;

import android.app.Application;
import android.os.AsyncTask;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.newleaf.app.android.victor.deeplink.c;
import com.newleaf.app.android.victor.deeplink.d;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lz0 extends AsyncTask {
    public int a;
    public int b;
    public String c;
    public String d;
    public Application e;
    public kz0 f;
    public c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kw3 f3608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3609i;

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        m07 m07Var;
        kz0 kz0Var = new kz0(this, this.c, this.d, this.a, this.e);
        this.f = kz0Var;
        String str = kz0Var.c;
        if (str == null || str.isEmpty()) {
            return null;
        }
        kz0 kz0Var2 = this.f;
        kz0Var2.getClass();
        cv8 cv8Var = new cv8();
        cv8Var.a = false;
        String str2 = String.format(Locale.US, "%.6f", Double.valueOf((Calendar.getInstance().getTimeInMillis() / 1000.0d) - ((double) kz0Var2.p)));
        StringBuilder sb = new StringBuilder("https://www.googleadservices.com/pagead/conversion/app/1.0?dev_token=");
        sb.append(kz0Var2.a);
        sb.append("&link_id=");
        sb.append(kz0Var2.b);
        sb.append("&app_event_type=first_open&rdid=");
        sb.append(kz0Var2.c);
        sb.append("&id_type=advertisingid&lat=");
        sb.append(kz0Var2.d);
        sb.append("&app_version=");
        sb.append(kz0Var2.e);
        sb.append("&os_version=");
        sb.append(kz0Var2.f);
        sb.append("&sdk_version=");
        jz0 jz0Var = new jz0(ij6.q(sb, kz0Var2.g, "&timestamp=", str2), cv8Var, cv8Var);
        tv8 tv8Var = new tv8(new hv2(new File(kz0Var2.f3540i.getCacheDir(), "volley")), new ei0(new ql4(11)));
        mx0 mx0Var = (mx0) tv8Var.f4236i;
        if (mx0Var != null) {
            mx0Var.e = true;
            mx0Var.interrupt();
        }
        for (lz6 lz6Var : (lz6[]) tv8Var.f4235h) {
            if (lz6Var != null) {
                lz6Var.e = true;
                lz6Var.interrupt();
            }
        }
        mx0 mx0Var2 = new mx0((PriorityBlockingQueue) tv8Var.c, (PriorityBlockingQueue) tv8Var.d, (hv2) tv8Var.e, (wt9) tv8Var.g);
        tv8Var.f4236i = mx0Var2;
        mx0Var2.start();
        for (int i2 = 0; i2 < ((lz6[]) tv8Var.f4235h).length; i2++) {
            lz6 lz6Var2 = new lz6((PriorityBlockingQueue) tv8Var.d, (ei0) tv8Var.f, (hv2) tv8Var.e, (wt9) tv8Var.g);
            ((lz6[]) tv8Var.f4235h)[i2] = lz6Var2;
            lz6Var2.start();
        }
        jz0Var.f3447h = tv8Var;
        synchronized (((HashSet) tv8Var.b)) {
            ((HashSet) tv8Var.b).add(jz0Var);
        }
        jz0Var.g = Integer.valueOf(((AtomicInteger) tv8Var.a).incrementAndGet());
        jz0Var.a("add-to-queue");
        if (jz0Var.f3448i) {
            ((PriorityBlockingQueue) tv8Var.c).add(jz0Var);
        } else {
            ((PriorityBlockingQueue) tv8Var.d).add(jz0Var);
        }
        try {
            kz0Var2.b(new JSONObject((String) cv8Var.get(kz0Var2.m, TimeUnit.MILLISECONDS)));
            return null;
        } catch (InterruptedException e) {
            kz0.a(e);
            return null;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof TimeoutError) && !(cause instanceof NetworkError) && !(cause instanceof NoConnectionError) && (cause instanceof ClientError) && (m07Var = ((VolleyError) cause).networkResponse) != null && m07Var.a == 400) {
                try {
                    JSONArray jSONArray = new JSONObject(new String(m07Var.b, c94.w(m07Var.c))).getJSONArray("errors");
                    if (jSONArray.length() != 0) {
                        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                            if (jSONArray.get(i3).toString().equals("timestamp_invalid")) {
                                int i4 = kz0Var2.o;
                                int[] iArr = kz0Var2.n;
                                int i5 = i4 <= iArr.length - 1 ? iArr[i4] : 3;
                                kz0Var2.o = i4 + 1;
                                kz0Var2.p = i5;
                                break;
                            }
                        }
                    }
                } catch (UnsupportedEncodingException e3) {
                    kz0.a(e3);
                } catch (JSONException e4) {
                    kz0.a(e4);
                }
            }
            kz0.a(e2);
            return null;
        } catch (TimeoutException e5) {
            kz0.a(e5);
            return null;
        } catch (JSONException e6) {
            kz0.a(e6);
            return null;
        } catch (Exception e7) {
            kz0.a(e7);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        String str;
        kz0 kz0Var = this.f;
        int i2 = this.b;
        kz0Var.getClass();
        if (i2 <= 0 || i2 >= 365 || !kz0Var.l) {
            str = null;
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.add(6, 0 - i2);
            if (calendar.getTime().getTime() > kz0Var.k * 1000.0d) {
                str = null;
            } else {
                str = kz0Var.j;
            }
        }
        if (str == null || str.isEmpty()) {
            d.d((d) this.f3608h.b, "gp_end", jl5.h("GoogleUac fail = ", ""), null, 4);
        } else {
            this.g.a(this.f3609i);
        }
    }
}
