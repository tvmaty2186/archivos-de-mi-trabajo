package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class jc<D> extends com.bytedance.ycx.ycx<D> {
    private static final HashSet<String> ycx;

    static {
        HashSet<String> hashSet = new HashSet<>();
        ycx = hashSet;
        hashSet.add("play_start");
        hashSet.add("feed_play");
        hashSet.add("feed_continue");
        hashSet.add("feed_pause");
        hashSet.add("feed_break");
        hashSet.add("feed_over");
    }

    public jc(String str, com.bytedance.ycx.ycx.InterfaceC0155ycx<D> interfaceC0155ycx) {
        super(str, (com.bytedance.ycx.ycx.InterfaceC0155ycx) interfaceC0155ycx);
    }

    @Override // com.bytedance.ycx.ycx
    public final int ul() {
        if ((this instanceof ry) || zb() == 1) {
            return 4;
        }
        boolean z = this instanceof jw;
        if (z) {
            if (ycx.contains(((jw) this).fby())) {
                return 3;
            }
        }
        return z ? 2 : 1;
    }

    public jc(String str, D d) {
        super(str, d);
    }
}
