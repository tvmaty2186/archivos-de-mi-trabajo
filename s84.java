package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s84 implements via {
    public final via b;

    public s84(via viaVar) {
        in7.q(viaVar, "Argument must not be null");
        this.b = viaVar;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof s84) {
            return this.b.equals(((s84) obj).b);
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.via
    public final fw8 transform(Context context, fw8 fw8Var, int i2, int i3) {
        q84 q84Var = (q84) fw8Var.get();
        nn0 nn0Var = new nn0(a.b(context).a, ((w84) q84Var.a.b).l);
        via viaVar = this.b;
        fw8 fw8VarTransform = viaVar.transform(context, nn0Var, i2, i3);
        if (nn0Var != fw8VarTransform) {
            nn0Var.recycle();
        }
        ((w84) q84Var.a.b).c(viaVar, (Bitmap) fw8VarTransform.get());
        return fw8Var;
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.b.updateDiskCacheKey(messageDigest);
    }
}
