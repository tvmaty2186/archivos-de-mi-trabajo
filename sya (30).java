package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    public static tn ycx(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarZb = av.ycx().zb(av.ycx(intent));
        tn tnVarJc = ycxVarZb != null ? ycxVarZb.jc() : null;
        if (zbVar != null) {
            zbVar.ycx(bundle);
        }
        av.ycx().lud();
        if (bundle != null) {
            try {
                tnVarJc = av.ycx().ycx(bundle.getInt("meta_index", -1));
                Objects.toString(tnVarJc);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvNcmBCNKVXvKpAR", "XOs5uAKobNWJS9twiQWhDFr6LA==", 100);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFDM", "", th);
            }
        }
        if (tnVarJc != null) {
            tnVarJc.ycx(tnVarJc.dqs(), 7);
        }
        return tnVarJc;
    }

    public static void ycx(com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar, Intent intent, Bundle bundle) {
        ycx(intent, zbVar);
        ycx(bundle, zbVar);
    }

    public static tn ycx(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.component.reward.sya.lud ludVar) {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarZb = av.ycx().zb(av.ycx(intent));
        tn tnVarJc = ycxVarZb != null ? ycxVarZb.jc() : null;
        if (ludVar != null) {
            ludVar.ycx(bundle);
        }
        if (bundle != null) {
            try {
                tnVarJc = av.ycx().ycx(bundle.getInt("meta_index", -1));
                Objects.toString(tnVarJc);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvNcmBCNKVXvKpAR", "XOs5uAKobNWJS9twiQWhDFr6LLMMrlzJiUzOaokT", 70);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFDM", "", th);
            }
        }
        if (tnVarJc != null) {
            tnVarJc.ycx(tnVarJc.dqs(), 7);
        }
        return tnVarJc;
    }

    public static void ycx(zb zbVar, Intent intent, Bundle bundle) {
        ycx(intent, zbVar);
        ycx(bundle, zbVar);
    }

    public static void ycx(Intent intent, zb zbVar) {
        if (intent == null) {
            return;
        }
        zbVar.thx.sya(intent.getBooleanExtra("video_is_cached", false));
        zbVar.sz = intent.getStringExtra("multi_process_listener_key");
        zbVar.uz = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void ycx(Intent intent, com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar) {
        if (intent == null) {
            return;
        }
        zbVar.zb(intent.getBooleanExtra("video_is_cached", false));
        zbVar.zb = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void ycx(Bundle bundle, zb zbVar) {
        if (bundle == null) {
            return;
        }
        zbVar.sz = bundle.getString("multi_process_listener_key");
        zbVar.thx.sya(bundle.getBoolean("video_is_cached", false));
        zbVar.yi = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            zbVar.thx.zb(bundle.getLong("video_current", 0L));
        }
        zbVar.ycx(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void ycx(Bundle bundle, com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar) {
        if (bundle == null) {
            return;
        }
        zbVar.zb(bundle.getBoolean("video_is_cached", false));
    }

    public static void ycx(zb zbVar, Bundle bundle, int i2) {
        if (bundle == null) {
            return;
        }
        try {
            bundle.putInt("meta_index", i2);
            bundle.putString("multi_process_listener_key", zbVar.sz);
            bundle.putBoolean("video_is_cached", zbVar.thx.rmy());
            bundle.putLong("video_current", zbVar.thx.ry());
            bundle.putBoolean("is_mute", zbVar.yi);
            bundle.putBoolean("has_show_skip_btn", zbVar.lv);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvNcmBCNKVXvKpAR", "VOAelBW5QMmTXtZTjxSTPFr6KA==", 172);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    public static void ycx(com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar, Bundle bundle, int i2) {
        if (bundle == null) {
            return;
        }
        try {
            bundle.putInt("meta_index", i2);
            if (zbVar != null) {
                bundle.putBoolean("video_is_cached", zbVar.syc());
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvNcmBCNKVXvKpAR", "VOAelBW5QMmTXtZTjxSTPFr6KLMMrlzJiUzOaokT", 188);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    public static void ycx(tn tnVar, Intent intent, Bundle bundle, int i2) {
        if (bundle == null || tnVar == null) {
            return;
        }
        try {
            bundle.putInt("meta_index", i2);
            if (intent != null) {
                bundle.putString("multi_process_listener_key", intent.getStringExtra("multi_process_listener_key"));
                bundle.putBoolean("video_is_cached", intent.getBooleanExtra("video_is_cached", false));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvNcmBCNKVXvKpAR", "VOAelBW5QMmTXtZTjxSTPFr6KLMMrkbJhWfYT4kwpA==", 204);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    public static void ycx(Intent intent, Activity activity, boolean z, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, String str) {
        int rotation;
        if (activity == null) {
            intent.addFlags(268435456);
        } else {
            try {
                rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvNcmBCNKVXvKpAR", "XechmSK/fc6WQ8NEvwWhOk/HI4EGsn3jgV7W", 216);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFDM", "", e);
                rotation = 0;
            }
            intent.putExtra("orientation_angle", rotation);
            intent.putExtra("video_is_cached", z);
            av.ycx().lud();
            intent.putExtra("meta_index", av.ycx().ycx(ycxVar));
            intent.putExtra("single_process_listener_key", str);
        }
        rotation = 0;
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("video_is_cached", z);
        av.ycx().lud();
        intent.putExtra("meta_index", av.ycx().ycx(ycxVar));
        intent.putExtra("single_process_listener_key", str);
    }
}
