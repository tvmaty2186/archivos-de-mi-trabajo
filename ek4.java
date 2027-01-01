package defpackage;

import android.net.Uri;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ek4 extends fk4 {
    public static final ek4 n;
    public final List d;
    public final List e;
    public final List f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f2690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f2691i;
    public final b j;
    public final List k;
    public final Map l;
    public final List m;

    static {
        List list = Collections.EMPTY_LIST;
        n = new ek4("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public ek4(String str, List list, List list2, List list3, List list4, List list5, List list6, b bVar, List list7, boolean z, Map map, List list8) {
        super(str, list, z);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list2.size(); i2++) {
            Uri uri = ((dk4) list2.get(i2)).a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        a(arrayList, list3);
        a(arrayList, list4);
        a(arrayList, list5);
        a(arrayList, list6);
        this.d = Collections.unmodifiableList(arrayList);
        this.e = Collections.unmodifiableList(list2);
        this.f = Collections.unmodifiableList(list3);
        this.g = Collections.unmodifiableList(list4);
        this.f2690h = Collections.unmodifiableList(list5);
        this.f2691i = Collections.unmodifiableList(list6);
        this.j = bVar;
        this.k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.l = Collections.unmodifiableMap(map);
        this.m = Collections.unmodifiableList(list8);
    }

    public static void a(ArrayList arrayList, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            Uri uri = ((ck4) list.get(i2)).a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList b(int i2, List list, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            Object obj = list.get(i3);
            for (int i4 = 0; i4 < list2.size(); i4++) {
                StreamKey streamKey = (StreamKey) list2.get(i4);
                if (streamKey.groupIndex == i2 && streamKey.streamIndex == i3) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.on3
    public final Object copy(List list) {
        ArrayList arrayListB = b(0, this.e, list);
        List list2 = Collections.EMPTY_LIST;
        return new ek4(this.a, this.b, arrayListB, list2, b(1, this.g, list), b(2, this.f2690h, list), list2, this.j, this.k, this.c, this.l, this.m);
    }
}
