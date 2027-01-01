package defpackage;

import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface jd {
    ora createUnifiedCallback(AdProcessCallback adProcessCallback);

    Map getCustomParams();

    md getParams();

    void hide();

    void load(ContextProvider contextProvider, pra praVar, NetworkAdUnit networkAdUnit);

    Boolean onClicked();

    void onClosed(boolean z);

    void onDestroy();

    void onExpired();

    void onFinished();

    void onShowFailed();

    void onShown();
}
