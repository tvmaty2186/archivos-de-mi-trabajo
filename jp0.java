package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.mvvm.a;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jp0 extends a {
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f3415h = new ObservableArrayList();

    public static void j(String str, String str2, String str3, String str4, int i2, int i3, String str5, int i4) {
        str2.getClass();
        str4.getClass();
        str5.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", str2);
        linkedHashMap.put("_page_name", str3);
        linkedHashMap.put("_story_id", str4);
        yz0.t(linkedHashMap, "t_book_id", str5, i2, "shelf_id");
        linkedHashMap.put("wait_free_status", Integer.valueOf(i3));
        linkedHashMap.put("is_online", Integer.valueOf(i4));
        lt8.a.I("m_custom_event", "story_detail_scene", linkedHashMap);
    }
}
