package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.facebook.HttpMethod;
import com.facebook.appevents.k;
import com.facebook.g0;
import com.facebook.internal.a;
import com.facebook.internal.k1;
import com.facebook.internal.u0;
import com.facebook.internal.v0;
import com.facebook.internal.z0;
import com.facebook.j0;
import com.facebook.l;
import com.facebook.q0;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.y0;
import com.facebook.z;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ti9 {
    public static final ArrayList a(SharePhotoContent sharePhotoContent, UUID uuid) {
        List<SharePhoto> photos;
        Uri imageUrl;
        Bitmap bitmap;
        uuid.getClass();
        if (sharePhotoContent == null || (photos = sharePhotoContent.getPhotos()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SharePhoto sharePhoto : photos) {
            if (sharePhoto != null) {
                bitmap = sharePhoto.getBitmap();
                imageUrl = sharePhoto.getImageUrl();
            } else {
                imageUrl = null;
                bitmap = null;
            }
            u0 u0VarC = bitmap != null ? v0.c(uuid, bitmap) : imageUrl != null ? v0.d(uuid, imageUrl) : null;
            if (u0VarC != null) {
                arrayList.add(u0VarC);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(((u0) obj).d);
        }
        v0.a(arrayList);
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.facebook.FacebookException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.facebook.z] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x007a -> B:36:0x005d). Please report as a decompilation issue!!! */
    public static final boolean b(int i2, Intent intent, si5 si5Var) {
        a aVar;
        ?? r5;
        Bundle extras;
        Bundle bundle;
        UUID uuidI = z0.i(intent);
        if (uuidI == null) {
            aVar = null;
        } else {
            l lVar = a.d;
            synchronized (lVar) {
                if (st1.a.contains(a.class)) {
                    aVar = null;
                    if (aVar == null && Intrinsics.b(aVar.a(), uuidI) && aVar.b() == i2) {
                        lVar.q(null);
                    } else {
                        aVar = null;
                    }
                } else {
                    try {
                        aVar = a.e;
                    } catch (Throwable th) {
                        st1.a(a.class, th);
                        aVar = null;
                    }
                    if (aVar == null) {
                    }
                    aVar = null;
                }
            }
        }
        if (aVar == null) {
            return false;
        }
        UUID uuidA = aVar.a();
        uuidA.getClass();
        File fileG = v0.g(uuidA, false);
        if (fileG != null) {
            vm3.k(fileG);
        }
        if (intent != null) {
            Object objJ = z0.class;
            if (st1.a.contains(objJ)) {
                bundle = null;
            } else {
                try {
                    if (z0.o(intent)) {
                        Bundle bundleH = z0.h(intent);
                        bundle = bundleH != null ? bundleH.getBundle("error") : intent.getExtras();
                    } else {
                        bundle = null;
                    }
                } catch (Throwable th2) {
                    st1.a(objJ, th2);
                }
            }
            objJ = z0.j(bundle);
            r5 = objJ;
        } else {
            r5 = 0;
        }
        if (r5 != 0) {
            boolean z = r5 instanceof FacebookOperationCanceledException;
            ?? r7 = (z) si5Var.b;
            if (z) {
                c("cancelled", null);
                if (r7 == 0) {
                    return true;
                }
                r7.onCancel();
                return true;
            }
            c("error", r5.getMessage());
            if (r7 == 0) {
                return true;
            }
            r7.s(r5);
            return true;
        }
        if (intent == null || st1.a.contains(z0.class)) {
            extras = null;
        } else {
            try {
                int iN = z0.n(intent);
                extras = intent.getExtras();
                if (z0.p(iN) && extras != null) {
                    extras = extras.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
                }
            } catch (Throwable th3) {
                st1.a(z0.class, th3);
                extras = null;
            }
        }
        z zVar = (z) si5Var.b;
        if (extras == null) {
            return true;
        }
        String string = extras.containsKey("completionGesture") ? extras.getString("completionGesture") : extras.getString("com.facebook.platform.extra.COMPLETION_GESTURE");
        if (string != null && !"post".equalsIgnoreCase(string)) {
            if ("cancel".equalsIgnoreCase(string)) {
                c("cancelled", null);
                if (zVar == null) {
                    return true;
                }
                zVar.onCancel();
                return true;
            }
            FacebookException facebookException = new FacebookException("UnknownError");
            c("error", facebookException.getMessage());
            if (zVar == null) {
                return true;
            }
            zVar.s(facebookException);
            return true;
        }
        if (extras.containsKey("postId")) {
            extras.getString("postId");
        } else if (extras.containsKey("com.facebook.platform.extra.POST_ID")) {
            extras.getString("com.facebook.platform.extra.POST_ID");
        } else {
            extras.getString("post_id");
        }
        k kVar = new k(j0.a(), (String) null);
        Bundle bundleF = k5c.f("fb_share_dialog_outcome", "succeeded");
        if (y0.c()) {
            kVar.g(bundleF, "fb_share_dialog_result");
        }
        if (zVar == null) {
            return true;
        }
        zVar.onSuccess(new com.facebook.share.a());
        return true;
    }

    public static void c(String str, String str2) {
        k kVar = new k(j0.a(), (String) null);
        Bundle bundleF = k5c.f("fb_share_dialog_outcome", str);
        if (str2 != null) {
            bundleF.putString("error_message", str2);
        }
        if (y0.c()) {
            kVar.g(bundleF, "fb_share_dialog_result");
        }
    }

    public static final q0 d(AccessToken accessToken, Uri uri, k1 k1Var) {
        uri.getClass();
        String path = uri.getPath();
        if ("file".equalsIgnoreCase(uri.getScheme()) && path != null) {
            GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType = new GraphRequest$ParcelableResourceWithMimeType(ParcelFileDescriptor.open(new File(path), 268435456), "image/png");
            Bundle bundle = new Bundle(1);
            bundle.putParcelable("file", graphRequest$ParcelableResourceWithMimeType);
            return new q0(accessToken, "me/staging_resources", bundle, HttpMethod.POST, k1Var);
        }
        if (!"content".equalsIgnoreCase(uri.getScheme())) {
            g0.f("The image Uri must be either a file:// or content:// Uri");
            return null;
        }
        GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType2 = new GraphRequest$ParcelableResourceWithMimeType(uri, "image/png");
        Bundle bundle2 = new Bundle(1);
        bundle2.putParcelable("file", graphRequest$ParcelableResourceWithMimeType2);
        return new q0(accessToken, "me/staging_resources", bundle2, HttpMethod.POST, k1Var);
    }
}
