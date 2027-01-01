package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ax5 extends ix5 {
    public final /* synthetic */ int c = 0;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax5(ExecutorService executorService, ah6 ah6Var, AssetManager assetManager) {
        super(executorService, ah6Var);
        executorService.getClass();
        ah6Var.getClass();
        assetManager.getClass();
        this.d = assetManager;
    }

    @Override // defpackage.ix5
    public final o83 d(ut4 ut4Var) throws IOException {
        int i2 = this.c;
        int length = -1;
        Object obj = this.d;
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        ut4Var.getClass();
        switch (i2) {
            case 0:
                AssetManager assetManager = (AssetManager) obj;
                Uri uri = ut4Var.b;
                String path = uri.getPath();
                path.getClass();
                InputStream inputStreamOpen = assetManager.open(path.substring(1), 2);
                try {
                    try {
                        String path2 = uri.getPath();
                        path2.getClass();
                        assetFileDescriptorOpenFd = assetManager.openFd(path2.substring(1));
                        length = (int) assetFileDescriptorOpenFd.getLength();
                    } catch (IOException unused) {
                        if (assetFileDescriptorOpenFd != null) {
                        }
                        return c(length, inputStreamOpen);
                    } catch (Throwable th) {
                        if (assetFileDescriptorOpenFd != null) {
                            try {
                                assetFileDescriptorOpenFd.close();
                                break;
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                    assetFileDescriptorOpenFd.close();
                    break;
                } catch (IOException unused3) {
                }
                return c(length, inputStreamOpen);
            default:
                Resources resources = (Resources) obj;
                Uri uri2 = ut4Var.b;
                String path3 = uri2.getPath();
                if (path3 == null) {
                    j2b.h("Required value was null.");
                    return null;
                }
                InputStream inputStreamOpenRawResource = resources.openRawResource(Integer.parseInt(path3.substring(1)));
                try {
                    String path4 = uri2.getPath();
                    if (path4 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    assetFileDescriptorOpenFd = resources.openRawResourceFd(Integer.parseInt(path4.substring(1)));
                    length = (int) assetFileDescriptorOpenFd.getLength();
                    try {
                        assetFileDescriptorOpenFd.close();
                        break;
                    } catch (IOException unused4) {
                    }
                    return c(length, inputStreamOpenRawResource);
                } catch (Resources.NotFoundException unused5) {
                    if (0 != 0) {
                    }
                    return c(length, inputStreamOpenRawResource);
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            assetFileDescriptorOpenFd.close();
                            break;
                        } catch (IOException unused6) {
                        }
                    }
                    throw th2;
                }
        }
    }

    @Override // defpackage.ix5
    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalAssetFetchProducer";
            default:
                return "LocalResourceFetchProducer";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax5(ExecutorService executorService, ah6 ah6Var, Resources resources) {
        super(executorService, ah6Var);
        executorService.getClass();
        ah6Var.getClass();
        resources.getClass();
        this.d = resources;
    }
}
