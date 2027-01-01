package com.moloco.sdk.acm.services;

import android.content.Context;
import android.os.PowerManager;
import android.text.TextUtils;
import com.moloco.sdk.internal.e;
import com.moloco.sdk.internal.i;
import com.moloco.sdk.internal.ilrd.f;
import com.moloco.sdk.internal.ortb.model.z;
import com.moloco.sdk.internal.publisher.nativead.model.m;
import com.moloco.sdk.internal.publisher.s;
import com.moloco.sdk.internal.services.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.G;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.H$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.H$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$c$a$a;
import defpackage.dd1;
import defpackage.dk9;
import defpackage.do3;
import defpackage.hd1;
import defpackage.nl4;
import defpackage.t76;
import defpackage.zr6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.a0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        int i2 = this.a;
        int i3 = 0;
        nl4 nl4Var = dk9.a;
        String str2 = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Object systemService = ((Context) ((com.facebook.d) obj).b).getSystemService("power");
                systemService.getClass();
                return (PowerManager) systemService;
            case 1:
                e eVar = (e) obj;
                try {
                    Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "debug.moloco.internal_logging");
                    objInvoke.getClass();
                    String str3 = (String) objInvoke;
                    try {
                        if (!TextUtils.isEmpty(str3)) {
                            str2 = str3;
                        }
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                eVar.a = Boolean.parseBoolean(str2);
                return Unit.a;
            case 2:
                return Boolean.valueOf(((i) obj).a.i());
            case 3:
                com.moloco.sdk.internal.ilrd.e eVar2 = ((f) obj).b;
                return (eVar2 == null || (str = eVar2.a) == null) ? do3.d() : str;
            case 4:
                return ((z) obj).d.d;
            case 5:
                String str4 = ((z) ((com.moloco.sdk.internal.publisher.nativead.f) obj).b).c;
                if (str4 != null) {
                    return new s(str4);
                }
                return null;
            case 6:
                m mVar = (m) obj;
                return kotlin.collections.b.k(kotlin.collections.b.k(kotlin.collections.b.k(mVar.a, mVar.b), mVar.c), mVar.d);
            case 7:
                return Boolean.valueOf(((q) obj).a.getResources().getConfiguration().smallestScreenWidthDp >= 600);
            case 8:
                return G.f((G) obj);
            case 9:
                j jVar = (j) obj;
                return kotlinx.coroutines.flow.e.u(new a0(jVar.f1726h, jVar.f.g, new H$a(null)), jVar.e, nl4Var, Boolean.FALSE);
            case 10:
                return H$b.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i) obj);
            case 11:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m mVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m) obj;
                return kotlinx.coroutines.flow.e.u(new a0(mVar2.l, mVar2.j.l(), new K$b(null)), mVar2.d, nl4Var, Boolean.FALSE);
            case 12:
                return g$b.b((Ref$ObjectRef) obj);
            case 13:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b.a.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) obj);
            case 14:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a) obj;
                return kotlinx.coroutines.flow.e.u(new a0(aVar.g, aVar.d.g, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a.b(null)), aVar.b, nl4Var, Boolean.FALSE);
            case 15:
                Set set = (Set) ((com.facebook.login.j) obj).a;
                ArrayList arrayList = new ArrayList();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    hd1.s(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a) it.next()).a(), arrayList);
                }
                int iB = t76.b(dd1.o(arrayList, 10));
                if (iB < 16) {
                    iB = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    String str5 = (String) obj2;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : set) {
                        if (((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a) obj3).a().contains(str5)) {
                            arrayList2.add(obj3);
                        }
                    }
                    linkedHashMap.put(obj2, arrayList2);
                }
                return linkedHashMap;
            case 16:
                ((Function1) obj).invoke("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
                return Unit.a;
            case 17:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.c.a.a((g) obj);
            case 18:
                return Boolean.valueOf(b$c$a$a.a((zr6) obj));
            default:
                int i4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.z.n;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i adShowListener = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.z) obj).getAdShowListener();
                if (adShowListener != null) {
                    adShowListener.c();
                }
                return Unit.a;
        }
    }
}
