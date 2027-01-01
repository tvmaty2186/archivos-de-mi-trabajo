package defpackage;

import com.facebook.appevents.AppEvent;
import com.facebook.internal.g1;
import com.facebook.j0;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ge7 {
    public static final ge7 a = new ge7();
    public static final Set b = oz.Q(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    public static final boolean a() {
        boolean zBooleanValue;
        Set set = st1.a;
        if (set.contains(ge7.class)) {
            return false;
        }
        try {
            if (j0.g(j0.a()) || g1.w()) {
                return false;
            }
            ds8 ds8Var = ds8.b;
            if (set.contains(ds8.class)) {
                zBooleanValue = false;
            } else {
                try {
                    if (ds8.c == null) {
                        ds8.c = Boolean.valueOf(ds8.b.k(j0.a()) != null);
                    }
                    Boolean bool = ds8.c;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } catch (Throwable th) {
                    st1.a(ds8.class, th);
                }
            }
            return zBooleanValue;
        } catch (Throwable th2) {
            st1.a(ge7.class, th2);
            return false;
        }
    }

    public static final void b(String str, AppEvent appEvent) {
        Set set = st1.a;
        if (set.contains(ge7.class)) {
            return;
        }
        try {
            str.getClass();
            ge7 ge7Var = a;
            if (set.contains(ge7Var)) {
                return;
            }
            try {
                boolean z = appEvent.isImplicit() && b.contains(appEvent.getName());
                if (!appEvent.isImplicit() || z) {
                    j0.d().execute(new va4(str, appEvent, 1));
                }
            } catch (Throwable th) {
                st1.a(ge7Var, th);
            }
        } catch (Throwable th2) {
            st1.a(ge7.class, th2);
        }
    }
}
