package com.google.firebase.messaging;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.a78;
import defpackage.as8;
import defpackage.iy4;
import defpackage.uy;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new a78(4);
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;
    public final Bundle a;
    private Map<String, String> data;
    private as8 notification;

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param(id = 2) Bundle bundle) {
        this.a = bundle;
    }

    private int getMessagePriority(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    @Nullable
    public String getCollapseKey() {
        return this.a.getString("collapse_key");
    }

    @NonNull
    public Map<String, String> getData() {
        if (this.data == null) {
            uy uyVar = new uy(0);
            Bundle bundle = this.a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        uyVar.put(str, str2);
                    }
                }
            }
            this.data = uyVar;
        }
        return this.data;
    }

    @Nullable
    public String getFrom() {
        return this.a.getString("from");
    }

    @Nullable
    public String getMessageId() {
        Bundle bundle = this.a;
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    @Nullable
    public String getMessageType() {
        return this.a.getString("message_type");
    }

    @Nullable
    public as8 getNotification() {
        if (this.notification == null) {
            Bundle bundle = this.a;
            if (iy4.b0(bundle)) {
                iy4 iy4Var = new iy4(bundle);
                as8 as8Var = new as8();
                iy4Var.Y("gcm.n.title");
                iy4Var.W("gcm.n.title");
                Object[] objArrV = iy4Var.V("gcm.n.title");
                if (objArrV != null) {
                    String[] strArr = new String[objArrV.length];
                    for (int i2 = 0; i2 < objArrV.length; i2++) {
                        strArr[i2] = String.valueOf(objArrV[i2]);
                    }
                }
                iy4Var.Y("gcm.n.body");
                iy4Var.W("gcm.n.body");
                Object[] objArrV2 = iy4Var.V("gcm.n.body");
                if (objArrV2 != null) {
                    String[] strArr2 = new String[objArrV2.length];
                    for (int i3 = 0; i3 < objArrV2.length; i3++) {
                        strArr2[i3] = String.valueOf(objArrV2[i3]);
                    }
                }
                iy4Var.Y("gcm.n.icon");
                if (TextUtils.isEmpty(iy4Var.Y("gcm.n.sound2"))) {
                    iy4Var.Y("gcm.n.sound");
                }
                iy4Var.Y("gcm.n.tag");
                iy4Var.Y("gcm.n.color");
                iy4Var.Y("gcm.n.click_action");
                iy4Var.Y("gcm.n.android_channel_id");
                String strY = iy4Var.Y("gcm.n.link_android");
                if (TextUtils.isEmpty(strY)) {
                    strY = iy4Var.Y("gcm.n.link");
                }
                if (!TextUtils.isEmpty(strY)) {
                    Uri.parse(strY);
                }
                iy4Var.Y("gcm.n.image");
                iy4Var.Y("gcm.n.ticker");
                iy4Var.S("gcm.n.notification_priority");
                iy4Var.S("gcm.n.visibility");
                iy4Var.S("gcm.n.notification_count");
                iy4Var.R("gcm.n.sticky");
                iy4Var.R("gcm.n.local_only");
                iy4Var.R("gcm.n.default_sound");
                iy4Var.R("gcm.n.default_vibrate_timings");
                iy4Var.R("gcm.n.default_light_settings");
                String strY2 = iy4Var.Y("gcm.n.event_time");
                if (!TextUtils.isEmpty(strY2)) {
                    try {
                        Long.parseLong(strY2);
                    } catch (NumberFormatException unused) {
                        iy4.j0("gcm.n.event_time");
                    }
                }
                iy4Var.U();
                iy4Var.Z();
                this.notification = as8Var;
            }
        }
        return this.notification;
    }

    public int getOriginalPriority() {
        Bundle bundle = this.a;
        String string = bundle.getString("google.original_priority");
        if (string == null) {
            string = bundle.getString("google.priority");
        }
        return getMessagePriority(string);
    }

    public int getPriority() {
        Bundle bundle = this.a;
        String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        return getMessagePriority(string);
    }

    @Nullable
    @ShowFirstParty
    public byte[] getRawData() {
        return this.a.getByteArray("rawData");
    }

    @Nullable
    public String getSenderId() {
        return this.a.getString("google.c.sender.id");
    }

    public long getSentTime() {
        Object obj = this.a.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Nullable
    @Deprecated
    public String getTo() {
        return this.a.getString("google.to");
    }

    public int getTtl() {
        Object obj = this.a.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @KeepForSdk
    public Intent toIntent() {
        Intent intent = new Intent();
        intent.putExtras(this.a);
        return intent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i2) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBundle(parcel, 2, this.a, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
