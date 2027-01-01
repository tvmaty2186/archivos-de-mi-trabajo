package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.content.Context;
import android.view.View;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w;
import defpackage.hd1;
import defpackage.l2c;
import defpackage.zr6;
import io.adjoe.core.net.j1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                ((m) obj2).getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                if (eVar != null) {
                    Iterator it = eVar.c.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        List list = (List) it.next();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj3 : list) {
                            String str = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.k) obj3).d;
                            if (str == null || StringsKt.V(str)) {
                                arrayList8.add(obj3);
                            }
                        }
                        int size = arrayList8.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList8.get(i3);
                            i3++;
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n nVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.k) obj4).e;
                            if (nVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.m) {
                                u uVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.m) nVar).a;
                                hd1.s(uVar.d, arrayList);
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a aVar = uVar.e;
                                if (aVar != null) {
                                    hd1.s(aVar.b, arrayList2);
                                    hd1.s(aVar.c, arrayList3);
                                }
                                hd1.s(uVar.f, arrayList6);
                            } else {
                                if (!(nVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l)) {
                                    l2c.g();
                                    return null;
                                }
                                hd1.s(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.l) nVar).a, arrayList7);
                            }
                        }
                        arrayList4.add(arrayList6);
                        arrayList5.add(arrayList7);
                    }
                }
                return new f(arrayList, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a(null, arrayList2, arrayList3), arrayList4, arrayList5);
            case 1:
                View view = (View) obj2;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k kVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k) obj;
                if (view != null && view.getParent() == kVar) {
                    kVar.removeView(view);
                }
                return Unit.a;
            case 2:
                return w.a.a((View) obj2, (r0) obj);
            case 3:
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdWebViewRenderer", "Countdown finished - skip button is now available", null, false, 12, null);
                ((zr6) obj2).setValue(Boolean.TRUE);
                ((Function0) obj).invoke();
                return Unit.a;
            case 4:
                j1.a((Context) obj2, (JSONObject) obj);
                return null;
            default:
                io.adjoe.sdk.internal.o.a((Context) obj2, (JSONArray) obj);
                return null;
        }
    }
}
