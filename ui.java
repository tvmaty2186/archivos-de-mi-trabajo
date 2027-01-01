package defpackage;

import android.graphics.Bitmap;
import com.aliyun.thumbnail.ThumbnailBitmapInfo;
import com.aliyun.thumbnail.ThumbnailHelper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ui implements ThumbnailHelper.OnThumbnailGetListener {
    public final /* synthetic */ wi a;

    public ui(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.thumbnail.ThumbnailHelper.OnThumbnailGetListener
    public final void onThumbnailGetFail(long j, String str) {
        rv.C("PlayerCore", "Load thumbnail Bitmap fail");
    }

    @Override // com.aliyun.thumbnail.ThumbnailHelper.OnThumbnailGetListener
    public final void onThumbnailGetSuccess(long j, ThumbnailBitmapInfo thumbnailBitmapInfo) {
        cq4 cq4Var;
        if (thumbnailBitmapInfo == null || thumbnailBitmapInfo.getThumbnailBitmap() == null || !Intrinsics.b(this.a.K, Boolean.TRUE) || (cq4Var = this.a.q) == null) {
            return;
        }
        Bitmap thumbnailBitmap = thumbnailBitmapInfo.getThumbnailBitmap();
        thumbnailBitmap.getClass();
        cq4Var.p(thumbnailBitmap, this.a.d);
    }
}
