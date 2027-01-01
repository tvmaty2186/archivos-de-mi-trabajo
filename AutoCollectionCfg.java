package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AutoCollectionCfg;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "user_watch_depth_m", "", "user_watch_depth_n", "auto_collection_switch", "", "<init>", "(IIZ)V", "getUser_watch_depth_m", "()I", "getUser_watch_depth_n", "getAuto_collection_switch", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoCollectionCfg extends BaseBean {
    private final boolean auto_collection_switch;
    private final int user_watch_depth_m;
    private final int user_watch_depth_n;

    public AutoCollectionCfg(int i2, int i3, boolean z) {
        this.user_watch_depth_m = i2;
        this.user_watch_depth_n = i3;
        this.auto_collection_switch = z;
    }

    public static /* synthetic */ AutoCollectionCfg copy$default(AutoCollectionCfg autoCollectionCfg, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = autoCollectionCfg.user_watch_depth_m;
        }
        if ((i4 & 2) != 0) {
            i3 = autoCollectionCfg.user_watch_depth_n;
        }
        if ((i4 & 4) != 0) {
            z = autoCollectionCfg.auto_collection_switch;
        }
        return autoCollectionCfg.copy(i2, i3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUser_watch_depth_m() {
        return this.user_watch_depth_m;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUser_watch_depth_n() {
        return this.user_watch_depth_n;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAuto_collection_switch() {
        return this.auto_collection_switch;
    }

    @NotNull
    public final AutoCollectionCfg copy(int user_watch_depth_m, int user_watch_depth_n, boolean auto_collection_switch) {
        return new AutoCollectionCfg(user_watch_depth_m, user_watch_depth_n, auto_collection_switch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoCollectionCfg)) {
            return false;
        }
        AutoCollectionCfg autoCollectionCfg = (AutoCollectionCfg) other;
        return this.user_watch_depth_m == autoCollectionCfg.user_watch_depth_m && this.user_watch_depth_n == autoCollectionCfg.user_watch_depth_n && this.auto_collection_switch == autoCollectionCfg.auto_collection_switch;
    }

    public final boolean getAuto_collection_switch() {
        return this.auto_collection_switch;
    }

    public final int getUser_watch_depth_m() {
        return this.user_watch_depth_m;
    }

    public final int getUser_watch_depth_n() {
        return this.user_watch_depth_n;
    }

    public int hashCode() {
        return Boolean.hashCode(this.auto_collection_switch) + ij6.d(this.user_watch_depth_n, Integer.hashCode(this.user_watch_depth_m) * 31, 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.user_watch_depth_m;
        int i3 = this.user_watch_depth_n;
        return js1.l(jl5.m(i2, i3, "AutoCollectionCfg(user_watch_depth_m=", ", user_watch_depth_n=", ", auto_collection_switch="), this.auto_collection_switch, ")");
    }
}
