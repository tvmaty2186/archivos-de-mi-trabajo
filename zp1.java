package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import coil.decode.DataSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zp1 implements rk3 {
    public final Uri a;
    public final kh7 b;

    public zp1(Uri uri, kh7 kh7Var) {
        this.a = uri;
        this.b = kh7Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    @Override // defpackage.rk3
    public final Object a(Continuation continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        kh7 kh7Var = this.b;
        ContentResolver contentResolver = kh7Var.a.getContentResolver();
        Uri uri = this.a;
        if (Intrinsics.b(uri.getAuthority(), "com.android.contacts") && Intrinsics.b(uri.getLastPathSegment(), "display_photo")) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                qh1.f("Unable to find a contact photo associated with '", uri, "'.");
                return null;
            }
        } else if (Build.VERSION.SDK_INT >= 29 && Intrinsics.b(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && Intrinsics.b(pathSegments.get(size - 3), "audio") && Intrinsics.b(pathSegments.get(size - 2), "albums")) {
            jm9 jm9Var = kh7Var.c;
            d12 d12Var = jm9Var.a;
            tn2 tn2Var = d12Var instanceof tn2 ? (tn2) d12Var : null;
            if (tn2Var != null) {
                int i2 = tn2Var.q;
                d12 d12Var2 = jm9Var.b;
                tn2 tn2Var2 = d12Var2 instanceof tn2 ? (tn2) d12Var2 : null;
                if (tn2Var2 != null) {
                    int i3 = tn2Var2.q;
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(i2, i3));
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                qh1.f("Unable to find a music thumbnail associated with '", uri, "'.");
                return null;
            }
        } else {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                qh1.f("Unable to open '", uri, "'.");
                return null;
            }
        }
        in8 in8Var = new in8(sa2.T(inputStreamOpenInputStream));
        Context context = kh7Var.a;
        a00 a00Var = new a00();
        Bitmap.Config[] configArr = i.a;
        File cacheDir = context.getCacheDir();
        cacheDir.mkdirs();
        return new qq9(new nq9(in8Var, cacheDir, a00Var), contentResolver.getType(uri), DataSource.DISK);
    }
}
