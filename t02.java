package defpackage;

import com.newleaf.app.android.victor.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t02 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(17);
        a = map;
        k5c.z(R.layout.common_dialog_new_layout, map, "layout/common_dialog_new_layout_0", R.layout.common_view_back, "layout/common_view_back_0");
        map.put("layout/common_view_load_fail_error_0", Integer.valueOf(R.layout.common_view_load_fail_error));
        Integer numValueOf = Integer.valueOf(R.layout.dialog_choose_pay_method_layout);
        map.put("layout-land/dialog_choose_pay_method_layout_0", numValueOf);
        do3.s(map, "layout/dialog_choose_pay_method_layout_0", numValueOf, R.layout.dialog_common_view_loading, "layout/dialog_common_view_loading_0");
        k5c.z(R.layout.dialog_custom_share, map, "layout/dialog_custom_share_0", R.layout.dialog_pay_item_layout, "layout/dialog_pay_item_layout_0");
        map.put("layout/dialog_pay_retention_layout_0", Integer.valueOf(R.layout.dialog_pay_retention_layout));
        Integer numValueOf2 = Integer.valueOf(R.layout.dialog_payment_protection_layout);
        map.put("layout-land/dialog_payment_protection_layout_0", numValueOf2);
        do3.s(map, "layout/dialog_payment_protection_layout_0", numValueOf2, R.layout.dialog_recharge_confirm_layout, "layout/dialog_recharge_confirm_layout_0");
        map.put("layout/dialog_recharge_method_v2_item_layout_0", Integer.valueOf(R.layout.dialog_recharge_method_v2_item_layout));
        Integer numValueOf3 = Integer.valueOf(R.layout.dialog_recharge_method_v2_layout);
        map.put("layout-land/dialog_recharge_method_v2_layout_0", numValueOf3);
        do3.s(map, "layout/dialog_recharge_method_v2_layout_0", numValueOf3, R.layout.include_title_bar, "layout/include_title_bar_0");
        map.put("layout/item_custom_share_layout_0", Integer.valueOf(R.layout.item_custom_share_layout));
    }
}
