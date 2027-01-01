package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import io.bidmachine.media3.datasource.AssetDataSource$AssetDataSourceException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xz extends ld0 {
    public final AssetManager e;
    public Uri f;
    public InputStream g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4602i;

    public xz(Context context) {
        super(false);
        this.e = context.getAssets();
    }

    @Override // defpackage.b22
    public final void close() {
        this.f = null;
        try {
            try {
                InputStream inputStream = this.g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.g = null;
                if (this.f4602i) {
                    this.f4602i = false;
                    c();
                }
            } catch (IOException e) {
                throw new AssetDataSource$AssetDataSourceException(e, 2000);
            }
        } catch (Throwable th) {
            this.g = null;
            if (this.f4602i) {
                this.f4602i = false;
                c();
            }
            throw th;
        }
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        return this.f;
    }

    @Override // defpackage.b22
    public final long j(e22 e22Var) throws AssetDataSource$AssetDataSourceException {
        try {
            Uri uri = e22Var.a;
            long j = e22Var.e;
            this.f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            e();
            InputStream inputStreamOpen = this.e.open(path, 1);
            this.g = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new AssetDataSource$AssetDataSourceException(null, 2008);
            }
            long j2 = e22Var.f;
            if (j2 != -1) {
                this.f4601h = j2;
            } else {
                long jAvailable = this.g.available();
                this.f4601h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f4601h = -1L;
                }
            }
            this.f4602i = true;
            f(e22Var);
            return this.f4601h;
        } catch (AssetDataSource$AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSource$AssetDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // defpackage.q12
    public final int read(byte[] bArr, int i2, int i3) throws AssetDataSource$AssetDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j = this.f4601h;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i3 = (int) Math.min(j, i3);
            } catch (IOException e) {
                throw new AssetDataSource$AssetDataSourceException(e, 2000);
            }
        }
        InputStream inputStream = this.g;
        int i4 = jya.a;
        int i5 = inputStream.read(bArr, i2, i3);
        if (i5 == -1) {
            return -1;
        }
        long j2 = this.f4601h;
        if (j2 != -1) {
            this.f4601h = j2 - ((long) i5);
        }
        b(i5);
        return i5;
    }
}
