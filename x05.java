package defpackage;

import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class x05 {
    public static final long a(int i2, int i3) {
        return ((long) (i2 / i3)) * 1000;
    }

    public static final boolean b(InteractClipEntity interactClipEntity) {
        interactClipEntity.getClass();
        List<InteractOptionInfo> options = interactClipEntity.getOptions();
        if (options != null) {
            return !options.isEmpty();
        }
        return false;
    }

    public static final boolean c(InteractClipEntity interactClipEntity) {
        interactClipEntity.getClass();
        List<String> jump = interactClipEntity.getJump();
        if (jump != null) {
            return !jump.isEmpty();
        }
        return false;
    }

    public static final InteractEntity d(InteractCatalogBean interactCatalogBean, String str) {
        interactCatalogBean.getClass();
        str.getClass();
        InteractEntity interactEntity = new InteractEntity(0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, interactCatalogBean.getProgress(), null, null, 0, 0L, 65011711, null);
        interactEntity.set_lock(interactCatalogBean.is_lock());
        interactEntity.setBook_id(str);
        interactEntity.setChapter_id(interactCatalogBean.getChapter_id());
        interactEntity.setSerial_number(interactCatalogBean.getSerial_number());
        interactEntity.setVideo_pic(interactCatalogBean.getVideo_pic());
        interactEntity.setVideo_type(interactCatalogBean.getVideo_type());
        interactEntity.setT_book_id(interactCatalogBean.getT_book_id());
        interactEntity.setScreen_mode(interactCatalogBean.getScreen_mode());
        interactEntity.setLike_count(interactCatalogBean.getLike_count());
        return interactEntity;
    }
}
