package defpackage;

import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class hu0 {
    public static final Set a = oz.Q(new Integer[]{106, 107, 108});
    public static final Set b = oz.Q(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_UNLOCK_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL});
    public static final Set c = oz.Q(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL});

    public static Integer a(VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr) {
        if (vipLimitTimeDiscountManager$DialogShowSceneArr.length == 0) {
            return null;
        }
        for (VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene : vipLimitTimeDiscountManager$DialogShowSceneArr) {
            if (b.contains(vipLimitTimeDiscountManager$DialogShowScene)) {
                return 105;
            }
        }
        for (VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 : vipLimitTimeDiscountManager$DialogShowSceneArr) {
            if (c.contains(vipLimitTimeDiscountManager$DialogShowScene2)) {
                return 102;
            }
        }
        if (oz.x(vipLimitTimeDiscountManager$DialogShowSceneArr) == VipLimitTimeDiscountManager$DialogShowScene.DISCOVER) {
            return 101;
        }
        if (oz.x(vipLimitTimeDiscountManager$DialogShowSceneArr) == VipLimitTimeDiscountManager$DialogShowScene.STORE) {
            return 103;
        }
        return oz.x(vipLimitTimeDiscountManager$DialogShowSceneArr) == VipLimitTimeDiscountManager$DialogShowScene.MEMBER ? 104 : null;
    }
}
