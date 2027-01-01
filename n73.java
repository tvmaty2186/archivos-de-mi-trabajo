package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n73 implements e92 {
    public final /* synthetic */ qr5 a;

    public n73(EmojiCompatInitializer emojiCompatInitializer, qr5 qr5Var) {
        this.a = qr5Var;
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        (Build.VERSION.SDK_INT >= 28 ? hm1.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new q73(), 500L);
        this.a.c(this);
    }
}
