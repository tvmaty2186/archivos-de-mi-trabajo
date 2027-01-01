package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a82 implements hi3 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final b72 f = new b72(new o52(3));
    public static final b72 g = new b72(new o52(5));
    public ImmutableList a;
    public boolean b;
    public nl4 c;
    public int d;

    @Override // defpackage.hi3
    public final synchronized bi3[] a(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = e;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            int iA = gf8.A((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (iA != -1) {
                b(iA, arrayList);
            }
            int iB = gf8.B(uri);
            if (iB != -1 && iB != iA) {
                b(iB, arrayList);
            }
            for (int i2 = 0; i2 < 21; i2++) {
                int i3 = iArr[i2];
                if (i3 != iA && i3 != iB) {
                    b(i3, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (bi3[]) arrayList.toArray(new bi3[arrayList.size()]);
    }

    public final void b(int i2, ArrayList arrayList) {
        switch (i2) {
            case 0:
                arrayList.add(new g3());
                break;
            case 1:
                arrayList.add(new k3());
                break;
            case 2:
                arrayList.add(new ah(0));
                break;
            case 3:
                arrayList.add(new qj());
                break;
            case 4:
                bi3 bi3VarA = f.A(0);
                if (bi3VarA == null) {
                    arrayList.add(new qp3());
                } else {
                    arrayList.add(bi3VarA);
                }
                break;
            case 5:
                arrayList.add(new gt3());
                break;
            case 6:
                arrayList.add(new t96(this.c, this.b ? 0 : 2));
                break;
            case 7:
                arrayList.add(new fo6(0));
                break;
            case 8:
                arrayList.add(new y24(this.c, this.b ? 0 : 32, null, ImmutableList.of(), null));
                arrayList.add(new mo6(this.c, this.b ? 0 : 16));
                break;
            case 9:
                arrayList.add(new yc7());
                break;
            case 10:
                arrayList.add(new ac8());
                break;
            case 11:
                if (this.a == null) {
                    this.a = ImmutableList.of();
                }
                arrayList.add(new bla(1, !this.b ? 1 : 0, this.c, new sda(0L), new ec2(0, this.a)));
                break;
            case 12:
                arrayList.add(new fmb());
                break;
            case 14:
                arrayList.add(new oo0(this.d));
                break;
            case 15:
                bi3 bi3VarA2 = g.A(new Object[0]);
                if (bi3VarA2 != null) {
                    arrayList.add(bi3VarA2);
                }
                break;
            case 16:
                arrayList.add(new pa0(!this.b ? 1 : 0, this.c));
                break;
            case 17:
                arrayList.add(new oo0((byte) 0, 1));
                break;
            case 18:
                arrayList.add(new va0(2));
                break;
            case 19:
                arrayList.add(new oo0((byte) 0, 0));
                break;
            case 20:
                arrayList.add(new va0(1));
                break;
            case 21:
                arrayList.add(new va0(0));
                break;
        }
    }

    @Override // defpackage.hi3
    public final synchronized bi3[] createExtractors() {
        return a(Uri.EMPTY, new HashMap());
    }
}
