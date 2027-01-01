package com.vungle.ads.internal.signals;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.s3;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.f94;
import defpackage.fj5;
import defpackage.mq5;
import defpackage.wq8;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j {
    public final Context a;
    public final fj5 b;
    public long c;
    public long d;
    public long e;
    public int f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f2549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f2550i;
    public final Lazy j;
    public com.vungle.ads.internal.session.b k;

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
    public j(Context context) {
        context.getClass();
        this.a = context;
        this.b = mq5.a(e.a);
        this.d = System.currentTimeMillis();
        this.f = -1;
        this.f2550i = new ConcurrentHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.j = kotlin.a.a(lazyThreadSafetyMode, new g(context));
        e();
        this.g = c().a("vungle_signal_session_creation_time", -1L);
        f();
        this.f2549h = new c(this.f);
        com.vungle.ads.internal.session.b bVar = new com.vungle.ads.internal.session.b(context, this.f2549h.a(), a(kotlin.a.a(lazyThreadSafetyMode, new h(context))), b(kotlin.a.a(lazyThreadSafetyMode, new i(context))));
        this.k = bVar;
        this.f2549h.a(bVar.b());
        boolean z = u.a;
        t.a("SignalManager", new d(this));
        try {
            this.f2549h.a(!com.vungle.ads.internal.platform.e.a() ? 1 : 0);
            this.f2549h.e(com.vungle.ads.internal.platform.e.f(context) ? 1 : 0);
            this.f2549h.c(com.vungle.ads.internal.platform.e.d(context) ? 1 : 0);
            this.f2549h.d(com.vungle.ads.internal.platform.e.c(context));
            this.f2549h.b(com.vungle.ads.internal.platform.e.e(context) ? 1 : 0);
        } catch (Exception e) {
            boolean z2 = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to collect device signals: ");
            sbA.append(e.getLocalizedMessage());
            t.b("SignalManager", sbA.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[PHI: r1
      0x0044: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:19:0x004e, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    public final void a(Context context, m mVar) {
        int i2;
        Configuration configuration;
        mVar.getClass();
        this.f2549h.b().clear();
        this.f2549h.b().add(mVar);
        int i3 = 0;
        m mVar2 = (m) this.f2549h.b().get(0);
        if (context == null) {
            context = this.a;
        }
        Resources resources = context.getResources();
        Integer numValueOf = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        if (numValueOf == null) {
            if (numValueOf != null) {
                i2 = 1;
                if (numValueOf.intValue() == 1) {
                    i3 = i2;
                }
            }
            if (numValueOf != null || numValueOf.intValue() != 0) {
                i3 = -1;
            }
        } else {
            i2 = 2;
            if (numValueOf.intValue() == 2) {
                i3 = i2;
            } else {
                if (numValueOf != null) {
                    i2 = 1;
                    if (numValueOf.intValue() == 1) {
                        i3 = i2;
                    }
                }
                if (numValueOf != null) {
                    i3 = -1;
                } else {
                    i3 = -1;
                }
            }
        }
        mVar2.a(i3);
    }

    public final void b(String str) {
        if (str == null || str.length() == 0 || this.f2549h.d.isEmpty()) {
            return;
        }
        ((m) this.f2549h.d.get(0)).c = str;
    }

    public final FilePreferences c() {
        return (FilePreferences) this.j.getValue();
    }

    public final String d() {
        return this.f2549h.b;
    }

    public final void e() {
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.a(new f(this));
    }

    public final void f() {
        if (this.f == -1) {
            this.f = c().a("vungle_signal_session_count", 0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.g;
        long j2 = jCurrentTimeMillis - j;
        if (j < 0 || j2 >= 86400000) {
            this.f = 1;
            c().b("vungle_signal_session_creation_time", jCurrentTimeMillis);
            this.g = jCurrentTimeMillis;
        } else {
            this.f++;
        }
        c().b("vungle_signal_session_count", this.f);
        c().b();
    }

    public static final PathProvider b(Lazy lazy) {
        return (PathProvider) lazy.getValue();
    }

    public final void b(s3 s3Var) {
        s3Var.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.t()) {
            return;
        }
        this.k.b(s3Var);
    }

    public final c b() {
        return this.f2549h;
    }

    public static final com.vungle.ads.internal.executor.a a(Lazy lazy) {
        return (com.vungle.ads.internal.executor.a) lazy.getValue();
    }

    public final synchronized m a(String str) {
        long jCurrentTimeMillis;
        Long l;
        try {
            str.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
            l = this.f2550i.containsKey(str) ? (Long) this.f2550i.get(str) : null;
            this.f2550i.put(str, Long.valueOf(jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
        return new m(l, jCurrentTimeMillis);
    }

    public final void a(s3 s3Var) {
        s3Var.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.t()) {
            return;
        }
        this.k.a(s3Var);
    }

    public final String a() {
        this.f2549h.e = (System.currentTimeMillis() + this.e) - this.d;
        try {
            fj5 fj5Var = this.b;
            return "2:".concat(fj5Var.b(f94.H(fj5Var.b, wq8.c(c.class)), this.f2549h));
        } catch (Throwable unused) {
            return null;
        }
    }
}
