package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ps4 implements os4 {
    public final int a;
    public final int b;
    public final Map c;

    public ps4(Map map, int i2, int i3) {
        this.a = i2;
        this.b = i3;
        this.c = map;
    }

    @Override // defpackage.os4
    public final Map getExtras() {
        return this.c;
    }

    @Override // defpackage.os4
    public final int getHeight() {
        return this.b;
    }

    @Override // defpackage.os4
    public final int getWidth() {
        return this.a;
    }
}
