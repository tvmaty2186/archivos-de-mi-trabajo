package defpackage;

import android.app.Activity;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.notification.a;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dx3 implements fl9 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;

    public dx3(String str, String str2, String str3, String str4, int i2, int i3, String str5) {
        this.a = str;
        this.b = i2;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i3;
        this.g = str5;
    }

    @Override // defpackage.fl9
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        activity.getClass();
        g8 g8Var = g8.a;
        g8.b.remove(this);
    }

    @Override // defpackage.fl9
    public final void onActivityResumed(Activity activity) {
        String str;
        activity.getClass();
        if ((activity instanceof EpisodePlayerActivity) || (activity instanceof InteractPlayerActivity)) {
            str = "chap_play_scene";
        } else {
            str = Intrinsics.b(lt8.a.a, "for_you") ? "main_play_scene" : "main_scene";
        }
        a.h("jump_success", str, lt8.a.a, this.a, this.b, this.c, this.d, this.e, this.f, this.g, "", "");
        g8.b.remove(this);
    }
}
