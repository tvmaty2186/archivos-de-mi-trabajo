package com.newleaf.app.android.victor.cmsrn;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.runtime.ReactSurfaceView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.route.RouteParamError;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.au0;
import defpackage.b8a;
import defpackage.cl8;
import defpackage.cx0;
import defpackage.dd1;
import defpackage.ds8;
import defpackage.dv9;
import defpackage.f6c;
import defpackage.h9c;
import defpackage.i19;
import defpackage.im0;
import defpackage.j19;
import defpackage.js1;
import defpackage.k19;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.lt8;
import defpackage.mj9;
import defpackage.n39;
import defpackage.nj9;
import defpackage.oj9;
import defpackage.pj8;
import defpackage.px8;
import defpackage.qb1;
import defpackage.qd0;
import defpackage.qi8;
import defpackage.qw0;
import defpackage.sw0;
import defpackage.t76;
import defpackage.tw0;
import defpackage.ww0;
import defpackage.xc0;
import defpackage.xi3;
import defpackage.y02;
import defpackage.yt9;
import defpackage.yw0;
import defpackage.yz0;
import defpackage.zy5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/CMSReactActivity;", "Lcom/newleaf/app/android/victor/cmsrn/CmsBaseReactActivity;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CMSReactActivity extends CmsBaseReactActivity {
    public static final /* synthetic */ int L = 0;
    public yw0 B;
    public yt9 C;
    public long F;
    public com.newleaf.app.android.victor.cmsrn.engine.a H;
    public cx0 I;
    public FrameLayout J;
    public LoadFailView K;
    public final String D = "page-" + UUID.randomUUID();
    public final Lazy E = kotlin.a.a(LazyThreadSafetyMode.NONE, new xc0(15));
    public boolean G = true;

    public final void B() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.J = frameLayout;
        setContentView(frameLayout);
    }

    public final void C(String str) {
        str.getClass();
        runOnUiThread(new im0(3, str, this));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.react.ReactActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Object objH;
        Boolean bool;
        boolean z;
        cx0 cx0Var = this.I;
        if (cx0Var != null && this.H != null && !cx0Var.d) {
            cx0 cx0Var2 = this.I;
            if (cx0Var2 == null) {
                Intrinsics.h("pageState");
                throw null;
            }
            if (((Boolean) cx0Var2.c.getValue()).booleanValue()) {
                try {
                    px8 px8Var = Result.Companion;
                    com.newleaf.app.android.victor.cmsrn.engine.a aVar = this.H;
                    if (aVar == null) {
                        Intrinsics.h("engine");
                        throw null;
                    }
                    ReactHostImpl reactHostImpl = aVar.g;
                    reactHostImpl.getClass();
                    UiThreadUtil.assertOnUiThread();
                    ReactInstance reactInstance = reactHostImpl.j;
                    if (reactInstance != null) {
                        pj8 pj8Var = (pj8) DeviceEventManagerModule.class.getAnnotation(pj8.class);
                        DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) (pj8Var != null ? reactInstance.d(pj8Var.name()) : null);
                        if (deviceEventManagerModule != null) {
                            deviceEventManagerModule.emitHardwareBackPressed();
                            z = true;
                        }
                        objH = Result.m806constructorimpl(Boolean.valueOf(z));
                        bool = Boolean.FALSE;
                        if (Result.m812isFailureimpl(objH)) {
                            objH = bool;
                        }
                        if (((Boolean) objH).booleanValue()) {
                            return;
                        }
                    }
                    z = false;
                    objH = Result.m806constructorimpl(Boolean.valueOf(z));
                    bool = Boolean.FALSE;
                    if (Result.m812isFailureimpl(objH)) {
                        objH = bool;
                    }
                    if (((Boolean) objH).booleanValue()) {
                        return;
                    }
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
            }
        }
        l();
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:118:0x0205  */
    /* JADX WARN: Code duplicated, block: B:90:0x0165  */
    @Override // com.newleaf.app.android.victor.cmsrn.CmsBaseReactActivity, com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        Object j19Var;
        String str2;
        Object k19Var;
        String strA0;
        Object objH;
        a.a();
        Intent intent = getIntent();
        Uri data = intent != null ? intent.getData() : null;
        Set set = i19.a;
        if (data == null) {
            k19Var = new j19(RouteParamError.EMPTY_URI, null);
        } else {
            if (data.isHierarchical()) {
                Set<String> queryParameterNames = data.getQueryParameterNames();
                queryParameterNames.getClass();
                Set<String> set2 = queryParameterNames;
                int iB = t76.b(dd1.o(set2, 10));
                if (iB < 16) {
                    iB = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
                Iterator<T> it = set2.iterator();
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String queryParameter = data.getQueryParameter((String) next);
                    if (queryParameter != null) {
                        str = queryParameter;
                    }
                    linkedHashMap.put(next, str);
                }
                String scheme = data.getScheme();
                String host = data.getHost();
                String path = data.getPath();
                String string = data.toString();
                if (Intrinsics.b(scheme, "reelshort") && Intrinsics.b(host, "reelshort.com")) {
                    if (path != null && (strA0 = StringsKt.A0(path, '/')) != null) {
                        str = strA0.length() == 0 ? "/" : strA0;
                    }
                    if (str.equals("/cmsrn")) {
                        String str3 = (String) linkedHashMap.get("rn_biz");
                        if (str3 != null) {
                            Regex regex = au0.d;
                            if (!regex.matches(str3)) {
                                str3 = null;
                            }
                            if (str3 == null) {
                                j19Var = new j19(RouteParamError.MISSING_BIZ, string);
                            } else {
                                String str4 = (String) linkedHashMap.get("rn_entry");
                                if (str4 == null) {
                                    j19Var = new j19(RouteParamError.MISSING_ENTRY, string);
                                } else {
                                    if (!regex.matches(str4)) {
                                        str4 = null;
                                    }
                                    if (str4 == null) {
                                        j19Var = new j19(RouteParamError.MISSING_ENTRY, string);
                                    } else {
                                        String str5 = (String) linkedHashMap.get("rn_comp");
                                        if (str5 != null) {
                                            if (StringsKt.V(str5)) {
                                                str5 = null;
                                            }
                                            if (str5 != null) {
                                                String str6 = (String) linkedHashMap.get("rn_min_version");
                                                if (str6 == null) {
                                                    if (str6 != null && !StringsKt.V(str6)) {
                                                        zy5.a.h("CMSRN-Route", yz0.h("unparsable rn_min_version=", str6, ", fallback to default"));
                                                    }
                                                    str2 = "0.0.0";
                                                } else {
                                                    if (StringsKt.V(str6) || StringsKt.V(str6)) {
                                                        str2 = null;
                                                    } else {
                                                        List listD0 = StringsKt.d0(str6, new char[]{'.'}, 6);
                                                        if (!(listD0 instanceof Collection) || !listD0.isEmpty()) {
                                                            Iterator it2 = listD0.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    String str7 = (String) it2.next();
                                                                    if (str7.length() > 0) {
                                                                        int i2 = 0;
                                                                        while (true) {
                                                                            if (i2 < str7.length()) {
                                                                                if (Character.isDigit(str7.charAt(i2))) {
                                                                                    i2++;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    str2 = null;
                                                                }
                                                            }
                                                        }
                                                        str2 = str6;
                                                    }
                                                    if (str2 == null) {
                                                        if (str6 != null) {
                                                            zy5.a.h("CMSRN-Route", yz0.h("unparsable rn_min_version=", str6, ", fallback to default"));
                                                        }
                                                        str2 = "0.0.0";
                                                    }
                                                }
                                                String str8 = (String) linkedHashMap.get("rn_page_name");
                                                String str9 = (str8 == null || StringsKt.V(str8)) ? null : str8;
                                                String str10 = (String) linkedHashMap.get("rn_scene_name");
                                                String str11 = (str10 == null || StringsKt.V(str10)) ? null : str10;
                                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                    if (!i19.a.contains((String) entry.getKey())) {
                                                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                                                    }
                                                }
                                                k19Var = new k19(new yw0(str3, str4, str5, str2, linkedHashMap2, null, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, str9, str11));
                                            }
                                        }
                                        j19Var = new j19(RouteParamError.MISSING_COMP, string);
                                    }
                                }
                            }
                        } else {
                            j19Var = new j19(RouteParamError.MISSING_BIZ, string);
                        }
                    } else {
                        j19Var = new j19(RouteParamError.SCHEME_MISMATCH, string);
                    }
                } else {
                    j19Var = new j19(RouteParamError.SCHEME_MISMATCH, string);
                }
            } else {
                zy5.a.h("CMSRN-Route", dv9.g(data, "reject opaque uri: "));
                j19Var = new j19(RouteParamError.MALFORMED_URI, data.toString());
            }
            k19Var = j19Var;
        }
        if (k19Var instanceof j19) {
            j19 j19Var2 = (j19) k19Var;
            StringBuilder sb = new StringBuilder("route parse failed: ");
            RouteParamError routeParamError = j19Var2.a;
            sb.append(routeParamError);
            sb.append(" uri=");
            sb.append(j19Var2.b);
            zy5.a.h("CMSReactActivity", sb.toString());
            super.onCreate(bundle);
            B();
            C(routeParamError.getCode());
            return;
        }
        if (!(k19Var instanceof k19)) {
            l2c.g();
            return;
        }
        yw0 yw0Var = ((k19) k19Var).a;
        String str12 = yw0Var.a;
        this.B = yw0Var;
        String str13 = yw0Var.b;
        String str14 = yw0Var.c;
        String str15 = yw0Var.d;
        String str16 = yw0Var.f;
        StringBuilder sbO = dv9.o("onCreate biz=", str12, " entry=", str13, " comp=");
        dv9.x(sbO, str14, " minV=", str15, " metroHost=");
        sbO.append(str16);
        zy5.a.f("CMSReactActivity", sbO.toString());
        tw0 tw0Var = new tw0();
        AtomicLong atomicLong = qb1.a;
        int iIdentityHashCode = System.identityHashCode(this);
        String str17 = this.D;
        str17.getClass();
        qb1.f.put(Integer.valueOf(iIdentityHashCode), str17);
        this.I = new cx0(this);
        try {
            px8 px8Var = Result.Companion;
            com.newleaf.app.android.victor.cmsrn.engine.a aVarA = ww0.a(this, tw0Var);
            aVarA.n = new h9c(this, 12);
            objH = Result.m806constructorimpl(aVarA);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.e("CMSReactActivity", "engine create failed: " + thM809exceptionOrNullimpl);
            Regex regex2 = au0.d;
            f6c.M("ENGINE_CREATE_FAILED", kotlin.collections.b.h(new Pair("bundleName", n39.u(str12, str13)), new Pair("cause", thM809exceptionOrNullimpl.getMessage()), new Pair("errorType", thM809exceptionOrNullimpl.getClass().getName())));
        }
        com.newleaf.app.android.victor.cmsrn.engine.a aVar = (com.newleaf.app.android.victor.cmsrn.engine.a) (Result.m812isFailureimpl(objH) ? null : objH);
        if (aVar == null) {
            super.onCreate(bundle);
            B();
            C("ENGINE_CREATE_FAILED");
        } else {
            this.H = aVar;
            super.onCreate(bundle);
            B();
            y(yw0Var, false);
        }
    }

    @Override // com.facebook.react.ReactActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i2;
        List<String> listQ0;
        com.newleaf.app.android.victor.cmsrn.engine.a aVar;
        yt9 yt9Var = this.C;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        super.onDestroy();
        AtomicLong atomicLong = qb1.a;
        String str = this.D;
        str.getClass();
        String str2 = "page|" + str + "|";
        synchronized (qb1.b) {
            try {
                Set setKeySet = qb1.c.keySet();
                setKeySet.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = setKeySet.iterator();
                while (true) {
                    i2 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str3 = (String) next;
                    str3.getClass();
                    if (d.y(str3, str2, false)) {
                        arrayList.add(next);
                    }
                }
                listQ0 = CollectionsKt.q0(arrayList);
                Iterator it2 = listQ0.iterator();
                while (it2.hasNext()) {
                    qb1.c.remove((String) it2.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (String str4 : listQ0) {
            str4.getClass();
            qb1.b(new nj9("page", str), StringsKt.a0(str4, str2), true, new mj9(qb1.a.incrementAndGet(), System.currentTimeMillis(), null, "activity-destroy"));
        }
        Collection collectionValues = qb1.d.values();
        collectionValues.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            if (((oj9) obj).c.equals("page|".concat(str))) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList3.add(((oj9) obj2).a);
        }
        int size2 = arrayList3.size();
        while (i2 < size2) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            qb1.d.remove((String) obj3);
        }
        AtomicLong atomicLong2 = qb1.a;
        qb1.f.remove(Integer.valueOf(System.identityHashCode(this)));
        synchronized (ww0.a) {
            WeakReference weakReference = (WeakReference) ww0.b.remove(this);
            aVar = weakReference != null ? (com.newleaf.app.android.victor.cmsrn.engine.a) weakReference.get() : null;
        }
        if (aVar == null || aVar.k) {
            return;
        }
        aVar.k = true;
        aVar.n = null;
        aVar.f();
        cl8 cl8Var = aVar.f1920h;
        if (cl8Var != null) {
            try {
                px8 px8Var = Result.Companion;
                Result.m806constructorimpl(cl8Var.f());
            } catch (Throwable th2) {
                px8 px8Var2 = Result.Companion;
                js1.u(th2);
            }
            ReactSurfaceView reactSurfaceViewD = cl8Var.d();
            if (reactSurfaceViewD != null) {
                ViewParent parent = reactSurfaceViewD.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(reactSurfaceViewD);
                }
            }
        }
        aVar.f1920h = null;
        ((ConcurrentHashMap) aVar.c.b).clear();
        try {
            px8 px8Var3 = Result.Companion;
            ReactHostImpl reactHostImpl = aVar.g;
            reactHostImpl.getClass();
            xi3.c("ReactHost", "ReactHostImpl.invalidate()");
            reactHostImpl.v = true;
            b8a b8aVar = b8a.g;
            ds8.h(new qi8(reactHostImpl, 2), reactHostImpl.d);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th3) {
            px8 px8Var4 = Result.Companion;
            js1.u(th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0031  */
    @Override // com.newleaf.app.android.victor.cmsrn.CmsBaseReactActivity, com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String str;
        String str2;
        String str3;
        super.onPause();
        yw0 yw0Var = this.B;
        if (yw0Var == null || (str = yw0Var.f4665h) == null) {
            return;
        }
        if (StringsKt.V(str)) {
            str = null;
        }
        if (str == null || this.F == 0) {
            return;
        }
        yw0 yw0Var2 = this.B;
        if (yw0Var2 == null || (str3 = yw0Var2.f4666i) == null) {
            str2 = "main_scene";
        } else {
            str2 = StringsKt.V(str3) ? null : str3;
            if (str2 == null) {
                str2 = "main_scene";
            }
        }
        lt8.a.b0((System.currentTimeMillis() - this.F) / 1000, str2, str);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002c  */
    @Override // com.newleaf.app.android.victor.cmsrn.CmsBaseReactActivity, com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        String str2;
        String str3;
        super.onResume();
        yw0 yw0Var = this.B;
        if (yw0Var == null || (str = yw0Var.f4665h) == null) {
            return;
        }
        String str4 = !StringsKt.V(str) ? str : null;
        if (str4 == null) {
            return;
        }
        yw0 yw0Var2 = this.B;
        if (yw0Var2 == null || (str3 = yw0Var2.f4666i) == null) {
            str2 = "main_scene";
        } else {
            str2 = StringsKt.V(str3) ? null : str3;
            if (str2 == null) {
                str2 = "main_scene";
            }
        }
        String str5 = str2;
        this.F = System.currentTimeMillis();
        c cVar = lt8.a;
        cVar.a0(str5, str4, 0, this.G ? cVar.a : "", "", null, null);
        cVar.s1(str4);
        this.G = false;
    }

    @Override // com.facebook.react.ReactActivity
    public final com.facebook.react.d r() {
        return new sw0(this);
    }

    public final LoadFailView x() {
        LoadFailView loadFailView = this.K;
        if (loadFailView != null) {
            return loadFailView;
        }
        LoadFailView loadFailView2 = new LoadFailView(this, null, false, 6, null);
        loadFailView2.setDark(true);
        loadFailView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        loadFailView2.setOnClickRefresh(new qd0(this, 10));
        loadFailView2.g(getLifecycle());
        FrameLayout frameLayout = this.J;
        if (frameLayout == null) {
            Intrinsics.h("contentContainer");
            throw null;
        }
        frameLayout.addView(loadFailView2);
        this.K = loadFailView2;
        return loadFailView2;
    }

    public final void y(yw0 yw0Var, boolean z) {
        yt9 yt9Var = this.C;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        if (z) {
            runOnUiThread(new qw0(this, 0));
        }
        this.C = ki1.C(androidx.lifecycle.b.a(this), null, null, new CMSReactActivity$onParamsResolved$2(yw0Var, this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ec, code lost:
    
        if (defpackage.ki1.S(r2, r4, r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object z(defpackage.au0 r11, java.lang.String r12, android.os.Bundle r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.CMSReactActivity.z(au0, java.lang.String, android.os.Bundle, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
