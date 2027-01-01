package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dx5 extends ix5 {
    public final /* synthetic */ int c;
    public final ContentResolver d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx5(ExecutorService executorService, ah6 ah6Var, ContentResolver contentResolver, int i2) {
        super(executorService, ah6Var);
        this.c = i2;
        executorService.getClass();
        ah6Var.getClass();
        contentResolver.getClass();
        switch (i2) {
            case 1:
                super(executorService, ah6Var);
                this.d = contentResolver;
                break;
            default:
                this.d = contentResolver;
                break;
        }
    }

    @Override // defpackage.ix5
    public final o83 d(ut4 ut4Var) throws IOException {
        o83 o83VarC;
        InputStream inputStreamCreateInputStream;
        int i2 = this.c;
        ContentResolver contentResolver = this.d;
        ut4Var.getClass();
        switch (i2) {
            case 0:
                Uri uri = ut4Var.b;
                uri.getClass();
                Uri uri2 = qwa.a;
                if (uri.getPath() == null || !"content".equals(qwa.b(uri)) || !"com.android.contacts".equals(uri.getAuthority()) || uri.getPath().startsWith(qwa.a.getPath())) {
                    String string = uri.toString();
                    if (string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) {
                        try {
                            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                            if (parcelFileDescriptorOpenFileDescriptor == null) {
                                j2b.h("Required value was null.");
                                return null;
                            }
                            o83VarC = c((int) parcelFileDescriptorOpenFileDescriptor.getStatSize(), new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
                            parcelFileDescriptorOpenFileDescriptor.close();
                            if (o83VarC != null) {
                                return o83VarC;
                            }
                        } catch (FileNotFoundException unused) {
                            o83VarC = null;
                        }
                    }
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        return c(-1, inputStreamOpenInputStream);
                    }
                    j2b.h("Required value was null.");
                    return null;
                }
                String string2 = uri.toString();
                string2.getClass();
                if (d.o(string2, "/photo", false)) {
                    inputStreamCreateInputStream = contentResolver.openInputStream(uri);
                } else {
                    String string3 = uri.toString();
                    string3.getClass();
                    if (d.o(string3, "/display_photo", false)) {
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                        } catch (IOException unused2) {
                            ho3.h(dv9.g(uri, "Contact photo does not exist: "));
                            return null;
                        }
                    } else {
                        InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri);
                        if (inputStreamOpenContactPhotoInputStream == null) {
                            ho3.h(dv9.g(uri, "Contact photo does not exist: "));
                            return null;
                        }
                        inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
                    }
                }
                if (inputStreamCreateInputStream != null) {
                    return c(-1, inputStreamCreateInputStream);
                }
                j2b.h("Required value was null.");
                return null;
            default:
                InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(ut4Var.b);
                if (inputStreamOpenInputStream2 != null) {
                    return c(-1, inputStreamOpenInputStream2);
                }
                j2b.h("ContentResolver returned null InputStream");
                return null;
        }
    }

    @Override // defpackage.ix5
    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalContentUriFetchProducer";
            default:
                return "QualifiedResourceFetchProducer";
        }
    }
}
