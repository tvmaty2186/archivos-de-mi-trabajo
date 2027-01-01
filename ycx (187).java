package com.bytedance.sdk.component.lud.zb.sya.zb;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.lud.zb.sya.lt;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.oty.sya;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.lud.zb.sya.zb.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0074ycx {
        void ycx();

        void ycx(Drawable drawable);

        void ycx(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(byte[] bArr, lt ltVar, InterfaceC0074ycx interfaceC0074ycx) {
        FileOutputStream fileOutputStream = null;
        try {
            File fileYcx = ul.ycx(ltVar.ycx(), "P_GIF_CACHE", "P_U_GIF_FILE");
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileYcx);
            try {
                fileOutputStream2.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileYcx));
                    if (interfaceC0074ycx != null) {
                        interfaceC0074ycx.ycx(drawableDecodeDrawable);
                    }
                } else if (interfaceC0074ycx != null) {
                    interfaceC0074ycx.ycx(bArr);
                }
                try {
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 115);
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 108);
                    htf.ycx("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 115);
                        }
                    }
                    if (interfaceC0074ycx != null) {
                        interfaceC0074ycx.ycx();
                    }
                } catch (Throwable th4) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            sya.ycx(th5, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 115);
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public void ycx(byte[] bArr, InterfaceC0074ycx interfaceC0074ycx) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            if (interfaceC0074ycx != null) {
                interfaceC0074ycx.ycx(bArr);
                return;
            }
            return;
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (interfaceC0074ycx != null) {
                interfaceC0074ycx.ycx(drawableDecodeDrawable);
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kG", 47);
            htf.sya("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0074ycx != null) {
                interfaceC0074ycx.ycx();
            }
        }
    }

    public void ycx(byte[] bArr, lt ltVar, InterfaceC0074ycx interfaceC0074ycx) {
        if (Build.VERSION.SDK_INT <= 30) {
            ycx(bArr, interfaceC0074ycx, ltVar);
        } else {
            ycx(bArr, interfaceC0074ycx);
        }
    }

    private void ycx(final byte[] bArr, final InterfaceC0074ycx interfaceC0074ycx, final lt ltVar) {
        try {
            ltVar.fby().submit(new Runnable() { // from class: com.bytedance.sdk.component.lud.zb.sya.zb.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    ycx.this.zb(bArr, ltVar, interfaceC0074ycx);
                }
            });
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGmmbVoXr+Dtw=", 70);
            htf.sya("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0074ycx != null) {
                interfaceC0074ycx.ycx();
            }
        }
    }
}
