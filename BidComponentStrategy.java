package com.mbridge.msdk.out.strategy.component;

import android.app.Activity;
import com.facebook.AccessToken;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.strategy.IBidVideoAdStrategy;
import defpackage.qub;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class BidComponentStrategy extends BaseVideoComponentStrategy implements IBidVideoAdStrategy {
    public BidComponentStrategy(String str, String str2, int i2) {
        super(str, str2, i2);
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public boolean isBidReady() {
        try {
            if (com.mbridge.msdk.config.manager.a.c().e()) {
                return isReadyWithSyncWait(true);
            }
            return false;
        } catch (Exception e) {
            qub.t(e, new StringBuilder("ComponentBidStrategy isBidReady error: "), "BaseComponentStrategy", e);
            return false;
        }
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void loadFromBid(String str) {
        try {
            if (!com.mbridge.msdk.config.manager.a.c().e() && !com.mbridge.msdk.config.manager.a.c().a(com.mbridge.msdk.config.manager.a.r)) {
                dispatchComponentCallback("loadFailed", new MBridgeIds(this.placementId, this.unitId), "Unable to load");
                return;
            }
            this.bidToken = str;
            HashMap map = new HashMap();
            map.put("bid_token", str);
            map.put("is_hb", 1);
            executeAsyncApiCall(com.mbridge.msdk.config.component.common.util.c.a(), "c1", map);
        } catch (Exception e) {
            qub.t(e, new StringBuilder("ComponentBidStrategy loadFromBid error: "), "BaseComponentStrategy", e);
        }
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid() {
        try {
            HashMap map = new HashMap();
            map.put(AccessToken.USER_ID_KEY, this.userId);
            map.put("user_extra_data", this.extraData);
            map.put("bid_token", this.bidToken);
            map.put("is_hb", 1);
            executeAsyncApiCall(com.mbridge.msdk.config.component.common.util.c.a(), "c2", map);
        } catch (Exception e) {
            qub.t(e, new StringBuilder("ComponentBidStrategy showFromBid error: "), "BaseComponentStrategy", e);
        }
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void loadFormSelfFilling() {
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity activity) {
        com.mbridge.msdk.foundation.controller.c.n().a(activity);
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String str) {
        this.userId = str;
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String str, String str2) {
        this.userId = str;
        this.extraData = str2;
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity activity, String str) {
        this.userId = str;
        com.mbridge.msdk.foundation.controller.c.n().a(activity);
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity activity, String str, String str2) {
        this.userId = str;
        this.extraData = str2;
        com.mbridge.msdk.foundation.controller.c.n().a(activity);
        showFromBid();
    }
}
