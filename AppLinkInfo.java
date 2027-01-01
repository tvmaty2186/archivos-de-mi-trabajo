package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AppLinkInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "_goto", "", "_report", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "get_goto", "()Ljava/lang/String;", "set_goto", "(Ljava/lang/String;)V", "get_report", "set_report", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppLinkInfo extends BaseBean {

    @Nullable
    private String _goto;

    @NotNull
    private String _report;

    public AppLinkInfo(@Nullable String str, @NotNull String str2) {
        str2.getClass();
        this._goto = str;
        this._report = str2;
    }

    public static /* synthetic */ AppLinkInfo copy$default(AppLinkInfo appLinkInfo, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appLinkInfo._goto;
        }
        if ((i2 & 2) != 0) {
            str2 = appLinkInfo._report;
        }
        return appLinkInfo.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_goto() {
        return this._goto;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String get_report() {
        return this._report;
    }

    @NotNull
    public final AppLinkInfo copy(@Nullable String _goto, @NotNull String _report) {
        _report.getClass();
        return new AppLinkInfo(_goto, _report);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppLinkInfo)) {
            return false;
        }
        AppLinkInfo appLinkInfo = (AppLinkInfo) other;
        return Intrinsics.b(this._goto, appLinkInfo._goto) && Intrinsics.b(this._report, appLinkInfo._report);
    }

    @Nullable
    public final String get_goto() {
        return this._goto;
    }

    @NotNull
    public final String get_report() {
        return this._report;
    }

    public int hashCode() {
        String str = this._goto;
        return this._report.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final void set_goto(@Nullable String str) {
        this._goto = str;
    }

    public final void set_report(@NotNull String str) {
        str.getClass();
        this._report = str;
    }

    @NotNull
    public String toString() {
        return jl5.i("AppLinkInfo(_goto=", this._goto, ", _report=", this._report, ")");
    }
}
