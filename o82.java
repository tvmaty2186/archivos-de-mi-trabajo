package defpackage;

import com.google.common.collect.a2;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o82 extends cy3 {
    public final /* synthetic */ int a;
    public final Map b;

    public /* synthetic */ o82(Map map, int i2) {
        this.a = i2;
        this.b = map;
    }

    @Override // defpackage.cy3, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.a) {
            case 0:
                return obj != null && super.containsKey(obj);
            default:
                return obj != null && super.containsKey(obj);
        }
    }

    @Override // defpackage.cy3, java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.a) {
            case 0:
                break;
        }
        return super.standardContainsValue(obj);
    }

    @Override // defpackage.ey3
    public final Object delegate() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.cy3, java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                return a2.f(super.entrySet(), new n82(0));
            default:
                return a2.f(super.entrySet(), new n82(3));
        }
    }

    @Override // defpackage.cy3, java.util.Map
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                return obj != null && super.standardEquals(obj);
            default:
                return obj != null && super.standardEquals(obj);
        }
    }

    @Override // defpackage.cy3, java.util.Map
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                if (obj == null) {
                    return null;
                }
                return (List) super.get(obj);
            default:
                if (obj == null) {
                    return null;
                }
                return (List) super.get(obj);
        }
    }

    @Override // defpackage.cy3, java.util.Map
    public final int hashCode() {
        switch (this.a) {
            case 0:
                break;
        }
        return super.standardHashCode();
    }

    @Override // defpackage.cy3, java.util.Map
    public final boolean isEmpty() {
        switch (this.a) {
            case 0:
                if (super.isEmpty()) {
                    return true;
                }
                return super.size() == 1 && super.containsKey(null);
            default:
                if (super.isEmpty()) {
                    return true;
                }
                return super.size() == 1 && super.containsKey(null);
        }
    }

    @Override // defpackage.cy3, java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                return a2.f(super.keySet(), new n82(2));
            default:
                return a2.f(super.keySet(), new n82(1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cy3, java.util.Map
    public final int size() {
        int size;
        int iContainsKey;
        switch (this.a) {
            case 0:
                size = super.size();
                iContainsKey = super.containsKey(null);
                break;
            default:
                size = super.size();
                iContainsKey = super.containsKey(null);
                break;
        }
        return size - iContainsKey;
    }

    @Override // defpackage.cy3, defpackage.ey3
    public final Map delegate() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }
}
