package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import defpackage.abc;
import defpackage.ws1;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements p {
    public Object a;
    public Object b;
    public final Object c;
    public final Object d;

    public e(List list, List list2, List list3) {
        s sVarA = t.a();
        sVarA.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = sVarA;
    }

    public boolean a() {
        List list = (List) this.a;
        if (list == null) {
            return false;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.g((s) this.d, list, null, 14);
        this.a = null;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public void destroy() {
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.d;
        Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.c;
        Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.b;
        Integer num = (Integer) this.a;
        if (num != null) {
            v.a.remove(Integer.valueOf(num.intValue()));
        }
        n nVar = (n) ref$ObjectRef3.element;
        if (nVar != null) {
            nVar.destroy();
        }
        ref$ObjectRef3.element = null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) ref$ObjectRef2.element;
        if (dVar != null) {
            dVar.destroy();
        }
        ref$ObjectRef2.element = null;
        ws1 ws1Var = (ws1) ref$ObjectRef.element;
        if (ws1Var != null) {
            abc.m(ws1Var, null);
        }
        ref$ObjectRef.element = null;
    }

    public e(List list, List list2, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar) {
        this.a = list;
        this.b = list2;
        this.c = fVar;
        this.d = new LinkedHashSet();
    }

    public e(Integer num, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        this.a = num;
        this.b = ref$ObjectRef;
        this.c = ref$ObjectRef2;
        this.d = ref$ObjectRef3;
    }
}
