package com.crazymaple.im.ack;

import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.config.CmImConfig;
import com.crazymaple.im.core.MessageProvider;
import defpackage.px8;
import defpackage.y02;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0005J+\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lcom/crazymaple/im/ack/CmImPublicationAck;", "", "", "publicationJson", "extractMsgId", "(Ljava/lang/String;)Ljava/lang/String;", "msgId", "buildAckPayload", "originalMsgId", "ackMsgId", "", "tsMs", "(Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImPublicationAck {

    @NotNull
    public static final CmImPublicationAck INSTANCE = new CmImPublicationAck();
    public static final Pattern a;

    static {
        Pattern patternCompile = Pattern.compile("\"msg_id\"\\s*:\\s*\"([^\"]*)\"");
        patternCompile.getClass();
        a = patternCompile;
    }

    public static String a(String str) {
        return str != null ? d.u(d.u(str, "\\", "\\\\", false), "\"", "\\\"", false) : "";
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    @NotNull
    public static final String buildAckPayload(@Nullable String msgId) {
        Object objH;
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(MessageProvider.INSTANCE.get().estimatedServerNowMillis$module_im_release());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Long l = (Long) objH;
        if (l == null) {
            jLongValue = jCurrentTimeMillis;
        } else {
            Long l2 = l.longValue() > 0 ? l : null;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = jCurrentTimeMillis;
            }
        }
        ClientLogger.d("CMS_IM_LOG", "ACK timestamp comparison: systemTimeMs=" + jCurrentTimeMillis + ", correctedServerTimeMs=" + l + ", finalTsMs=" + jLongValue);
        return buildAckPayload(msgId, UUID.randomUUID().toString(), jLongValue);
    }

    @NotNull
    public static final String extractMsgId(@Nullable String publicationJson) {
        String string;
        if (publicationJson == null) {
            return "";
        }
        Matcher matcher = a.matcher(publicationJson);
        if (!matcher.find()) {
            return "";
        }
        String strGroup = matcher.group(1);
        if (strGroup != null) {
            int length = strGroup.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.c(strGroup.charAt(!z ? i2 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            string = strGroup.subSequence(i2, length + 1).toString();
        } else {
            string = null;
        }
        return string == null ? "" : string;
    }

    @NotNull
    public static final String buildAckPayload(@Nullable String originalMsgId, @Nullable String ackMsgId, long tsMs) {
        StringBuilder sb = new StringBuilder("{\"msg_id\":\"");
        INSTANCE.getClass();
        sb.append(a(ackMsgId));
        sb.append("\",\"type\":\"ack\",\"app_id\":\"");
        sb.append(a(CmImConfig.appId));
        sb.append("\",\"ts_ms\":");
        sb.append(tsMs);
        sb.append(",\"need_ack\":0,\"payload\":{\"ack_msg_id\":\"");
        sb.append(a(originalMsgId));
        sb.append("\"}}");
        return sb.toString();
    }
}
