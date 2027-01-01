package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.config.dynamic.utils.image.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class su4 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ ImageView c;

    public /* synthetic */ su4(Bitmap bitmap, ImageView imageView) {
        this.b = bitmap;
        this.c = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ImageView imageView = this.c;
        Bitmap bitmap = this.b;
        switch (i2) {
            case 0:
                imageView.setImageBitmap(bitmap);
                break;
            default:
                b.a(bitmap, imageView);
                break;
        }
    }

    public /* synthetic */ su4(ImageView imageView, Bitmap bitmap) {
        this.c = imageView;
        this.b = bitmap;
    }
}
