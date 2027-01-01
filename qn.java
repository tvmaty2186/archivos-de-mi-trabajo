package defpackage;

import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qn {
    public final ArrayList a;
    public final a36 b;

    public qn(ArrayList arrayList, a36 a36Var) {
        this.a = arrayList;
        this.b = a36Var;
    }

    public static on a(ImageDecoder.Source source, int i2, int i3, ih7 ih7Var) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ca2(i2, i3, ih7Var));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new on((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        j2b.g(drawableDecodeDrawable, "Received unexpected drawable type for animated webp, failing: ");
        return null;
    }
}
