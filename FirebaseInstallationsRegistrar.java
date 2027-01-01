package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.b;
import defpackage.af2;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.eo0;
import defpackage.fi4;
import defpackage.gi4;
import defpackage.go3;
import defpackage.hb0;
import defpackage.ho3;
import defpackage.ok1;
import defpackage.po3;
import defpackage.xd8;
import defpackage.xz8;
import defpackage.zj1;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static po3 lambda$getComponents$0(ok1 ok1Var) {
        return new a((go3) ok1Var.a(go3.class), ok1Var.d(gi4.class), (ExecutorService) ok1Var.c(new xd8(hb0.class, ExecutorService.class)), new b((Executor) ok1Var.c(new xd8(eo0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bk1> getComponents() {
        ak1 ak1VarB = bk1.b(po3.class);
        ak1VarB.a = LIBRARY_NAME;
        ak1VarB.a(af2.b(go3.class));
        int i2 = 0;
        ak1VarB.a(new af2(0, 1, gi4.class));
        ak1VarB.a(new af2(new xd8(hb0.class, ExecutorService.class), 1, 0));
        ak1VarB.a(new af2(new xd8(eo0.class, Executor.class), 1, 0));
        ak1VarB.f = new ho3(1);
        bk1 bk1VarB = ak1VarB.b();
        fi4 fi4Var = new fi4(i2);
        ak1 ak1VarB2 = bk1.b(fi4.class);
        ak1VarB2.e = 1;
        ak1VarB2.f = new zj1(fi4Var, i2);
        return Arrays.asList(bk1VarB, ak1VarB2.b(), xz8.v(LIBRARY_NAME, "18.0.0"));
    }
}
