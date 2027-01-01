package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import com.vungle.ads.internal.util.j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class gxb implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gxb(Object obj, Bitmap bitmap, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i2) {
        int i3 = this.a;
        Bitmap bitmap = this.b;
        Object obj = this.c;
        switch (i3) {
            case 0:
                z0c z0cVar = (z0c) obj;
                bitmap.getClass();
                if (i2 != 0) {
                    z0cVar.a();
                } else {
                    z0cVar.a(bitmap);
                }
                break;
            default:
                j.a((Function1) obj, bitmap, i2);
                break;
        }
    }
}
