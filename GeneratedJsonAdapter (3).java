package io.adjoe.sdk.studio;

import defpackage.j2b;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import io.adjoe.joshi.Types;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.adjoe.sdk.studio.PlaytimeCampaign_EventConfigJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaign_EventConfigJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/joshi/Joshi;)V", "", "toString", "()Ljava/lang/String;", "Lio/adjoe/joshi/JsonReader;", "reader", "fromJson", "(Lio/adjoe/joshi/JsonReader;)Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;", "Lio/adjoe/joshi/JsonWriter;", "writer", "value", "", "toJson", "(Lio/adjoe/joshi/JsonWriter;Lio/adjoe/sdk/studio/PlaytimeCampaign$EventConfig;)V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<PlaytimeCampaign.EventConfig> {
    public final JsonReader.Options a;
    public final JsonAdapter b;
    public final JsonAdapter c;
    public final JsonAdapter d;
    public final JsonAdapter e;

    public GeneratedJsonAdapter(@NotNull Joshi joshi) {
        joshi.getClass();
        this.a = JsonReader.Options.INSTANCE.of("sequentialActions", "bonusActions", "timeBasedActions", "cpaActions", "totalCoinsCollected", "totalCoinsPossible", "secondsToNextLevel", "totalOriginalCoinsPossible", "cashbackReward", "multipliersActions", "totalSequentialCoins", "totalOriginalSequentialCoins", "totalBonusCoins", "totalOriginalBonusCoins");
        this.b = joshi.adapter(Types.newParameterizedType(List.class, PlaytimeCampaign.PlaytimeRewardAction.class), "sequentialActions");
        this.c = joshi.adapter(Integer.class, "totalCoinsCollected");
        this.d = joshi.adapter(PlaytimeCampaign.PlaytimeCashbackConfig.class, "cashbackReward");
        this.e = joshi.adapter(Types.newParameterizedType(List.class, PlaytimeCampaign.PlaytimeRewardActionMultiplier.class), "multipliersActions");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.adjoe.joshi.JsonAdapter
    @NotNull
    public final PlaytimeCampaign.EventConfig fromJson(@NotNull JsonReader reader) throws IOException {
        reader.getClass();
        reader.beginObject();
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
        PlaytimeCampaign.PlaytimeCashbackConfig playtimeCashbackConfig = null;
        List list5 = null;
        Integer num5 = null;
        Integer num6 = null;
        Integer num7 = null;
        Integer num8 = null;
        while (true) {
            List list6 = list;
            List list7 = list2;
            List list8 = list3;
            if (!reader.hasNext()) {
                List list9 = list4;
                reader.endObject();
                if (list6 == null) {
                    throw Util.missingProperty("sequentialActions", "sequentialActions", reader);
                }
                if (list7 == null) {
                    throw Util.missingProperty("bonusActions", "bonusActions", reader);
                }
                if (list8 == null) {
                    throw Util.missingProperty("timeBasedActions", "timeBasedActions", reader);
                }
                if (list9 == null) {
                    throw Util.missingProperty("cpaActions", "cpaActions", reader);
                }
                if (list5 != null) {
                    return new PlaytimeCampaign.EventConfig(list6, list7, list8, list9, num, num2, num3, num4, playtimeCashbackConfig, list5, num5, num6, num7, num8);
                }
                throw Util.missingProperty("multipliersActions", "multipliersActions", reader);
            }
            List list10 = list4;
            switch (reader.selectName(this.a)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 0:
                    list = (List) this.b.fromJson(reader);
                    if (list == null) {
                        throw Util.unexpectedNull("sequentialActions", "sequentialActions", reader);
                    }
                    list4 = list10;
                    list2 = list7;
                    list3 = list8;
                    break;
                    break;
                case 1:
                    list2 = (List) this.b.fromJson(reader);
                    if (list2 == null) {
                        throw Util.unexpectedNull("bonusActions", "bonusActions", reader);
                    }
                    list4 = list10;
                    list = list6;
                    list3 = list8;
                    break;
                    break;
                case 2:
                    list3 = (List) this.b.fromJson(reader);
                    if (list3 == null) {
                        throw Util.unexpectedNull("timeBasedActions", "timeBasedActions", reader);
                    }
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    break;
                    break;
                case 3:
                    list4 = (List) this.b.fromJson(reader);
                    if (list4 == null) {
                        throw Util.unexpectedNull("cpaActions", "cpaActions", reader);
                    }
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 4:
                    num = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 5:
                    num2 = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 6:
                    num3 = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 7:
                    num4 = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 8:
                    playtimeCashbackConfig = (PlaytimeCampaign.PlaytimeCashbackConfig) this.d.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 9:
                    list5 = (List) this.e.fromJson(reader);
                    if (list5 == null) {
                        throw Util.unexpectedNull("multipliersActions", "multipliersActions", reader);
                    }
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 10:
                    num5 = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 11:
                    num6 = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 12:
                    num7 = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                case 13:
                    num8 = (Integer) this.c.fromJson(reader);
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
                default:
                    list4 = list10;
                    list = list6;
                    list2 = list7;
                    list3 = list8;
                    break;
            }
        }
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable PlaytimeCampaign.EventConfig value) throws IOException {
        writer.getClass();
        if (value == null) {
            j2b.o("value was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.beginObject();
        writer.name("sequentialActions");
        this.b.toJson(writer, value.sequentialActions);
        writer.name("bonusActions");
        this.b.toJson(writer, value.bonusActions);
        writer.name("timeBasedActions");
        this.b.toJson(writer, value.timeBasedActions);
        writer.name("cpaActions");
        this.b.toJson(writer, value.cpaActions);
        writer.name("totalCoinsCollected");
        this.c.toJson(writer, value.totalCoinsCollected);
        writer.name("totalCoinsPossible");
        this.c.toJson(writer, value.totalCoinsPossible);
        writer.name("secondsToNextLevel");
        this.c.toJson(writer, value.secondsToNextLevel);
        writer.name("totalOriginalCoinsPossible");
        this.c.toJson(writer, value.totalOriginalCoinsPossible);
        writer.name("cashbackReward");
        this.d.toJson(writer, value.cashbackReward);
        writer.name("multipliersActions");
        this.e.toJson(writer, value.multipliersActions);
        writer.name("totalSequentialCoins");
        this.c.toJson(writer, value.totalSequentialCoins);
        writer.name("totalOriginalSequentialCoins");
        this.c.toJson(writer, value.totalOriginalSequentialCoins);
        writer.name("totalBonusCoins");
        this.c.toJson(writer, value.totalBonusCoins);
        writer.name("totalOriginalBonusCoins");
        this.c.toJson(writer, value.totalOriginalBonusCoins);
        writer.endObject();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder(50);
        sb.append("GeneratedJsonAdapter(PlaytimeCampaign.EventConfig)");
        return sb.toString();
    }
}
