package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookException;
import com.facebook.g0;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ii9 extends ds8 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3022h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii9(int i2) {
        super(16);
        this.f3022h = i2;
    }

    @Override // defpackage.ds8
    public void o(ShareMediaContent shareMediaContent) {
        switch (this.f3022h) {
            case 1:
                shareMediaContent.getClass();
                throw new FacebookException("Cannot share ShareMediaContent via web sharing dialogs");
            default:
                super.o(shareMediaContent);
                return;
        }
    }

    @Override // defpackage.ds8
    public void p(SharePhoto sharePhoto) {
        switch (this.f3022h) {
            case 1:
                sharePhoto.getClass();
                if (sharePhoto == null) {
                    g0.f("Cannot share a null SharePhoto");
                    break;
                } else {
                    Bitmap bitmap = sharePhoto.getBitmap();
                    Uri imageUrl = sharePhoto.getImageUrl();
                    if (bitmap == null && imageUrl == null) {
                        g0.f("SharePhoto does not have a Bitmap or ImageUrl specified");
                        break;
                    }
                }
                break;
            default:
                super.p(sharePhoto);
                break;
        }
    }

    @Override // defpackage.ds8
    public void q(ShareStoryContent shareStoryContent) {
        switch (this.f3022h) {
            case 0:
                if (shareStoryContent == null || (shareStoryContent.getBackgroundAsset() == null && shareStoryContent.getStickerAsset() == null)) {
                    g0.f("Must pass the Facebook app a background asset, a sticker asset, or both");
                } else {
                    if (shareStoryContent.getBackgroundAsset() != null) {
                        n(shareStoryContent.getBackgroundAsset());
                    }
                    if (shareStoryContent.getStickerAsset() != null) {
                        p(shareStoryContent.getStickerAsset());
                    }
                }
                break;
            default:
                super.q(shareStoryContent);
                break;
        }
    }

    @Override // defpackage.ds8
    public void s(ShareVideoContent shareVideoContent) {
        switch (this.f3022h) {
            case 1:
                shareVideoContent.getClass();
                throw new FacebookException("Cannot share ShareVideoContent via web sharing dialogs");
            default:
                super.s(shareVideoContent);
                return;
        }
    }
}
