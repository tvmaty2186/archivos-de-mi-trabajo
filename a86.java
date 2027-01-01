package defpackage;

import com.newleaf.app.android.victor.marketing.a;
import com.newleaf.app.android.victor.marketing.bean.DiscountBundle;
import com.newleaf.app.android.victor.marketing.bean.DiscountSceneEntry;
import com.newleaf.app.android.victor.marketing.bean.LotteryBundle;
import com.newleaf.app.android.victor.marketing.bean.LotterySceneEntry;
import com.newleaf.app.android.victor.marketing.bean.PopupBundle;
import com.newleaf.app.android.victor.marketing.bean.RetainBundle;
import com.newleaf.app.android.victor.marketing.bean.RetainSceneEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a86 {
    public static final HashMap a = new HashMap();

    public static void a(int i2) {
        PopupBundle popupBundleH = a.h();
        if (popupBundleH != null) {
            fu0 fu0Var = fu0.a;
            String config_id = popupBundleH.getConfig_id();
            if (config_id == null) {
                config_id = "";
            }
            fu0Var.i(i2, config_id);
            return;
        }
        if (a.c()) {
            Integer numValueOf = Integer.valueOf(i2);
            Integer numValueOf2 = Integer.valueOf(i2);
            HashMap map = a;
            Integer num = (Integer) map.get(numValueOf2);
            map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
    }

    public static void b() {
        PopupBundle popupBundleH = a.h();
        if (popupBundleH == null) {
            return;
        }
        LotteryBundle lottery = popupBundleH.getLottery();
        List<LotterySceneEntry> scene_list = lottery != null ? lottery.getScene_list() : null;
        if (scene_list == null) {
            scene_list = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = scene_list.iterator();
        while (it.hasNext()) {
            String config_id = ((LotterySceneEntry) it.next()).getConfig_id();
            if (config_id == null || config_id.length() <= 0) {
                config_id = null;
            }
            if (config_id != null) {
                arrayList.add(config_id);
            }
        }
        Set<String> setT0 = CollectionsKt.t0(arrayList);
        synchronized (fu0.a) {
            try {
                setT0.getClass();
                if (setT0.isEmpty()) {
                    return;
                }
                HashMap mapB = fu0.b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strL = fu0.l();
                for (String str : setT0) {
                    if (str.length() != 0) {
                        eu0 eu0Var = (eu0) mapB.get(str);
                        if (eu0Var == null) {
                            eu0Var = new eu0();
                        }
                        eu0Var.d = Intrinsics.b(eu0Var.e, strL) ? 1 + eu0Var.d : 1;
                        eu0Var.e = strL;
                        eu0Var.f = jCurrentTimeMillis;
                        mapB.put(str, eu0Var);
                    }
                }
                fu0.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v37, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    public static void c(uka ukaVar, Function1 function1) {
        Object arrayList;
        Throwable th;
        int i2;
        Object obj;
        Object arrayList2;
        Object obj2;
        Object obj3;
        Object obj4;
        Integer num;
        PopupBundle popupBundleH = a.h();
        if (popupBundleH == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (!ukaVar.g && ukaVar.f && ((num = ukaVar.f4298h) == null || num.intValue() != 3)) {
            fu0 fu0Var = fu0.a;
            String config_id = popupBundleH.getConfig_id();
            if (config_id == null) {
                config_id = "";
            }
            fu0Var.i(ukaVar.b, config_id);
        }
        boolean zContains = hu0.a.contains(Integer.valueOf(ukaVar.b));
        boolean z = a.m;
        if (ukaVar.e) {
            LotteryBundle lottery = popupBundleH.getLottery();
            List<LotterySceneEntry> scene_list = lottery != null ? lottery.getScene_list() : null;
            if (scene_list == null) {
                scene_list = EmptyList.INSTANCE;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : scene_list) {
                if (((LotterySceneEntry) obj5).getScene() == ukaVar.b) {
                    arrayList3.add(obj5);
                }
            }
            arrayList = new ArrayList(dd1.o(arrayList3, 10));
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj6 = arrayList3.get(i3);
                i3++;
                arrayList.add(new z06((LotterySceneEntry) obj6));
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        Pair pair = new Pair("lottery", arrayList);
        if (!ukaVar.f || z) {
            th = null;
            i2 = 0;
            obj = EmptyList.INSTANCE;
        } else {
            DiscountBundle vip_discount = popupBundleH.getVip_discount();
            List<DiscountSceneEntry> scene_list2 = vip_discount != null ? vip_discount.getScene_list() : null;
            if (scene_list2 == null) {
                scene_list2 = EmptyList.INSTANCE;
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj7 : scene_list2) {
                if (((DiscountSceneEntry) obj7).getScene() == ukaVar.b) {
                    arrayList4.add(obj7);
                }
            }
            ArrayList arrayList5 = new ArrayList(dd1.o(arrayList4, 10));
            int size2 = arrayList4.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj8 = arrayList4.get(i4);
                i4++;
                DiscountSceneEntry discountSceneEntry = (DiscountSceneEntry) obj8;
                String config_id2 = popupBundleH.getConfig_id();
                arrayList5.add(new ao2(discountSceneEntry, config_id2 == null ? "" : config_id2));
            }
            th = null;
            i2 = 0;
            obj = arrayList5;
        }
        Pair pair2 = new Pair("vip_discount", obj);
        if (!zContains || z) {
            arrayList2 = EmptyList.INSTANCE;
        } else {
            RetainBundle retain = popupBundleH.getRetain();
            Object scene_list3 = retain != null ? retain.getScene_list() : th;
            if (scene_list3 == null) {
                scene_list3 = EmptyList.INSTANCE;
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj9 : (Iterable) scene_list3) {
                if (((RetainSceneEntry) obj9).getScene() == ukaVar.b) {
                    arrayList6.add(obj9);
                }
            }
            arrayList2 = new ArrayList(dd1.o(arrayList6, 10));
            int size3 = arrayList6.size();
            int i5 = i2;
            while (i5 < size3) {
                Object obj10 = arrayList6.get(i5);
                i5++;
                RetainSceneEntry retainSceneEntry = (RetainSceneEntry) obj10;
                String config_id3 = popupBundleH.getConfig_id();
                if (config_id3 == null) {
                    config_id3 = "";
                }
                arrayList2.add(new ao2(retainSceneEntry, config_id3));
            }
        }
        Map mapH = b.h(pair, pair2, new Pair("retain", arrayList2));
        List listI = zContains ? cd1.i("retain", "lottery", "vip_discount") : cd1.i("lottery", "vip_discount", "retain");
        ArrayList arrayList7 = new ArrayList();
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            Iterable iterable = (List) mapH.get((String) it.next());
            if (iterable == null) {
                iterable = EmptyList.INSTANCE;
            }
            hd1.s(iterable, arrayList7);
        }
        HashMap map = new HashMap();
        int i6 = ukaVar.b;
        Set set = hu0.a;
        switch (i6) {
            case 101:
                obj2 = "hall";
                break;
            case 102:
                obj2 = "before_panel";
                break;
            case 103:
                obj2 = "mall";
                break;
            case 104:
                obj2 = "member_center";
                break;
            case 105:
                obj2 = "close_panel";
                break;
            case 106:
                obj2 = "mall_pay_cancel";
                break;
            case 107:
                obj2 = "member_center_cancel_pay";
                break;
            case 108:
                obj2 = "player_cancel_pay";
                break;
            default:
                obj2 = th;
                break;
        }
        if (obj2 == null) {
            obj3 = EmptyList.INSTANCE;
        } else {
            Map<String, List<String>> priority = popupBundleH.getPriority();
            obj3 = priority != null ? (List) priority.get(obj2) : th;
            if (obj3 == null) {
                obj3 = EmptyList.INSTANCE;
            }
        }
        int i7 = i2;
        for (Object obj11 : (Iterable) obj3) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                cd1.n();
                throw th;
            }
            String str = (String) obj11;
            if (!map.containsKey(str)) {
                map.put(str, Integer.valueOf(i7));
            }
            i7 = i8;
        }
        nd4 nd4Var = new nd4(map, 21);
        c35 c35Var = new c35(15);
        Function1[] function1Arr = new Function1[2];
        function1Arr[i2] = nd4Var;
        function1Arr[1] = c35Var;
        Iterator it2 = CollectionsKt.i0(arrayList7, ti1.a(function1Arr)).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj4 = th;
                break;
            }
            Object next = it2.next();
            if (((y76) next).c(ukaVar)) {
                obj4 = next;
                break;
            }
        }
        y76 y76Var = (y76) obj4;
        if (y76Var == null) {
            function1.invoke(Boolean.FALSE);
        } else {
            y76Var.b(ukaVar, new jk9(new z76(i2, function1), new z76(1, function1), new jx5(28)));
        }
    }
}
