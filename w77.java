package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w77 extends g87 {
    public int e;
    public sp7 f;
    public PendingIntent g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f4461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PendingIntent f4462i;
    public boolean j;
    public Integer k;
    public Integer l;
    public IconCompat m;
    public CharSequence n;

    @Override // defpackage.g87
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt(NotificationCompat.EXTRA_CALL_TYPE, this.e);
        bundle.putBoolean(NotificationCompat.EXTRA_CALL_IS_VIDEO, this.j);
        sp7 sp7Var = this.f;
        if (sp7Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable(NotificationCompat.EXTRA_CALL_PERSON, u77.b(rp7.b(sp7Var)));
            } else {
                bundle.putParcelable(NotificationCompat.EXTRA_CALL_PERSON_COMPAT, sp7Var.b());
            }
        }
        IconCompat iconCompat = this.m;
        if (iconCompat != null) {
            bundle.putParcelable(NotificationCompat.EXTRA_VERIFICATION_ICON, t77.a(dr4.g(iconCompat, ((r77) this.b).a)));
        }
        bundle.putCharSequence(NotificationCompat.EXTRA_VERIFICATION_TEXT, this.n);
        bundle.putParcelable(NotificationCompat.EXTRA_ANSWER_INTENT, this.g);
        bundle.putParcelable(NotificationCompat.EXTRA_DECLINE_INTENT, this.f4461h);
        bundle.putParcelable(NotificationCompat.EXTRA_HANG_UP_INTENT, this.f4462i);
        Integer num = this.k;
        if (num != null) {
            bundle.putInt(NotificationCompat.EXTRA_ANSWER_COLOR, num.intValue());
        }
        Integer num2 = this.l;
        if (num2 != null) {
            bundle.putInt(NotificationCompat.EXTRA_DECLINE_COLOR, num2.intValue());
        }
    }

    @Override // defpackage.g87
    public final void b(rha rhaVar) {
        Notification.Builder builder = (Notification.Builder) rhaVar.e;
        int i2 = Build.VERSION.SDK_INT;
        String string = null;
        callStyleA = null;
        Notification.CallStyle callStyleA = null;
        if (i2 < 31) {
            sp7 sp7Var = this.f;
            builder.setContentTitle(sp7Var != null ? sp7Var.a : null);
            Bundle bundle = ((r77) this.b).B;
            CharSequence charSequence = (bundle == null || !bundle.containsKey(NotificationCompat.EXTRA_TEXT)) ? null : ((r77) this.b).B.getCharSequence(NotificationCompat.EXTRA_TEXT);
            if (charSequence == null) {
                int i3 = this.e;
                if (i3 == 1) {
                    string = ((r77) this.b).a.getResources().getString(R.string.call_notification_incoming_text);
                } else if (i3 == 2) {
                    string = ((r77) this.b).a.getResources().getString(R.string.call_notification_ongoing_text);
                } else if (i3 == 3) {
                    string = ((r77) this.b).a.getResources().getString(R.string.call_notification_screening_text);
                }
                charSequence = string;
            }
            builder.setContentText(charSequence);
            sp7 sp7Var2 = this.f;
            if (sp7Var2 != null) {
                IconCompat iconCompat = sp7Var2.b;
                if (iconCompat != null) {
                    t77.c(builder, dr4.g(iconCompat, ((r77) this.b).a));
                }
                sp7 sp7Var3 = this.f;
                if (i2 >= 28) {
                    sp7Var3.getClass();
                    u77.a(builder, rp7.b(sp7Var3));
                } else {
                    s77.a(builder, sp7Var3.c);
                }
            }
            s77.b(builder, NotificationCompat.CATEGORY_CALL);
            return;
        }
        int i4 = this.e;
        if (i4 == 1) {
            sp7 sp7Var4 = this.f;
            sp7Var4.getClass();
            callStyleA = v77.a(rp7.b(sp7Var4), this.f4461h, this.g);
        } else if (i4 == 2) {
            sp7 sp7Var5 = this.f;
            sp7Var5.getClass();
            callStyleA = v77.b(rp7.b(sp7Var5), this.f4462i);
        } else if (i4 == 3) {
            sp7 sp7Var6 = this.f;
            sp7Var6.getClass();
            callStyleA = v77.c(rp7.b(sp7Var6), this.f4462i, this.g);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            String.valueOf(this.e);
        }
        if (callStyleA != null) {
            callStyleA.setBuilder(builder);
            Integer num = this.k;
            if (num != null) {
                v77.d(callStyleA, num.intValue());
            }
            Integer num2 = this.l;
            if (num2 != null) {
                v77.f(callStyleA, num2.intValue());
            }
            v77.i(callStyleA, this.n);
            IconCompat iconCompat2 = this.m;
            if (iconCompat2 != null) {
                v77.h(callStyleA, dr4.g(iconCompat2, ((r77) this.b).a));
            }
            v77.g(callStyleA, this.j);
        }
    }

    @Override // defpackage.g87
    public final String f() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // defpackage.g87
    public final void h(Bundle bundle) {
        super.h(bundle);
        this.e = bundle.getInt(NotificationCompat.EXTRA_CALL_TYPE);
        this.j = bundle.getBoolean(NotificationCompat.EXTRA_CALL_IS_VIDEO);
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey(NotificationCompat.EXTRA_CALL_PERSON)) {
            this.f = rp7.a(l57.e(bundle.getParcelable(NotificationCompat.EXTRA_CALL_PERSON)));
        } else if (bundle.containsKey(NotificationCompat.EXTRA_CALL_PERSON_COMPAT)) {
            this.f = sp7.a(bundle.getBundle(NotificationCompat.EXTRA_CALL_PERSON_COMPAT));
        }
        if (bundle.containsKey(NotificationCompat.EXTRA_VERIFICATION_ICON)) {
            Icon icon = (Icon) bundle.getParcelable(NotificationCompat.EXTRA_VERIFICATION_ICON);
            PorterDuff.Mode mode = IconCompat.k;
            this.m = dr4.a(icon);
        } else if (bundle.containsKey(NotificationCompat.EXTRA_VERIFICATION_ICON_COMPAT)) {
            this.m = IconCompat.a(bundle.getBundle(NotificationCompat.EXTRA_VERIFICATION_ICON_COMPAT));
        }
        this.n = bundle.getCharSequence(NotificationCompat.EXTRA_VERIFICATION_TEXT);
        this.g = (PendingIntent) bundle.getParcelable(NotificationCompat.EXTRA_ANSWER_INTENT);
        this.f4461h = (PendingIntent) bundle.getParcelable(NotificationCompat.EXTRA_DECLINE_INTENT);
        this.f4462i = (PendingIntent) bundle.getParcelable(NotificationCompat.EXTRA_HANG_UP_INTENT);
        this.k = bundle.containsKey(NotificationCompat.EXTRA_ANSWER_COLOR) ? Integer.valueOf(bundle.getInt(NotificationCompat.EXTRA_ANSWER_COLOR)) : null;
        this.l = bundle.containsKey(NotificationCompat.EXTRA_DECLINE_COLOR) ? Integer.valueOf(bundle.getInt(NotificationCompat.EXTRA_DECLINE_COLOR)) : null;
    }

    public final a77 l(int i2, int i3, Integer num, int i4, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(pq1.getColor(((r77) this.b).a, i4));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ((r77) this.b).a.getResources().getString(i3));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = ((r77) this.b).a;
        PorterDuff.Mode mode = IconCompat.k;
        context.getClass();
        a77 a77VarA = new z67(IconCompat.c(context.getResources(), context.getPackageName(), i2), spannableStringBuilder, pendingIntent).a();
        a77VarA.a.putBoolean("key_action_priority", true);
        return a77VarA;
    }
}
