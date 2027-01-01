package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tapjoy.TJAdUnitConstants;
import defpackage.a78;
import defpackage.gi9;
import defpackage.hi9;
import defpackage.vy0;
import defpackage.zy0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0002 B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/facebook/share/model/ShareCameraEffectContent;", "Lcom/facebook/share/model/ShareContent;", "Lgi9;", "builder", "<init>", "(Lgi9;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "out", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "<set-?>", "effectId", "Ljava/lang/String;", "getEffectId", "()Ljava/lang/String;", "Lcom/facebook/share/model/CameraEffectArguments;", TJAdUnitConstants.String.ARGUMENTS, "Lcom/facebook/share/model/CameraEffectArguments;", "getArguments", "()Lcom/facebook/share/model/CameraEffectArguments;", "Lcom/facebook/share/model/CameraEffectTextures;", "textures", "Lcom/facebook/share/model/CameraEffectTextures;", "getTextures", "()Lcom/facebook/share/model/CameraEffectTextures;", "Companion", "hi9", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ShareCameraEffectContent extends ShareContent<ShareCameraEffectContent, gi9> {

    @Nullable
    private CameraEffectArguments arguments;

    @Nullable
    private String effectId;

    @Nullable
    private CameraEffectTextures textures;

    @NotNull
    public static final hi9 Companion = new hi9();

    @NotNull
    public static final Parcelable.Creator<ShareCameraEffectContent> CREATOR = new a78(8);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCameraEffectContent(@NotNull Parcel parcel) {
        super(parcel);
        parcel.getClass();
        this.effectId = parcel.readString();
        vy0 vy0Var = new vy0();
        CameraEffectArguments cameraEffectArguments = (CameraEffectArguments) parcel.readParcelable(CameraEffectArguments.class.getClassLoader());
        if (cameraEffectArguments != null) {
            vy0Var.a.putAll(cameraEffectArguments.params);
        }
        this.arguments = new CameraEffectArguments(vy0Var, null);
        zy0 zy0Var = new zy0();
        CameraEffectTextures cameraEffectTextures = (CameraEffectTextures) parcel.readParcelable(CameraEffectTextures.class.getClassLoader());
        if (cameraEffectTextures != null) {
            zy0Var.a.putAll(cameraEffectTextures.textures);
        }
        this.textures = new CameraEffectTextures(zy0Var, null);
    }

    @Nullable
    public final CameraEffectArguments getArguments() {
        return this.arguments;
    }

    @Nullable
    public final String getEffectId() {
        return this.effectId;
    }

    @Nullable
    public final CameraEffectTextures getTextures() {
        return this.textures;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int flags) {
        out.getClass();
        super.writeToParcel(out, flags);
        out.writeString(this.effectId);
        out.writeParcelable(this.arguments, 0);
        out.writeParcelable(this.textures, 0);
    }

    private ShareCameraEffectContent(gi9 gi9Var) {
        super(gi9Var);
        throw null;
    }

    public /* synthetic */ ShareCameraEffectContent(gi9 gi9Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(gi9Var);
    }
}
