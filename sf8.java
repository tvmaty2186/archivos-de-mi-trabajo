package defpackage;

import com.crazymaple.im.core.IMMessage;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sf8 {
    public static tf8 a(IMMessage iMMessage) {
        String payload = iMMessage.getPayload();
        if (payload == null) {
            payload = "";
        }
        String msgId = iMMessage.getMsgId();
        String value = iMMessage.getType().getValue();
        Long tsMs = iMMessage.getTsMs();
        IMMessage.Companion companion = IMMessage.INSTANCE;
        return new tf8(msgId, value, tsMs, companion.extractStringField(payload, "title"), companion.extractStringField(payload, TtmlNode.TAG_BODY), iMMessage.getAction(), companion.extractJsonField(payload, "extra"));
    }
}
