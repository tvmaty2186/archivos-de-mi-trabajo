package com.newleaf.app.android.victor.profile.message.common;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.bj6;
import defpackage.kf0;
import defpackage.kj6;
import defpackage.lf0;
import defpackage.lt8;
import defpackage.mj6;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.v10;
import defpackage.yi6;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final String g = getClass().getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2263h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2264i = new mr6();
    public final mr6 j = new mr6();
    public final mr6 k = new mr6();
    public final LinkedHashSet l = new LinkedHashSet();
    public final LinkedHashSet m = new LinkedHashSet();
    public int n = 1;
    public final int o = 20;
    public final int p = 99003;

    public static void n(a aVar, String str, String str2, List list, int i2) {
        String str3 = "";
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            list = null;
        }
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", "internal_message_center");
        int iL = aVar.l();
        if (iL == 1) {
            str3 = "new_message";
        } else if (iL == 2) {
            str3 = "system";
        }
        linkedHashMapN.put("tab_name", str3);
        linkedHashMapN.put("message_id", str2);
        linkedHashMapN.put("mes_show_list", list);
        lt8.a.I("m_custom_event", "internal_message_page_stat", linkedHashMapN);
    }

    public final void j(String str) {
        String string = str != null ? StringsKt.x0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0 || this.l.contains(string)) {
            return;
        }
        this.m.add(string);
    }

    public final ArrayList k(Object obj, List list) {
        kf0 bj6Var;
        try {
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : list) {
                    String strG0 = mq5.g0(((MessageInfo) obj2).getCreateTime() * 1000, "MMM dd");
                    strG0.getClass();
                    Object arrayList2 = linkedHashMap.get(strG0);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strG0, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    List<MessageInfo> list3 = (List) entry.getValue();
                    if (!list3.isEmpty()) {
                        kf0 kf0Var = obj instanceof kf0 ? (kf0) obj : null;
                        if (!Intrinsics.b(kf0Var != null ? kf0Var.a : null, str)) {
                            str.getClass();
                            arrayList.add(new mj6(str, null));
                        }
                        for (MessageInfo messageInfo : list3) {
                            int uiStyle = messageInfo.getUiStyle();
                            if (uiStyle == 1) {
                                str.getClass();
                                bj6Var = new bj6(str, messageInfo);
                            } else if (uiStyle == 2) {
                                str.getClass();
                                bj6Var = new yi6(str, messageInfo);
                            } else if (uiStyle != 3) {
                                bj6Var = null;
                            } else {
                                str.getClass();
                                bj6Var = new kj6(str, messageInfo);
                            }
                            if (bj6Var != null) {
                                arrayList.add(bj6Var);
                            }
                        }
                    }
                }
                return arrayList;
            }
            return null;
        } catch (Exception e) {
            yz0.n(e, "convertData  error:", this.g);
            return null;
        }
    }

    public abstract int l();

    public final void m(boolean z) {
        if (z) {
            this.n = 1;
            this.f2264i.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/ms/remind/message_center/list", new lf0(z, this, 0), new BaseMessageViewModel$getNetData$2(this, z, null));
    }
}
