package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.cms.ad.sdk.api.Const;
import com.pgl.ssdk.a4;
import com.pgl.ssdk.aa;
import com.pgl.ssdk.ab;
import com.pgl.ssdk.ac;
import com.pgl.ssdk.ad;
import com.pgl.ssdk.ae;
import com.pgl.ssdk.af;
import com.pgl.ssdk.ag;
import com.pgl.ssdk.ah;
import com.pgl.ssdk.ai;
import com.pgl.ssdk.aj;
import com.pgl.ssdk.ak;
import com.pgl.ssdk.al;
import com.pgl.ssdk.am;
import com.pgl.ssdk.an;
import com.pgl.ssdk.ao;
import com.pgl.ssdk.ar;
import com.pgl.ssdk.av;
import com.pgl.ssdk.aw;
import com.pgl.ssdk.ax;
import com.pgl.ssdk.ay;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import com.pgl.ssdk.f;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.x;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import com.vungle.ads.internal.protos.Sdk;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static volatile b a = null;
    private static boolean b = false;
    private static Map<String, Object> c = null;
    private static int d = 1;
    private static av.a e;
    public Context f;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f2444i;
    private String j = null;
    private String k = null;
    public int l = 1;
    public int m = 0;
    public boolean n = true;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    public class RunnableC0400b implements Runnable {
        final /* synthetic */ String a;

        public RunnableC0400b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.a) && this.a.equals(PglSSManager.REPORT_SCENE_ADSHOW)) {
                ab.b(b.this.f);
            }
            al.a(b.this.f).a();
            aa.b(b.this.f);
        }
    }

    private b(Context context, String str) {
        this.f = context;
        this.g = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void b(String str) {
        int iIntValue;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                switch (next.hashCode()) {
                    case -417749689:
                        if (next.equals("touch_trace_enabled") && (obj instanceof Boolean)) {
                            y.g = ((Boolean) obj).booleanValue();
                        }
                        break;
                    case -257777372:
                        if (next.equals("init_prob") && (obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue()) >= 0 && iIntValue <= 100) {
                            this.m = iIntValue;
                        }
                        break;
                    case -93508180:
                        if (next.equals("autoctl_detect_enable") && (obj instanceof Boolean)) {
                            ak.b = ((Boolean) obj).booleanValue();
                        }
                        break;
                    case 449342513:
                        if (next.equals("craw_ratio") && (obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                            f.b = ((Integer) obj).intValue();
                        }
                        break;
                    case 944591168:
                        if (next.equals("report_ratio") && (obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                            this.l = ((Integer) obj).intValue();
                        }
                        break;
                    case 1286849298:
                        if (next.equals("app_switch") && (obj instanceof Boolean)) {
                            this.n = ((Boolean) obj).booleanValue();
                        }
                        break;
                }
            }
        } catch (JSONException unused) {
        }
    }

    private void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public static av.a f() {
        return e;
    }

    public Object a(int i2, Object obj) {
        if (i2 == 123) {
            return af.a(this.f);
        }
        if (i2 == 121) {
            return ad.a();
        }
        if (i2 == 122) {
            return ad.b();
        }
        if (i2 == 126) {
            return ad.b(this.f);
        }
        if (i2 == 128) {
            return ad.c(this.f);
        }
        if (i2 == 120) {
            return ac.c();
        }
        if (i2 == 124) {
            return ag.c(this.f);
        }
        if (i2 == 130) {
            return ag.a(this.f);
        }
        if (i2 == 145) {
            return ah.c(this.f);
        }
        if (i2 == 125) {
            return ag.b(this.f);
        }
        if (i2 == 129) {
            return ae.f(this.f);
        }
        if (i2 == 141) {
            return ae.e(this.f);
        }
        if (i2 == 134) {
            return ak.a(this.f).b();
        }
        if (i2 == 140) {
            return al.a(this.f).e();
        }
        if (i2 == 144) {
            return al.a(this.f).d();
        }
        if (i2 == 133) {
            return a(obj);
        }
        if (i2 == 135) {
            return v.g();
        }
        if (i2 == 201) {
            return ad.a(this.f);
        }
        if (i2 == 202) {
            return ad.c();
        }
        if (i2 == 236) {
            return ax.a((String) obj);
        }
        if (i2 == 142) {
            return ab.g(this.f);
        }
        if (i2 == 143) {
            return ah.a(this.f);
        }
        if (i2 == 146) {
            return v.c();
        }
        if (i2 == 147) {
            return Boolean.valueOf(ab.j(this.f));
        }
        if (i2 == 148) {
            return u.b(this.f);
        }
        if (i2 == 149) {
            return w.a(this.f);
        }
        if (i2 == 150) {
            return Integer.valueOf(x.a(this.f));
        }
        if (i2 == 151) {
            return w.a();
        }
        if (i2 == 161) {
            return Boolean.valueOf(v.h());
        }
        if (i2 == 163) {
            return aj.a();
        }
        if (i2 == 169) {
            return Boolean.valueOf(aa.a(this.f));
        }
        if (i2 == 170) {
            return Integer.valueOf(y.b((String) obj));
        }
        if (i2 == 203) {
            return ab.b();
        }
        if (i2 == 205) {
            return Integer.valueOf(ab.k(this.f));
        }
        if (i2 == 204) {
            return Integer.valueOf(ae.a(this.f));
        }
        if (i2 == 206) {
            return ah.b(this.f);
        }
        return null;
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.j)) {
            this.j = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
        }
    }

    public synchronized void d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.k = str;
            a4.b();
        }
    }

    public String g() {
        return a4.a();
    }

    public void h() {
        a4.a(this.f, this.g);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ay.a(aw.a(this.f, "pgl_init_report", 0L), jCurrentTimeMillis)) {
            int i2 = a.m;
            if ((i2 > 0 && i2 < 100 && Math.random() * 100.0d < i2) || i2 == 100) {
                a("Start", null, TextUtils.isEmpty(a4.a()) ? 10000L : 0L);
            }
        } else {
            a("Start", null, TextUtils.isEmpty(a4.a()) ? 10000L : 0L);
            aw.b(this.f, "pgl_init_report", jCurrentTimeMillis);
        }
        a("Start");
        if (this.n) {
            ar.a(new a(), Const.REPORT_TIME_INTERVAL);
        }
    }

    public static b e() {
        return a;
    }

    public static String c() {
        b bVarE = e();
        if (bVarE == null || TextUtils.isEmpty(bVarE.k)) {
            return null;
        }
        return bVarE.k;
    }

    public static int d() {
        return d;
    }

    private void b(Context context) {
        if (context == null || b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.g);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.f2443h));
            StringBuilder sb = new StringBuilder();
            sb.append(ab.h(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb.toString());
            com.pgl.ssdk.ces.a.meta(152, null, ab.i(context));
            com.pgl.ssdk.ces.a.meta(AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, null, ab.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, ab.f(context));
            com.pgl.ssdk.ces.a.meta(107, null, ab.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, ab.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, ab.d());
            com.pgl.ssdk.ces.a.meta(110, null, ab.c());
            com.pgl.ssdk.ces.a.meta(115, null, this.f2444i);
            b = true;
        } catch (Throwable unused) {
        }
    }

    public static String b() {
        if (e() != null) {
            return e().j;
        }
        return null;
    }

    public static b a(Context context, String str, int i2, int i3, String str2) {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        if (context == null) {
                            context = ab.a().getApplicationContext();
                        }
                        if (context == null) {
                            d = 4;
                            return null;
                        }
                        a(i2);
                        av.a aVarB = av.b(context, "nms");
                        if (aVarB != null) {
                            d = aVarB.a;
                            e = aVarB;
                            return null;
                        }
                        b bVar = new b(context, str);
                        a = bVar;
                        bVar.f2443h = i3;
                        a.f2444i = str2;
                        a.b(context);
                        a.e(a(context));
                        z.a(context);
                        d = 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static String a() {
        if (e() != null) {
            return e().g;
        }
        return null;
    }

    private static String a(Context context) {
        String strA = aw.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        aw.b(context, "iid", string);
        return string;
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = c) == null || map.isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        try {
            return new JSONObject(c).toString();
        } catch (Exception unused) {
            return JsonUtils.EMPTY_JSON;
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.f, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public static void a(int i2) {
        an.a(i2);
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.f);
    }

    public void a(String str) {
        ar.b(new RunnableC0400b(str));
    }

    public void a(String str, String str2, String str3, String str4) {
        c(str2);
        d(str4);
        try {
            h();
        } catch (Throwable unused) {
        }
    }

    public void a(String str, Map<String, Object> map, long j) {
        try {
            ar.a(new ao(this.f, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, new Object[]{str, map}), j);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            if (!map.isEmpty()) {
                try {
                    for (String str : map.keySet()) {
                        Object obj = map.get(str);
                        if (obj != null) {
                            switch (str.hashCode()) {
                                case -2021683300:
                                    if (!str.equals(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST)) {
                                        continue;
                                    } else if (obj instanceof String) {
                                        an.a((String) obj);
                                    }
                                    break;
                                case -1195280656:
                                    if (!str.equals(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR)) {
                                        continue;
                                    } else if (obj instanceof String) {
                                        b((String) obj);
                                    }
                                    break;
                                case 156851746:
                                    if (!str.equals(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS)) {
                                        continue;
                                    } else if (obj instanceof Set) {
                                        Set set = (Set) obj;
                                        com.pgl.ssdk.ces.a.meta(165, null, Boolean.valueOf(set.contains("boot")));
                                        com.pgl.ssdk.ces.a.meta(166, null, Boolean.valueOf(set.contains("mnc")));
                                        com.pgl.ssdk.ces.a.meta(167, null, Boolean.valueOf(set.contains("mcc")));
                                    }
                                    break;
                                case 398905722:
                                    if (!str.equals(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ)) {
                                        continue;
                                    } else if (obj instanceof String) {
                                        String strA = ai.a((String) obj);
                                        if (!TextUtils.isEmpty(strA)) {
                                            com.pgl.ssdk.ces.a.meta(159, null, strA);
                                        }
                                    }
                                    break;
                                case 485444716:
                                    if (!str.equals(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC)) {
                                        continue;
                                    } else if (obj instanceof String) {
                                        an.b((String) obj);
                                    }
                                    break;
                                case 500804551:
                                    if (!str.equals(PglSSConfig.CUSTOMINFO_KEY_IPV6)) {
                                        continue;
                                    } else if (obj instanceof String) {
                                        String str2 = (String) obj;
                                        if (!TextUtils.isEmpty(str2)) {
                                            am.a(str2);
                                        }
                                    }
                                    break;
                                case 897152865:
                                    if (!str.equals(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP)) {
                                        continue;
                                    } else if (obj instanceof Set) {
                                        try {
                                            an.a((Set<String>) obj);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    break;
                                default:
                                    continue;
                            }
                            throw th;
                        }
                    }
                    if (c == null) {
                        c = new HashMap();
                    }
                    c.putAll(map);
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
