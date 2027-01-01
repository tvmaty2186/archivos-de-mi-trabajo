package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a1a;
import defpackage.af2;
import defpackage.ak1;
import defpackage.aka;
import defpackage.bk1;
import defpackage.cka;
import defpackage.g82;
import defpackage.gc2;
import defpackage.go3;
import defpackage.hi4;
import defpackage.ok1;
import defpackage.po3;
import defpackage.qo3;
import defpackage.xd8;
import defpackage.xz8;
import defpackage.yz0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(xd8 xd8Var, ok1 ok1Var) {
        go3 go3Var = (go3) ok1Var.a(go3.class);
        yz0.o(ok1Var.a(qo3.class));
        return new FirebaseMessaging(go3Var, ok1Var.d(gc2.class), ok1Var.d(hi4.class), (po3) ok1Var.a(po3.class), ok1Var.f(xd8Var), (a1a) ok1Var.a(a1a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<bk1> getComponents() {
        xd8 xd8Var = new xd8(aka.class, cka.class);
        ak1 ak1VarB = bk1.b(FirebaseMessaging.class);
        ak1VarB.a = LIBRARY_NAME;
        ak1VarB.a(af2.b(go3.class));
        ak1VarB.a(new af2(0, 0, qo3.class));
        ak1VarB.a(new af2(0, 1, gc2.class));
        ak1VarB.a(new af2(0, 1, hi4.class));
        ak1VarB.a(af2.b(po3.class));
        ak1VarB.a(new af2(xd8Var, 0, 1));
        ak1VarB.a(af2.b(a1a.class));
        ak1VarB.f = new g82(xd8Var, 1);
        ak1VarB.c(1);
        return Arrays.asList(ak1VarB.b(), xz8.v(LIBRARY_NAME, "24.1.0"));
    }
}
