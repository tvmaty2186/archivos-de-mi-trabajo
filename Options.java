package com.aliyun.player.nativeclass;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Options {
    private static final int FLAG_APPEND = 1;
    private static final int FLAG_REPLACE = 2;
    private Map<String, String> mOptions = new HashMap();

    public String get(String str) {
        return this.mOptions.get(str);
    }

    public void reset() {
        this.mOptions.clear();
    }

    public boolean set(String str, String str2, int i2) {
        if (!this.mOptions.containsKey(str)) {
            this.mOptions.put(str, str2);
        } else if (i2 == 1) {
            this.mOptions.put(str, this.mOptions.get(str) + str2);
        } else {
            if (i2 != 2) {
                return false;
            }
            this.mOptions.put(str, str2);
        }
        return true;
    }
}
