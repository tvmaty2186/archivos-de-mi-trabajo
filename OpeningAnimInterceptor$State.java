package com.newleaf.app.android.victor.player.opening;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"com/newleaf/app/android/victor/player/opening/OpeningAnimInterceptor$State", "", "Lcom/newleaf/app/android/victor/player/opening/OpeningAnimInterceptor$State;", "IDLE", "PREPARING", "READY", "PLAYING", "RELEASED", "FINISHED", "CANCELED", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final class OpeningAnimInterceptor$State {
    public static final OpeningAnimInterceptor$State CANCELED;
    public static final OpeningAnimInterceptor$State FINISHED;
    public static final OpeningAnimInterceptor$State IDLE;
    public static final OpeningAnimInterceptor$State PLAYING;
    public static final OpeningAnimInterceptor$State PREPARING;
    public static final OpeningAnimInterceptor$State READY;
    public static final OpeningAnimInterceptor$State RELEASED;
    public static final /* synthetic */ OpeningAnimInterceptor$State[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        OpeningAnimInterceptor$State openingAnimInterceptor$State = new OpeningAnimInterceptor$State("IDLE", 0);
        IDLE = openingAnimInterceptor$State;
        OpeningAnimInterceptor$State openingAnimInterceptor$State2 = new OpeningAnimInterceptor$State("PREPARING", 1);
        PREPARING = openingAnimInterceptor$State2;
        OpeningAnimInterceptor$State openingAnimInterceptor$State3 = new OpeningAnimInterceptor$State("READY", 2);
        READY = openingAnimInterceptor$State3;
        OpeningAnimInterceptor$State openingAnimInterceptor$State4 = new OpeningAnimInterceptor$State("PLAYING", 3);
        PLAYING = openingAnimInterceptor$State4;
        OpeningAnimInterceptor$State openingAnimInterceptor$State5 = new OpeningAnimInterceptor$State("RELEASED", 4);
        RELEASED = openingAnimInterceptor$State5;
        OpeningAnimInterceptor$State openingAnimInterceptor$State6 = new OpeningAnimInterceptor$State("FINISHED", 5);
        FINISHED = openingAnimInterceptor$State6;
        OpeningAnimInterceptor$State openingAnimInterceptor$State7 = new OpeningAnimInterceptor$State("CANCELED", 6);
        CANCELED = openingAnimInterceptor$State7;
        OpeningAnimInterceptor$State[] openingAnimInterceptor$StateArr = {openingAnimInterceptor$State, openingAnimInterceptor$State2, openingAnimInterceptor$State3, openingAnimInterceptor$State4, openingAnimInterceptor$State5, openingAnimInterceptor$State6, openingAnimInterceptor$State7};
        a = openingAnimInterceptor$StateArr;
        b = kotlin.enums.a.a(openingAnimInterceptor$StateArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static OpeningAnimInterceptor$State valueOf(String str) {
        return (OpeningAnimInterceptor$State) Enum.valueOf(OpeningAnimInterceptor$State.class, str);
    }

    public static OpeningAnimInterceptor$State[] values() {
        return (OpeningAnimInterceptor$State[]) a.clone();
    }
}
