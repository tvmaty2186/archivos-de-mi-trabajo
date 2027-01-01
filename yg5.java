package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class yg5 extends ng0 {
    public final int c;
    public final int d;
    public jl9 e;

    public yg5(int i2) {
        gf8.h(true);
        gf8.h(Boolean.valueOf(i2 > 0));
        this.c = 2;
        this.d = i2;
    }

    @Override // defpackage.ng0, defpackage.c48
    public final px0 b() {
        if (this.e == null) {
            this.e = new jl9(jl5.e(this.c, this.d, "i", "r"));
        }
        return this.e;
    }

    @Override // defpackage.ng0
    public final void c(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.c, this.d);
    }
}
