package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.u0;
import defpackage.do3;
import defpackage.dv9;
import java.net.URI;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class p extends f implements com.mbridge.msdk.foundation.same.task.a.InterfaceC0239a {
    private g b;
    private JumpLoaderResult c;
    private boolean e;
    private Context f;
    private com.mbridge.msdk.foundation.same.task.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.click.entity.a f1188h;
    private boolean d = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f1189i = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements k {
        public a() {
        }

        @Override // com.mbridge.msdk.click.k
        public void a(JumpLoaderResult jumpLoaderResult) {
            p.this.c = jumpLoaderResult;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.this.b != null) {
                boolean zIsSuccess = p.this.c.isSuccess();
                p pVar = p.this;
                if (zIsSuccess) {
                    pVar.b.a(p.this.c);
                } else {
                    pVar.b.a(p.this.c, p.this.c.getMsg());
                }
            }
        }
    }

    public p(Context context) {
        this.f = context;
        this.g = new com.mbridge.msdk.foundation.same.task.b(context, 2);
    }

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
    public void a(String str, g gVar, boolean z, String str2, String str3, CampaignEx campaignEx, boolean z2, boolean z3, int i2) {
        com.mbridge.msdk.foundation.same.task.a cVar;
        this.b = gVar;
        this.e = z;
        com.mbridge.msdk.click.entity.b bVar = new com.mbridge.msdk.click.entity.b();
        bVar.a(this.f);
        bVar.c(str);
        bVar.b(z);
        bVar.a(str2);
        bVar.b(str3);
        bVar.a(campaignEx);
        bVar.a(z2);
        bVar.c(z3);
        bVar.a(i2);
        if (str.startsWith("tcp")) {
            l lVar = new l(bVar);
            lVar.a(this.b);
            lVar.a(new a());
            cVar = lVar;
        } else {
            cVar = new c(this.f, str, str2, str3, campaignEx, z2, z3, i2);
        }
        this.g.b(cVar, this);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c extends com.mbridge.msdk.foundation.same.task.a {
        private final Context b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;
        private boolean g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1190h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1191i;
        private final Semaphore a = new Semaphore(0);
        private o.f j = new a();

        public c(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z, boolean z2, int i2) {
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = z;
            this.f1190h = z2;
            this.f1191i = i2;
        }

        private JumpLoaderResult a(String str, boolean z, boolean z2, CampaignEx campaignEx, int i2) {
            String scheme;
            String str2;
            String scheme2 = "";
            if (p.this.e) {
                String strA = com.mbridge.msdk.setting.b.a(this.b, str);
                if (!TextUtils.isEmpty(strA)) {
                    str = do3.i(str, strA);
                }
            }
            if (com.mbridge.msdk.util.b.a()) {
                str = q.a(this.f, str);
            }
            JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
            i iVar = new i();
            try {
                if (b(str)) {
                    str2 = "";
                } else {
                    URI uriCreate = URI.create(str);
                    scheme = uriCreate.getScheme();
                    try {
                        scheme2 = uriCreate.getHost();
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                    str2 = scheme2;
                    scheme2 = scheme;
                }
            } catch (Exception e2) {
                e = e2;
                scheme = "";
            }
            String strA2 = str;
            String host = str2;
            for (int i3 = 0; i3 < 10; i3++) {
                if (!p.this.d) {
                    return null;
                }
                p.this.f1188h = iVar.a(strA2, z, z2, campaignEx);
                if (p.this.f1188h == null) {
                    jumpLoaderResult.setUrl(strA2);
                    jumpLoaderResult.setSuccess(false);
                    jumpLoaderResult.setMsg("request url is invalided");
                    break;
                }
                if (!TextUtils.isEmpty(p.this.f1188h.f1181h)) {
                    jumpLoaderResult.setUrl(strA2);
                    jumpLoaderResult.setExceptionMsg(p.this.f1188h.f1181h);
                    jumpLoaderResult.setType(1);
                    jumpLoaderResult.setHeader(p.this.f1188h.a());
                    jumpLoaderResult.setSuccess(false);
                    if (i3 != 0) {
                        break;
                    }
                    com.mbridge.msdk.click.retry.a.b().a(strA2, p.this.f1188h.f1181h, campaignEx, this.e, z, z2, i2);
                    break;
                }
                jumpLoaderResult.setSuccess(true);
                if (!b(p.this.f1188h.f)) {
                    if (!a(p.this.f1188h.f)) {
                        jumpLoaderResult.setjumpDone(false);
                        jumpLoaderResult.setUrl(strA2);
                        if (i3 != 0) {
                            break;
                        }
                        com.mbridge.msdk.click.retry.a.b().a(strA2, "error code:" + p.this.f1188h.f, campaignEx, this.e, z, z2, i2);
                        break;
                    }
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(strA2);
                    jumpLoaderResult.setContent(p.this.f1188h.g);
                    break;
                }
                jumpLoaderResult.setIs302Jump(true);
                if (TextUtils.isEmpty(p.this.f1188h.a)) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(strA2);
                    break;
                }
                strA2 = p.this.f1188h.a;
                if (b(strA2)) {
                    if (!c(strA2) || TextUtils.isEmpty(scheme2) || TextUtils.isEmpty(host)) {
                        jumpLoaderResult.setjumpDone(true);
                        jumpLoaderResult.setUrl(strA2);
                        break;
                    }
                    strA2 = dv9.k(scheme2, "://", host, strA2);
                    host = null;
                    scheme2 = null;
                } else if (!b(strA2)) {
                    try {
                        URI uriCreate2 = URI.create(strA2);
                        scheme2 = uriCreate2.getScheme();
                        host = uriCreate2.getHost();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                if (a(strA2)) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(strA2);
                    break;
                }
                if (p.this.e) {
                    String strA3 = com.mbridge.msdk.setting.b.a(this.b, strA2);
                    if (!TextUtils.isEmpty(strA3)) {
                        strA2 = do3.i(strA2, strA3);
                    }
                }
                if (com.mbridge.msdk.util.b.a()) {
                    strA2 = q.a(this.f, strA2);
                }
            }
            return jumpLoaderResult;
        }

        private boolean b(int i2) {
            return i2 == 301 || i2 == 302 || i2 == 307;
        }

        private boolean c(String str) {
            return str.startsWith("/");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d(String str) {
            return q.a(str, this.f, p.this.c);
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void runTask() {
            if (p.this.b != null) {
                p.this.b.b(null);
            }
            p.this.c = new JumpLoaderResult();
            p.this.c.setUrl(this.c);
            p.this.c = a(this.c, this.g, this.f1190h, this.f, this.f1191i);
            if (!TextUtils.isEmpty(p.this.c.getExceptionMsg())) {
                p.this.c.setSuccess(true);
            }
            if (p.this.d && p.this.c.isSuccess()) {
                if (p.this.f1188h != null) {
                    p.this.c.setStatusCode(p.this.f1188h.f);
                }
                q.a(this.f, p.this.c, p.this.f1188h, this.d, this.e, this.b, this.j, this.a);
            }
        }

        private boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void pauseTask(boolean z) {
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public class a implements o.f {
            public a() {
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(int i2, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    p.this.c.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    p.this.c.setContent(str3);
                }
                c.this.d(str);
                a();
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean b(String str) {
                return false;
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean c(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(String str, boolean z, String str2) {
                c.this.d(str);
                p.this.c.setContent(str2);
                a();
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean a(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            private void a() {
                synchronized (p.this) {
                    p.this.c.setSuccess(true);
                    c.this.a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.a.release();
        }

        private boolean a(int i2) {
            return i2 == 200;
        }

        private boolean a(String str) {
            return u0.a.b(str);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.task.a.InterfaceC0239a
    public void a(com.mbridge.msdk.foundation.same.task.a.b bVar) {
        if (bVar == com.mbridge.msdk.foundation.same.task.a.b.FINISH && this.d) {
            this.f1189i.post(new b());
        }
    }
}
