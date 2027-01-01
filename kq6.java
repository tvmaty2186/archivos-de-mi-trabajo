package defpackage;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kq6 implements via {
    public final List b;

    public kq6(via... viaVarArr) {
        if (viaVarArr.length != 0) {
            this.b = Arrays.asList(viaVarArr);
        } else {
            zg0.p("MultiTransformation must contain at least one Transformation");
            throw null;
        }
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof kq6) {
            return this.b.equals(((kq6) obj).b);
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.via
    public final fw8 transform(Context context, fw8 fw8Var, int i2, int i3) {
        Iterator it = this.b.iterator();
        fw8 fw8Var2 = fw8Var;
        while (it.hasNext()) {
            fw8 fw8VarTransform = ((via) it.next()).transform(context, fw8Var2, i2, i3);
            if (fw8Var2 != null && !fw8Var2.equals(fw8Var) && !fw8Var2.equals(fw8VarTransform)) {
                fw8Var2.recycle();
            }
            fw8Var2 = fw8VarTransform;
        }
        return fw8Var2;
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((via) it.next()).updateDiskCacheKey(messageDigest);
        }
    }
}
