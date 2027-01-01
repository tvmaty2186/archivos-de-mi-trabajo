package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.util.TTConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mcc {
    public static final ImmutableSet a = ImmutableSet.of("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final ImmutableList b = ImmutableList.of("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
    public static final ImmutableList c = ImmutableList.of(TTConst.TRACK_TYPE_AUTO, MBridgeConstans.DYNAMIC_VIEW_WX_APP, "am");
    public static final ImmutableList d = ImmutableList.of("_r", "_dbg");

    static {
        ev4 ev4Var = new ev4(4);
        ev4Var.e(15, ki1.k);
        ev4Var.e(15, ki1.l);
        ev4Var.b();
        ImmutableList.of("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }
}
