package com.crazymaple.im.message;

import com.crazymaple.im.config.CmImConfig;
import defpackage.dv9;
import defpackage.qub;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¨\u0006\u000b"}, d2 = {"Lcom/crazymaple/im/message/CmImMessagePayload;", "", "()V", "buildClientPublishPayload", "", "input", "msgId", "tsMs", "", "escapeJson", "value", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImMessagePayload {

    @NotNull
    public static final CmImMessagePayload INSTANCE = new CmImMessagePayload();

    private CmImMessagePayload() {
    }

    @NotNull
    public static final String buildClientPublishPayload(@Nullable String input, @Nullable String msgId, long tsMs) {
        StringBuilder sb = new StringBuilder("{\"msg_id\":\"");
        CmImMessagePayload cmImMessagePayload = INSTANCE;
        sb.append(cmImMessagePayload.escapeJson(msgId));
        sb.append("\",\"type\":\"direct\",\"app_id\":\"");
        qub.y(sb, cmImMessagePayload.escapeJson(CmImConfig.appId), "\",\"ts_ms\":", tsMs);
        sb.append(",\"need_ack\":0,\"payload\":{\"input\":\"");
        return dv9.l(sb, cmImMessagePayload.escapeJson(input), "\"}}");
    }

    private final String escapeJson(String value) {
        return value != null ? d.u(d.u(value, "\\", "\\\\", false), "\"", "\\\"", false) : "";
    }

    @NotNull
    public static final String buildClientPublishPayload(@Nullable String input) {
        return buildClientPublishPayload(input, UUID.randomUUID().toString(), System.currentTimeMillis());
    }
}
