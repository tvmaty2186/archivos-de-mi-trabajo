package io.bidmachine.internal;

import defpackage.y7c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public enum y {
    STRICT(0),
    MODERATE(1),
    OPEN(2);

    public static final y7c b = new y7c();
    private final int a;

    y(int i2) {
        this.a = i2;
    }

    public static final y a(Integer num) {
        b.getClass();
        for (y yVar : values()) {
            int iB = yVar.b();
            if (num != null && iB == num.intValue()) {
                return yVar;
            }
        }
        return null;
    }

    public final int b() {
        return this.a;
    }
}
