package defpackage;

import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.crazymaple.common.base.AppConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class eq9 {
    public static SoundPool a;
    public static final LinkedHashMap b = new LinkedHashMap();

    public static void a() {
        try {
            if (a != null) {
                return;
            }
            SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(4).build()).build();
            a = soundPoolBuild;
            soundPoolBuild.getClass();
            soundPoolBuild.setOnLoadCompleteListener(new dq9());
        } catch (Exception e) {
            e.printStackTrace();
            zy5 zy5Var = zy5.a;
            yz0.D("SoundPoolPlayer, init exception==>", e);
        }
    }

    public static void b() {
        LinkedHashMap linkedHashMap = b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            SoundPool soundPool = a;
            if (soundPool != null) {
                soundPool.unload(iIntValue);
            }
        }
        linkedHashMap.clear();
    }

    public static void c(String str) {
        String str2;
        str.getClass();
        try {
            a();
            String[] list = AppConfig.INSTANCE.getApplication().getResources().getAssets().list("audio");
            if (list != null) {
                int length = list.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        str2 = null;
                        break;
                    }
                    str2 = list[i2];
                    if (d.q(str2, str, true)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (str2 != null) {
                    String str3 = "audio/" + str2;
                    LinkedHashMap linkedHashMap = b;
                    Integer num = (Integer) linkedHashMap.get(str3);
                    if (num != null) {
                        SoundPool soundPool = a;
                        if (soundPool != null) {
                            soundPool.play(num.intValue(), 1.0f, 1.0f, 0, 0, 1.0f);
                            return;
                        }
                        return;
                    }
                    AssetFileDescriptor assetFileDescriptorOpenFd = AppConfig.INSTANCE.getApplication().getResources().getAssets().openFd(str3);
                    assetFileDescriptorOpenFd.getClass();
                    SoundPool soundPool2 = a;
                    if (soundPool2 != null) {
                        linkedHashMap.put(str3, Integer.valueOf(soundPool2.load(assetFileDescriptorOpenFd, 1)));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            zy5 zy5Var = zy5.a;
            yz0.D("SoundPoolPlayer, startPlay exception==>", e);
        }
    }
}
