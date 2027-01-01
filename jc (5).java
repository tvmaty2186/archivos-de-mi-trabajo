package com.bytedance.sdk.openadsdk.ry;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc {
    private final AudioManager ycx;
    private int zb = -1;
    private boolean sya = false;

    public jc(Context context) {
        this.ycx = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public void ycx(boolean z, boolean z2) {
        if (this.ycx == null) {
            return;
        }
        int i2 = 0;
        if (z) {
            int iUl = DeviceUtils.ul();
            if (iUl != 0) {
                this.zb = iUl;
            } else if (!z2) {
                return;
            }
            ycx(3, 0, 0);
            this.sya = true;
            return;
        }
        int iJw = this.zb;
        if (iJw != 0) {
            if (iJw == -1) {
                if (!z2) {
                    return;
                } else {
                    iJw = DeviceUtils.jw() / 15;
                }
            }
            this.zb = -1;
            ycx(3, iJw, i2);
            this.sya = true;
        }
        iJw = DeviceUtils.jw() / 15;
        i2 = 1;
        this.zb = -1;
        ycx(3, iJw, i2);
        this.sya = true;
    }

    public void ycx(boolean z) {
        ycx(z, false);
    }

    public int ycx() {
        return this.zb;
    }

    private void ycx(int i2, int i3, int i4) {
        try {
            this.ycx.setStreamVolume(i2, i3, i4);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCrCFI+iibBq4=", "beEhgA65Ss+BRNBYoxOzLUn4KIc=", "SOs5pheubMaNfNhRmRyl", 88);
        }
    }
}
