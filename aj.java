package defpackage;

import com.aliyun.player.bean.ErrorCode;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class aj {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[ErrorCode.values().length];
        try {
            iArr[ErrorCode.ERROR_SERVER_POP_TOKEN_EXPIRED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ErrorCode.ERROR_SERVER_POP_SECURITYTOKEN_MAILFORMED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ErrorCode.ERROR_LOADING_TIMEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ErrorCode.ERROR_NETWORK_UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ErrorCode.ERROR_NETWORK_HTTP_403.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ErrorCode.ERROR_NETWORK_HTTP_5XX.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[ErrorCode.ERROR_NETWORK_RESOLVE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[ErrorCode.ERROR_NETWORK_CONNECT_TIMEOUT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[ErrorCode.ERROR_NETWORK_COULD_NOT_CONNECT.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[MovePlayer.values().length];
        try {
            iArr2[MovePlayer.MOVE_TO.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[MovePlayer.MOVE_TO_NEXT.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[MovePlayer.MOVE_TO_PREV.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[MovePlayer.CHANGE_SOURCE.ordinal()] = 4;
        } catch (NoSuchFieldError unused13) {
        }
        $EnumSwitchMapping$1 = iArr2;
    }
}
