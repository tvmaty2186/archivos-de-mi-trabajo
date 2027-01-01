package com.newleaf.app.android.victor.profile.preference;

import defpackage.dd1;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.qc4;
import defpackage.r58;
import defpackage.rv;
import defpackage.s2b;
import defpackage.s58;
import defpackage.v10;
import defpackage.ya1;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final kotlinx.coroutines.sync.a a = rv.a();

    public static final String a(List list) {
        String id;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof r58) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            r58 r58Var = (r58) obj2;
            String str = r58Var.b;
            PreferenceTagInfo preferenceTagInfo = r58Var.c;
            if (str != null && str.length() > 0 && (id = preferenceTagInfo.getId()) != null && id.length() > 0 && preferenceTagInfo.isSelected()) {
                arrayList2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str2 = ((r58) obj3).b;
            Object arrayList3 = linkedHashMap.get(str2);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str2, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            String strValueOf = String.valueOf(str3);
            List list3 = list2;
            ArrayList arrayList5 = new ArrayList(dd1.o(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList5.add(String.valueOf(((r58) it.next()).c.getId()));
            }
            arrayList4.add(new PreferenceSaveInfo(strValueOf, CollectionsKt.q0(CollectionsKt.s0(arrayList5))));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        if (arrayList4 != null) {
            return qc4.a.toJson(arrayList4);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(ContinuationImpl continuationImpl) {
        PreferenceUtils$clearSavedPreferenceParams$1 preferenceUtils$clearSavedPreferenceParams$1;
        Mutex mutex;
        if (continuationImpl instanceof PreferenceUtils$clearSavedPreferenceParams$1) {
            preferenceUtils$clearSavedPreferenceParams$1 = (PreferenceUtils$clearSavedPreferenceParams$1) continuationImpl;
            int i2 = preferenceUtils$clearSavedPreferenceParams$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                preferenceUtils$clearSavedPreferenceParams$1.label = i2 - Integer.MIN_VALUE;
            } else {
                preferenceUtils$clearSavedPreferenceParams$1 = new PreferenceUtils$clearSavedPreferenceParams$1(continuationImpl);
            }
        } else {
            preferenceUtils$clearSavedPreferenceParams$1 = new PreferenceUtils$clearSavedPreferenceParams$1(continuationImpl);
        }
        Object obj = preferenceUtils$clearSavedPreferenceParams$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = preferenceUtils$clearSavedPreferenceParams$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            kotlinx.coroutines.sync.a aVar = a;
            preferenceUtils$clearSavedPreferenceParams$1.L$0 = aVar;
            preferenceUtils$clearSavedPreferenceParams$1.I$0 = 0;
            preferenceUtils$clearSavedPreferenceParams$1.label = 1;
            if (aVar.a(preferenceUtils$clearSavedPreferenceParams$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = aVar;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) preferenceUtils$clearSavedPreferenceParams$1.L$0;
            kotlin.b.b(obj);
        }
        try {
            Lazy lazy = s2b.a;
            s2b.w("");
            Unit unit = Unit.a;
            mutex.b(null);
            rv.S("PreferenceUtils", "clearSavedPreferenceParams");
            return Unit.a;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }

    public static final boolean c(List list) {
        String id;
        list.getClass();
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (Object obj : list2) {
            if (obj instanceof r58) {
                r58 r58Var = (r58) obj;
                PreferenceTagInfo preferenceTagInfo = r58Var.c;
                String str = r58Var.b;
                if (str != null && str.length() > 0 && (id = preferenceTagInfo.getId()) != null && id.length() > 0 && preferenceTagInfo.isSelected()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void d(Integer num, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", str2);
        if (num != null) {
            linkedHashMapN.put("shelf_id", Integer.valueOf(num.intValue()));
        }
        if (str3 != null && str3.length() > 0) {
            linkedHashMapN.put("tag_info", str3);
        }
        lt8.a.I("m_custom_event", "choose_favorite_style_click", linkedHashMapN);
    }

    public static /* synthetic */ void e(String str, String str2, Integer num, String str3, int i2) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        d(num, str, str2, str3);
    }

    public static final yt9 f(String str, Boolean bool, Boolean bool2, ya1 ya1Var, Function0 function0, Function1 function1, Function1 function2) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        return com.newleaf.app.android.victor.util.c.c(ya1Var, "/api/ms/contentPreference/save", new PreferenceUtils$savePreferenceByNet$1(bool, str, function1, null), new PreferenceUtils$savePreferenceByNet$2(str, function0, bool2, function2, null));
    }

    public static final ArrayList g(List list, boolean z) {
        String category;
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PreferenceGroupInfo preferenceGroupInfo = (PreferenceGroupInfo) it.next();
            List<PreferenceTagInfo> items = preferenceGroupInfo.getItems();
            if (items != null && (!items.isEmpty())) {
                if (z && (category = preferenceGroupInfo.getCategory()) != null) {
                    if (category.length() <= 0) {
                        category = null;
                    }
                    if (category != null) {
                        arrayList.add(new s58(category));
                    }
                }
                Iterator<T> it2 = preferenceGroupInfo.getItems().iterator();
                while (it2.hasNext()) {
                    arrayList.add(new r58(preferenceGroupInfo.getCategory(), preferenceGroupInfo.getCategoryId(), (PreferenceTagInfo) it2.next()));
                }
            }
        }
        return arrayList;
    }
}
