package com.mbridge.msdk.foundation.tools;

import defpackage.zg0;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class z0 implements FastKV.b<Set<String>> {
    static final z0 a = new z0();

    private z0() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public byte[] a(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int iF = 0;
        int i2 = 0;
        for (String str : set) {
            if (str == null) {
                iF += 5;
                iArr[i2] = -1;
            } else {
                int iB = b0.b(str);
                strArr[i2] = str;
                iArr[i2] = iB;
                iF = b0.f(iB) + iB + iF;
            }
            i2++;
        }
        b0 b0Var = new b0(iF);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            b0Var.h(i4);
            if (i4 >= 0) {
                b0Var.c(strArr[i3]);
            }
        }
        return b0Var.a;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<String> a(byte[] bArr, int i2, int i3) {
        int i4;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i3 <= 0) {
            return linkedHashSet;
        }
        b0 b0Var = new b0(bArr, i2);
        int i5 = i2 + i3;
        while (true) {
            i4 = b0Var.b;
            if (i4 >= i5) {
                break;
            }
            linkedHashSet.add(b0Var.e(b0Var.g()));
        }
        if (i4 == i5) {
            return linkedHashSet;
        }
        zg0.p("Invalid String set");
        return null;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public String a() {
        return "StringSet";
    }
}
