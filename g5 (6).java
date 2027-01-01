package com.explorestack.protobuf;

import java.util.Collections;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g5 {
    public static final /* synthetic */ int b = 0;
    public final Map a = Collections.EMPTY_MAP;

    static {
        Logger.getLogger(g5.class.getName());
    }

    public static Descriptors.Descriptor a(String str) throws InvalidProtocolBufferException {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length == 1) {
            throw new InvalidProtocolBufferException("Invalid type url found: ".concat(str));
        }
        return (Descriptors.Descriptor) Collections.EMPTY_MAP.get(strArrSplit[strArrSplit.length - 1]);
    }
}
