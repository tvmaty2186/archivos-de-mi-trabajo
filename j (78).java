package com.facebook.login;

import com.google.android.gms.common.Scopes;
import com.moloco.sdk.internal.publisher.d$d$a$a;
import com.moloco.sdk.internal.publisher.d$d$a$b;
import com.moloco.sdk.internal.publisher.d$d$a$c;
import defpackage.c94;
import defpackage.do3;
import defpackage.gk1;
import defpackage.ki1;
import defpackage.qh1;
import defpackage.qr5;
import defpackage.r51;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class j implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p {
    public Object a;
    public Object b;
    public Object c;

    public j(Collection collection) {
        String strD = do3.d();
        IntRange intRange = new IntRange(43, 128, 1);
        Random.Default r2 = Random.Default;
        r2.getClass();
        try {
            int iT = c94.t(r2, intRange);
            ArrayList arrayListC0 = CollectionsKt.c0(CollectionsKt.c0(CollectionsKt.c0(CollectionsKt.c0(CollectionsKt.b0(new r51('0', '9'), CollectionsKt.a0(new r51('a', 'z'), new r51('A', 'Z'))), '-'), '.'), '_'), '~');
            ArrayList arrayList = new ArrayList(iT);
            for (int i2 = 0; i2 < iT; i2++) {
                Random.Default r7 = Random.Default;
                r7.getClass();
                if (arrayListC0.isEmpty()) {
                    qh1.d("Collection is empty.");
                    throw null;
                }
                Character ch = (Character) CollectionsKt.L(r7.nextInt(arrayListC0.size()), arrayListC0);
                ch.getClass();
                arrayList.add(ch);
            }
            String strU = CollectionsKt.U(arrayList, "", null, null, null, 62);
            if (!(strD.length() != 0 ? !(StringsKt.S(strD, ' ', 0, 6) >= 0) : false) || !com.facebook.appevents.m.p(strU)) {
                zg0.p("Failed requirement.");
                throw null;
            }
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add(Scopes.OPEN_ID);
            Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            setUnmodifiableSet.getClass();
            this.a = setUnmodifiableSet;
            this.b = strD;
            this.c = strU;
        } catch (IllegalArgumentException e) {
            qh1.d(e.getMessage());
            throw null;
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g
    public void a() {
        com.moloco.sdk.internal.publisher.o oVar = (com.moloco.sdk.internal.publisher.o) this.a;
        ki1.C(oVar.j, null, null, new d$d$a$a(oVar, (com.moloco.sdk.internal.publisher.k0) this.b, (com.moloco.sdk.internal.ortb.model.z) this.c, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g
    public void d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar) {
        aVar.getClass();
        com.moloco.sdk.internal.publisher.o oVar = (com.moloco.sdk.internal.publisher.o) this.a;
        ki1.C(oVar.j, null, null, new d$d$a$c(oVar, (com.moloco.sdk.internal.publisher.k0) this.b, aVar, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public void destroy() {
        ((qr5) this.a).c((gk1) this.c);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g
    public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        cVar.getClass();
        com.moloco.sdk.internal.publisher.o oVar = (com.moloco.sdk.internal.publisher.o) this.a;
        ki1.C(oVar.j, null, null, new d$d$a$b(oVar, (com.moloco.sdk.internal.publisher.k0) this.b, cVar, null), 3);
    }
}
