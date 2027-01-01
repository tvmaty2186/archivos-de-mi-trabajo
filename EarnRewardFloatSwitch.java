package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/bean/EarnRewardFloatSwitch;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "foryou", "", "play", "hall", "mylist", "interactive_play", "<init>", "(IIIII)V", "getForyou", "()I", "getPlay", "getHall", "getMylist", "getInteractive_play", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EarnRewardFloatSwitch extends BaseBean {
    private final int foryou;
    private final int hall;
    private final int interactive_play;
    private final int mylist;
    private final int play;

    public EarnRewardFloatSwitch(int i2, int i3, int i4, int i5, int i6) {
        this.foryou = i2;
        this.play = i3;
        this.hall = i4;
        this.mylist = i5;
        this.interactive_play = i6;
    }

    public static /* synthetic */ EarnRewardFloatSwitch copy$default(EarnRewardFloatSwitch earnRewardFloatSwitch, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = earnRewardFloatSwitch.foryou;
        }
        if ((i7 & 2) != 0) {
            i3 = earnRewardFloatSwitch.play;
        }
        if ((i7 & 4) != 0) {
            i4 = earnRewardFloatSwitch.hall;
        }
        if ((i7 & 8) != 0) {
            i5 = earnRewardFloatSwitch.mylist;
        }
        if ((i7 & 16) != 0) {
            i6 = earnRewardFloatSwitch.interactive_play;
        }
        int i8 = i6;
        int i9 = i4;
        return earnRewardFloatSwitch.copy(i2, i3, i9, i5, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getForyou() {
        return this.foryou;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPlay() {
        return this.play;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHall() {
        return this.hall;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMylist() {
        return this.mylist;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getInteractive_play() {
        return this.interactive_play;
    }

    @NotNull
    public final EarnRewardFloatSwitch copy(int foryou, int play, int hall, int mylist, int interactive_play) {
        return new EarnRewardFloatSwitch(foryou, play, hall, mylist, interactive_play);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EarnRewardFloatSwitch)) {
            return false;
        }
        EarnRewardFloatSwitch earnRewardFloatSwitch = (EarnRewardFloatSwitch) other;
        return this.foryou == earnRewardFloatSwitch.foryou && this.play == earnRewardFloatSwitch.play && this.hall == earnRewardFloatSwitch.hall && this.mylist == earnRewardFloatSwitch.mylist && this.interactive_play == earnRewardFloatSwitch.interactive_play;
    }

    public final int getForyou() {
        return this.foryou;
    }

    public final int getHall() {
        return this.hall;
    }

    public final int getInteractive_play() {
        return this.interactive_play;
    }

    public final int getMylist() {
        return this.mylist;
    }

    public final int getPlay() {
        return this.play;
    }

    public int hashCode() {
        return Integer.hashCode(this.interactive_play) + ij6.d(this.mylist, ij6.d(this.hall, ij6.d(this.play, Integer.hashCode(this.foryou) * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.foryou;
        int i3 = this.play;
        int i4 = this.hall;
        int i5 = this.mylist;
        int i6 = this.interactive_play;
        StringBuilder sbM = jl5.m(i2, i3, "EarnRewardFloatSwitch(foryou=", ", play=", ", hall=");
        dv9.r(i4, i5, ", mylist=", ", interactive_play=", sbM);
        return js1.k(sbM, ")", i6);
    }
}
