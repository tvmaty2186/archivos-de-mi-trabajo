package com.mbridge.msdk.config.component.common.express.node;

import android.text.TextUtils;
import defpackage.qub;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class f extends d {
    d a;
    d b;

    public f(d dVar, d dVar2) {
        this.a = dVar;
        this.b = dVar2;
    }

    @Override // com.mbridge.msdk.config.component.common.express.node.d
    public Object a(com.mbridge.msdk.config.component.common.express.d dVar, com.mbridge.msdk.config.component.common.express.e eVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        try {
            Object objA = this.a.a(dVar, eVar, aVar);
            String str = (String) this.b.a(dVar, eVar, aVar);
            if (objA != null && !TextUtils.isEmpty(str)) {
                int i2 = Integer.parseInt(str);
                if (objA instanceof Object[]) {
                    if (i2 < ((Object[]) objA).length) {
                        return ((Object[]) objA)[i2];
                    }
                } else if (objA instanceof int[]) {
                    if (i2 < ((int[]) objA).length) {
                        return Integer.valueOf(((int[]) objA)[i2]);
                    }
                } else if (objA instanceof long[]) {
                    if (i2 < ((long[]) objA).length) {
                        return Long.valueOf(((long[]) objA)[i2]);
                    }
                } else if (objA instanceof double[]) {
                    if (i2 < ((double[]) objA).length) {
                        return Double.valueOf(((double[]) objA)[i2]);
                    }
                } else if (objA instanceof float[]) {
                    if (i2 < ((float[]) objA).length) {
                        return Float.valueOf(((float[]) objA)[i2]);
                    }
                } else if (objA instanceof boolean[]) {
                    if (i2 < ((boolean[]) objA).length) {
                        return Boolean.valueOf(((boolean[]) objA)[i2]);
                    }
                } else if (objA instanceof char[]) {
                    if (i2 < ((char[]) objA).length) {
                        return Character.valueOf(((char[]) objA)[i2]);
                    }
                } else if (objA instanceof byte[]) {
                    if (i2 < ((byte[]) objA).length) {
                        return Byte.valueOf(((byte[]) objA)[i2]);
                    }
                } else if (objA instanceof short[]) {
                    if (i2 < ((short[]) objA).length) {
                        return Short.valueOf(((short[]) objA)[i2]);
                    }
                } else if ((objA instanceof List) && i2 < ((List) objA).size()) {
                    return ((List) objA).get(i2);
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            qub.s(e, new StringBuilder("IndexAccessNode error: "), "IndexAccessNode");
        }
    }
}
