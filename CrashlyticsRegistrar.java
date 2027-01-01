package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.api.SessionSubscriber$Name;
import com.google.firebase.sessions.api.a;
import defpackage.af2;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.bu1;
import defpackage.eo0;
import defpackage.go3;
import defpackage.hb0;
import defpackage.ks5;
import defpackage.po3;
import defpackage.uj;
import defpackage.wo3;
import defpackage.xd8;
import defpackage.xz8;
import defpackage.yo3;
import defpackage.zc;
import defpackage.zg0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final xd8 a = new xd8(hb0.class, ExecutorService.class);
    public final xd8 b = new xd8(eo0.class, ExecutorService.class);
    public final xd8 c = new xd8(ks5.class, ExecutorService.class);

    static {
        SessionSubscriber$Name sessionSubscriber$Name = SessionSubscriber$Name.CRASHLYTICS;
        a aVar = a.a;
        sessionSubscriber$Name.getClass();
        if (sessionSubscriber$Name == SessionSubscriber$Name.PERFORMANCE) {
            zg0.p("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
            return;
        }
        Map map = a.b;
        if (map.containsKey(sessionSubscriber$Name)) {
            Objects.toString(sessionSubscriber$Name);
        } else {
            map.put(sessionSubscriber$Name, new yo3(new kotlinx.coroutines.sync.a(true)));
            Objects.toString(sessionSubscriber$Name);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ak1 ak1VarB = bk1.b(FirebaseCrashlytics.class);
        ak1VarB.a = "fire-cls";
        ak1VarB.a(af2.b(go3.class));
        ak1VarB.a(af2.b(po3.class));
        ak1VarB.a(new af2(this.a, 1, 0));
        ak1VarB.a(new af2(this.b, 1, 0));
        ak1VarB.a(new af2(this.c, 1, 0));
        ak1VarB.a(new af2(0, 2, bu1.class));
        ak1VarB.a(new af2(0, 2, uj.class));
        ak1VarB.a(new af2(0, 2, wo3.class));
        ak1VarB.f = new zc(this, 24);
        ak1VarB.c(2);
        return Arrays.asList(ak1VarB.b(), xz8.v("fire-cls", "19.4.0"));
    }
}
