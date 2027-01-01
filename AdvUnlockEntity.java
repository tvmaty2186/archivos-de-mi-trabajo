package com.newleaf.app.android.victor.player.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.ad.backup.AdBackupBean;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\nHÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010O\u001a\u00020\u0010HÆ\u0003J\u0011\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010@J\u0010\u0010U\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010CJÎ\u0001\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010WJ\u0014\u0010X\u001a\u00020\u00102\b\u0010Y\u001a\u0004\u0018\u00010ZHÖ\u0083\u0004J\n\u0010[\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\\\u001a\u00020\nHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010*\"\u0004\b4\u0010,R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b=\u0010*R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b>\u0010*R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010A\u001a\u0004\b?\u0010@R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010D\u001a\u0004\bB\u0010C¨\u0006]"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "adv_chapters", "", "adv_limit_times", "adv_used_times", "count_down", "requestLocalTime", "", "advId", "", "adType", "require_watch", "btn_title", "btn_subtitle", "adv_unlimited", "", "adPriority", "", "contentAdInfo", "Lcom/newleaf/app/android/victor/ad/backup/AdBackupBean;", "strategy_id", "source", "unlock_chapters", "insert_screen_adv", "<init>", "(IIIIJLjava/lang/String;IILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/newleaf/app/android/victor/ad/backup/AdBackupBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getAdv_chapters", "()I", "setAdv_chapters", "(I)V", "getAdv_limit_times", "setAdv_limit_times", "getAdv_used_times", "setAdv_used_times", "getCount_down", "setCount_down", "getRequestLocalTime", "()J", "setRequestLocalTime", "(J)V", "getAdvId", "()Ljava/lang/String;", "setAdvId", "(Ljava/lang/String;)V", "getAdType", "setAdType", "getRequire_watch", "setRequire_watch", "getBtn_title", "setBtn_title", "getBtn_subtitle", "setBtn_subtitle", "getAdv_unlimited", "()Z", "setAdv_unlimited", "(Z)V", "getAdPriority", "()Ljava/util/List;", "getContentAdInfo", "()Lcom/newleaf/app/android/victor/ad/backup/AdBackupBean;", "getStrategy_id", "getSource", "getUnlock_chapters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInsert_screen_adv", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(IIIIJLjava/lang/String;IILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/newleaf/app/android/victor/ad/backup/AdBackupBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/newleaf/app/android/victor/player/bean/AdvUnlockEntity;", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdvUnlockEntity extends BaseBean {

    @Nullable
    private final List<Integer> adPriority;
    private int adType;

    @NotNull
    private String advId;
    private int adv_chapters;
    private int adv_limit_times;
    private boolean adv_unlimited;
    private int adv_used_times;

    @Nullable
    private String btn_subtitle;

    @Nullable
    private String btn_title;

    @Nullable
    private final AdBackupBean contentAdInfo;
    private int count_down;

    @Nullable
    private final Boolean insert_screen_adv;
    private long requestLocalTime;
    private int require_watch;

    @Nullable
    private final String source;

    @Nullable
    private final String strategy_id;

    @Nullable
    private final Integer unlock_chapters;

    public /* synthetic */ AdvUnlockEntity(int i2, int i3, int i4, int i5, long j, String str, int i6, int i7, String str2, String str3, boolean z, List list, AdBackupBean adBackupBean, String str4, String str5, Integer num, Boolean bool, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? -1 : i2, i3, i4, i5, j, str, i6, i7, str2, str3, z, (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : list, (i8 & 4096) != 0 ? null : adBackupBean, (i8 & 8192) != 0 ? null : str4, (i8 & 16384) != 0 ? null : str5, (32768 & i8) != 0 ? null : num, (i8 & 65536) != 0 ? null : bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvUnlockEntity copy$default(AdvUnlockEntity advUnlockEntity, int i2, int i3, int i4, int i5, long j, String str, int i6, int i7, String str2, String str3, boolean z, List list, AdBackupBean adBackupBean, String str4, String str5, Integer num, Boolean bool, int i8, Object obj) {
        Boolean bool2;
        Integer num2;
        int i9 = (i8 & 1) != 0 ? advUnlockEntity.adv_chapters : i2;
        int i10 = (i8 & 2) != 0 ? advUnlockEntity.adv_limit_times : i3;
        int i11 = (i8 & 4) != 0 ? advUnlockEntity.adv_used_times : i4;
        int i12 = (i8 & 8) != 0 ? advUnlockEntity.count_down : i5;
        long j2 = (i8 & 16) != 0 ? advUnlockEntity.requestLocalTime : j;
        String str6 = (i8 & 32) != 0 ? advUnlockEntity.advId : str;
        int i13 = (i8 & 64) != 0 ? advUnlockEntity.adType : i6;
        int i14 = (i8 & 128) != 0 ? advUnlockEntity.require_watch : i7;
        String str7 = (i8 & 256) != 0 ? advUnlockEntity.btn_title : str2;
        String str8 = (i8 & 512) != 0 ? advUnlockEntity.btn_subtitle : str3;
        boolean z2 = (i8 & 1024) != 0 ? advUnlockEntity.adv_unlimited : z;
        List list2 = (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? advUnlockEntity.adPriority : list;
        AdBackupBean adBackupBean2 = (i8 & 4096) != 0 ? advUnlockEntity.contentAdInfo : adBackupBean;
        int i15 = i9;
        String str9 = (i8 & 8192) != 0 ? advUnlockEntity.strategy_id : str4;
        String str10 = (i8 & 16384) != 0 ? advUnlockEntity.source : str5;
        Integer num3 = (i8 & 32768) != 0 ? advUnlockEntity.unlock_chapters : num;
        if ((i8 & 65536) != 0) {
            num2 = num3;
            bool2 = advUnlockEntity.insert_screen_adv;
        } else {
            bool2 = bool;
            num2 = num3;
        }
        return advUnlockEntity.copy(i15, i10, i11, i12, j2, str6, i13, i14, str7, str8, z2, list2, adBackupBean2, str9, str10, num2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdv_chapters() {
        return this.adv_chapters;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBtn_subtitle() {
        return this.btn_subtitle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getAdv_unlimited() {
        return this.adv_unlimited;
    }

    @Nullable
    public final List<Integer> component12() {
        return this.adPriority;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final AdBackupBean getContentAdInfo() {
        return this.contentAdInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getStrategy_id() {
        return this.strategy_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getUnlock_chapters() {
        return this.unlock_chapters;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getInsert_screen_adv() {
        return this.insert_screen_adv;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAdv_limit_times() {
        return this.adv_limit_times;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAdv_used_times() {
        return this.adv_used_times;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCount_down() {
        return this.count_down;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRequestLocalTime() {
        return this.requestLocalTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAdvId() {
        return this.advId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAdType() {
        return this.adType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getRequire_watch() {
        return this.require_watch;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBtn_title() {
        return this.btn_title;
    }

    @NotNull
    public final AdvUnlockEntity copy(int adv_chapters, int adv_limit_times, int adv_used_times, int count_down, long requestLocalTime, @NotNull String advId, int adType, int require_watch, @Nullable String btn_title, @Nullable String btn_subtitle, boolean adv_unlimited, @Nullable List<Integer> adPriority, @Nullable AdBackupBean contentAdInfo, @Nullable String strategy_id, @Nullable String source, @Nullable Integer unlock_chapters, @Nullable Boolean insert_screen_adv) {
        advId.getClass();
        return new AdvUnlockEntity(adv_chapters, adv_limit_times, adv_used_times, count_down, requestLocalTime, advId, adType, require_watch, btn_title, btn_subtitle, adv_unlimited, adPriority, contentAdInfo, strategy_id, source, unlock_chapters, insert_screen_adv);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvUnlockEntity)) {
            return false;
        }
        AdvUnlockEntity advUnlockEntity = (AdvUnlockEntity) other;
        return this.adv_chapters == advUnlockEntity.adv_chapters && this.adv_limit_times == advUnlockEntity.adv_limit_times && this.adv_used_times == advUnlockEntity.adv_used_times && this.count_down == advUnlockEntity.count_down && this.requestLocalTime == advUnlockEntity.requestLocalTime && Intrinsics.b(this.advId, advUnlockEntity.advId) && this.adType == advUnlockEntity.adType && this.require_watch == advUnlockEntity.require_watch && Intrinsics.b(this.btn_title, advUnlockEntity.btn_title) && Intrinsics.b(this.btn_subtitle, advUnlockEntity.btn_subtitle) && this.adv_unlimited == advUnlockEntity.adv_unlimited && Intrinsics.b(this.adPriority, advUnlockEntity.adPriority) && Intrinsics.b(this.contentAdInfo, advUnlockEntity.contentAdInfo) && Intrinsics.b(this.strategy_id, advUnlockEntity.strategy_id) && Intrinsics.b(this.source, advUnlockEntity.source) && Intrinsics.b(this.unlock_chapters, advUnlockEntity.unlock_chapters) && Intrinsics.b(this.insert_screen_adv, advUnlockEntity.insert_screen_adv);
    }

    @Nullable
    public final List<Integer> getAdPriority() {
        return this.adPriority;
    }

    public final int getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getAdvId() {
        return this.advId;
    }

    public final int getAdv_chapters() {
        return this.adv_chapters;
    }

    public final int getAdv_limit_times() {
        return this.adv_limit_times;
    }

    public final boolean getAdv_unlimited() {
        return this.adv_unlimited;
    }

    public final int getAdv_used_times() {
        return this.adv_used_times;
    }

    @Nullable
    public final String getBtn_subtitle() {
        return this.btn_subtitle;
    }

    @Nullable
    public final String getBtn_title() {
        return this.btn_title;
    }

    @Nullable
    public final AdBackupBean getContentAdInfo() {
        return this.contentAdInfo;
    }

    public final int getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final Boolean getInsert_screen_adv() {
        return this.insert_screen_adv;
    }

    public final long getRequestLocalTime() {
        return this.requestLocalTime;
    }

    public final int getRequire_watch() {
        return this.require_watch;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    @Nullable
    public final String getStrategy_id() {
        return this.strategy_id;
    }

    @Nullable
    public final Integer getUnlock_chapters() {
        return this.unlock_chapters;
    }

    public int hashCode() {
        int iD = ij6.d(this.require_watch, ij6.d(this.adType, y02.d(y02.c(ij6.d(this.count_down, ij6.d(this.adv_used_times, ij6.d(this.adv_limit_times, Integer.hashCode(this.adv_chapters) * 31, 31), 31), 31), 31, this.requestLocalTime), 31, this.advId), 31), 31);
        String str = this.btn_title;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.btn_subtitle;
        int iA = qub.a((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.adv_unlimited);
        List<Integer> list = this.adPriority;
        int iHashCode2 = (iA + (list == null ? 0 : list.hashCode())) * 31;
        AdBackupBean adBackupBean = this.contentAdInfo;
        int iHashCode3 = (iHashCode2 + (adBackupBean == null ? 0 : adBackupBean.hashCode())) * 31;
        String str3 = this.strategy_id;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.source;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.unlock_chapters;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.insert_screen_adv;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setAdType(int i2) {
        this.adType = i2;
    }

    public final void setAdvId(@NotNull String str) {
        str.getClass();
        this.advId = str;
    }

    public final void setAdv_chapters(int i2) {
        this.adv_chapters = i2;
    }

    public final void setAdv_limit_times(int i2) {
        this.adv_limit_times = i2;
    }

    public final void setAdv_unlimited(boolean z) {
        this.adv_unlimited = z;
    }

    public final void setAdv_used_times(int i2) {
        this.adv_used_times = i2;
    }

    public final void setBtn_subtitle(@Nullable String str) {
        this.btn_subtitle = str;
    }

    public final void setBtn_title(@Nullable String str) {
        this.btn_title = str;
    }

    public final void setCount_down(int i2) {
        this.count_down = i2;
    }

    public final void setRequestLocalTime(long j) {
        this.requestLocalTime = j;
    }

    public final void setRequire_watch(int i2) {
        this.require_watch = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.adv_chapters;
        int i3 = this.adv_limit_times;
        int i4 = this.adv_used_times;
        int i5 = this.count_down;
        long j = this.requestLocalTime;
        String str = this.advId;
        int i6 = this.adType;
        int i7 = this.require_watch;
        String str2 = this.btn_title;
        String str3 = this.btn_subtitle;
        boolean z = this.adv_unlimited;
        List<Integer> list = this.adPriority;
        AdBackupBean adBackupBean = this.contentAdInfo;
        String str4 = this.strategy_id;
        String str5 = this.source;
        Integer num = this.unlock_chapters;
        Boolean bool = this.insert_screen_adv;
        StringBuilder sbM = jl5.m(i2, i3, "AdvUnlockEntity(adv_chapters=", ", adv_limit_times=", ", adv_used_times=");
        dv9.r(i4, i5, ", count_down=", ", requestLocalTime=", sbM);
        qub.w(sbM, j, ", advId=", str);
        v10.p(i6, i7, ", adType=", ", require_watch=", sbM);
        dv9.x(sbM, ", btn_title=", str2, ", btn_subtitle=", str3);
        sbM.append(", adv_unlimited=");
        sbM.append(z);
        sbM.append(", adPriority=");
        sbM.append(list);
        sbM.append(", contentAdInfo=");
        sbM.append(adBackupBean);
        sbM.append(", strategy_id=");
        sbM.append(str4);
        sbM.append(", source=");
        sbM.append(str5);
        sbM.append(", unlock_chapters=");
        sbM.append(num);
        sbM.append(", insert_screen_adv=");
        sbM.append(bool);
        sbM.append(")");
        return sbM.toString();
    }

    public AdvUnlockEntity(int i2, int i3, int i4, int i5, long j, @NotNull String str, int i6, int i7, @Nullable String str2, @Nullable String str3, boolean z, @Nullable List<Integer> list, @Nullable AdBackupBean adBackupBean, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool) {
        str.getClass();
        this.adv_chapters = i2;
        this.adv_limit_times = i3;
        this.adv_used_times = i4;
        this.count_down = i5;
        this.requestLocalTime = j;
        this.advId = str;
        this.adType = i6;
        this.require_watch = i7;
        this.btn_title = str2;
        this.btn_subtitle = str3;
        this.adv_unlimited = z;
        this.adPriority = list;
        this.contentAdInfo = adBackupBean;
        this.strategy_id = str4;
        this.source = str5;
        this.unlock_chapters = num;
        this.insert_screen_adv = bool;
    }
}
