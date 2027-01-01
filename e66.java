package defpackage;

import com.explorestack.protobuf.MapFieldLite;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e66 implements c66 {
    @Override // defpackage.c66
    public final Object a(Object obj, Object obj2) {
        MapFieldLite mapFieldLiteMutableCopy = (MapFieldLite) obj;
        MapFieldLite mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteMutableCopy.isMutable()) {
                mapFieldLiteMutableCopy = mapFieldLiteMutableCopy.mutableCopy();
            }
            mapFieldLiteMutableCopy.mergeFrom(mapFieldLite);
        }
        return mapFieldLiteMutableCopy;
    }

    @Override // defpackage.c66
    public final v56 b(Object obj) {
        throw yz0.d(obj);
    }

    @Override // defpackage.c66
    public final Object c(Object obj) {
        ((MapFieldLite) obj).makeImmutable();
        return obj;
    }

    @Override // defpackage.c66
    public final int d(int i2, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        if (obj2 != null) {
            j2b.c();
            return 0;
        }
        if (!mapFieldLite.isEmpty()) {
            Iterator it = mapFieldLite.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
        return 0;
    }

    @Override // defpackage.c66
    public final Map e(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // defpackage.c66
    public final Object f(Object obj) {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    @Override // defpackage.c66
    public final boolean g(Object obj) {
        return !((MapFieldLite) obj).isMutable();
    }
}
