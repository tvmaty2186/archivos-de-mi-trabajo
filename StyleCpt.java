package com.mbridge.msdk.config.component.style;

import android.animation.Animator;
import android.os.Build;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.mbridge.msdk.config.component.animation.g;
import com.mbridge.msdk.config.component.base.d;
import com.mbridge.msdk.config.dynamic.baseview.ComponentHorizontalScrollView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentScrollView;
import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import com.mbridge.msdk.config.dynamic.utils.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.do3;
import defpackage.e15;
import defpackage.iw9;
import defpackage.k5c;
import defpackage.qub;
import defpackage.yz7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class StyleCpt extends com.mbridge.msdk.config.component.base.a implements com.mbridge.msdk.config.component.vc.inter.a, d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.config.component.style.model.b f1253i;
    private XMLView j;
    private com.mbridge.msdk.config.component.style.inter.a k;
    private com.mbridge.msdk.config.component.common.express.d o;
    private final com.mbridge.msdk.config.component.animation.b g = new com.mbridge.msdk.config.component.animation.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.animation.d f1252h = new com.mbridge.msdk.config.component.animation.d();
    private final Map<View, f> l = new HashMap();
    private final Map<View, com.mbridge.msdk.config.dynamic.baseview.inter.c> m = new HashMap();
    private final Map<View, Runnable> n = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ int[] b;
        final /* synthetic */ int[] c;
        final /* synthetic */ long d;
        final /* synthetic */ Runnable[] e;

        public b(View view, int[] iArr, int[] iArr2, long j, Runnable[] runnableArr) {
            this.a = view;
            this.b = iArr;
            this.c = iArr2;
            this.d = j;
            this.e = runnableArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a.isShown()) {
                StyleCpt.this.n.remove(this.a);
                return;
            }
            int scrollX = this.a.getScrollX();
            int scrollY = this.a.getScrollY();
            int[] iArr = this.b;
            if (scrollX == iArr[0] && scrollY == iArr[1]) {
                int[] iArr2 = this.c;
                iArr2[0] = iArr2[0] + 1;
            } else {
                this.c[0] = 0;
            }
            iArr[0] = scrollX;
            iArr[1] = scrollY;
            if (this.c[0] < 2 && System.currentTimeMillis() - this.d <= 3000) {
                com.mbridge.msdk.foundation.same.threadpool.a.c().postDelayed(this.e[0], 200L);
            } else {
                StyleCpt.this.n.remove(this.a);
                StyleCpt.this.a("903014", this.a, scrollX, scrollY);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c implements com.mbridge.msdk.config.dynamic.baseview.inter.c {
        int a = 0;
        int b = 0;
        int c = 0;
        final /* synthetic */ f d;

        public c(f fVar) {
            this.d = fVar;
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.inter.c
        public void a(View view, int i2, int i3, int i4, int i5) {
            this.d.c();
            if (i2 == this.b && i3 == this.c) {
                int i6 = this.a + 1;
                this.a = i6;
                if (i6 >= 2) {
                    this.a = 0;
                    StyleCpt.this.a("903014", view, i2, i3);
                }
            } else {
                this.a = 0;
            }
            this.b = i2;
            this.c = i3;
        }
    }

    private boolean a(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if ("stop".equalsIgnoreCase(str) || com.mbridge.msdk.config.component.common.util.c.c("311").equals(str)) {
            this.f1252h.e(str2);
            return true;
        }
        if ("start".equalsIgnoreCase(str) || "animationStart".equalsIgnoreCase(str)) {
            if (z) {
                return false;
            }
            this.f1252h.d(str2);
            return true;
        }
        if (CampaignEx.JSON_NATIVE_VIDEO_PAUSE.equalsIgnoreCase(str) || "animationPause".equalsIgnoreCase(str)) {
            this.f1252h.b(str2);
            return true;
        }
        if (CampaignEx.JSON_NATIVE_VIDEO_RESUME.equalsIgnoreCase(str) || "animationResume".equalsIgnoreCase(str)) {
            this.f1252h.c(str2);
            return true;
        }
        if ("cancel".equalsIgnoreCase(str) || "animationCancel".equalsIgnoreCase(str)) {
            this.f1252h.a(str2, true);
            return true;
        }
        if (!"destroy".equalsIgnoreCase(str) && !"animationDestroy".equalsIgnoreCase(str)) {
            return false;
        }
        this.f1252h.a(str2);
        return true;
    }

    private void b(View view, com.mbridge.msdk.config.component.style.model.a aVar) {
        g gVarC;
        if (view == null || aVar == null) {
            return;
        }
        String strD = aVar.d();
        if (TextUtils.isEmpty(strD)) {
            strD = aVar.k();
        }
        String strC = aVar.c();
        Object objE = aVar.e();
        if (objE instanceof com.mbridge.msdk.config.component.animation.a) {
            com.mbridge.msdk.config.component.animation.a aVar2 = (com.mbridge.msdk.config.component.animation.a) objE;
            if (!TextUtils.isEmpty(aVar2.a())) {
                strD = aVar2.a();
            }
            strC = aVar2.b();
        }
        String str = strD;
        if (TextUtils.isEmpty(strC)) {
            strC = "start";
        }
        if (objE instanceof g) {
            gVarC = (g) objE;
        } else {
            gVarC = objE instanceof com.mbridge.msdk.config.component.animation.c ? ((com.mbridge.msdk.config.component.animation.c) objE).c() : null;
        }
        g gVar = gVarC;
        if (a(strC, str, gVar != null)) {
            return;
        }
        if (gVar != null) {
            boolean z = "1".equals(aVar.h()) || Boolean.parseBoolean(aVar.h());
            Animator animatorA = this.g.a(gVar, view);
            if (animatorA == null) {
                return;
            }
            this.f1252h.a(str, gVar, view, animatorA, z);
            return;
        }
        if (objE != null) {
            q0.b("StyleCpt", "Unsupported animationSpec type: " + objE.getClass().getName() + ", viewTag=" + aVar.k() + ", animationId=" + str);
        }
    }

    private void c(View view, com.mbridge.msdk.config.component.style.model.a aVar) {
        try {
            if (view == null) {
                q0.b("StyleCpt", "Widget view is null");
                return;
            }
            String strL = aVar.l();
            if (TextUtils.isEmpty(strL)) {
                return;
            }
            String[] strArrE = e(strL);
            if (strArrE.length != 2) {
                q0.b("StyleCpt", "Invalid widget location format: " + strL);
            } else {
                int i2 = Integer.parseInt(strArrE[0]);
                int i3 = Integer.parseInt(strArrE[1]);
                view.setX(i2);
                view.setY(i3);
            }
        } catch (Exception e) {
            qub.s(e, new StringBuilder("Error relocating widget: "), "StyleCpt");
        }
    }

    private void d(View view, com.mbridge.msdk.config.component.style.model.a aVar) {
        try {
            if (view == null) {
                q0.b("StyleCpt", "Widget view is null");
                return;
            }
            String strM = aVar.m();
            if (TextUtils.isEmpty(strM)) {
                return;
            }
            String[] strArrE = e(strM);
            if (strArrE.length != 2) {
                q0.b("StyleCpt", "Invalid widget size format: " + strM);
                return;
            }
            int i2 = Integer.parseInt(strArrE[0]);
            int i3 = Integer.parseInt(strArrE[1]);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i2;
                layoutParams.height = i3;
                view.setLayoutParams(layoutParams);
            }
        } catch (Exception e) {
            qub.s(e, new StringBuilder("Error resizing widget: "), "StyleCpt");
        }
    }

    private void e(View view, com.mbridge.msdk.config.component.style.model.a aVar) {
        if (view == null) {
            q0.d("StyleCpt", "scrollToOffset target is null: " + aVar.k());
            return;
        }
        if (!(view instanceof ScrollView) && !(view instanceof HorizontalScrollView)) {
            q0.d("StyleCpt", "scrollToOffset target is not a ScrollView: " + aVar.k());
            return;
        }
        String strJ = aVar.j();
        if (TextUtils.isEmpty(strJ)) {
            q0.d("StyleCpt", "scroll_offset is empty");
            return;
        }
        int[] iArrF = f(strJ);
        if (iArrF == null || iArrF.length < 2) {
            q0.d("StyleCpt", "scroll_offset parse failed: " + strJ);
            return;
        }
        boolean zEquals = "1".equals(aVar.i());
        a(view);
        a("903012", view, iArrF[0], iArrF[1]);
        if (!zEquals) {
            view.scrollTo(iArrF[0], iArrF[1]);
            a("903014", view, iArrF[0], iArrF[1]);
        } else {
            if (view instanceof HorizontalScrollView) {
                ((HorizontalScrollView) view).smoothScrollTo(iArrF[0], iArrF[1]);
            } else {
                ((ScrollView) view).smoothScrollTo(iArrF[0], iArrF[1]);
            }
            h(view);
        }
    }

    private void f() {
        Iterator<Map.Entry<View, com.mbridge.msdk.config.dynamic.baseview.inter.c>> it = this.m.entrySet().iterator();
        while (it.hasNext()) {
            View key = it.next().getKey();
            if (key instanceof ComponentScrollView) {
                ((ComponentScrollView) key).setScrollChangedListener(null);
            } else if (key instanceof ComponentHorizontalScrollView) {
                ((ComponentHorizontalScrollView) key).setScrollChangedListener(null);
            }
        }
        for (f fVar : this.l.values()) {
            if (fVar != null) {
                fVar.a();
            }
        }
        this.l.clear();
        this.m.clear();
        for (Runnable runnable : this.n.values()) {
            if (runnable != null) {
                com.mbridge.msdk.foundation.same.threadpool.a.c().removeCallbacks(runnable);
            }
        }
        this.n.clear();
    }

    private void g() {
        XMLView xMLView = this.j;
        if (xMLView != null) {
            this.f1252h.a(xMLView);
            HashMap map = new HashMap();
            if (e() != null) {
                e().removeView(this.j);
            }
            Map<String, Object> mapL = l();
            if (!mapL.isEmpty()) {
                map.putAll(mapL);
            }
            b(a("903005", (Map<String, Object>) map));
            this.j = null;
        }
        f();
        Object objB = this.d.b((Object) com.mbridge.msdk.config.component.common.util.c.c("sdk_context"));
        if (objB instanceof Map) {
            Object obj = ((Map) objB).get("lifecycleListeners");
            if (obj instanceof List) {
                ((List) obj).clear();
            }
        }
    }

    private void h() {
        String strB = this.f1253i.b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        try {
            if (strB.equals(com.mbridge.msdk.config.component.common.util.c.c("319"))) {
                r();
                return;
            }
            if (strB.equals(com.mbridge.msdk.config.component.common.util.c.c("325"))) {
                m();
            } else if (strB.equals(com.mbridge.msdk.config.component.common.util.c.c("326"))) {
                a(8);
            } else if (strB.equals(com.mbridge.msdk.config.component.common.util.c.c("307"))) {
                g();
            }
        } catch (Exception e) {
            q0.b("StyleCpt", "Error in doRenderTemplateAction", e);
            a("", do3.g(e, new StringBuilder("Command execute error ")));
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    private void i() {
        View view;
        com.mbridge.msdk.config.component.style.model.b bVar = this.f1253i;
        if (bVar == null || bVar.f() == null) {
            return;
        }
        for (com.mbridge.msdk.config.component.style.model.a aVar : this.f1253i.f()) {
            if (aVar != null) {
                String strA = aVar.a();
                String strK = aVar.k();
                if (!TextUtils.isEmpty(strA)) {
                    View viewD = d(strK);
                    Object objB = aVar.b();
                    if (objB instanceof View) {
                        view = (View) objB;
                    } else if (objB == null || "".equals(objB)) {
                        view = null;
                    } else {
                        Object objC = c(String.valueOf(objB));
                        if (objC instanceof View) {
                            view = (View) objC;
                        } else {
                            view = null;
                        }
                    }
                    if (viewD != null || view != null) {
                        try {
                            if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("319"))) {
                                g(viewD);
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("325"))) {
                                b(viewD);
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("357"))) {
                                c(viewD);
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("328"))) {
                                a(viewD, aVar);
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("327"))) {
                                f(viewD);
                            } else if ("animate".equalsIgnoreCase(strA)) {
                                b(viewD, aVar);
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("353"))) {
                                a((Object) view);
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("354"))) {
                                b((Object) view);
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("355"))) {
                                a(view, aVar.f());
                            } else if (strA.equals(com.mbridge.msdk.config.component.common.util.c.c("356"))) {
                                e(viewD, aVar);
                            }
                            d(viewD, aVar);
                            c(viewD, aVar);
                        } catch (Exception e) {
                            q0.b("StyleCpt", "Error in doWidgetViewAction", e);
                        }
                    }
                }
            }
        }
    }

    private void j() {
        com.mbridge.msdk.config.component.style.model.b bVar = this.f1253i;
        if (bVar == null || TextUtils.isEmpty(bVar.e())) {
            return;
        }
        this.j = com.mbridge.msdk.config.dynamic.utils.d.a(e(), SameMD5.getMD5(this.f1253i.e()));
    }

    private List<Object> k() {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                ViewGroup viewGroupE = e();
                if (viewGroupE != null && (rootWindowInsets = viewGroupE.getRootWindowInsets()) != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null) {
                    int safeInsetLeft = displayCutout.getSafeInsetLeft();
                    int safeInsetTop = displayCutout.getSafeInsetTop();
                    int safeInsetRight = displayCutout.getSafeInsetRight();
                    int safeInsetBottom = displayCutout.getSafeInsetBottom();
                    if (safeInsetLeft != 0 || safeInsetTop != 0 || safeInsetRight != 0 || safeInsetBottom != 0) {
                        arrayList.add(Integer.valueOf(displayCutout.getSafeInsetLeft()));
                        arrayList.add(Integer.valueOf(displayCutout.getSafeInsetTop()));
                        arrayList.add(Integer.valueOf(displayCutout.getSafeInsetRight()));
                        arrayList.add(Integer.valueOf(displayCutout.getSafeInsetBottom()));
                        return arrayList;
                    }
                }
            } catch (Throwable th) {
                q0.b("StyleCpt", th.getMessage());
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> l() {
        String strG;
        List<com.mbridge.msdk.config.component.style.model.a> listF = this.f1253i.f();
        if (listF != null && !listF.isEmpty()) {
            for (com.mbridge.msdk.config.component.style.model.a aVar : listF) {
                if (aVar != null && (strG = aVar.g()) != null) {
                    strG.equals("1");
                }
            }
        }
        return com.mbridge.msdk.config.dynamic.utils.d.a((ViewGroup) this.j);
    }

    private void m() {
        XMLView xMLView = this.j;
        if (xMLView == null) {
            return;
        }
        xMLView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        h();
        i();
    }

    private void q() {
        if (this.k != null) {
            return;
        }
        this.k = new a();
    }

    private void r() {
        b(a("903002", new HashMap<>()));
        XMLView xMLView = this.j;
        if (xMLView == null) {
            a(0);
        } else if (xMLView.getVisibility() != 0) {
            this.j.setVisibility(0);
        }
        HashMap map = new HashMap();
        Map<String, Object> mapL = l();
        if (!mapL.isEmpty()) {
            map.putAll(mapL);
        }
        List<Object> listK = k();
        if (listK != null && !listK.isEmpty()) {
            map.put("cutout_insets", listK);
        }
        b(a("903006", (Map<String, Object>) map));
        com.mbridge.msdk.config.component.style.model.b bVar = this.f1253i;
        if (bVar == null || !"1".equalsIgnoreCase(bVar.a())) {
            return;
        }
        b(listK);
    }

    public void o() {
        b(a("903004", (Map<String, Object>) new HashMap()));
    }

    public void p() {
        b(a("903003", (Map<String, Object>) new HashMap()));
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements com.mbridge.msdk.config.component.style.inter.a {
        public a() {
        }

        @Override // com.mbridge.msdk.config.component.style.inter.a
        public void a(String str, Map<String, Object> map) {
            HashMap map2 = new HashMap();
            String strC = com.mbridge.msdk.config.component.common.util.c.c("view_tag");
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            map2.put(strC, str);
            if (map != null && !map.isEmpty()) {
                map2.putAll(map);
            }
            Map mapL = StyleCpt.this.l();
            if (!mapL.isEmpty()) {
                map2.put("all_properties", mapL);
            }
            StyleCpt styleCpt = StyleCpt.this;
            styleCpt.b(styleCpt.a("903010", (Map<String, Object>) map2));
        }

        @Override // com.mbridge.msdk.config.component.style.inter.a
        public void a(Map<String, Object> map) {
            if (map != null) {
                StyleCpt styleCpt = StyleCpt.this;
                styleCpt.b(styleCpt.a("903008", map));
            }
        }
    }

    private void c(View view) {
        if (view != null) {
            view.setVisibility(4);
            HashMap map = new HashMap();
            map.put(com.mbridge.msdk.config.component.common.util.c.c("view_tag"), view.getTag());
            b(a("903009", (Map<String, Object>) map));
        }
    }

    private int c(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return Integer.parseInt(String.valueOf(obj).trim());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        HashMap mapM = k5c.m("click_x", "-999", "click_y", "-999");
        mapM.put("click_time", String.valueOf(System.currentTimeMillis()));
        mapM.put("is_gesture", "1");
        mapM.put(com.mbridge.msdk.config.component.common.util.c.c("view_tag"), view.getTag());
        Map<String, Object> mapL = l();
        if (!mapL.isEmpty()) {
            mapM.put("all_properties", mapL);
        }
        b(a("903010", (Map<String, Object>) mapM));
    }

    private Object c(String str) {
        try {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
            aVar.a((Map<? extends String, ?>) this.d.b());
            aVar.a("self", this.j);
            if (this.o == null) {
                this.o = new com.mbridge.msdk.config.component.common.express.d();
            }
            Object objA = this.o.a(str, aVar);
            if (objA != null) {
                return objA;
            }
            return null;
        } catch (Throwable th) {
            q0.b("StyleCpt", "resolveScrollOffset expr error: " + th.getMessage(), th);
            return null;
        }
    }

    private void g(View view) {
        if (view != null) {
            view.setVisibility(0);
            HashMap map = new HashMap();
            map.put(com.mbridge.msdk.config.component.common.util.c.c("view_tag"), view.getTag());
            b(a("903008", (Map<String, Object>) map));
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<com.mbridge.msdk.config.component.base.b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        j();
        com.mbridge.msdk.foundation.same.threadpool.a.c().post(new yz7(this, 29));
        arrayList.addAll(a(b("903011", (Map<String, Object>) null)));
        return arrayList;
    }

    private View d(String str) {
        if (this.j == null) {
            ViewGroup viewGroupE = e();
            if (viewGroupE == null) {
                return null;
            }
            return str.equals("self") ? viewGroupE : viewGroupE.findViewWithTag(str);
        }
        boolean zEquals = str.equals("self");
        XMLView xMLView = this.j;
        return zEquals ? xMLView : xMLView.findViewWithTag(str);
    }

    private void h(View view) {
        Runnable runnableRemove = this.n.remove(view);
        if (runnableRemove != null) {
            com.mbridge.msdk.foundation.same.threadpool.a.c().removeCallbacks(runnableRemove);
        }
        b bVar = new b(view, new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}, new int[]{0}, System.currentTimeMillis(), runnableArr);
        Runnable[] runnableArr = {bVar};
        this.n.put(view, bVar);
        com.mbridge.msdk.foundation.same.threadpool.a.c().postDelayed(runnableArr[0], 200L);
    }

    private void f(View view) {
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) view.getParent()).removeView(view);
    }

    private int[] f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Object objC = c(str);
            if (objC instanceof List) {
                List list = (List) objC;
                if (list.size() >= 2) {
                    return new int[]{c(list.get(0)), c(list.get(1))};
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void a() {
        super.a();
        q();
    }

    @Override // com.mbridge.msdk.config.component.base.d
    public boolean a(Map<?, ?> map) {
        if (map != null && !map.isEmpty()) {
            Object obj = map.get(com.mbridge.msdk.config.component.common.util.c.c("16"));
            if (obj instanceof Map) {
                Object obj2 = ((Map) obj).get(com.mbridge.msdk.config.component.common.util.c.c("116"));
                if (obj2 instanceof String) {
                    String strValueOf = String.valueOf(obj2);
                    if (!TextUtils.isEmpty(strValueOf)) {
                        return strValueOf.equals(this.f1253i.e());
                    }
                }
            }
        }
        return false;
    }

    private String[] e(String str) {
        if (TextUtils.isEmpty(str)) {
            return new String[0];
        }
        return str.replaceAll("[\\[\\]]", "").split(",");
    }

    private void a(String str, String str2) {
        q0.b("StyleCpt", str2);
        HashMap map = new HashMap();
        map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), str2);
        map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), str);
        b(a("903007", (Map<String, Object>) map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        a("903013", view, view.getScrollX(), view.getScrollY());
    }

    private void a(Object obj, float f) {
        if (obj instanceof View) {
            boolean zB = com.mbridge.msdk.config.dynamic.utils.g.b((View) obj, f);
            HashMap map = new HashMap();
            map.put(com.mbridge.msdk.config.component.common.util.c.c("is_check_display"), "1");
            b(a(zB ? "903009" : "903008", (Map<String, Object>) map));
        }
    }

    private void a(Object obj) {
        if (obj instanceof View) {
            ((View) obj).setOnClickListener(new e15(this, 29));
        }
    }

    private void a(View view, com.mbridge.msdk.config.component.style.model.a aVar) {
        try {
            Object objB = aVar.b();
            View view2 = objB instanceof View ? (View) objB : null;
            if (view2 == null) {
                q0.b("StyleCpt", "Action view is null");
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (view2.getParent() != null) {
                    ((ViewGroup) view2.getParent()).removeView(view2);
                }
                viewGroup.addView(view2);
            }
        } catch (Exception e) {
            qub.s(e, new StringBuilder("Error adding widget: "), "StyleCpt");
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "903001";
        this.f1253i = new com.mbridge.msdk.config.component.style.model.b(map);
    }

    private void b(Object obj) {
        if (obj instanceof View) {
            ((View) obj).setOnClickListener(null);
        }
    }

    private void b(View view) {
        if (view != null) {
            view.setVisibility(8);
            HashMap map = new HashMap();
            map.put(com.mbridge.msdk.config.component.common.util.c.c("view_tag"), view.getTag());
            b(a("903009", (Map<String, Object>) map));
        }
    }

    private void a(int i2) {
        b(i2);
    }

    @Override // com.mbridge.msdk.config.component.vc.inter.a
    public void a(String str) {
        str.getClass();
        if (str.equals("onStop")) {
            p();
        } else if (str.equals("onResume")) {
            o();
        }
    }

    private void b(int i2) {
        XMLView xMLView;
        String strE = this.f1253i.e();
        if (!TextUtils.isEmpty(strE) && !TextUtils.isEmpty(this.f1253i.c())) {
            try {
                XMLView xMLView2 = (XMLView) new com.mbridge.msdk.config.dynamic.a().a(this.f1253i.c(), e(), this.d);
                this.j = xMLView2;
                if (xMLView2 == null) {
                    a("2000004", "xml render fail");
                    return;
                }
                xMLView2.setRenderMap(strE);
                this.j.setXmlViewActionListener(this.k);
                if (e() == null || (xMLView = this.j) == null) {
                    return;
                }
                xMLView.setVisibility(i2);
                return;
            } catch (Exception e) {
                a("2000004", e.getMessage());
                return;
            }
        }
        a("2000001", "Template Url or path is empty");
    }

    private void a(View view) {
        if (view == null) {
            return;
        }
        if (((view instanceof ScrollView) || (view instanceof HorizontalScrollView)) && !this.m.containsKey(view)) {
            f fVar = new f(new iw9(1, this, view));
            this.l.put(view, fVar);
            c cVar = new c(fVar);
            this.m.put(view, cVar);
            if (view instanceof ComponentScrollView) {
                ((ComponentScrollView) view).setScrollChangedListener(cVar);
            } else if (view instanceof ComponentHorizontalScrollView) {
                ((ComponentHorizontalScrollView) view).setScrollChangedListener(cVar);
            }
        }
    }

    private void b(List<Object> list) {
        XMLView xMLView;
        View viewFindViewWithTag;
        if (list != null) {
            try {
                if (!list.isEmpty() && list.size() >= 4 && (xMLView = this.j) != null && (viewFindViewWithTag = xMLView.findViewWithTag("topController")) != null) {
                    viewFindViewWithTag.setPadding(Math.max(((Integer) list.get(0)).intValue(), viewFindViewWithTag.getPaddingLeft()), Math.max(((Integer) list.get(1)).intValue(), viewFindViewWithTag.getPaddingTop()), Math.max(((Integer) list.get(2)).intValue(), viewFindViewWithTag.getPaddingRight()), Math.max(((Integer) list.get(3)).intValue(), viewFindViewWithTag.getPaddingBottom()));
                }
            } catch (Throwable th) {
                q0.b("StyleCpt", th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, View view, int i2, int i3) {
        HashMap map = new HashMap();
        map.put(com.mbridge.msdk.config.component.common.util.c.c("view_tag"), view.getTag());
        HashMap map2 = new HashMap();
        k5c.z(i2, map2, "x", i3, "y");
        map.put(com.mbridge.msdk.config.component.common.util.c.c("212"), map2);
        b(a(str, (Map<String, Object>) map));
    }
}
