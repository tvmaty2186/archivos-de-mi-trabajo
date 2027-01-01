package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hu4 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f2960i;
    public final List j;

    public hu4(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        f = (i2 & 2) != 0 ? 0.0f : f;
        f2 = (i2 & 4) != 0 ? 0.0f : f2;
        f3 = (i2 & 8) != 0 ? 0.0f : f3;
        f4 = (i2 & 16) != 0 ? 1.0f : f4;
        f5 = (i2 & 32) != 0 ? 1.0f : f5;
        f6 = (i2 & 64) != 0 ? 0.0f : f6;
        f7 = (i2 & 128) != 0 ? 0.0f : f7;
        list = (i2 & 256) != 0 ? a1b.a : list;
        ArrayList arrayList = new ArrayList();
        list.getClass();
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.f2959h = f7;
        this.f2960i = list;
        this.j = arrayList;
    }
}
