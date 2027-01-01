package defpackage;

import com.aliyun.loader.OnPreloadListener;
import com.aliyun.player.bean.ErrorInfo;
import com.newleaf.app.android.victor.player.realPlayer.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fi1 extends OnPreloadListener {
    public final /* synthetic */ b a;
    public final /* synthetic */ int b;

    public fi1(b bVar, int i2) {
        this.a = bVar;
        this.b = i2;
    }

    @Override // com.aliyun.loader.OnPreloadListener
    public final void onCanceled(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.k(this.b, 2, str, null);
    }

    @Override // com.aliyun.loader.OnPreloadListener
    public final void onCompleted(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.k(this.b, 1, str, null);
    }

    @Override // com.aliyun.loader.OnPreloadListener
    public final void onError(String str, String str2, ErrorInfo errorInfo) {
        str.getClass();
        str2.getClass();
        errorInfo.getClass();
        this.a.k(this.b, -1, str, errorInfo.getMsg());
    }
}
