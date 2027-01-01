package defpackage;

import androidx.core.app.NotificationCompat;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y50 implements qb7 {
    public static final y50 a = new y50();
    public static final vk3 b;
    public static final vk3 c;
    public static final vk3 d;
    public static final vk3 e;
    public static final vk3 f;
    public static final vk3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f4609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vk3 f4610i;
    public static final vk3 j;
    public static final vk3 k;
    public static final vk3 l;
    public static final vk3 m;
    public static final vk3 n;
    public static final vk3 o;
    public static final vk3 p;

    static {
        m10 m10VarJ = m10.j();
        m10VarJ.b = 1;
        b = new vk3("projectNumber", v10.o(v10.m(gb8.class, m10VarJ.h())));
        m10 m10VarJ2 = m10.j();
        m10VarJ2.b = 2;
        c = new vk3("messageId", v10.o(v10.m(gb8.class, m10VarJ2.h())));
        m10 m10VarJ3 = m10.j();
        m10VarJ3.b = 3;
        d = new vk3("instanceId", v10.o(v10.m(gb8.class, m10VarJ3.h())));
        m10 m10VarJ4 = m10.j();
        m10VarJ4.b = 4;
        e = new vk3("messageType", v10.o(v10.m(gb8.class, m10VarJ4.h())));
        m10 m10VarJ5 = m10.j();
        m10VarJ5.b = 5;
        f = new vk3("sdkPlatform", v10.o(v10.m(gb8.class, m10VarJ5.h())));
        m10 m10VarJ6 = m10.j();
        m10VarJ6.b = 6;
        g = new vk3(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, v10.o(v10.m(gb8.class, m10VarJ6.h())));
        m10 m10VarJ7 = m10.j();
        m10VarJ7.b = 7;
        f4609h = new vk3("collapseKey", v10.o(v10.m(gb8.class, m10VarJ7.h())));
        m10 m10VarJ8 = m10.j();
        m10VarJ8.b = 8;
        f4610i = new vk3(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, v10.o(v10.m(gb8.class, m10VarJ8.h())));
        m10 m10VarJ9 = m10.j();
        m10VarJ9.b = 9;
        j = new vk3("ttl", v10.o(v10.m(gb8.class, m10VarJ9.h())));
        m10 m10VarJ10 = m10.j();
        m10VarJ10.b = 10;
        k = new vk3("topic", v10.o(v10.m(gb8.class, m10VarJ10.h())));
        m10 m10VarJ11 = m10.j();
        m10VarJ11.b = 11;
        l = new vk3("bulkId", v10.o(v10.m(gb8.class, m10VarJ11.h())));
        m10 m10VarJ12 = m10.j();
        m10VarJ12.b = 12;
        m = new vk3(NotificationCompat.CATEGORY_EVENT, v10.o(v10.m(gb8.class, m10VarJ12.h())));
        m10 m10VarJ13 = m10.j();
        m10VarJ13.b = 13;
        n = new vk3("analyticsLabel", v10.o(v10.m(gb8.class, m10VarJ13.h())));
        m10 m10VarJ14 = m10.j();
        m10VarJ14.b = 14;
        o = new vk3("campaignId", v10.o(v10.m(gb8.class, m10VarJ14.h())));
        m10 m10VarJ15 = m10.j();
        m10VarJ15.b = 15;
        p = new vk3("composerLabel", v10.o(v10.m(gb8.class, m10VarJ15.h())));
    }

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        oj6 oj6Var = (oj6) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.f(b, oj6Var.a);
        rb7Var.g(c, oj6Var.b);
        rb7Var.g(d, oj6Var.c);
        rb7Var.g(e, oj6Var.d);
        rb7Var.g(f, oj6Var.e);
        rb7Var.g(g, oj6Var.f);
        rb7Var.g(f4609h, oj6Var.g);
        rb7Var.d(f4610i, oj6Var.f3813h);
        rb7Var.d(j, oj6Var.f3814i);
        rb7Var.g(k, oj6Var.j);
        rb7Var.f(l, 0L);
        rb7Var.g(m, oj6Var.k);
        rb7Var.g(n, oj6Var.l);
        rb7Var.f(o, 0L);
        rb7Var.g(p, oj6Var.m);
    }
}
