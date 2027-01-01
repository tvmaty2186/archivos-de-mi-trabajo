package io.adjoe.utils.widget.bottomsheet;

import android.net.Uri;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001<R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R!\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u000f0\u000ej\u0002`\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R!\u0010\u001b\u001a\f\u0012\u0004\u0012\u00020\u000f0\u000ej\u0002`\u00108\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u0019\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010,\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00105\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R\u0017\u00108\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b7\u00101R\u001f\u0010;\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010\u0012\u001a\u0004\b:\u0010\u0014¨\u0006="}, d2 = {"Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;", "", "", "a", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "title", "b", "getDescription", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "c", "getPrimaryActionTitle", "primaryActionTitle", "Lkotlin/Function0;", "", "Lio/adjoe/utils/Task;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getPrimaryAction", "()Lkotlin/jvm/functions/Function0;", "primaryAction", "e", "getSecondaryActionTitle", "secondaryActionTitle", "f", "getSecondaryAction", "secondaryAction", "Landroid/net/Uri;", "g", "Landroid/net/Uri;", "getImageURI", "()Landroid/net/Uri;", "imageURI", "", "h", "Ljava/lang/Integer;", "getImageResource", "()Ljava/lang/Integer;", "imageResource", "i", "I", "getPrimaryColor", "()I", "primaryColor", "", "j", "Z", "getDismissOnPrimary", "()Z", "dismissOnPrimary", CampaignEx.JSON_KEY_AD_K, "getDismissOnSecondary", "dismissOnSecondary", "l", "getCancelable", "cancelable", "m", "getOnDismiss", "onDismiss", "Builder", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeBottomSheetParam {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String primaryActionTitle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function0 primaryAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String secondaryActionTitle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function0 secondaryAction;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Uri imageURI;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Integer imageResource;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int primaryColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean dismissOnPrimary;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean dismissOnSecondary;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean cancelable;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Function0 onDismiss;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J3\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\u0010\u0010 \u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "", "<init>", "()V", "", "title", "setTitle", "(Ljava/lang/String;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "setDescription", "", "dismiss", "Lkotlin/Function0;", "", "Lio/adjoe/utils/Task;", HandleInvocationsFromAdViewer.KEY_ACTION, "setPrimaryAction", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "setSecondaryAction", "Landroid/net/Uri;", "uri", "setImageUri", "(Landroid/net/Uri;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "", "resId", "setImageResource", "(I)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", TtmlNode.ATTR_TTS_COLOR, "setPrimaryColor", "cancelable", "setCancelable", "(Z)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnDismiss", "(Lkotlin/jvm/functions/Function0;)Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam$Builder;", "Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;", "build", "()Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public String a;
        public String b;
        public String d;
        public String f;
        public Uri g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Integer f3111h;
        public boolean k;
        public Function0 m;
        public Function0 c = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$primaryAction$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m695invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m695invoke() {
            }
        };
        public Function0 e = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$secondaryAction$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m696invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m696invoke() {
            }
        };

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3112i = -16777216;
        public boolean j = true;
        public boolean l = true;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder setPrimaryAction$default(Builder builder, String str, boolean z, Function0 function0, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                function0 = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$setPrimaryAction$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m697invoke();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m697invoke() {
                    }
                };
            }
            builder.setPrimaryAction(str, z, function0);
            return builder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder setSecondaryAction$default(Builder builder, String str, boolean z, Function0 function0, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                function0 = new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam$Builder$setSecondaryAction$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m698invoke();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m698invoke() {
                    }
                };
            }
            builder.setSecondaryAction(str, z, function0);
            return builder;
        }

        @NotNull
        public final AdjoeBottomSheetParam build() {
            return new AdjoeBottomSheetParam(this.a, this.b, this.d, this.c, this.f, this.e, this.g, this.f3111h, this.f3112i, this.j, this.k, this.l, this.m, null);
        }

        @NotNull
        public final Builder setCancelable(boolean cancelable) {
            this.l = cancelable;
            return this;
        }

        @NotNull
        public final Builder setDescription(@NotNull String description) {
            description.getClass();
            this.b = description;
            return this;
        }

        @NotNull
        public final Builder setImageResource(int resId) {
            this.f3111h = Integer.valueOf(resId);
            return this;
        }

        @NotNull
        public final Builder setImageUri(@NotNull Uri uri) {
            uri.getClass();
            this.g = uri;
            return this;
        }

        @NotNull
        public final Builder setOnDismiss(@NotNull Function0<Unit> listener) {
            listener.getClass();
            this.m = listener;
            return this;
        }

        @NotNull
        public final Builder setPrimaryAction(@NotNull String title, boolean dismiss, @NotNull Function0<Unit> action) {
            title.getClass();
            action.getClass();
            this.d = title;
            this.j = dismiss;
            this.c = action;
            return this;
        }

        @NotNull
        public final Builder setPrimaryColor(int color) {
            this.f3112i = color;
            return this;
        }

        @NotNull
        public final Builder setSecondaryAction(@NotNull String title, boolean dismiss, @NotNull Function0<Unit> action) {
            title.getClass();
            action.getClass();
            this.f = title;
            this.k = dismiss;
            this.e = action;
            return this;
        }

        @NotNull
        public final Builder setTitle(@NotNull String title) {
            title.getClass();
            this.a = title;
            return this;
        }
    }

    public AdjoeBottomSheetParam(String str, String str2, String str3, Function0 function0, String str4, Function0 function1, Uri uri, Integer num, int i2, boolean z, boolean z2, boolean z3, Function0 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this.title = str;
        this.description = str2;
        this.primaryActionTitle = str3;
        this.primaryAction = function0;
        this.secondaryActionTitle = str4;
        this.secondaryAction = function1;
        this.imageURI = uri;
        this.imageResource = num;
        this.primaryColor = i2;
        this.dismissOnPrimary = z;
        this.dismissOnSecondary = z2;
        this.cancelable = z3;
        this.onDismiss = function2;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final boolean getDismissOnPrimary() {
        return this.dismissOnPrimary;
    }

    public final boolean getDismissOnSecondary() {
        return this.dismissOnSecondary;
    }

    @Nullable
    public final Integer getImageResource() {
        return this.imageResource;
    }

    @Nullable
    public final Uri getImageURI() {
        return this.imageURI;
    }

    @Nullable
    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    @NotNull
    public final Function0<Unit> getPrimaryAction() {
        return this.primaryAction;
    }

    @Nullable
    public final String getPrimaryActionTitle() {
        return this.primaryActionTitle;
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    @NotNull
    public final Function0<Unit> getSecondaryAction() {
        return this.secondaryAction;
    }

    @Nullable
    public final String getSecondaryActionTitle() {
        return this.secondaryActionTitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }
}
