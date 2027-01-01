package com.bytedance.sdk.component.zb.ycx;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lud extends ry {
    List<String> ycx;
    List<String> zb;

    public lud(List<String> list, List<String> list2) {
        this.ycx = list;
        this.zb = list2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        private final List<String> ycx = new ArrayList();
        private final List<String> zb = new ArrayList();

        public ycx ycx(String str, String str2) {
            this.ycx.add(str);
            this.zb.add(str2);
            return this;
        }

        public lud ycx() {
            return new lud(this.ycx, this.zb);
        }
    }
}
