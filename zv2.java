package defpackage;

import coil.disk.a;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zv2 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public h20 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f4775i;

    public zv2(a aVar, String str) {
        this.f4775i = aVar;
        this.a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i2 = 0; i2 < 2; i2++) {
            sb.append(i2);
            this.c.add(this.f4775i.a.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.f4775i.a.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final aw2 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            a aVar = this.f4775i;
            if (i2 >= size) {
                this.f4774h++;
                return new aw2(aVar, this);
            }
            if (!aVar.p.f((ul7) arrayList.get(i2))) {
                try {
                    aVar.r(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i2++;
        }
    }
}
