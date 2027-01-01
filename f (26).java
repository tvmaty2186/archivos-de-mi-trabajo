package io.bidmachine.analytics.internal.p008g;

import defpackage.l2c;
import io.bidmachine.analytics.ReaderConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    public static final e.a a(ReaderConfig.Rule rule) {
        if (rule instanceof ReaderConfig.Rule.GeneralRule) {
            ReaderConfig.Rule.GeneralRule generalRule = (ReaderConfig.Rule.GeneralRule) rule;
            return new e.a.C0428a(generalRule.getTag(), generalRule.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String());
        }
        if (rule instanceof ReaderConfig.Rule.PurRule) {
            ReaderConfig.Rule.PurRule purRule = (ReaderConfig.Rule.PurRule) rule;
            return new e.a.b(purRule.getTag(), purRule.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String(), purRule.getQuery(), purRule.getShouldReport());
        }
        l2c.g();
        return null;
    }
}
