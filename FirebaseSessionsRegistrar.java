package com.google.firebase.sessions;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.aa4;
import defpackage.af2;
import defpackage.af9;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.cd1;
import defpackage.cka;
import defpackage.eo0;
import defpackage.go3;
import defpackage.hb0;
import defpackage.hf9;
import defpackage.ho3;
import defpackage.kf9;
import defpackage.lf9;
import defpackage.ns1;
import defpackage.ok1;
import defpackage.po3;
import defpackage.tb8;
import defpackage.xd8;
import defpackage.xz8;
import defpackage.zo3;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lbk1;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "zo3", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final zo3 Companion = new zo3();

    @NotNull
    private static final xd8 firebaseApp = xd8.a(go3.class);

    @NotNull
    private static final xd8 firebaseInstallationsApi = xd8.a(po3.class);

    @NotNull
    private static final xd8 backgroundDispatcher = new xd8(hb0.class, ns1.class);

    @NotNull
    private static final xd8 blockingDispatcher = new xd8(eo0.class, ns1.class);

    @NotNull
    private static final xd8 transportFactory = xd8.a(cka.class);

    @NotNull
    private static final xd8 sessionsSettings = xd8.a(com.google.firebase.sessions.settings.b.class);

    @NotNull
    private static final xd8 sessionLifecycleServiceBinder = xd8.a(kf9.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final a getComponents$lambda$0(ok1 ok1Var) {
        Object objC = ok1Var.c(firebaseApp);
        objC.getClass();
        Object objC2 = ok1Var.c(sessionsSettings);
        objC2.getClass();
        Object objC3 = ok1Var.c(backgroundDispatcher);
        objC3.getClass();
        Object objC4 = ok1Var.c(sessionLifecycleServiceBinder);
        objC4.getClass();
        return new a((go3) objC, (com.google.firebase.sessions.settings.b) objC2, (CoroutineContext) objC3, (kf9) objC4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f getComponents$lambda$1(ok1 ok1Var) {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hf9 getComponents$lambda$2(ok1 ok1Var) {
        Object objC = ok1Var.c(firebaseApp);
        objC.getClass();
        Object objC2 = ok1Var.c(firebaseInstallationsApi);
        objC2.getClass();
        Object objC3 = ok1Var.c(sessionsSettings);
        objC3.getClass();
        tb8 tb8VarF = ok1Var.f(transportFactory);
        tb8VarF.getClass();
        aa4 aa4Var = new aa4(tb8VarF);
        Object objC4 = ok1Var.c(backgroundDispatcher);
        objC4.getClass();
        return new e((go3) objC, (po3) objC2, (com.google.firebase.sessions.settings.b) objC3, aa4Var, (CoroutineContext) objC4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.firebase.sessions.settings.b getComponents$lambda$3(ok1 ok1Var) {
        Object objC = ok1Var.c(firebaseApp);
        objC.getClass();
        Object objC2 = ok1Var.c(blockingDispatcher);
        objC2.getClass();
        Object objC3 = ok1Var.c(backgroundDispatcher);
        objC3.getClass();
        Object objC4 = ok1Var.c(firebaseInstallationsApi);
        objC4.getClass();
        return new com.google.firebase.sessions.settings.b((go3) objC, (CoroutineContext) objC2, (CoroutineContext) objC3, (po3) objC4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final af9 getComponents$lambda$4(ok1 ok1Var) {
        go3 go3Var = (go3) ok1Var.c(firebaseApp);
        go3Var.a();
        Context context = go3Var.a;
        context.getClass();
        Object objC = ok1Var.c(backgroundDispatcher);
        objC.getClass();
        return new d(context, (CoroutineContext) objC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kf9 getComponents$lambda$5(ok1 ok1Var) {
        Object objC = ok1Var.c(firebaseApp);
        objC.getClass();
        return new lf9((go3) objC);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<bk1> getComponents() {
        ak1 ak1VarB = bk1.b(a.class);
        ak1VarB.a = LIBRARY_NAME;
        xd8 xd8Var = firebaseApp;
        ak1VarB.a(af2.a(xd8Var));
        xd8 xd8Var2 = sessionsSettings;
        ak1VarB.a(af2.a(xd8Var2));
        xd8 xd8Var3 = backgroundDispatcher;
        ak1VarB.a(af2.a(xd8Var3));
        ak1VarB.a(af2.a(sessionLifecycleServiceBinder));
        ak1VarB.f = new ho3(4);
        ak1VarB.c(2);
        bk1 bk1VarB = ak1VarB.b();
        ak1 ak1VarB2 = bk1.b(f.class);
        ak1VarB2.a = "session-generator";
        ak1VarB2.f = new ho3(5);
        bk1 bk1VarB2 = ak1VarB2.b();
        ak1 ak1VarB3 = bk1.b(hf9.class);
        ak1VarB3.a = "session-publisher";
        ak1VarB3.a(new af2(xd8Var, 1, 0));
        xd8 xd8Var4 = firebaseInstallationsApi;
        ak1VarB3.a(af2.a(xd8Var4));
        ak1VarB3.a(new af2(xd8Var2, 1, 0));
        ak1VarB3.a(new af2(transportFactory, 1, 1));
        ak1VarB3.a(new af2(xd8Var3, 1, 0));
        ak1VarB3.f = new ho3(6);
        bk1 bk1VarB3 = ak1VarB3.b();
        ak1 ak1VarB4 = bk1.b(com.google.firebase.sessions.settings.b.class);
        ak1VarB4.a = "sessions-settings";
        ak1VarB4.a(new af2(xd8Var, 1, 0));
        ak1VarB4.a(af2.a(blockingDispatcher));
        ak1VarB4.a(new af2(xd8Var3, 1, 0));
        ak1VarB4.a(new af2(xd8Var4, 1, 0));
        ak1VarB4.f = new ho3(7);
        bk1 bk1VarB4 = ak1VarB4.b();
        ak1 ak1VarB5 = bk1.b(af9.class);
        ak1VarB5.a = "sessions-datastore";
        ak1VarB5.a(new af2(xd8Var, 1, 0));
        ak1VarB5.a(new af2(xd8Var3, 1, 0));
        ak1VarB5.f = new ho3(8);
        bk1 bk1VarB5 = ak1VarB5.b();
        ak1 ak1VarB6 = bk1.b(kf9.class);
        ak1VarB6.a = "sessions-service-binder";
        ak1VarB6.a(new af2(xd8Var, 1, 0));
        ak1VarB6.f = new ho3(9);
        return cd1.i(bk1VarB, bk1VarB2, bk1VarB3, bk1VarB4, bk1VarB5, ak1VarB6.b(), xz8.v(LIBRARY_NAME, "2.0.8"));
    }
}
