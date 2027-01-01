package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.af2;
import defpackage.ak1;
import defpackage.bk1;
import defpackage.cd1;
import defpackage.dra;
import defpackage.eo0;
import defpackage.ff2;
import defpackage.hb0;
import defpackage.ks5;
import defpackage.ns1;
import defpackage.ol4;
import defpackage.p57;
import defpackage.q57;
import defpackage.ql4;
import defpackage.xd8;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lbk1;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
@ff2
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<bk1> getComponents() {
        ak1 ak1VarA = bk1.a(new xd8(hb0.class, ns1.class));
        ak1VarA.a(new af2(new xd8(hb0.class, Executor.class), 1, 0));
        ak1VarA.f = ol4.b;
        bk1 bk1VarB = ak1VarA.b();
        ak1 ak1VarA2 = bk1.a(new xd8(ks5.class, ns1.class));
        ak1VarA2.a(new af2(new xd8(ks5.class, Executor.class), 1, 0));
        ak1VarA2.f = ql4.b;
        bk1 bk1VarB2 = ak1VarA2.b();
        ak1 ak1VarA3 = bk1.a(new xd8(eo0.class, ns1.class));
        ak1VarA3.a(new af2(new xd8(eo0.class, Executor.class), 1, 0));
        ak1VarA3.f = p57.c;
        bk1 bk1VarB3 = ak1VarA3.b();
        ak1 ak1VarA4 = bk1.a(new xd8(dra.class, ns1.class));
        ak1VarA4.a(new af2(new xd8(dra.class, Executor.class), 1, 0));
        ak1VarA4.f = q57.c;
        return cd1.i(bk1VarB, bk1VarB2, bk1VarB3, ak1VarA4.b());
    }
}
