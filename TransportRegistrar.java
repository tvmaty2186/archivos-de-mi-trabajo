package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.af2;
import defpackage.ak1;
import defpackage.aka;
import defpackage.bk1;
import defpackage.cka;
import defpackage.eka;
import defpackage.gha;
import defpackage.lw0;
import defpackage.ok1;
import defpackage.tq5;
import defpackage.xd8;
import defpackage.xz8;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cka lambda$getComponents$0(ok1 ok1Var) {
        eka.b((Context) ok1Var.a(Context.class));
        return eka.a().c(lw0.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cka lambda$getComponents$1(ok1 ok1Var) {
        eka.b((Context) ok1Var.a(Context.class));
        return eka.a().c(lw0.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cka lambda$getComponents$2(ok1 ok1Var) {
        eka.b((Context) ok1Var.a(Context.class));
        return eka.a().c(lw0.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<bk1> getComponents() {
        ak1 ak1VarB = bk1.b(cka.class);
        ak1VarB.a = LIBRARY_NAME;
        ak1VarB.a(af2.b(Context.class));
        ak1VarB.f = new gha(8);
        bk1 bk1VarB = ak1VarB.b();
        ak1 ak1VarA = bk1.a(new xd8(tq5.class, cka.class));
        ak1VarA.a(af2.b(Context.class));
        ak1VarA.f = new gha(9);
        bk1 bk1VarB2 = ak1VarA.b();
        ak1 ak1VarA2 = bk1.a(new xd8(aka.class, cka.class));
        ak1VarA2.a(af2.b(Context.class));
        ak1VarA2.f = new gha(10);
        return Arrays.asList(bk1VarB, bk1VarB2, ak1VarA2.b(), xz8.v(LIBRARY_NAME, "19.0.0"));
    }
}
