package defpackage;

import com.newleaf.app.android.victor.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q02 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(7);
        a = map;
        k5c.z(R.layout.activity_comic, map, "layout/activity_comic_0", R.layout.fragment_comic_read, "layout/fragment_comic_read_0");
        k5c.z(R.layout.include_comic_title_bar, map, "layout/include_comic_title_bar_0", R.layout.item_comic_pre_image, "layout/item_comic_pre_image_0");
        k5c.z(R.layout.layout_comic_book_refresh, map, "layout/layout_comic_book_refresh_0", R.layout.layout_comic_item_load_fail_view, "layout/layout_comic_item_load_fail_view_0");
        map.put("layout/layout_comic_item_load_fail_view_small_0", Integer.valueOf(R.layout.layout_comic_item_load_fail_view_small));
    }
}
