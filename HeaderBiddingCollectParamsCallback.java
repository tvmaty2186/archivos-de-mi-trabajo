package io.bidmachine;

import androidx.annotation.NonNull;
import defpackage.eb0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface HeaderBiddingCollectParamsCallback {
    void onCollectFail(@NonNull eb0 eb0Var);

    void onCollectFinished(@NonNull Map<String, String> map);
}
