package com.newleaf.app.android.victor.interackPlayer.bean;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\bV\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0006\u0010]\u001a\u00020\u0000J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\tHÆ\u0003J\t\u0010d\u001a\u00020\tHÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\tHÆ\u0003J\u000f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\tHÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000f\u0010t\u001a\b\u0012\u0004\u0012\u00020 0\u001fHÆ\u0003J\u000f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001fHÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020$HÆ\u0003J£\u0002\u0010x\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f2\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020$HÆ\u0001J\u0014\u0010y\u001a\u00020\t2\b\u0010z\u001a\u0004\u0018\u00010{HÖ\u0083\u0004J\n\u0010|\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010}\u001a\u00020 HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010(\"\u0004\b/\u0010*R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010(\"\u0004\b0\u0010*R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u00101\"\u0004\b2\u00103R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u00101\"\u0004\b4\u00103R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u00101\"\u0004\b7\u00103R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010(\"\u0004\b:\u0010*R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010(\"\u0004\b;\u0010*R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010(\"\u0004\b=\u0010*R\u001a\u0010\u0013\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00101\"\u0004\b?\u00103R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010(\"\u0004\bA\u0010*R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010(\"\u0004\bC\u0010*R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010(\"\u0004\bE\u0010*R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010(\"\u0004\bG\u0010*R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010(\"\u0004\bI\u0010*R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010(\"\u0004\bO\u0010*R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u00109\"\u0004\bU\u0010VR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u00109\"\u0004\bX\u0010VR\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010(R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006~"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;", "Lcom/newleaf/app/android/victor/player/bean/BaseEpisodeEntity;", "coins", "", "bonus", "cost_coins", "is_auto", "is_unlock_by_self", "isRealServiceData", "", "isFirstLoad", NotificationCompat.CATEGORY_STATUS, "isComplete", "clipEntitys", "", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractClipEntity;", "is_adv_unlock", "isVipFreeAdvUnlock", "watch_coupon_status", "watch_coupon_hasShowed", "account_bind_unlock", "unlock_cost", "original_unlock_cost", "discountOff", "vip_status", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "ads_free_left_times", "progress", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;", "selected_options", "", "", "preLoad", "is_preview", "totalDuration", "", "<init>", "(IIIIIZZIZLjava/util/List;IIIZIIIIILcom/newleaf/app/android/victor/bean/Account;ILcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;Ljava/util/List;Ljava/util/List;IJ)V", "getCoins", "()I", "setCoins", "(I)V", "getBonus", "setBonus", "getCost_coins", "setCost_coins", "set_auto", "set_unlock_by_self", "()Z", "setRealServiceData", "(Z)V", "setFirstLoad", "getStatus", "setStatus", "setComplete", "getClipEntitys", "()Ljava/util/List;", "set_adv_unlock", "setVipFreeAdvUnlock", "getWatch_coupon_status", "setWatch_coupon_status", "getWatch_coupon_hasShowed", "setWatch_coupon_hasShowed", "getAccount_bind_unlock", "setAccount_bind_unlock", "getUnlock_cost", "setUnlock_cost", "getOriginal_unlock_cost", "setOriginal_unlock_cost", "getDiscountOff", "setDiscountOff", "getVip_status", "setVip_status", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getAds_free_left_times", "setAds_free_left_times", "getProgress", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;", "setProgress", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;)V", "getSelected_options", "setSelected_options", "(Ljava/util/List;)V", "getPreLoad", "setPreLoad", "getTotalDuration", "()J", "setTotalDuration", "(J)V", "copyEntity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractEntity extends BaseEpisodeEntity {

    @Nullable
    private Account account;
    private int account_bind_unlock;
    private int ads_free_left_times;
    private int bonus;

    @SerializedName("json_string")
    @NotNull
    private final List<InteractClipEntity> clipEntitys;
    private int coins;
    private int cost_coins;
    private int discountOff;
    private boolean isComplete;
    private boolean isFirstLoad;
    private boolean isRealServiceData;
    private int isVipFreeAdvUnlock;
    private int is_adv_unlock;
    private int is_auto;
    private final int is_preview;
    private int is_unlock_by_self;
    private int original_unlock_cost;

    @NotNull
    private List<InteractClipEntity> preLoad;

    @Nullable
    private InteractChapterProgress progress;

    @NotNull
    private List<String> selected_options;
    private int status;

    @SerializedName("total_duration")
    private long totalDuration;
    private int unlock_cost;
    private int vip_status;
    private boolean watch_coupon_hasShowed;
    private int watch_coupon_status;

    public InteractEntity(int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7, boolean z3, List list, int i8, int i9, int i10, boolean z4, int i11, int i12, int i13, int i14, int i15, Account account, int i16, InteractChapterProgress interactChapterProgress, List list2, List list3, int i17, long j, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this((i18 & 1) != 0 ? 0 : i2, (i18 & 2) != 0 ? 0 : i3, (i18 & 4) != 0 ? 0 : i4, (i18 & 8) != 0 ? 0 : i5, (i18 & 16) != 0 ? 0 : i6, (i18 & 32) != 0 ? false : z, (i18 & 64) != 0 ? false : z2, (i18 & 128) != 0 ? 1 : i7, (i18 & 256) != 0 ? false : z3, (i18 & 512) != 0 ? new ArrayList() : list, (i18 & 1024) != 0 ? 0 : i8, (i18 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i9, (i18 & 4096) != 0 ? 0 : i10, (i18 & 8192) != 0 ? false : z4, (i18 & 16384) != 0 ? 0 : i11, (i18 & 32768) != 0 ? 0 : i12, (i18 & 65536) != 0 ? 0 : i13, (i18 & 131072) != 0 ? 0 : i14, (i18 & 262144) != 0 ? 0 : i15, (i18 & 524288) != 0 ? null : account, (i18 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? 0 : i16, (i18 & 2097152) == 0 ? interactChapterProgress : null, (i18 & 4194304) != 0 ? EmptyList.INSTANCE : list2, (i18 & 8388608) != 0 ? new ArrayList() : list3, (i18 & 16777216) != 0 ? 0 : i17, (i18 & 33554432) != 0 ? 0L : j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InteractEntity copy$default(InteractEntity interactEntity, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7, boolean z3, List list, int i8, int i9, int i10, boolean z4, int i11, int i12, int i13, int i14, int i15, Account account, int i16, InteractChapterProgress interactChapterProgress, List list2, List list3, int i17, long j, int i18, Object obj) {
        long j2;
        int i19;
        int i20;
        int i21 = (i18 & 1) != 0 ? interactEntity.coins : i2;
        int i22 = (i18 & 2) != 0 ? interactEntity.bonus : i3;
        int i23 = (i18 & 4) != 0 ? interactEntity.cost_coins : i4;
        int i24 = (i18 & 8) != 0 ? interactEntity.is_auto : i5;
        int i25 = (i18 & 16) != 0 ? interactEntity.is_unlock_by_self : i6;
        boolean z5 = (i18 & 32) != 0 ? interactEntity.isRealServiceData : z;
        boolean z6 = (i18 & 64) != 0 ? interactEntity.isFirstLoad : z2;
        int i26 = (i18 & 128) != 0 ? interactEntity.status : i7;
        boolean z7 = (i18 & 256) != 0 ? interactEntity.isComplete : z3;
        List list4 = (i18 & 512) != 0 ? interactEntity.clipEntitys : list;
        int i27 = (i18 & 1024) != 0 ? interactEntity.is_adv_unlock : i8;
        int i28 = (i18 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? interactEntity.isVipFreeAdvUnlock : i9;
        int i29 = (i18 & 4096) != 0 ? interactEntity.watch_coupon_status : i10;
        boolean z8 = (i18 & 8192) != 0 ? interactEntity.watch_coupon_hasShowed : z4;
        int i30 = i21;
        int i31 = (i18 & 16384) != 0 ? interactEntity.account_bind_unlock : i11;
        int i32 = (i18 & 32768) != 0 ? interactEntity.unlock_cost : i12;
        int i33 = (i18 & 65536) != 0 ? interactEntity.original_unlock_cost : i13;
        int i34 = (i18 & 131072) != 0 ? interactEntity.discountOff : i14;
        int i35 = (i18 & 262144) != 0 ? interactEntity.vip_status : i15;
        Account account2 = (i18 & 524288) != 0 ? interactEntity.account : account;
        int i36 = (i18 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? interactEntity.ads_free_left_times : i16;
        InteractChapterProgress interactChapterProgress2 = (i18 & 2097152) != 0 ? interactEntity.progress : interactChapterProgress;
        List list5 = (i18 & 4194304) != 0 ? interactEntity.selected_options : list2;
        List list6 = (i18 & 8388608) != 0 ? interactEntity.preLoad : list3;
        int i37 = (i18 & 16777216) != 0 ? interactEntity.is_preview : i17;
        if ((i18 & 33554432) != 0) {
            i20 = i31;
            i19 = i37;
            j2 = interactEntity.totalDuration;
        } else {
            j2 = j;
            i19 = i37;
            i20 = i31;
        }
        return interactEntity.copy(i30, i22, i23, i24, i25, z5, z6, i26, z7, list4, i27, i28, i29, z8, i20, i32, i33, i34, i35, account2, i36, interactChapterProgress2, list5, list6, i19, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    @NotNull
    public final List<InteractClipEntity> component10() {
        return this.clipEntitys;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getIs_adv_unlock() {
        return this.is_adv_unlock;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getIsVipFreeAdvUnlock() {
        return this.isVipFreeAdvUnlock;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getWatch_coupon_status() {
        return this.watch_coupon_status;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getWatch_coupon_hasShowed() {
        return this.watch_coupon_hasShowed;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getAccount_bind_unlock() {
        return this.account_bind_unlock;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getUnlock_cost() {
        return this.unlock_cost;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getOriginal_unlock_cost() {
        return this.original_unlock_cost;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getDiscountOff() {
        return this.discountOff;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getVip_status() {
        return this.vip_status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getAds_free_left_times() {
        return this.ads_free_left_times;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final InteractChapterProgress getProgress() {
        return this.progress;
    }

    @NotNull
    public final List<String> component23() {
        return this.selected_options;
    }

    @NotNull
    public final List<InteractClipEntity> component24() {
        return this.preLoad;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getIs_preview() {
        return this.is_preview;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final long getTotalDuration() {
        return this.totalDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCost_coins() {
        return this.cost_coins;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIs_auto() {
        return this.is_auto;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIs_unlock_by_self() {
        return this.is_unlock_by_self;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsRealServiceData() {
        return this.isRealServiceData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsFirstLoad() {
        return this.isFirstLoad;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    @NotNull
    public final InteractEntity copy(int coins, int bonus, int cost_coins, int is_auto, int is_unlock_by_self, boolean isRealServiceData, boolean isFirstLoad, int status, boolean isComplete, @NotNull List<InteractClipEntity> clipEntitys, int is_adv_unlock, int isVipFreeAdvUnlock, int watch_coupon_status, boolean watch_coupon_hasShowed, int account_bind_unlock, int unlock_cost, int original_unlock_cost, int discountOff, int vip_status, @Nullable Account account, int ads_free_left_times, @Nullable InteractChapterProgress progress, @NotNull List<String> selected_options, @NotNull List<InteractClipEntity> preLoad, int is_preview, long totalDuration) {
        clipEntitys.getClass();
        selected_options.getClass();
        preLoad.getClass();
        return new InteractEntity(coins, bonus, cost_coins, is_auto, is_unlock_by_self, isRealServiceData, isFirstLoad, status, isComplete, clipEntitys, is_adv_unlock, isVipFreeAdvUnlock, watch_coupon_status, watch_coupon_hasShowed, account_bind_unlock, unlock_cost, original_unlock_cost, discountOff, vip_status, account, ads_free_left_times, progress, selected_options, preLoad, is_preview, totalDuration);
    }

    @NotNull
    public final InteractEntity copyEntity() {
        BaseEpisodeEntity baseEpisodeEntityCopyEntity = copyEntity(copy$default(this, 0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108863, null));
        baseEpisodeEntityCopyEntity.getClass();
        return (InteractEntity) baseEpisodeEntityCopyEntity;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractEntity)) {
            return false;
        }
        InteractEntity interactEntity = (InteractEntity) other;
        return this.coins == interactEntity.coins && this.bonus == interactEntity.bonus && this.cost_coins == interactEntity.cost_coins && this.is_auto == interactEntity.is_auto && this.is_unlock_by_self == interactEntity.is_unlock_by_self && this.isRealServiceData == interactEntity.isRealServiceData && this.isFirstLoad == interactEntity.isFirstLoad && this.status == interactEntity.status && this.isComplete == interactEntity.isComplete && Intrinsics.b(this.clipEntitys, interactEntity.clipEntitys) && this.is_adv_unlock == interactEntity.is_adv_unlock && this.isVipFreeAdvUnlock == interactEntity.isVipFreeAdvUnlock && this.watch_coupon_status == interactEntity.watch_coupon_status && this.watch_coupon_hasShowed == interactEntity.watch_coupon_hasShowed && this.account_bind_unlock == interactEntity.account_bind_unlock && this.unlock_cost == interactEntity.unlock_cost && this.original_unlock_cost == interactEntity.original_unlock_cost && this.discountOff == interactEntity.discountOff && this.vip_status == interactEntity.vip_status && Intrinsics.b(this.account, interactEntity.account) && this.ads_free_left_times == interactEntity.ads_free_left_times && Intrinsics.b(this.progress, interactEntity.progress) && Intrinsics.b(this.selected_options, interactEntity.selected_options) && Intrinsics.b(this.preLoad, interactEntity.preLoad) && this.is_preview == interactEntity.is_preview && this.totalDuration == interactEntity.totalDuration;
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getAccount_bind_unlock() {
        return this.account_bind_unlock;
    }

    public final int getAds_free_left_times() {
        return this.ads_free_left_times;
    }

    public final int getBonus() {
        return this.bonus;
    }

    @NotNull
    public final List<InteractClipEntity> getClipEntitys() {
        return this.clipEntitys;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getCost_coins() {
        return this.cost_coins;
    }

    public final int getDiscountOff() {
        return this.discountOff;
    }

    public final int getOriginal_unlock_cost() {
        return this.original_unlock_cost;
    }

    @NotNull
    public final List<InteractClipEntity> getPreLoad() {
        return this.preLoad;
    }

    @Nullable
    public final InteractChapterProgress getProgress() {
        return this.progress;
    }

    @NotNull
    public final List<String> getSelected_options() {
        return this.selected_options;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getTotalDuration() {
        return this.totalDuration;
    }

    public final int getUnlock_cost() {
        return this.unlock_cost;
    }

    public final int getVip_status() {
        return this.vip_status;
    }

    public final boolean getWatch_coupon_hasShowed() {
        return this.watch_coupon_hasShowed;
    }

    public final int getWatch_coupon_status() {
        return this.watch_coupon_status;
    }

    public int hashCode() {
        int iD = ij6.d(this.vip_status, ij6.d(this.discountOff, ij6.d(this.original_unlock_cost, ij6.d(this.unlock_cost, ij6.d(this.account_bind_unlock, qub.a(ij6.d(this.watch_coupon_status, ij6.d(this.isVipFreeAdvUnlock, ij6.d(this.is_adv_unlock, dv9.a(qub.a(ij6.d(this.status, qub.a(qub.a(ij6.d(this.is_unlock_by_self, ij6.d(this.is_auto, ij6.d(this.cost_coins, ij6.d(this.bonus, Integer.hashCode(this.coins) * 31, 31), 31), 31), 31), 31, this.isRealServiceData), 31, this.isFirstLoad), 31), 31, this.isComplete), 31, this.clipEntitys), 31), 31), 31), 31, this.watch_coupon_hasShowed), 31), 31), 31), 31), 31);
        Account account = this.account;
        int iD2 = ij6.d(this.ads_free_left_times, (iD + (account == null ? 0 : account.hashCode())) * 31, 31);
        InteractChapterProgress interactChapterProgress = this.progress;
        return Long.hashCode(this.totalDuration) + ij6.d(this.is_preview, dv9.a(dv9.a((iD2 + (interactChapterProgress != null ? interactChapterProgress.hashCode() : 0)) * 31, 31, this.selected_options), 31, this.preLoad), 31);
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final boolean isFirstLoad() {
        return this.isFirstLoad;
    }

    public final boolean isRealServiceData() {
        return this.isRealServiceData;
    }

    public final int isVipFreeAdvUnlock() {
        return this.isVipFreeAdvUnlock;
    }

    public final int is_adv_unlock() {
        return this.is_adv_unlock;
    }

    public final int is_auto() {
        return this.is_auto;
    }

    public final int is_preview() {
        return this.is_preview;
    }

    public final int is_unlock_by_self() {
        return this.is_unlock_by_self;
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setAccount_bind_unlock(int i2) {
        this.account_bind_unlock = i2;
    }

    public final void setAds_free_left_times(int i2) {
        this.ads_free_left_times = i2;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setComplete(boolean z) {
        this.isComplete = z;
    }

    public final void setCost_coins(int i2) {
        this.cost_coins = i2;
    }

    public final void setDiscountOff(int i2) {
        this.discountOff = i2;
    }

    public final void setFirstLoad(boolean z) {
        this.isFirstLoad = z;
    }

    public final void setOriginal_unlock_cost(int i2) {
        this.original_unlock_cost = i2;
    }

    public final void setPreLoad(@NotNull List<InteractClipEntity> list) {
        list.getClass();
        this.preLoad = list;
    }

    public final void setProgress(@Nullable InteractChapterProgress interactChapterProgress) {
        this.progress = interactChapterProgress;
    }

    public final void setRealServiceData(boolean z) {
        this.isRealServiceData = z;
    }

    public final void setSelected_options(@NotNull List<String> list) {
        list.getClass();
        this.selected_options = list;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setTotalDuration(long j) {
        this.totalDuration = j;
    }

    public final void setUnlock_cost(int i2) {
        this.unlock_cost = i2;
    }

    public final void setVipFreeAdvUnlock(int i2) {
        this.isVipFreeAdvUnlock = i2;
    }

    public final void setVip_status(int i2) {
        this.vip_status = i2;
    }

    public final void setWatch_coupon_hasShowed(boolean z) {
        this.watch_coupon_hasShowed = z;
    }

    public final void setWatch_coupon_status(int i2) {
        this.watch_coupon_status = i2;
    }

    public final void set_adv_unlock(int i2) {
        this.is_adv_unlock = i2;
    }

    public final void set_auto(int i2) {
        this.is_auto = i2;
    }

    public final void set_unlock_by_self(int i2) {
        this.is_unlock_by_self = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.coins;
        int i3 = this.bonus;
        int i4 = this.cost_coins;
        int i5 = this.is_auto;
        int i6 = this.is_unlock_by_self;
        boolean z = this.isRealServiceData;
        boolean z2 = this.isFirstLoad;
        int i7 = this.status;
        boolean z3 = this.isComplete;
        List<InteractClipEntity> list = this.clipEntitys;
        int i8 = this.is_adv_unlock;
        int i9 = this.isVipFreeAdvUnlock;
        int i10 = this.watch_coupon_status;
        boolean z4 = this.watch_coupon_hasShowed;
        int i11 = this.account_bind_unlock;
        int i12 = this.unlock_cost;
        int i13 = this.original_unlock_cost;
        int i14 = this.discountOff;
        int i15 = this.vip_status;
        Account account = this.account;
        int i16 = this.ads_free_left_times;
        InteractChapterProgress interactChapterProgress = this.progress;
        List<String> list2 = this.selected_options;
        List<InteractClipEntity> list3 = this.preLoad;
        int i17 = this.is_preview;
        long j = this.totalDuration;
        StringBuilder sbM = jl5.m(i2, i3, "InteractEntity(coins=", ", bonus=", ", cost_coins=");
        dv9.r(i4, i5, ", is_auto=", ", is_unlock_by_self=", sbM);
        sbM.append(i6);
        sbM.append(", isRealServiceData=");
        sbM.append(z);
        sbM.append(", isFirstLoad=");
        sbM.append(z2);
        sbM.append(", status=");
        sbM.append(i7);
        sbM.append(", isComplete=");
        sbM.append(z3);
        sbM.append(", clipEntitys=");
        sbM.append(list);
        sbM.append(", is_adv_unlock=");
        dv9.r(i8, i9, ", isVipFreeAdvUnlock=", ", watch_coupon_status=", sbM);
        sbM.append(i10);
        sbM.append(", watch_coupon_hasShowed=");
        sbM.append(z4);
        sbM.append(", account_bind_unlock=");
        dv9.r(i11, i12, ", unlock_cost=", ", original_unlock_cost=", sbM);
        dv9.r(i13, i14, ", discountOff=", ", vip_status=", sbM);
        sbM.append(i15);
        sbM.append(", account=");
        sbM.append(account);
        sbM.append(", ads_free_left_times=");
        sbM.append(i16);
        sbM.append(", progress=");
        sbM.append(interactChapterProgress);
        sbM.append(", selected_options=");
        sbM.append(list2);
        sbM.append(", preLoad=");
        sbM.append(list3);
        sbM.append(", is_preview=");
        sbM.append(i17);
        sbM.append(", totalDuration=");
        sbM.append(j);
        sbM.append(")");
        return sbM.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractEntity(int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7, boolean z3, @NotNull List<InteractClipEntity> list, int i8, int i9, int i10, boolean z4, int i11, int i12, int i13, int i14, int i15, @Nullable Account account, int i16, @Nullable InteractChapterProgress interactChapterProgress, @NotNull List<String> list2, @NotNull List<InteractClipEntity> list3, int i17, long j) {
        super(null, null, null, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, false, 0, 0L, null, false, 0, 0.0f, 0, null, false, 0, 0, null, null, null, -1, 3, null);
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.coins = i2;
        this.bonus = i3;
        this.cost_coins = i4;
        this.is_auto = i5;
        this.is_unlock_by_self = i6;
        this.isRealServiceData = z;
        this.isFirstLoad = z2;
        this.status = i7;
        this.isComplete = z3;
        this.clipEntitys = list;
        this.is_adv_unlock = i8;
        this.isVipFreeAdvUnlock = i9;
        this.watch_coupon_status = i10;
        this.watch_coupon_hasShowed = z4;
        this.account_bind_unlock = i11;
        this.unlock_cost = i12;
        this.original_unlock_cost = i13;
        this.discountOff = i14;
        this.vip_status = i15;
        this.account = account;
        this.ads_free_left_times = i16;
        this.progress = interactChapterProgress;
        this.selected_options = list2;
        this.preLoad = list3;
        this.is_preview = i17;
        this.totalDuration = j;
        setBook_type(2);
    }

    public InteractEntity() {
        this(0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108863, null);
    }
}
