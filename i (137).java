package com.mbridge.msdk.config.component.common.express.node;

import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class i extends d {
    String a;

    public i(String str) {
        this.a = str;
    }

    @Override // com.mbridge.msdk.config.component.common.express.node.d
    public Object a(com.mbridge.msdk.config.component.common.express.d dVar, com.mbridge.msdk.config.component.common.express.e eVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        Object objD;
        boolean zStartsWith = this.a.startsWith("$");
        String str = this.a;
        if (zStartsWith) {
            objD = com.mbridge.msdk.config.component.common.express.c.a(str, aVar);
        } else if (str.startsWith("\\") && this.a.endsWith("\\\"")) {
            String str2 = this.a;
            objD = str2.substring(1, str2.length() - 2).concat("\"");
        } else {
            objD = (this.a.startsWith("\"") && this.a.endsWith("\"")) ? jl5.d(1, 1, this.a) : this.a;
        }
        if (eVar != com.mbridge.msdk.config.component.common.express.e.ASSIGNMENT) {
            return objD;
        }
        com.mbridge.msdk.config.component.common.express.entities.a aVar2 = new com.mbridge.msdk.config.component.common.express.entities.a();
        aVar2.a(aVar);
        aVar2.a(this.a.substring(1));
        return aVar2;
    }
}
