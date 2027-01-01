package defpackage;

import com.newleaf.app.android.victor.hall.bean.TagBean;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hg4 extends cg4 {
    public final List a() {
        List<TagBean> tag_list = this.b.getTag_list();
        List<TagBean> list = tag_list;
        if (list == null || list.isEmpty()) {
            tag_list = null;
        }
        if (tag_list == null) {
            tag_list = EmptyList.INSTANCE;
        }
        return tag_list.size() > 4 ? tag_list.subList(0, 4) : tag_list;
    }
}
