package com.crazymaple.im.core;

import com.appsflyer.AppsFlyerProperties;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ez9;
import defpackage.ij6;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u0000 O2\u00020\u0001:\u0001OB}\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0012J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0012J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0012J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0012J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0012J\u0086\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0012J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b9\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010.\u001a\u0004\b;\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010.\u001a\u0004\b=\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010.\u001a\u0004\b?\u0010\u0012R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u0010.\u001a\u0004\bA\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u0010.\u001a\u0004\bC\u0010\u0012R*\u0010J\u001a\u00020&2\u0006\u0010D\u001a\u00020&8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010(\"\u0004\bH\u0010IR\u0013\u0010L\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bK\u0010\u0012R\u0013\u0010N\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\bM\u0010\u0012¨\u0006P"}, d2 = {"Lcom/crazymaple/im/core/IMMessage;", "", "", "msgId", "Lcom/crazymaple/im/core/IMMessageType;", "type", "appId", "", "tsMs", HandleInvocationsFromAdViewer.KEY_PAYLOAD, AppsFlyerProperties.CHANNEL, TtmlNode.TAG_BODY, "conversationId", "requestId", "raw", "<init>", "(Ljava/lang/String;Lcom/crazymaple/im/core/IMMessageType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "routeKey", "()Ljava/lang/String;", "", "toByteArray", "()[B", "toJson", "component1", "component2", "()Lcom/crazymaple/im/core/IMMessageType;", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Lcom/crazymaple/im/core/IMMessageType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/crazymaple/im/core/IMMessage;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMsgId", "b", "Lcom/crazymaple/im/core/IMMessageType;", "getType", "c", "getAppId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Long;", "getTsMs", "e", "getPayload", "f", "getChannel", "g", "getBody", "h", "getConversationId", "i", "getRequestId", "j", "getRaw", "<set-?>", CampaignEx.JSON_KEY_AD_K, "I", "getNeedAck", "setNeedAck$module_im_release", "(I)V", "needAck", "getAction", HandleInvocationsFromAdViewer.KEY_ACTION, "getMsg_id", "msg_id", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class IMMessage {
    public static final int NEED_ACK_DISABLED = 0;
    public static final int NEED_ACK_ENABLED = 1;

    @NotNull
    public static final String ROUTE_GLOBAL = "global";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String msgId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final IMMessageType type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String appId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Long tsMs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String payload;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String channel;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String body;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final String conversationId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final String requestId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String raw;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int needAck;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final Pattern l = Pattern.compile("\"msg_id\"\\s*:\\s*\"([^\"]*)\"");
    public static final Pattern m = Pattern.compile("\"type\"\\s*:\\s*\"([^\"]*)\"");
    public static final Pattern n = Pattern.compile("\"app_id\"\\s*:\\s*\"([^\"]*)\"");
    public static final Pattern o = Pattern.compile("\"ts_ms\"\\s*:\\s*([0-9]+)");
    public static final Pattern p = Pattern.compile("\"need_ack\"\\s*:\\s*(-?[0-9]+)");
    public static final Pattern q = Pattern.compile("\"body\"\\s*:\\s*\"([^\"]*)\"");
    public static final Pattern r = Pattern.compile("\"channel\"\\s*:\\s*\"([^\"]*)\"");
    public static final Pattern s = Pattern.compile("\"conversation_id\"\\s*:\\s*\"([^\"]*)\"");
    public static final Pattern t = Pattern.compile("\"request_id\"\\s*:\\s*\"([^\"]*)\"");

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001c\u0010\u0017\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0018\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001c\u0010\u001e\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u001c\u0010\u001f\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010\"\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0015R\u001c\u0010#\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015¨\u0006$"}, d2 = {"Lcom/crazymaple/im/core/IMMessage$Companion;", "", "", "conversationId", "singleRouteKey", "(Ljava/lang/String;)Ljava/lang/String;", "groupRouteKey", AppsFlyerProperties.CHANNEL, "", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "Lcom/crazymaple/im/core/IMMessage;", "fromPayload", "(Ljava/lang/String;[B)Lcom/crazymaple/im/core/IMMessage;", "raw", "fieldName", "extractStringField", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "extractJsonField", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "APP_ID_PATTERN", "Ljava/util/regex/Pattern;", "BODY_PATTERN", "CHANNEL_PATTERN", "CONVERSATION_PATTERN", "MSG_ID_PATTERN", "", "NEED_ACK_DISABLED", "I", "NEED_ACK_ENABLED", "NEED_ACK_PATTERN", "REQUEST_PATTERN", "ROUTE_GLOBAL", "Ljava/lang/String;", "TS_MS_PATTERN", "TYPE_PATTERN", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static String a(String str, Pattern pattern) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
            return null;
        }

        public static String b(String str, int i2, char c, char c2) {
            int length = str.length();
            boolean z = false;
            boolean z2 = false;
            int i3 = 0;
            for (int i4 = i2; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                if (z) {
                    z = false;
                } else if (cCharAt == '\\' && z2) {
                    z = true;
                } else if (cCharAt == '\"') {
                    z2 = !z2;
                } else if (z2) {
                    continue;
                } else if (cCharAt == c) {
                    i3++;
                } else if (cCharAt == c2 && (i3 = i3 - 1) == 0) {
                    return str.substring(i2, i4 + 1);
                }
            }
            return null;
        }

        @Nullable
        public final String extractJsonField(@NotNull String raw, @NotNull String fieldName) {
            int iS;
            raw.getClass();
            fieldName.getClass();
            String str = "\"" + fieldName + '\"';
            int iT = StringsKt.T(raw, str, 0, false, 6);
            if (iT < 0 || (iS = StringsKt.S(raw, ':', str.length() + iT, 4)) < 0) {
                return null;
            }
            int i2 = iS + 1;
            int length = raw.length();
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                if (!CharsKt.b(raw.charAt(i2))) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                return null;
            }
            char cCharAt = raw.charAt(i2);
            if (cCharAt == '{') {
                return b(raw, i2, '{', '}');
            }
            if (cCharAt == '[') {
                return b(raw, i2, '[', ']');
            }
            if (cCharAt != '\"') {
                return null;
            }
            int length2 = raw.length();
            boolean z = false;
            for (int i3 = i2 + 1; i3 < length2; i3++) {
                char cCharAt2 = raw.charAt(i3);
                if (z) {
                    z = false;
                } else if (cCharAt2 == '\\') {
                    z = true;
                } else if (cCharAt2 == '\"') {
                    return raw.substring(i2, i3 + 1);
                }
            }
            return null;
        }

        @Nullable
        public final String extractStringField(@NotNull String raw, @NotNull String fieldName) {
            raw.getClass();
            fieldName.getClass();
            Pattern patternCompile = Pattern.compile("\"" + Pattern.quote(fieldName) + "\"\\s*:\\s*\"([^\"]*)\"");
            patternCompile.getClass();
            return a(raw, patternCompile);
        }

        @NotNull
        public final IMMessage fromPayload(@Nullable String channel, @NotNull byte[] payload) {
            String strGroup;
            String str;
            String strGroup2;
            payload.getClass();
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            String str2 = new String(payload, charset);
            String strExtractJsonField = extractJsonField(str2, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
            Pattern pattern = IMMessage.l;
            pattern.getClass();
            String strA = a(str2, pattern);
            IMMessageType.Companion companion = IMMessageType.INSTANCE;
            Pattern pattern2 = IMMessage.m;
            pattern2.getClass();
            IMMessageType iMMessageTypeFromValue = companion.fromValue(a(str2, pattern2));
            Pattern pattern3 = IMMessage.n;
            pattern3.getClass();
            String strA2 = a(str2, pattern3);
            Pattern pattern4 = IMMessage.o;
            pattern4.getClass();
            Matcher matcher = pattern4.matcher(str2);
            Integer intOrNull = null;
            Long lW0 = (matcher.find() && (strGroup = matcher.group(1)) != null) ? StringsKt.w0(strGroup) : null;
            Pattern pattern5 = IMMessage.r;
            pattern5.getClass();
            String strA3 = a(str2, pattern5);
            String str3 = strA3 == null ? channel : strA3;
            Pattern pattern6 = IMMessage.q;
            pattern6.getClass();
            String strA4 = a(str2, pattern6);
            Pattern pattern7 = IMMessage.s;
            pattern7.getClass();
            String strA5 = a(str2, pattern7);
            Pattern pattern8 = IMMessage.t;
            pattern8.getClass();
            String strA6 = a(str2, pattern8);
            if (strA6 != null) {
                str = strA6;
            } else if (strExtractJsonField != null) {
                strA6 = IMMessage.INSTANCE.extractStringField(strExtractJsonField, "ack_msg_id");
                str = strA6;
            } else {
                str = null;
            }
            IMMessage iMMessage = new IMMessage(strA, iMMessageTypeFromValue, strA2, lW0, strExtractJsonField, str3, strA4, strA5, str, str2);
            Companion companion2 = IMMessage.INSTANCE;
            Pattern pattern9 = IMMessage.p;
            pattern9.getClass();
            companion2.getClass();
            Matcher matcher2 = pattern9.matcher(str2);
            if (matcher2.find() && (strGroup2 = matcher2.group(1)) != null) {
                intOrNull = StringsKt.toIntOrNull(strGroup2);
            }
            iMMessage.setNeedAck$module_im_release(intOrNull != null ? intOrNull.intValue() : 0);
            return iMMessage;
        }

        @NotNull
        public final String groupRouteKey(@NotNull String conversationId) {
            conversationId.getClass();
            return "group:" + StringsKt.x0(conversationId).toString();
        }

        @NotNull
        public final String singleRouteKey(@NotNull String conversationId) {
            conversationId.getClass();
            return "single:" + StringsKt.x0(conversationId).toString();
        }
    }

    public /* synthetic */ IMMessage(String str, IMMessageType iMMessageType, String str2, Long l2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? IMMessageType.DIRECT : iMMessageType, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : l2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? null : str8);
    }

    public static /* synthetic */ IMMessage copy$default(IMMessage iMMessage, String str, IMMessageType iMMessageType, String str2, Long l2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = iMMessage.msgId;
        }
        if ((i2 & 2) != 0) {
            iMMessageType = iMMessage.type;
        }
        if ((i2 & 4) != 0) {
            str2 = iMMessage.appId;
        }
        if ((i2 & 8) != 0) {
            l2 = iMMessage.tsMs;
        }
        if ((i2 & 16) != 0) {
            str3 = iMMessage.payload;
        }
        if ((i2 & 32) != 0) {
            str4 = iMMessage.channel;
        }
        if ((i2 & 64) != 0) {
            str5 = iMMessage.body;
        }
        if ((i2 & 128) != 0) {
            str6 = iMMessage.conversationId;
        }
        if ((i2 & 256) != 0) {
            str7 = iMMessage.requestId;
        }
        if ((i2 & 512) != 0) {
            str8 = iMMessage.raw;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str3;
        String str14 = str4;
        return iMMessage.copy(str, iMMessageType, str2, l2, str13, str14, str11, str12, str9, str10);
    }

    @Nullable
    public static final String extractJsonField(@NotNull String str, @NotNull String str2) {
        return INSTANCE.extractJsonField(str, str2);
    }

    @Nullable
    public static final String extractStringField(@NotNull String str, @NotNull String str2) {
        return INSTANCE.extractStringField(str, str2);
    }

    @NotNull
    public static final IMMessage fromPayload(@Nullable String str, @NotNull byte[] bArr) {
        return INSTANCE.fromPayload(str, bArr);
    }

    @NotNull
    public static final String groupRouteKey(@NotNull String str) {
        return INSTANCE.groupRouteKey(str);
    }

    @NotNull
    public static final String singleRouteKey(@NotNull String str) {
        return INSTANCE.singleRouteKey(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsgId() {
        return this.msgId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IMMessageType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTsMs() {
        return this.tsMs;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final IMMessage copy(@Nullable String msgId, @NotNull IMMessageType type, @Nullable String appId, @Nullable Long tsMs, @Nullable String payload, @Nullable String channel, @Nullable String body, @Nullable String conversationId, @Nullable String requestId, @Nullable String raw) {
        type.getClass();
        return new IMMessage(msgId, type, appId, tsMs, payload, channel, body, conversationId, requestId, raw);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IMMessage)) {
            return false;
        }
        IMMessage iMMessage = (IMMessage) other;
        return Intrinsics.b(this.msgId, iMMessage.msgId) && this.type == iMMessage.type && Intrinsics.b(this.appId, iMMessage.appId) && Intrinsics.b(this.tsMs, iMMessage.tsMs) && Intrinsics.b(this.payload, iMMessage.payload) && Intrinsics.b(this.channel, iMMessage.channel) && Intrinsics.b(this.body, iMMessage.body) && Intrinsics.b(this.conversationId, iMMessage.conversationId) && Intrinsics.b(this.requestId, iMMessage.requestId) && Intrinsics.b(this.raw, iMMessage.raw);
    }

    @Nullable
    public final String getAction() {
        String str = this.payload;
        if (str != null) {
            return INSTANCE.extractStringField(str, HandleInvocationsFromAdViewer.KEY_ACTION);
        }
        return null;
    }

    @Nullable
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    public final String getMsgId() {
        return this.msgId;
    }

    @Nullable
    public final String getMsg_id() {
        return this.msgId;
    }

    public final int getNeedAck() {
        return this.needAck;
    }

    @Nullable
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    public final String getRaw() {
        return this.raw;
    }

    @Nullable
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final Long getTsMs() {
        return this.tsMs;
    }

    @NotNull
    public final IMMessageType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.msgId;
        int iHashCode = (this.type.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.appId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.tsMs;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.payload;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.channel;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.body;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.conversationId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.requestId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.raw;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public final String routeKey() {
        String str = this.conversationId;
        if (str == null) {
            str = "";
        }
        String string = StringsKt.x0(str).toString();
        if (string.length() == 0) {
            return ROUTE_GLOBAL;
        }
        return this.type == IMMessageType.GROUP ? INSTANCE.groupRouteKey(string) : INSTANCE.singleRouteKey(string);
    }

    public final void setNeedAck$module_im_release(int i2) {
        this.needAck = i2;
    }

    @NotNull
    public final byte[] toByteArray() {
        String json = this.raw;
        if (json == null && (json = this.body) == null) {
            json = toJson();
        }
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = json.getBytes(charset);
        bytes.getClass();
        return bytes;
    }

    @NotNull
    public final String toJson() {
        StringBuilder sb = new StringBuilder();
        Long l2 = this.tsMs;
        String str = this.appId;
        String str2 = this.payload;
        boolean z = (str2 == null && str == null && l2 == null) ? false : true;
        sb.append("{");
        IMMessageKt.access$appendJsonField(sb, "msg_id", this.msgId);
        IMMessageKt.access$appendJsonField(sb, "type", this.type.getValue());
        IMMessageKt.access$appendJsonField(sb, MBridgeConstans.APP_ID, str);
        IMMessageKt.access$appendLongField(sb, "ts_ms", l2);
        if (z) {
            IMMessageKt.access$appendIntField(sb, "need_ack", this.needAck);
        }
        IMMessageKt.access$appendRawJsonField(sb, HandleInvocationsFromAdViewer.KEY_PAYLOAD, str2);
        if (!z) {
            IMMessageKt.access$appendJsonField(sb, AppsFlyerProperties.CHANNEL, this.channel);
            IMMessageKt.access$appendJsonField(sb, TtmlNode.TAG_BODY, this.body);
            IMMessageKt.access$appendJsonField(sb, "conversation_id", this.conversationId);
            IMMessageKt.access$appendJsonField(sb, "request_id", this.requestId);
        }
        if (ez9.I(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("}");
        return sb.toString();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("IMMessage(msgId=");
        sb.append(this.msgId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(", tsMs=");
        sb.append(this.tsMs);
        sb.append(", payload=");
        sb.append(this.payload);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(", raw=");
        return ij6.i(')', this.raw, sb);
    }

    public IMMessage(@Nullable String str, @NotNull IMMessageType iMMessageType, @Nullable String str2, @Nullable Long l2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        iMMessageType.getClass();
        this.msgId = str;
        this.type = iMMessageType;
        this.appId = str2;
        this.tsMs = l2;
        this.payload = str3;
        this.channel = str4;
        this.body = str5;
        this.conversationId = str6;
        this.requestId = str7;
        this.raw = str8;
    }

    public IMMessage() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }
}
