package defpackage;

import android.webkit.JavascriptInterface;
import com.newleaf.app.android.victor.webReward.BaseRewardWebView;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xg0 {
    public final /* synthetic */ BaseRewardWebView a;

    public xg0(BaseRewardWebView baseRewardWebView) {
        this.a = baseRewardWebView;
    }

    @JavascriptInterface
    public final void webToNative(@NotNull String str) {
        str.getClass();
        boolean zM = StringsKt.M(str, "\"name\":\"reportEvent\"", false);
        BaseRewardWebView baseRewardWebView = this.a;
        if (!zM) {
            zy5 zy5Var = zy5.a;
            zy5.a.f("reelshort", baseRewardWebView.getTag() + ", webToApp json==>" + str);
        }
        try {
            baseRewardWebView.b(str);
        } catch (Exception e) {
            zy5 zy5Var2 = zy5.a;
            zy5.a.e("reelshort", baseRewardWebView.getTag() + ", webToNative exception==>" + e);
        }
    }
}
