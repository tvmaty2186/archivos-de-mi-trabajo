package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.internal.measurement.zznu;
import com.newleaf.app.android.victor.player.dialog.HDExperienceBottomHintDialog;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class kl4 implements hx4, ww8, t83, x35, w35, dh7, OnUserEarnedRewardListener, ycc {
    public static final kl4 b = new kl4(1);
    public static final kl4 c = new kl4(2);
    public static final kl4 d = new kl4(3);
    public final /* synthetic */ int a;

    public /* synthetic */ kl4(int i2) {
        this.a = i2;
    }

    public static final List c(ConcurrentLinkedQueue concurrentLinkedQueue) {
        if (concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        ListBuilder listBuilderA = a.a();
        do {
            Object objPoll = concurrentLinkedQueue.poll();
            if (objPoll != null) {
                listBuilderA.add(objPoll);
            }
        } while (!concurrentLinkedQueue.isEmpty());
        List listBuild = listBuilderA.build();
        if (listBuild.isEmpty()) {
            return null;
        }
        return listBuild;
    }

    public static final boolean g() {
        Class cls = AndroidComposeView.o0;
        try {
            if (AndroidComposeView.o0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                AndroidComposeView.o0 = cls2;
                AndroidComposeView.p0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = AndroidComposeView.p0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void i(MountItem mountItem, String str) {
        List listL0;
        List listSplit$default = StringsKt__StringsKt.split$default(mountItem.toString(), new String[]{"\n"}, false, 0, 6, null);
        if (!listSplit$default.isEmpty()) {
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listL0 = EmptyList.INSTANCE;
                    break;
                } else if (((String) listIterator.previous()).length() != 0) {
                    listL0 = CollectionsKt.l0(listSplit$default, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listL0 = EmptyList.INSTANCE;
            break;
        }
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            xi3.f("MountItemDispatcher", str + ": " + ((String) it.next()));
        }
    }

    public static String l(StringBuilder sb) {
        int length = sb.length();
        if (length == 0) {
            j2b.h("StringBuilder must not be empty");
            return null;
        }
        int iCharAt = (sb.charAt(0) << 18) + ((length >= 2 ? sb.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb.charAt(3) : (char) 0);
        char c2 = (char) ((iCharAt >> 16) & 255);
        char c3 = (char) ((iCharAt >> 8) & 255);
        char c4 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c2);
        if (length >= 2) {
            sb2.append(c3);
        }
        if (length >= 3) {
            sb2.append(c4);
        }
        return sb2.toString();
    }

    public static kx1 o(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new kx1(httpURLConnection);
    }

    public static HDExperienceBottomHintDialog w(AppCompatActivity appCompatActivity, String str, int i2, boolean z, Function0 function0, Function1 function1, r55 r55Var, int i3) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 64) != 0) {
            r55Var = null;
        }
        Long l = (i3 & 128) != 0 ? null : 3000L;
        appCompatActivity.getClass();
        str.getClass();
        if (appCompatActivity.getLifecycle().b() != Lifecycle$State.RESUMED || appCompatActivity.getSupportFragmentManager().N() || appCompatActivity.getSupportFragmentManager().J) {
            return null;
        }
        HDExperienceBottomHintDialog hDExperienceBottomHintDialog = new HDExperienceBottomHintDialog();
        hDExperienceBottomHintDialog.f2184i = str;
        hDExperienceBottomHintDialog.j = Integer.valueOf(i2);
        hDExperienceBottomHintDialog.k = z;
        hDExperienceBottomHintDialog.l = function0;
        hDExperienceBottomHintDialog.m = function1;
        hDExperienceBottomHintDialog.g = r55Var;
        hDExperienceBottomHintDialog.f2183h = l;
        w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        hDExperienceBottomHintDialog.D(supportFragmentManager);
        return hDExperienceBottomHintDialog;
    }

    @Override // defpackage.hx4
    public void b(ep5 ep5Var) {
        ep5Var.a();
    }

    @Override // defpackage.t83
    public void k(w83 w83Var) {
        boolean z;
        String str = w83Var.d;
        StringBuilder sb = (StringBuilder) w83Var.f;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            z = true;
            if (!w83Var.b()) {
                break;
            }
            char cA = w83Var.a();
            if (cA >= ' ' && cA <= '?') {
                sb2.append(cA);
            } else {
                if (cA < '@' || cA > '^') {
                    lu0.L(cA);
                    throw null;
                }
                sb2.append((char) (cA - '@'));
            }
            w83Var.a++;
            if (sb2.length() >= 4) {
                sb.append(l(sb2));
                sb2.delete(0, 4);
                if (lu0.Y(str, w83Var.a, 4) != 4) {
                    w83Var.b = 0;
                    break;
                }
            }
        }
        sb2.append((char) 31);
        try {
            int length = sb2.length();
            if (length == 0) {
                w83Var.b = 0;
                return;
            }
            if (length == 1) {
                w83Var.d(sb.length());
                int length2 = ((v3a) w83Var.g).b - sb.length();
                int length3 = (str.length() - w83Var.c) - w83Var.a;
                if (length3 > length2) {
                    w83Var.d(sb.length() + 1);
                    length2 = ((v3a) w83Var.g).b - sb.length();
                }
                if (length3 <= length2 && length2 <= 2) {
                    w83Var.b = 0;
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i2 = length - 1;
            String strL = l(sb2);
            if (w83Var.b() || i2 > 2) {
                z = false;
            }
            if (i2 <= 2) {
                w83Var.d(sb.length() + i2);
                if (((v3a) w83Var.g).b - sb.length() >= 3) {
                    w83Var.d(sb.length() + strL.length());
                    z = false;
                }
            }
            if (z) {
                w83Var.g = null;
                w83Var.a -= i2;
            } else {
                sb.append(strL);
            }
            w83Var.b = 0;
        } catch (Throwable th) {
            w83Var.b = 0;
            throw th;
        }
    }

    public boolean r(CharSequence charSequence) {
        return charSequence instanceof j48;
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Integer.valueOf((int) zznu.zzas());
            case 20:
                return Long.valueOf(zznu.zzt());
            case 21:
                return zznu.zzbc();
            case 22:
                return Integer.valueOf((int) zznu.zzap());
            default:
                return Integer.valueOf((int) zznu.zzao());
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
    }

    @Override // defpackage.ww8
    public fw8 m(fw8 fw8Var, ih7 ih7Var) {
        return fw8Var;
    }

    @Override // defpackage.dh7
    public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
