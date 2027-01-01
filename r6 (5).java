package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import defpackage.jl5;
import defpackage.js1;
import defpackage.zg0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r6 extends n5 implements r0.e {
    private final com.applovin.impl.sdk.network.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r0.e f632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i6.b f633i;
    private c5 j;
    private c5 k;
    private String l;
    protected r0.b m;

    public r6(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar, boolean z) {
        super("TaskRepeatRequest", lVar, z);
        this.f633i = i6.b.OTHER;
        if (aVar == null) {
            zg0.p("No request specified");
            throw null;
        }
        a(aVar.f());
        this.g = aVar;
        this.m = new r0.b();
        this.f632h = new a(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c5 c5Var) {
        if (c5Var != null) {
            b().q0().a(c5Var, c5Var.a());
        }
    }

    private void e() {
        if (((Boolean) this.a.a(c5.D3)).booleanValue() && b().x().a(StringUtils.getHostAndPath(this.g.f()))) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.d(this.b, "Swapping primary endpoint with backup endpoint " + this.g.a());
            }
            String strF = this.g.f();
            com.applovin.impl.sdk.network.a aVar = this.g;
            aVar.b(aVar.a());
            this.g.a(strF);
        }
    }

    public abstract void a(String str, int i2, String str2, Object obj);

    public abstract void a(String str, Object obj, int i2);

    @Override // java.lang.Runnable
    public void run() {
        r0 r0VarX = b().x();
        if (!b().H0() && !b().E0()) {
            com.applovin.impl.sdk.p.h("AppLovinSdk", "AppLovin SDK is disabled");
            a(this.g.f(), -22, null, null);
            return;
        }
        e();
        if (!StringUtils.isValidString(this.g.f()) || this.g.f().length() < 4) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Task has an invalid or null request endpoint.");
            }
            a(this.g.f(), AppLovinErrorCodes.INVALID_URL, null, null);
        } else {
            if (TextUtils.isEmpty(this.g.h())) {
                this.g.c(this.g.b() != null ? "POST" : "GET");
            }
            r0VarX.a(this.g, this.m, this.f632h);
        }
    }

    public void b(c5 c5Var) {
        this.k = c5Var;
    }

    public void c(c5 c5Var) {
        this.j = c5Var;
    }

    public void a(i6.b bVar) {
        this.f633i = bVar;
    }

    public r6(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar) {
        this(aVar, lVar, false);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements r0.e {
        final /* synthetic */ com.applovin.impl.sdk.l a;

        public a(com.applovin.impl.sdk.l lVar) {
            this.a = lVar;
        }

        @Override // com.applovin.impl.r0.e
        public void a(String str, int i2, String str2, Object obj) {
            long jK;
            boolean z = false;
            boolean z2 = i2 < 200 || i2 >= 500;
            boolean z3 = i2 == 429;
            boolean z4 = i2 != -1009 || r6.this.g.q();
            boolean z5 = (i2 == -900 || i2 == -1000) ? false : true;
            if (!z4 || !z5 || (!z2 && !z3 && !r6.this.g.p())) {
                r6 r6Var = r6.this;
                r6Var.a(r6Var.g.f(), i2, str2, obj);
                return;
            }
            String strA = r6.this.g.a();
            if (r6.this.g.j() <= 0) {
                if (strA == null || !strA.equals(r6.this.g.f())) {
                    r6 r6Var2 = r6.this;
                    r6Var2.a(r6Var2.j);
                } else {
                    r6 r6Var3 = r6.this;
                    r6Var3.a(r6Var3.k);
                }
                r6 r6Var4 = r6.this;
                r6Var4.a(r6Var4.g.f(), i2, str2, obj);
                return;
            }
            com.applovin.impl.sdk.p pVar = r6.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                r6 r6Var5 = r6.this;
                com.applovin.impl.sdk.p pVar2 = r6Var5.c;
                String str3 = r6Var5.b;
                StringBuilder sbM = js1.m(i2, "Unable to send request due to server failure (code ", "). ");
                sbM.append(r6.this.g.j());
                sbM.append(" attempts left, retrying in ");
                pVar2.k(str3, jl5.g(((long) r6.this.g.k()) / 1000, " seconds...", sbM));
            }
            int iJ = r6.this.g.j() - 1;
            r6.this.g.a(iJ);
            if (iJ == 0) {
                r6 r6Var6 = r6.this;
                r6Var6.a(r6Var6.j);
                if (StringUtils.isValidString(strA) && strA.length() >= 4) {
                    com.applovin.impl.sdk.p pVar3 = r6.this.c;
                    if (com.applovin.impl.sdk.p.a()) {
                        r6 r6Var7 = r6.this;
                        r6Var7.c.d(r6Var7.b, "Switching to backup endpoint ".concat(strA));
                    }
                    r6 r6Var8 = r6.this;
                    r6Var8.l = r6Var8.g.f();
                    r6.this.g.b(strA);
                    z = true;
                }
            }
            if (((Boolean) this.a.a(c5.q3)).booleanValue() && z) {
                jK = 0;
            } else {
                boolean zN = r6.this.g.n();
                r6 r6Var9 = r6.this;
                if (zN) {
                    jK = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, r6Var9.g.c()));
                } else {
                    jK = r6Var9.g.k();
                }
            }
            i6 i6VarS0 = this.a.s0();
            r6 r6Var10 = r6.this;
            i6VarS0.a(r6Var10, r6Var10.f633i, jK);
        }

        @Override // com.applovin.impl.r0.e
        public void a(String str, Object obj, int i2) {
            r6.this.b().x().b(r6.this.l);
            r6.this.g.a(0);
            r6.this.a(str, obj, i2);
        }
    }
}
