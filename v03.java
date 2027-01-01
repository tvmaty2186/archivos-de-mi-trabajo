package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v03 implements via {
    public final via b;
    public final boolean c;

    public v03(via viaVar, boolean z) {
        this.b = viaVar;
        this.c = z;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof v03) {
            return this.b.equals(((v03) obj).b);
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.via
    public final fw8 transform(Context context, fw8 fw8Var, int i2, int i3) {
        mn0 mn0Var = a.b(context).a;
        Drawable drawable = (Drawable) fw8Var.get();
        nn0 nn0VarP = bxb.p(mn0Var, drawable, i2, i3);
        if (nn0VarP == null) {
            if (!this.c) {
                return fw8Var;
            }
            my5.i("Unable to convert ", drawable, " to a Bitmap");
            return null;
        }
        fw8 fw8VarTransform = this.b.transform(context, nn0VarP, i2, i3);
        if (!fw8VarTransform.equals(nn0VarP)) {
            return new nn0(context.getResources(), fw8VarTransform);
        }
        fw8VarTransform.recycle();
        return fw8Var;
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.b.updateDiskCacheKey(messageDigest);
    }
}
