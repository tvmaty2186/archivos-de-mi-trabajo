package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.AccessToken;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.k;
import com.facebook.e;
import com.facebook.internal.a;
import com.facebook.internal.g1;
import com.facebook.internal.j;
import com.facebook.internal.l;
import com.facebook.internal.p0;
import com.facebook.internal.u0;
import com.facebook.internal.v0;
import com.facebook.j0;
import com.facebook.share.internal.MessageDialogFeature;
import com.facebook.share.internal.ShareDialogFeature;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.widget.ShareDialog$Mode;
import com.facebook.y0;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ki9 {
    public final Object a;
    public final /* synthetic */ int b;
    public final /* synthetic */ mi9 c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ki9(mi9 mi9Var, int i2) {
        this();
        this.b = i2;
        switch (i2) {
            case 1:
                this.c = mi9Var;
                this();
                ShareDialog$Mode shareDialog$Mode = ShareDialog$Mode.FEED;
                break;
            case 2:
                this.c = mi9Var;
                this();
                ShareDialog$Mode shareDialog$Mode2 = ShareDialog$Mode.NATIVE;
                break;
            case 3:
                this.c = mi9Var;
                this();
                ShareDialog$Mode shareDialog$Mode3 = ShareDialog$Mode.NATIVE;
                break;
            case 4:
                this.c = mi9Var;
                this();
                ShareDialog$Mode shareDialog$Mode4 = ShareDialog$Mode.WEB;
                break;
            default:
                this.c = mi9Var;
                ShareDialog$Mode shareDialog$Mode5 = ShareDialog$Mode.NATIVE;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    public final boolean a(Object obj, boolean z) {
        boolean zA;
        String quote;
        switch (this.b) {
            case 0:
                ShareContent shareContent = (ShareContent) obj;
                shareContent.getClass();
                if (!(shareContent instanceof ShareCameraEffectContent)) {
                    return false;
                }
                int i2 = mi9.f3641i;
                return yk7.k(shareContent.getClass());
            case 1:
                ShareContent shareContent2 = (ShareContent) obj;
                shareContent2.getClass();
                return (shareContent2 instanceof ShareLinkContent) || (shareContent2 instanceof ShareFeedContent);
            case 2:
                ShareContent shareContent3 = (ShareContent) obj;
                shareContent3.getClass();
                if ((shareContent3 instanceof ShareCameraEffectContent) || (shareContent3 instanceof ShareStoryContent)) {
                    return false;
                }
                if (z) {
                    zA = true;
                } else {
                    zA = shareContent3.getShareHashtag() != null ? p0.a(ShareDialogFeature.HASHTAG) : true;
                    if ((shareContent3 instanceof ShareLinkContent) && (quote = ((ShareLinkContent) shareContent3).getQuote()) != null && quote.length() != 0) {
                        if (zA && p0.a(ShareDialogFeature.LINK_SHARE_QUOTES)) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                    }
                }
                if (!zA) {
                    return false;
                }
                int i3 = mi9.f3641i;
                return yk7.k(shareContent3.getClass());
            case 3:
                ShareContent shareContent4 = (ShareContent) obj;
                shareContent4.getClass();
                if (!(shareContent4 instanceof ShareStoryContent)) {
                    return false;
                }
                int i4 = mi9.f3641i;
                return yk7.k(shareContent4.getClass());
            case 4:
                ShareContent shareContent5 = (ShareContent) obj;
                shareContent5.getClass();
                int i5 = mi9.f3641i;
                Class<?> cls = shareContent5.getClass();
                if (!ShareLinkContent.class.isAssignableFrom(cls)) {
                    if (!SharePhotoContent.class.isAssignableFrom(cls)) {
                        return false;
                    }
                    AccessToken.Companion.getClass();
                    if (!e.f()) {
                        return false;
                    }
                }
                return true;
            default:
                ShareContent shareContent6 = (ShareContent) obj;
                if (shareContent6 == null) {
                    return false;
                }
                MessageDialogFeature messageDialogFeature = ShareLinkContent.class.isAssignableFrom(shareContent6.getClass()) ? MessageDialogFeature.MESSAGE_DIALOG : null;
                return messageDialogFeature != null && p0.a(messageDialogFeature);
        }
    }

    public final a b(Object obj) {
        Bundle bundle;
        Bundle bundle2;
        String str;
        int i2 = this.b;
        mi9 mi9Var = this.c;
        switch (i2) {
            case 0:
                ShareContent shareContent = (ShareContent) obj;
                shareContent.getClass();
                d94.Z(shareContent, d94.d);
                a aVarA = mi9Var.a();
                boolean zF = mi9Var.f();
                int i3 = mi9.f3641i;
                j jVarV = yk7.v(shareContent.getClass());
                if (jVarV == null) {
                    return null;
                }
                p0.h(aVarA, new ji9(aVarA, shareContent, zF, 0), jVarV);
                return aVarA;
            case 1:
                ShareContent shareContent2 = (ShareContent) obj;
                shareContent2.getClass();
                mi9.e(mi9Var, mi9Var.b(), shareContent2, ShareDialog$Mode.FEED);
                a aVarA2 = mi9Var.a();
                if (shareContent2 instanceof ShareLinkContent) {
                    d94.Z(shareContent2, d94.c);
                    ShareLinkContent shareLinkContent = (ShareLinkContent) shareContent2;
                    bundle = new Bundle();
                    Uri contentUrl = shareLinkContent.getContentUrl();
                    g1.G(bundle, "link", contentUrl != null ? contentUrl.toString() : null);
                    g1.G(bundle, "quote", shareLinkContent.getQuote());
                    ShareHashtag shareHashtag = shareLinkContent.getShareHashtag();
                    g1.G(bundle, "hashtag", shareHashtag != null ? shareHashtag.getHashtag() : null);
                } else {
                    if (!(shareContent2 instanceof ShareFeedContent)) {
                        return null;
                    }
                    ShareFeedContent shareFeedContent = (ShareFeedContent) shareContent2;
                    bundle = new Bundle();
                    g1.G(bundle, TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_TO, shareFeedContent.getToId());
                    g1.G(bundle, "link", shareFeedContent.getLink());
                    g1.G(bundle, AuthenticationTokenClaims.JSON_KEY_PICTURE, shareFeedContent.getPicture());
                    g1.G(bundle, "source", shareFeedContent.getMediaSource());
                    g1.G(bundle, "name", shareFeedContent.getLinkName());
                    g1.G(bundle, "caption", shareFeedContent.getLinkCaption());
                    g1.G(bundle, TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, shareFeedContent.getLinkDescription());
                }
                p0.j(aVarA2, "feed", bundle);
                return aVarA2;
            case 2:
                ShareContent shareContent3 = (ShareContent) obj;
                shareContent3.getClass();
                mi9.e(mi9Var, mi9Var.b(), shareContent3, ShareDialog$Mode.NATIVE);
                d94.Z(shareContent3, d94.d);
                a aVarA3 = mi9Var.a();
                boolean zF2 = mi9Var.f();
                j jVarV2 = yk7.v(shareContent3.getClass());
                if (jVarV2 == null) {
                    return null;
                }
                p0.h(aVarA3, new ji9(aVarA3, shareContent3, zF2, 1), jVarV2);
                return aVarA3;
            case 3:
                ShareContent shareContent4 = (ShareContent) obj;
                shareContent4.getClass();
                d94.Z(shareContent4, d94.e);
                a aVarA4 = mi9Var.a();
                boolean zF3 = mi9Var.f();
                int i4 = mi9.f3641i;
                j jVarV3 = yk7.v(shareContent4.getClass());
                if (jVarV3 == null) {
                    return null;
                }
                p0.h(aVarA4, new ji9(aVarA4, shareContent4, zF3, 2), jVarV3);
                return aVarA4;
            case 4:
                ShareContent shareContent5 = (ShareContent) obj;
                shareContent5.getClass();
                mi9.e(mi9Var, mi9Var.b(), shareContent5, ShareDialog$Mode.WEB);
                a aVarA5 = mi9Var.a();
                d94.Z(shareContent5, d94.c);
                boolean z = shareContent5 instanceof ShareLinkContent;
                if (z) {
                    ShareLinkContent shareLinkContent2 = (ShareLinkContent) shareContent5;
                    bundle2 = new Bundle();
                    ShareHashtag shareHashtag2 = shareLinkContent2.getShareHashtag();
                    g1.G(bundle2, "hashtag", shareHashtag2 != null ? shareHashtag2.getHashtag() : null);
                    Uri contentUrl2 = shareLinkContent2.getContentUrl();
                    if (contentUrl2 != null) {
                        g1.G(bundle2, "href", contentUrl2.toString());
                    }
                    g1.G(bundle2, "quote", shareLinkContent2.getQuote());
                } else {
                    if (!(shareContent5 instanceof SharePhotoContent)) {
                        return null;
                    }
                    SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent5;
                    UUID uuidA = aVarA5.a();
                    ej9 ej9Var = new ej9();
                    ej9Var.a = sharePhotoContent.getContentUrl();
                    List<String> peopleIds = sharePhotoContent.getPeopleIds();
                    ej9Var.b = peopleIds == null ? null : Collections.unmodifiableList(peopleIds);
                    ej9Var.c = sharePhotoContent.getPlaceId();
                    ej9Var.d = sharePhotoContent.getPageId();
                    ej9Var.e = sharePhotoContent.getRef();
                    ej9Var.f = sharePhotoContent.getShareHashtag();
                    ej9Var.i(sharePhotoContent.getPhotos());
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = sharePhotoContent.getPhotos().size();
                    for (int i5 = 0; i5 < size; i5++) {
                        SharePhoto sharePhoto = sharePhotoContent.getPhotos().get(i5);
                        Bitmap bitmap = sharePhoto.getBitmap();
                        if (bitmap != null) {
                            u0 u0VarC = v0.c(uuidA, bitmap);
                            cj9 cj9Var = new cj9(7);
                            cj9Var.J(sharePhoto);
                            cj9Var.d = Uri.parse(u0VarC.d);
                            cj9Var.c = null;
                            sharePhoto = new SharePhoto(cj9Var, null);
                            arrayList2.add(u0VarC);
                        }
                        arrayList.add(sharePhoto);
                    }
                    ej9Var.g.clear();
                    ej9Var.i(arrayList);
                    v0.a(arrayList2);
                    SharePhotoContent sharePhotoContent2 = new SharePhotoContent(ej9Var, null);
                    bundle2 = new Bundle();
                    ShareHashtag shareHashtag3 = sharePhotoContent2.getShareHashtag();
                    g1.G(bundle2, "hashtag", shareHashtag3 != null ? shareHashtag3.getHashtag() : null);
                    List<SharePhoto> photos = sharePhotoContent2.getPhotos();
                    if (photos == null) {
                        photos = EmptyList.INSTANCE;
                    }
                    List<SharePhoto> list = photos;
                    ArrayList arrayList3 = new ArrayList(dd1.o(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(String.valueOf(((SharePhoto) it.next()).getImageUrl()));
                    }
                    bundle2.putStringArray("media", (String[]) arrayList3.toArray(new String[0]));
                }
                p0.j(aVarA5, (z || (shareContent5 instanceof SharePhotoContent)) ? AppLovinEventTypes.USER_SHARED_LINK : null, bundle2);
                return aVarA5;
            default:
                ShareContent shareContent6 = (ShareContent) obj;
                d94.Z(shareContent6, d94.d);
                aj6 aj6Var = (aj6) mi9Var;
                a aVarA6 = aj6Var.a();
                Activity activityB = aj6Var.b();
                MessageDialogFeature messageDialogFeature = ShareLinkContent.class.isAssignableFrom(shareContent6.getClass()) ? MessageDialogFeature.MESSAGE_DIALOG : null;
                MessageDialogFeature messageDialogFeature2 = MessageDialogFeature.MESSAGE_DIALOG;
                if (messageDialogFeature == messageDialogFeature2) {
                    str = NotificationCompat.CATEGORY_STATUS;
                } else if (messageDialogFeature == MessageDialogFeature.MESSENGER_GENERIC_TEMPLATE) {
                    str = "GenericTemplate";
                } else {
                    str = messageDialogFeature == MessageDialogFeature.MESSENGER_MEDIA_TEMPLATE ? "MediaTemplate" : "unknown";
                }
                k kVar = new k(activityB, (String) null);
                Bundle bundleF = k5c.f("fb_share_dialog_content_type", str);
                bundleF.putString("fb_share_dialog_content_uuid", aVarA6.a().toString());
                bundleF.putString("fb_share_dialog_content_page_id", shareContent6.getPageId());
                j0 j0Var = j0.a;
                if (y0.c()) {
                    kVar.g(bundleF, "fb_messenger_share_dialog_show");
                }
                p0.h(aVarA6, new ee6(1, aVarA6, shareContent6), ShareLinkContent.class.isAssignableFrom(shareContent6.getClass()) ? messageDialogFeature2 : null);
                return aVarA6;
        }
    }

    public ki9() {
        this.a = l.f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ki9(aj6 aj6Var) {
        this();
        this.b = 5;
        this.c = aj6Var;
    }
}
