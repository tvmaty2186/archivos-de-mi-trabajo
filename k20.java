package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.m0;
import com.google.common.collect.w0;
import com.google.common.primitives.a;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class k20 {
    public static final k20 c = new k20(ImmutableList.of(j20.d));
    public static final ImmutableList d = ImmutableList.of(2, 5, 6);
    public static final ImmutableMap e;
    public final SparseArray a = new SparseArray();
    public final int b;

    static {
        m0 m0Var = new m0(4);
        m0Var.f(5, 6);
        m0Var.f(17, 6);
        m0Var.f(7, 6);
        m0Var.f(30, 10);
        m0Var.f(18, 6);
        m0Var.f(6, 8);
        m0Var.f(8, 8);
        m0Var.f(14, 8);
        e = m0Var.a(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k20(ImmutableList immutableList) {
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            j20 j20Var = (j20) immutableList.get(i2);
            this.a.put(j20Var.a, j20Var);
        }
        int iMax = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            iMax = Math.max(iMax, ((j20) this.a.valueAt(i3)).b);
        }
        this.b = iMax;
    }

    public static ImmutableList a(int i2, int[] iArr) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i3 : iArr) {
            ev4VarBuilder.d(new j20(i3, i2));
        }
        return ev4VarBuilder.b();
    }

    public static k20 b(Context context, d20 d20Var, opb opbVar) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), d20Var, opbVar);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    public static k20 c(Context context, Intent intent, d20 d20Var, opb opbVar) {
        AudioManager audioManagerP = x20.p(context);
        if (opbVar == null) {
            opbVar = jya.a >= 33 ? kp.d(audioManagerP, d20Var) : null;
        }
        int i2 = jya.a;
        if (i2 >= 33 && (jya.N(context) || (i2 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            return kp.c(audioManagerP, d20Var);
        }
        if (i2 >= 23) {
            AudioDeviceInfo[] devices = opbVar == null ? audioManagerP.getDevices(2) : new AudioDeviceInfo[]{(AudioDeviceInfo) opbVar.b};
            w0 w0Var = new w0(4);
            w0Var.i(8, 7);
            if (i2 >= 31) {
                w0Var.i(26, 27);
            }
            if (i2 >= 33) {
                w0Var.a(30);
            }
            ImmutableSet immutableSetB = w0Var.b();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (immutableSetB.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return c;
                }
            }
        }
        w0 w0Var2 = new w0(4);
        w0Var2.a(2);
        int i3 = jya.a;
        if (i3 >= 29 && (jya.N(context) || (i3 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            w0Var2.j(nk.i(d20Var));
            return new k20(a(10, a.f(w0Var2.b())));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    w0Var2.j(d);
                }
            }
        } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            w0Var2.j(d);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new k20(a(10, a.f(w0Var2.b())));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            w0Var2.j(a.a(intArrayExtra));
        }
        return new k20(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), a.f(w0Var2.b())));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    public final Pair d(d20 d20Var, b bVar) {
        String str = bVar.n;
        str.getClass();
        int iD = rk6.d(str, bVar.k);
        Integer numValueOf = Integer.valueOf(iD);
        ImmutableMap immutableMap = e;
        if (!immutableMap.containsKey(numValueOf)) {
            return null;
        }
        int i2 = 6;
        SparseArray sparseArray = this.a;
        if (iD == 18 && !jya.j(sparseArray, 18)) {
            iD = 6;
        } else if ((iD == 8 && !jya.j(sparseArray, 8)) || (iD == 30 && !jya.j(sparseArray, 30))) {
            iD = 7;
        }
        if (!jya.j(sparseArray, iD)) {
            return null;
        }
        j20 j20Var = (j20) sparseArray.get(iD);
        j20Var.getClass();
        int iIntValue = j20Var.b;
        ImmutableSet immutableSet = j20Var.c;
        int i3 = bVar.D;
        boolean zContains = false;
        if (i3 == -1 || iD == 18) {
            int i4 = bVar.E;
            if (i4 == -1) {
                i4 = 48000;
            }
            int i5 = j20Var.a;
            if (immutableSet == null) {
                if (jya.a >= 29) {
                    iIntValue = nk.k(i5, i4, d20Var);
                } else {
                    Integer num = (Integer) immutableMap.getOrDefault(Integer.valueOf(i5), 0);
                    num.getClass();
                    iIntValue = num.intValue();
                }
            }
            i3 = iIntValue;
        } else if (!bVar.n.equals("audio/vnd.dts.uhd;profile=p2") || jya.a >= 33) {
            if (immutableSet != null) {
                int iS = jya.s(i3);
                if (iS != 0) {
                    zContains = immutableSet.contains(Integer.valueOf(iS));
                }
            } else if (i3 <= iIntValue) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (i3 > 10) {
            return null;
        }
        int i6 = jya.a;
        if (i6 > 28) {
            i2 = i3;
        } else if (i3 == 7) {
            i2 = 8;
        } else if (i3 != 3 && i3 != 4 && i3 != 5) {
            i2 = i3;
        }
        if (i6 <= 26 && "fugu".equals(Build.DEVICE) && i2 == 1) {
            i2 = 2;
        }
        int iS2 = jya.s(i2);
        if (iS2 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iD), Integer.valueOf(iS2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k20)) {
            return false;
        }
        k20 k20Var = (k20) obj;
        return jya.l(this.a, k20Var.a) && this.b == k20Var.b;
    }

    public final int hashCode() {
        return (jya.m(this.a) * 31) + this.b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + "]";
    }
}
