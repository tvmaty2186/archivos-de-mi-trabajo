package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.tools.m0;
import defpackage.jl5;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class n {
    public static int N = 1;
    public static int O;
    private String A;
    private String B;
    private int C;
    private String D;
    private String E;
    private String G;
    private String H;
    private String I;
    private int J;
    private long K;
    private String L;
    private int M;
    private String b;
    private int c;
    private int e;
    private String f;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1350i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private int p;
    private String q;
    private String r;
    private String s;
    private int u;
    private String v;
    private String w;
    private String x;
    private String y;
    private String z;
    private Map<String, String> a = null;
    private int d = 0;
    private int t = 0;
    private int F = 0;

    public n(Context context, CampaignEx campaignEx, int i2, String str, long j, int i3) {
        if (i3 == 1 || i3 == 287 || i3 == 94) {
            this.q = "m_download_end";
        } else if (i3 == 95) {
            this.q = "2000025";
        }
        int iS = m0.s(context);
        this.u = iS;
        this.v = m0.a(context, iS);
        this.J = campaignEx.getVideoLength();
        this.y = campaignEx.getRequestId();
        this.z = campaignEx.getRequestIdNotice();
        if (!TextUtils.isEmpty(this.w)) {
            try {
                this.w = URLEncoder.encode(campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl(), "utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.C = i2;
        this.f1350i = str;
        this.K = j == 0 ? campaignEx.getVideoSize() : j;
    }

    public String A() {
        return this.H;
    }

    public String B() {
        return this.I;
    }

    public int C() {
        return this.J;
    }

    public long D() {
        return this.K;
    }

    public String E() {
        return this.L;
    }

    public int F() {
        return this.M;
    }

    public String a(String str, String str2) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(str) && (map = this.a) != null) {
            try {
                String str3 = map.get(str);
                if (!TextUtils.isEmpty(str3)) {
                    return str3;
                }
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.a == null) {
            this.a = new HashMap();
        }
        try {
            this.a.put(str, str2);
        } catch (Exception unused) {
        }
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.g = URLEncoder.encode(str);
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        return this.f1349h;
    }

    public void g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.k = URLEncoder.encode(str, "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String h() {
        return this.j;
    }

    public void i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.o = URLEncoder.encode(str, "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void j(String str) {
        this.q = str;
    }

    public String k() {
        return this.m;
    }

    public void l(String str) {
        this.v = str;
    }

    public void m(String str) {
        this.x = str;
    }

    public String n() {
        return this.q;
    }

    public void o(String str) {
        this.z = str;
    }

    public void p(String str) {
        this.A = str;
    }

    public int q() {
        return this.u;
    }

    public String r() {
        return this.v;
    }

    public String s() {
        return this.w;
    }

    public void t(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.G = URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RewardReportData [key=");
        sb.append(this.q);
        sb.append(", networkType=");
        sb.append(this.u);
        sb.append(", isCompleteView=");
        sb.append(this.p);
        sb.append(", watchedMillis=");
        sb.append(this.M);
        sb.append(", videoLength=");
        sb.append(this.J);
        sb.append(", offerUrl=");
        sb.append(this.w);
        sb.append(", reason=");
        sb.append(this.x);
        sb.append(", result=");
        sb.append(this.C);
        sb.append(", duration=");
        sb.append(this.f1350i);
        sb.append(", videoSize=");
        return jl5.g(this.K, "]", sb);
    }

    public void u(String str) {
        this.I = str;
    }

    public void v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.L = URLEncoder.encode(str, "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String w() {
        return this.A;
    }

    public int x() {
        return this.C;
    }

    public int y() {
        return this.F;
    }

    public String z() {
        return this.G;
    }

    public void d(String str) {
        this.f1349h = str;
    }

    public void e(String str) {
        this.f1350i = str;
    }

    public void f(String str) {
        this.j = str;
    }

    public void h(String str) {
        this.l = str;
    }

    public String j() {
        return this.l;
    }

    public void k(String str) {
        this.s = str;
    }

    public String l() {
        return this.o;
    }

    public int m() {
        return this.p;
    }

    public void n(String str) {
        this.y = str;
    }

    public String o() {
        return this.r;
    }

    public int p() {
        return this.t;
    }

    public void q(String str) {
        this.B = str;
    }

    public void r(String str) {
        this.D = str;
    }

    public void s(String str) {
        this.E = str;
    }

    public String u() {
        return this.y;
    }

    public void d(int i2) {
        this.C = i2;
    }

    public void e(int i2) {
        this.F = i2;
    }

    public void c(int i2) {
        this.u = i2;
    }

    public int c() {
        return this.e;
    }

    public String g() {
        return this.f1350i;
    }

    public String i() {
        return this.k;
    }

    public String t() {
        return TextUtils.isEmpty(this.x) ? "" : this.x;
    }

    public String v() {
        return this.z;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(int i2) {
        this.c = i2;
    }

    public String a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public void b(int i2) {
        this.t = i2;
    }

    public void b(String str) {
        this.f = str;
    }

    public n() {
    }

    public n(String str, int i2, String str2, String str3, String str4) {
        this.q = str;
        this.v = str4;
        this.u = i2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.w = URLEncoder.encode(str2, "utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.x = str3;
    }

    public n(String str, int i2, int i3, String str2, int i4, String str3, int i5, String str4) {
        this.q = str;
        this.u = i2;
        this.v = str4;
        this.J = i3;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.w = URLEncoder.encode(str2, "utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.C = i4;
        this.f1350i = str3;
        this.K = i5;
    }

    public n(String str, int i2, int i3, int i4, int i5, String str2, String str3, int i6, String str4, int i7, String str5) {
        this.q = str;
        this.u = i2;
        this.v = str5;
        this.p = i3;
        this.M = i4;
        this.J = i5;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.w = URLEncoder.encode(str2, "utf-8");
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.x = str3;
        this.C = i6;
        this.f1350i = str4;
        this.K = i7;
    }

    public n(String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7) {
        this.q = str;
        this.m = str2;
        this.H = str3;
        this.r = str4;
        this.I = str5;
        this.f = str6;
        this.u = i2;
        this.v = str7;
    }

    public n(String str) {
        this.n = str;
    }

    public n(String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.q = str;
        this.C = i2;
        this.f1350i = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.k = URLEncoder.encode(str3, "utf-8");
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.f = str4;
        this.I = str5;
        this.x = str6;
        this.j = str7;
        if (Integer.valueOf(str2).intValue() > com.mbridge.msdk.foundation.same.a.L) {
            this.C = 2;
        }
    }

    public n(String str, String str2, String str3, String str4, String str5, int i2) {
        this.q = str;
        this.f = str2;
        this.y = str3;
        this.z = str4;
        this.I = str5;
        this.u = i2;
    }

    public n(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6) {
        this.q = str;
        this.f = str2;
        this.y = str3;
        this.z = str4;
        this.I = str5;
        this.u = i2;
        this.x = str6;
        this.e = i3;
    }
}
