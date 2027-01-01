package com.newleaf.app.android.victor.interackPlayer.bean;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.jl5;
import defpackage.qc4;
import defpackage.xz8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010k\u001a\u0004\u0018\u00010XJ\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\u001d\u0010n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010o\u001a\u00020d2\b\u0010p\u001a\u0004\u0018\u00010qHÖ\u0083\u0004J\n\u0010r\u001a\u000200HÖ\u0081\u0004J\n\u0010s\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001e\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00106\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010;\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\u001c\u0010>\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\b\"\u0004\b@\u0010\nR\"\u0010A\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R\u001a\u0010F\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00108\"\u0004\bH\u0010:R\u001e\u0010I\u001a\u0002008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u00108\"\u0004\bJ\u0010:R\u001a\u0010K\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u00108\"\u0004\bL\u0010:R\"\u0010M\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0016\"\u0004\bP\u0010\u0018R\u001c\u0010Q\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR \u0010W\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001a\u0010]\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u00108\"\u0004\b_\u0010:R\u001a\u0010`\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u00108\"\u0004\bb\u0010:R\u001a\u0010c\u001a\u00020dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010e\"\u0004\bf\u0010gR\u001a\u0010h\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u00108\"\u0004\bj\u0010:¨\u0006t"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractClipEntity;", "Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "clip_id", "", "sum_clip_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getClip_id", "()Ljava/lang/String;", "setClip_id", "(Ljava/lang/String;)V", "getSum_clip_id", "setSum_clip_id", "clip_name", "getClip_name", "setClip_name", "video_id", "getVideo_id", "setVideo_id", "jump", "", "getJump", "()Ljava/util/List;", "setJump", "(Ljava/util/List;)V", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "bgm", "Lcom/newleaf/app/android/victor/interackPlayer/bean/BgmEntity;", "getBgm", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/BgmEntity;", "setBgm", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/BgmEntity;)V", "vib", "Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;", "getVib", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;", "setVib", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/VibEntity;)V", "effectInfo", "Lcom/newleaf/app/android/victor/interackPlayer/bean/EffectInfo;", "getEffectInfo", "setEffectInfo", "option_tip_frame", "", "getOption_tip_frame", "()Ljava/lang/Integer;", "setOption_tip_frame", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "option_open_frame", "getOption_open_frame", "()I", "setOption_open_frame", "(I)V", "option_open_duration", "getOption_open_duration", "setOption_open_duration", "option_open_question", "getOption_open_question", "setOption_open_question", "options", "", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractOptionInfo;", "getOptions", "setOptions", "limit_free_status", "getLimit_free_status", "setLimit_free_status", "isLastClip", "setLastClip", "is_option_next", "set_option_next", "popup", "Lcom/newleaf/app/android/victor/interackPlayer/bean/PopupData;", "getPopup", "setPopup", "pre_condition", "Lcom/newleaf/app/android/victor/interackPlayer/bean/PreCondition;", "getPre_condition", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/PreCondition;", "setPre_condition", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/PreCondition;)V", "decodePlayInfo", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "getDecodePlayInfo", "()Lcom/newleaf/app/android/victor/bean/PlayInfo;", "setDecodePlayInfo", "(Lcom/newleaf/app/android/victor/bean/PlayInfo;)V", "clip_num", "getClip_num", "setClip_num", "source_clip_num", "getSource_clip_num", "setSource_clip_num", "isComplete", "", "()Z", "setComplete", "(Z)V", "wait_time", "getWait_time", "setWait_time", "getClipPlayInfo", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractClipEntity extends BaseEpisodeEntity {

    @Nullable
    private BgmEntity bgm;

    @NotNull
    private String clip_id;

    @NotNull
    private String clip_name;
    private int clip_num;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private PlayInfo decodePlayInfo;
    private long duration;

    @NotNull
    private List<EffectInfo> effectInfo;
    private boolean isComplete;

    @SerializedName("is_last_clip")
    private int isLastClip;
    private int is_option_next;

    @Nullable
    private List<String> jump;
    private int limit_free_status;
    private int option_open_duration;
    private int option_open_frame;

    @Nullable
    private String option_open_question;

    @Nullable
    private Integer option_tip_frame;

    @Nullable
    private List<InteractOptionInfo> options;

    @Nullable
    private List<PopupData> popup;

    @Nullable
    private PreCondition pre_condition;
    private int source_clip_num;

    @NotNull
    private String sum_clip_id;

    @Nullable
    private VibEntity vib;

    @Nullable
    private String video_id;
    private int wait_time;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/interackPlayer/bean/InteractClipEntity$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractClipEntity(@NotNull String str, @NotNull String str2) {
        super(null, null, null, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, false, 0, 0L, null, false, 0, 0.0f, 0, null, false, 0, 0, null, null, null, -1, 3, null);
        str.getClass();
        str2.getClass();
        this.clip_id = str;
        this.sum_clip_id = str2;
        this.clip_name = "";
        this.video_id = "";
        this.jump = new ArrayList();
        this.effectInfo = new ArrayList();
        this.option_tip_frame = 0;
        this.option_open_question = "";
        this.options = new ArrayList();
        this.popup = new ArrayList();
        setBook_type(2);
    }

    public static /* synthetic */ InteractClipEntity copy$default(InteractClipEntity interactClipEntity, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = interactClipEntity.clip_id;
        }
        if ((i2 & 2) != 0) {
            str2 = interactClipEntity.sum_clip_id;
        }
        return interactClipEntity.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClip_id() {
        return this.clip_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSum_clip_id() {
        return this.sum_clip_id;
    }

    @NotNull
    public final InteractClipEntity copy(@NotNull String clip_id, @NotNull String sum_clip_id) {
        clip_id.getClass();
        sum_clip_id.getClass();
        return new InteractClipEntity(clip_id, sum_clip_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractClipEntity)) {
            return false;
        }
        InteractClipEntity interactClipEntity = (InteractClipEntity) other;
        return Intrinsics.b(this.clip_id, interactClipEntity.clip_id) && Intrinsics.b(this.sum_clip_id, interactClipEntity.sum_clip_id);
    }

    @Nullable
    public final BgmEntity getBgm() {
        return this.bgm;
    }

    @Nullable
    public final PlayInfo getClipPlayInfo() {
        PlayInfo playInfo = this.decodePlayInfo;
        if (playInfo != null) {
            return playInfo;
        }
        String play_info = getPlay_info();
        if (play_info != null && play_info.length() != 0) {
            try {
                List list = (List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, getPlay_info()), new a().getType());
                PlayInfo playInfo2 = list != null ? (PlayInfo) CollectionsKt.R(0, list) : null;
                this.decodePlayInfo = playInfo2;
                return playInfo2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @NotNull
    public final String getClip_id() {
        return this.clip_id;
    }

    @NotNull
    public final String getClip_name() {
        return this.clip_name;
    }

    public final int getClip_num() {
        return this.clip_num;
    }

    @Nullable
    public final PlayInfo getDecodePlayInfo() {
        return this.decodePlayInfo;
    }

    public final long getDuration() {
        return this.duration;
    }

    @NotNull
    public final List<EffectInfo> getEffectInfo() {
        return this.effectInfo;
    }

    @Nullable
    public final List<String> getJump() {
        return this.jump;
    }

    public final int getLimit_free_status() {
        return this.limit_free_status;
    }

    public final int getOption_open_duration() {
        return this.option_open_duration;
    }

    public final int getOption_open_frame() {
        return this.option_open_frame;
    }

    @Nullable
    public final String getOption_open_question() {
        return this.option_open_question;
    }

    @Nullable
    public final Integer getOption_tip_frame() {
        return this.option_tip_frame;
    }

    @Nullable
    public final List<InteractOptionInfo> getOptions() {
        return this.options;
    }

    @Nullable
    public final List<PopupData> getPopup() {
        return this.popup;
    }

    @Nullable
    public final PreCondition getPre_condition() {
        return this.pre_condition;
    }

    public final int getSource_clip_num() {
        return this.source_clip_num;
    }

    @NotNull
    public final String getSum_clip_id() {
        return this.sum_clip_id;
    }

    @Nullable
    public final VibEntity getVib() {
        return this.vib;
    }

    @Nullable
    public final String getVideo_id() {
        return this.video_id;
    }

    public final int getWait_time() {
        return this.wait_time;
    }

    public int hashCode() {
        return this.sum_clip_id.hashCode() + (this.clip_id.hashCode() * 31);
    }

    /* JADX INFO: renamed from: isComplete, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    /* JADX INFO: renamed from: isLastClip, reason: from getter */
    public final int getIsLastClip() {
        return this.isLastClip;
    }

    /* JADX INFO: renamed from: is_option_next, reason: from getter */
    public final int getIs_option_next() {
        return this.is_option_next;
    }

    public final void setBgm(@Nullable BgmEntity bgmEntity) {
        this.bgm = bgmEntity;
    }

    public final void setClip_id(@NotNull String str) {
        str.getClass();
        this.clip_id = str;
    }

    public final void setClip_name(@NotNull String str) {
        str.getClass();
        this.clip_name = str;
    }

    public final void setClip_num(int i2) {
        this.clip_num = i2;
    }

    public final void setComplete(boolean z) {
        this.isComplete = z;
    }

    public final void setDecodePlayInfo(@Nullable PlayInfo playInfo) {
        this.decodePlayInfo = playInfo;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEffectInfo(@NotNull List<EffectInfo> list) {
        list.getClass();
        this.effectInfo = list;
    }

    public final void setJump(@Nullable List<String> list) {
        this.jump = list;
    }

    public final void setLastClip(int i2) {
        this.isLastClip = i2;
    }

    public final void setLimit_free_status(int i2) {
        this.limit_free_status = i2;
    }

    public final void setOption_open_duration(int i2) {
        this.option_open_duration = i2;
    }

    public final void setOption_open_frame(int i2) {
        this.option_open_frame = i2;
    }

    public final void setOption_open_question(@Nullable String str) {
        this.option_open_question = str;
    }

    public final void setOption_tip_frame(@Nullable Integer num) {
        this.option_tip_frame = num;
    }

    public final void setOptions(@Nullable List<InteractOptionInfo> list) {
        this.options = list;
    }

    public final void setPopup(@Nullable List<PopupData> list) {
        this.popup = list;
    }

    public final void setPre_condition(@Nullable PreCondition preCondition) {
        this.pre_condition = preCondition;
    }

    public final void setSource_clip_num(int i2) {
        this.source_clip_num = i2;
    }

    public final void setSum_clip_id(@NotNull String str) {
        str.getClass();
        this.sum_clip_id = str;
    }

    public final void setVib(@Nullable VibEntity vibEntity) {
        this.vib = vibEntity;
    }

    public final void setVideo_id(@Nullable String str) {
        this.video_id = str;
    }

    public final void setWait_time(int i2) {
        this.wait_time = i2;
    }

    public final void set_option_next(int i2) {
        this.is_option_next = i2;
    }

    @NotNull
    public String toString() {
        return jl5.i("InteractClipEntity(clip_id=", this.clip_id, ", sum_clip_id=", this.sum_clip_id, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InteractClipEntity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ InteractClipEntity(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2);
    }
}
