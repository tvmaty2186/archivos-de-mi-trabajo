package defpackage;

import com.bumptech.glide.load.engine.GlideException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w94 implements iv8 {
    @Override // defpackage.iv8
    public final boolean c(Object obj, Object obj2) {
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            return false;
        }
        x94.a.remove(str);
        return false;
    }

    @Override // defpackage.iv8
    public final boolean h(GlideException glideException, Object obj) {
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return false;
        }
        x94.a.add(str);
        return false;
    }
}
