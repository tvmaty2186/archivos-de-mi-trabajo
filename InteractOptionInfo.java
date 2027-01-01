package com.newleaf.app.android.victor.interackPlayer.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003JU\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractOptionInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "target", "", "title", "clip_num", "", "source_clip_num", "is_unlocked", "pre_condition", "Lcom/newleaf/app/android/victor/interackPlayer/bean/PreCondition;", "unlock_option_card", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIILcom/newleaf/app/android/victor/interackPlayer/bean/PreCondition;I)V", "getTarget", "()Ljava/lang/String;", "getTitle", "getClip_num", "()I", "getSource_clip_num", "set_unlocked", "(I)V", "getPre_condition", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/PreCondition;", "getUnlock_option_card", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractOptionInfo extends BaseBean {
    private final int clip_num;
    private int is_unlocked;

    @Nullable
    private final PreCondition pre_condition;
    private final int source_clip_num;

    @Nullable
    private final String target;

    @Nullable
    private final String title;
    private final int unlock_option_card;

    public InteractOptionInfo(@Nullable String str, @Nullable String str2, int i2, int i3, int i4, @Nullable PreCondition preCondition, int i5) {
        this.target = str;
        this.title = str2;
        this.clip_num = i2;
        this.source_clip_num = i3;
        this.is_unlocked = i4;
        this.pre_condition = preCondition;
        this.unlock_option_card = i5;
    }

    public static /* synthetic */ InteractOptionInfo copy$default(InteractOptionInfo interactOptionInfo, String str, String str2, int i2, int i3, int i4, PreCondition preCondition, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = interactOptionInfo.target;
        }
        if ((i6 & 2) != 0) {
            str2 = interactOptionInfo.title;
        }
        if ((i6 & 4) != 0) {
            i2 = interactOptionInfo.clip_num;
        }
        if ((i6 & 8) != 0) {
            i3 = interactOptionInfo.source_clip_num;
        }
        if ((i6 & 16) != 0) {
            i4 = interactOptionInfo.is_unlocked;
        }
        if ((i6 & 32) != 0) {
            preCondition = interactOptionInfo.pre_condition;
        }
        if ((i6 & 64) != 0) {
            i5 = interactOptionInfo.unlock_option_card;
        }
        PreCondition preCondition2 = preCondition;
        int i7 = i5;
        int i8 = i4;
        int i9 = i2;
        return interactOptionInfo.copy(str, str2, i9, i3, i8, preCondition2, i7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getClip_num() {
        return this.clip_num;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSource_clip_num() {
        return this.source_clip_num;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIs_unlocked() {
        return this.is_unlocked;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PreCondition getPre_condition() {
        return this.pre_condition;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUnlock_option_card() {
        return this.unlock_option_card;
    }

    @NotNull
    public final InteractOptionInfo copy(@Nullable String target, @Nullable String title, int clip_num, int source_clip_num, int is_unlocked, @Nullable PreCondition pre_condition, int unlock_option_card) {
        return new InteractOptionInfo(target, title, clip_num, source_clip_num, is_unlocked, pre_condition, unlock_option_card);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractOptionInfo)) {
            return false;
        }
        InteractOptionInfo interactOptionInfo = (InteractOptionInfo) other;
        return Intrinsics.b(this.target, interactOptionInfo.target) && Intrinsics.b(this.title, interactOptionInfo.title) && this.clip_num == interactOptionInfo.clip_num && this.source_clip_num == interactOptionInfo.source_clip_num && this.is_unlocked == interactOptionInfo.is_unlocked && Intrinsics.b(this.pre_condition, interactOptionInfo.pre_condition) && this.unlock_option_card == interactOptionInfo.unlock_option_card;
    }

    public final int getClip_num() {
        return this.clip_num;
    }

    @Nullable
    public final PreCondition getPre_condition() {
        return this.pre_condition;
    }

    public final int getSource_clip_num() {
        return this.source_clip_num;
    }

    @Nullable
    public final String getTarget() {
        return this.target;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getUnlock_option_card() {
        return this.unlock_option_card;
    }

    public int hashCode() {
        String str = this.target;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iD = ij6.d(this.is_unlocked, ij6.d(this.source_clip_num, ij6.d(this.clip_num, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        PreCondition preCondition = this.pre_condition;
        return Integer.hashCode(this.unlock_option_card) + ((iD + (preCondition != null ? preCondition.hashCode() : 0)) * 31);
    }

    public final int is_unlocked() {
        return this.is_unlocked;
    }

    public final void set_unlocked(int i2) {
        this.is_unlocked = i2;
    }

    @NotNull
    public String toString() {
        String str = this.target;
        String str2 = this.title;
        int i2 = this.clip_num;
        int i3 = this.source_clip_num;
        int i4 = this.is_unlocked;
        PreCondition preCondition = this.pre_condition;
        int i5 = this.unlock_option_card;
        StringBuilder sbO = dv9.o("InteractOptionInfo(target=", str, ", title=", str2, ", clip_num=");
        dv9.r(i2, i3, ", source_clip_num=", ", is_unlocked=", sbO);
        sbO.append(i4);
        sbO.append(", pre_condition=");
        sbO.append(preCondition);
        sbO.append(", unlock_option_card=");
        return js1.k(sbO, ")", i5);
    }
}
