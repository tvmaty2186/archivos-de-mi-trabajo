package com.applovin.impl;

import android.os.Handler;
import defpackage.js1;
import defpackage.qub;
import defpackage.zg0;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c1 {
    private final com.applovin.impl.sdk.p a;
    private final Handler b;
    private final Set c = new HashSet();
    private final AtomicInteger d = new AtomicInteger();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface b {
        void a();

        boolean b();
    }

    public c1(Handler handler, com.applovin.impl.sdk.l lVar) {
        if (handler == null) {
            zg0.p("No handler specified.");
            throw null;
        }
        if (lVar == null) {
            zg0.p("No sdk specified.");
            throw null;
        }
        this.b = handler;
        this.a = lVar.Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(c cVar, int i2) {
        b bVarA = cVar.a();
        if (!bVarA.b()) {
            if (com.applovin.impl.sdk.p.a()) {
                qub.x(new StringBuilder("Ending countdown for "), cVar.c(), this.a, "CountdownManager");
                return;
            }
            return;
        }
        if (this.d.get() != i2) {
            if (com.applovin.impl.sdk.p.a()) {
                this.a.k("CountdownManager", "Killing duplicate countdown from previous generation: " + cVar.c());
                return;
            }
            return;
        }
        try {
            bVarA.a();
            a(cVar, i2);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.a.a("CountdownManager", "Encountered error on countdown step for: " + cVar.c(), th);
            }
            a();
        }
    }

    public void a(String str, long j, b bVar) {
        if (j <= 0) {
            zg0.p("Invalid step specified.");
            return;
        }
        if (this.b == null) {
            zg0.p("No handler specified.");
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            qub.u("Adding countdown: ", str, this.a, "CountdownManager");
        }
        this.c.add(new c(str, j, bVar));
    }

    public void c() {
        if (com.applovin.impl.sdk.p.a()) {
            this.a.a("CountdownManager", "Stopping countdowns...");
        }
        this.d.incrementAndGet();
        this.b.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class c {
        private final String a;
        private final b b;
        private final long c;

        private c(String str, long j, b bVar) {
            this.a = str;
            this.c = j;
            this.b = bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            String str = this.a;
            String str2 = ((c) obj).a;
            if (str != null) {
                return str.equalsIgnoreCase(str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            String str = this.a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CountdownProxy{identifier='");
            sb.append(this.a);
            sb.append("', countdownStepMillis=");
            return js1.j(sb, this.c, '}');
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b a() {
            return this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long b() {
            return this.c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String c() {
            return this.a;
        }
    }

    public void a() {
        if (com.applovin.impl.sdk.p.a()) {
            this.a.a("CountdownManager", "Removing all countdowns...");
        }
        c();
        this.c.clear();
    }

    private void a(final c cVar, final int i2) {
        this.b.postDelayed(new Runnable() { // from class: com.applovin.impl.w8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(cVar, i2);
            }
        }, cVar.b());
    }

    public void b() {
        HashSet<c> hashSet = new HashSet(this.c);
        if (com.applovin.impl.sdk.p.a()) {
            this.a.a("CountdownManager", "Starting " + hashSet.size() + " countdowns...");
        }
        int iIncrementAndGet = this.d.incrementAndGet();
        for (c cVar : hashSet) {
            if (com.applovin.impl.sdk.p.a()) {
                this.a.a("CountdownManager", qub.e(iIncrementAndGet, cVar.c(), " for generation ", "...", new StringBuilder("Starting countdown: ")));
            }
            a(cVar, iIncrementAndGet);
        }
    }
}
