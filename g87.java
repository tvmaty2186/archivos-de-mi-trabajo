package defpackage;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.a;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g87 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public g87(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = ((UUID) this.b).toString();
        string.getClass();
        this.c = new evb(string, (WorkInfo$State) null, cls.getName(), (String) null, (a) null, (a) null, 0L, 0L, 0L, (oo1) null, 0, (BackoffPolicy) null, 0L, 0L, 0L, 0L, false, (OutOfQuotaPolicy) null, 0, 0L, 0, 0, (String) null, 16777210);
        this.d = cg9.c(cls.getName());
    }

    public void a(Bundle bundle) {
        if (this.a) {
            bundle.putCharSequence(NotificationCompat.EXTRA_SUMMARY_TEXT, (CharSequence) this.d);
        }
        CharSequence charSequence = (CharSequence) this.c;
        if (charSequence != null) {
            bundle.putCharSequence(NotificationCompat.EXTRA_TITLE_BIG, charSequence);
        }
        bundle.putString(NotificationCompat.EXTRA_COMPAT_TEMPLATE, f());
    }

    public abstract void b(rha rhaVar);

    public cvb c() {
        cvb cvbVarD = d();
        oo1 oo1Var = ((evb) this.c).j;
        boolean z = oo1Var.g() || oo1Var.e || oo1Var.c || oo1Var.d;
        evb evbVar = (evb) this.c;
        if (evbVar.q) {
            if (z) {
                zg0.p("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (evbVar.g > 0) {
                zg0.p("Expedited jobs cannot be delayed");
                return null;
            }
        }
        if (evbVar.x == null) {
            List listSplit$default = StringsKt__StringsKt.split$default(evbVar.c, new String[]{"."}, false, 0, 6, null);
            String strK = listSplit$default.size() == 1 ? (String) listSplit$default.get(0) : (String) CollectionsKt.V(listSplit$default);
            if (strK.length() > 127) {
                strK = ez9.K(127, strK);
            }
            evbVar.x = strK;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        string.getClass();
        evb evbVar2 = (evb) this.c;
        evbVar2.getClass();
        this.c = new evb(string, evbVar2.b, evbVar2.c, evbVar2.d, new a(evbVar2.e), new a(evbVar2.f), evbVar2.g, evbVar2.f2720h, evbVar2.f2721i, new oo1(evbVar2.j), evbVar2.k, evbVar2.l, evbVar2.m, evbVar2.n, evbVar2.o, evbVar2.p, evbVar2.q, evbVar2.r, evbVar2.s, evbVar2.u, evbVar2.v, evbVar2.w, evbVar2.x, 524288);
        return cvbVarD;
    }

    public abstract cvb d();

    public void e(Bundle bundle) {
        bundle.remove(NotificationCompat.EXTRA_SUMMARY_TEXT);
        bundle.remove(NotificationCompat.EXTRA_TITLE_BIG);
        bundle.remove(NotificationCompat.EXTRA_COMPAT_TEMPLATE);
    }

    public abstract String f();

    public abstract g87 g();

    public void h(Bundle bundle) {
        if (bundle.containsKey(NotificationCompat.EXTRA_SUMMARY_TEXT)) {
            this.d = bundle.getCharSequence(NotificationCompat.EXTRA_SUMMARY_TEXT);
            this.a = true;
        }
        this.c = bundle.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG);
    }

    public g87 i(BackoffPolicy backoffPolicy, long j, TimeUnit timeUnit) {
        backoffPolicy.getClass();
        timeUnit.getClass();
        this.a = true;
        evb evbVar = (evb) this.c;
        evbVar.l = backoffPolicy;
        long millis = timeUnit.toMillis(j);
        if (millis > 18000000) {
            vy5.c().getClass();
        }
        if (millis < 10000) {
            vy5.c().getClass();
        }
        evbVar.m = jg8.e(millis, 10000L, 18000000L);
        return g();
    }

    public void j(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        ((evb) this.c).g = timeUnit.toMillis(j);
        if (Long.MAX_VALUE - System.currentTimeMillis() > ((evb) this.c).g) {
            return;
        }
        zg0.p("The given initial delay is too large and will cause an overflow!");
    }

    public g87 k(a aVar) {
        aVar.getClass();
        ((evb) this.c).e = aVar;
        return g();
    }

    public g87() {
        this.a = false;
    }
}
