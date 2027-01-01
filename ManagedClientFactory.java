package com.crazymaple.im.service;

import com.crazymaple.im.client.Options;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/crazymaple/im/service/ManagedClientFactory;", "", "create", "Lcom/crazymaple/im/service/ManagedClient;", "endpoint", "", "options", "Lcom/crazymaple/im/client/Options;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/crazymaple/im/service/ManagedClientListener;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ManagedClientFactory {
    @NotNull
    ManagedClient create(@NotNull String endpoint, @NotNull Options options, @NotNull ManagedClientListener listener);
}
