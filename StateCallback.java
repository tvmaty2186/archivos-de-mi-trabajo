package com.crazymaple.im.callback;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.im.model.StreamPosition;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/crazymaple/im/callback/StateCallback;", "", "onFail", "", "error", "", "onSuccess", RequestParameters.POSITION, "Lcom/crazymaple/im/model/StreamPosition;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface StateCallback {
    void onFail(@NotNull Throwable error);

    void onSuccess(@NotNull StreamPosition position);
}
