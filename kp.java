package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class kp {
    public static ia4 a(Bundle bundle) throws GoogleIdTokenParsingException {
        try {
            String string = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
            String string2 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
            String string3 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
            String string4 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
            String string5 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
            Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
            String string6 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
            string.getClass();
            string2.getClass();
            return new ia4(string, string2, string3, string4, string5, uri, string6);
        } catch (Exception e) {
            throw new GoogleIdTokenParsingException(e);
        }
    }

    public static yb b(Function0 function0) {
        return new yb(function0, 3);
    }

    public static k20 c(AudioManager audioManager, d20 d20Var) {
        List<AudioProfile> directProfilesForAttributes = audioManager.getDirectProfilesForAttributes((AudioAttributes) d20Var.a().b);
        HashMap map = new HashMap();
        map.put(2, new HashSet(a.a(12)));
        for (int i2 = 0; i2 < directProfilesForAttributes.size(); i2++) {
            AudioProfile audioProfileD = x7c.d(directProfilesForAttributes.get(i2));
            if (audioProfileD.getEncapsulationType() != 1) {
                int format = audioProfileD.getFormat();
                if (jya.K(format) || k20.e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) map.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(a.a(audioProfileD.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(a.a(audioProfileD.getChannelMasks())));
                    }
                }
            }
        }
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (Map.Entry entry : map.entrySet()) {
            ev4VarBuilder.d(new j20(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new k20(ev4VarBuilder.b());
    }

    public static opb d(AudioManager audioManager, d20 d20Var) {
        try {
            audioManager.getClass();
            List<AudioDeviceInfo> audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes((AudioAttributes) d20Var.a().b);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new opb(audioDevicesForAttributes.get(0), 6);
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static PackageInfo e(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }

    public static Object f(Bundle bundle, String str) {
        return bundle.getParcelable(str, Uri.class);
    }

    public static void g(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(0, (OnBackInvokedCallback) obj2);
    }

    public static void h(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
