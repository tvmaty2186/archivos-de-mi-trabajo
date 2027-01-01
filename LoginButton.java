package com.facebook.login.widget;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.facebook.AccessToken;
import com.facebook.FacebookButtonBase;
import com.facebook.appevents.g;
import com.facebook.e;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.j0;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginTargetApp;
import com.facebook.login.g0;
import com.facebook.login.i0;
import com.facebook.login.m0;
import com.facebook.v;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import defpackage.au;
import defpackage.do3;
import defpackage.ff2;
import defpackage.ga;
import defpackage.h20;
import defpackage.ha;
import defpackage.jx6;
import defpackage.kc1;
import defpackage.my5;
import defpackage.mz5;
import defpackage.oi5;
import defpackage.oz;
import defpackage.oz5;
import defpackage.st1;
import defpackage.yea;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0003!v~B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u000f\u001a\u00020\u000e2\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u0011\"\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0012J%\u0010\u0013\u001a\u00020\u000e2\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u0011\"\u0004\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0010J'\u0010\u0014\u001a\u00020\u000e2\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u0011\"\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0012R.\u0010\u001c\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010 \u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010&\u001a\u00020!8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010G\u001a\b\u0012\u0004\u0012\u00020@0?8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0017\u0010J\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bH\u0010\u0017\u001a\u0004\bI\u0010\u0019R(\u0010M\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010K8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR$\u0010V\u001a\u00020Q2\u0006\u0010\u0015\u001a\u00020Q8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\\\u001a\u00020W2\u0006\u0010\u0015\u001a\u00020W8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010b\u001a\u00020]2\u0006\u0010\u0015\u001a\u00020]8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bc\u0010\u0019\"\u0004\bd\u0010\u001bR(\u0010h\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010\u0019\"\u0004\bg\u0010\u001bR$\u0010n\u001a\u00020i2\u0006\u0010\u0015\u001a\u00020i8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0011\u0010p\u001a\u00020i8F¢\u0006\u0006\u001a\u0004\bo\u0010kR\u0014\u0010s\u001a\u00020\b8EX\u0084\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010u\"\u0004\b\u0013\u0010\u0010R\u0018\u0010y\u001a\u00060vR\u00020\u00008TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bz\u0010rR\u0014\u0010}\u001a\u00020\b8UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b|\u0010r¨\u0006\u007f"}, d2 = {"Lcom/facebook/login/widget/LoginButton;", "Lcom/facebook/FacebookButtonBase;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "permissions", "", "setReadPermissions", "(Ljava/util/List;)V", "", "([Ljava/lang/String;)V", "setPermissions", "setPublishPermissions", "value", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/String;", "getLoginText", "()Ljava/lang/String;", "setLoginText", "(Ljava/lang/String;)V", "loginText", "l", "getLogoutText", "setLogoutText", "logoutText", "Lmz5;", "m", "Lmz5;", "getProperties", "()Lmz5;", TrackingParamKeys.PROPERTIES, "Lcom/facebook/login/widget/ToolTipPopup$Style;", "o", "Lcom/facebook/login/widget/ToolTipPopup$Style;", "getToolTipStyle", "()Lcom/facebook/login/widget/ToolTipPopup$Style;", "setToolTipStyle", "(Lcom/facebook/login/widget/ToolTipPopup$Style;)V", "toolTipStyle", "Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "p", "Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "getToolTipMode", "()Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "setToolTipMode", "(Lcom/facebook/login/widget/LoginButton$ToolTipMode;)V", "toolTipMode", "", CampaignEx.JSON_KEY_AD_Q, "J", "getToolTipDisplayTime", "()J", "setToolTipDisplayTime", "(J)V", "toolTipDisplayTime", "Lkotlin/Lazy;", "Lcom/facebook/login/i0;", "t", "Lkotlin/Lazy;", "getLoginManagerLazy", "()Lkotlin/Lazy;", "setLoginManagerLazy", "(Lkotlin/Lazy;)V", "loginManagerLazy", "w", "getLoggerID", "loggerID", "Lcom/facebook/v;", "<set-?>", "callbackManager", "Lcom/facebook/v;", "getCallbackManager", "()Lcom/facebook/v;", "Lcom/facebook/login/DefaultAudience;", "getDefaultAudience", "()Lcom/facebook/login/DefaultAudience;", "setDefaultAudience", "(Lcom/facebook/login/DefaultAudience;)V", "defaultAudience", "Lcom/facebook/login/LoginBehavior;", "getLoginBehavior", "()Lcom/facebook/login/LoginBehavior;", "setLoginBehavior", "(Lcom/facebook/login/LoginBehavior;)V", "loginBehavior", "Lcom/facebook/login/LoginTargetApp;", "getLoginTargetApp", "()Lcom/facebook/login/LoginTargetApp;", "setLoginTargetApp", "(Lcom/facebook/login/LoginTargetApp;)V", "loginTargetApp", "getAuthType", "setAuthType", "authType", "getMessengerPageId", "setMessengerPageId", "messengerPageId", "", "getResetMessengerState", "()Z", "setResetMessengerState", "(Z)V", "resetMessengerState", "getShouldSkipAccountDeduplication", "shouldSkipAccountDeduplication", "getLoginButtonContinueLabel", "()I", "loginButtonContinueLabel", "getPermissions", "()Ljava/util/List;", "Loz5;", "getNewLoginClickListener", "()Loz5;", "newLoginClickListener", "getDefaultStyleResource", "defaultStyleResource", "getDefaultRequestCode", "defaultRequestCode", "ToolTipMode", "facebook-login_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class LoginButton extends FacebookButtonBase {
    public static final /* synthetic */ int y = 0;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String loginText;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String logoutText;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final mz5 properties;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ToolTipPopup$Style toolTipStyle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ToolTipMode toolTipMode;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long toolTipDisplayTime;
    public yea r;
    public h20 s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Lazy loginManagerLazy;
    public Float u;
    public int v;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final String loggerID;
    public ga x;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.facebook.login.widget.LoginButton$ToolTipMode, still in use, count: 1, list:
      (r0v0 com.facebook.login.widget.LoginButton$ToolTipMode) from 0x0031: SPUT (r0v0 com.facebook.login.widget.LoginButton$ToolTipMode) (LINE:50) com.facebook.login.widget.LoginButton.ToolTipMode.DEFAULT com.facebook.login.widget.LoginButton$ToolTipMode
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/facebook/login/widget/LoginButton$ToolTipMode;", "", "", "stringValue", "", "intValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "I", "getIntValue", "()I", "Companion", "com/facebook/login/widget/a", "AUTOMATIC", "DISPLAY_ALWAYS", "NEVER_DISPLAY", "facebook-login_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ToolTipMode {
        AUTOMATIC("automatic", 0),
        DISPLAY_ALWAYS("display_always", 1),
        NEVER_DISPLAY("never_display", 2);


        @NotNull
        private static final ToolTipMode DEFAULT = new ToolTipMode("automatic", 0);
        private final int intValue;

        @NotNull
        private final String stringValue;

        @NotNull
        public static final a Companion = new a();

        static {
        }

        private ToolTipMode(String str, int i2) {
            super(str, i);
            this.stringValue = str;
            this.intValue = i2;
        }

        public static ToolTipMode valueOf(String str) {
            return (ToolTipMode) Enum.valueOf(ToolTipMode.class, str);
        }

        public static ToolTipMode[] values() {
            return (ToolTipMode[]) $VALUES.clone();
        }

        public final int getIntValue() {
            return this.intValue;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.stringValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginButton(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, "fb_login_button_create", "fb_login_button_did_tap");
        context.getClass();
        mz5 mz5Var = new mz5();
        mz5Var.a = DefaultAudience.FRIENDS;
        mz5Var.b = EmptyList.INSTANCE;
        mz5Var.c = LoginBehavior.NATIVE_WITH_FALLBACK;
        mz5Var.d = "rerequest";
        mz5Var.e = LoginTargetApp.FACEBOOK;
        this.properties = mz5Var;
        this.toolTipStyle = ToolTipPopup$Style.BLUE;
        ToolTipMode.Companion.getClass();
        this.toolTipMode = ToolTipMode.DEFAULT;
        this.toolTipDisplayTime = 6000L;
        this.loginManagerLazy = kotlin.a.b(new Function0<i0>() { // from class: com.facebook.login.widget.LoginButton$loginManagerLazy$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final i0 invoke() {
                return i0.f924i.a();
            }
        });
        this.v = 255;
        this.loggerID = do3.d();
    }

    @Override // com.facebook.FacebookButtonBase
    public final void a(Context context, AttributeSet attributeSet, int i2, int i3) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            context.getClass();
            super.a(context, attributeSet, i2, i3);
            setInternalOnClickListener(getNewLoginClickListener());
            j(context, attributeSet, i2, i3);
            if (isInEditMode()) {
                setBackgroundColor(getResources().getColor(R.color.com_facebook_blue));
                setLoginText("Continue with Facebook");
            } else {
                this.s = new h20(this);
            }
            m();
            l();
            if (!set.contains(this)) {
                try {
                    getBackground().setAlpha(this.v);
                } catch (Throwable th) {
                    st1.a(this, th);
                }
            }
            k();
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    public final void g() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            int i2 = b.$EnumSwitchMapping$0[this.toolTipMode.ordinal()];
            if (i2 == 1) {
                g.n(getContext(), "context");
                j0.d().execute(new oi5(3, j0.b(), this));
            } else {
                if (i2 != 2) {
                    return;
                }
                String string = getResources().getString(R.string.com_facebook_tooltip_default);
                string.getClass();
                h(string);
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @NotNull
    public final String getAuthType() {
        return this.properties.d;
    }

    @Nullable
    public final v getCallbackManager() {
        return null;
    }

    @NotNull
    public final DefaultAudience getDefaultAudience() {
        return this.properties.a;
    }

    @Override // com.facebook.FacebookButtonBase
    public int getDefaultRequestCode() {
        if (st1.a.contains(this)) {
            return 0;
        }
        try {
            return CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode();
        } catch (Throwable th) {
            st1.a(this, th);
            return 0;
        }
    }

    @Override // com.facebook.FacebookButtonBase
    public int getDefaultStyleResource() {
        return R.style.com_facebook_loginview_default_style;
    }

    @NotNull
    public final String getLoggerID() {
        return this.loggerID;
    }

    @NotNull
    public final LoginBehavior getLoginBehavior() {
        return this.properties.c;
    }

    public final int getLoginButtonContinueLabel() {
        return R.string.com_facebook_loginview_log_in_button_continue;
    }

    @NotNull
    public final Lazy getLoginManagerLazy() {
        return this.loginManagerLazy;
    }

    @NotNull
    public final LoginTargetApp getLoginTargetApp() {
        return this.properties.e;
    }

    @Nullable
    public final String getLoginText() {
        return this.loginText;
    }

    @Nullable
    public final String getLogoutText() {
        return this.logoutText;
    }

    @Nullable
    public final String getMessengerPageId() {
        return this.properties.f;
    }

    @NotNull
    public oz5 getNewLoginClickListener() {
        return new oz5(this);
    }

    @NotNull
    public final List<String> getPermissions() {
        return this.properties.b;
    }

    @NotNull
    public final mz5 getProperties() {
        return this.properties;
    }

    public final boolean getResetMessengerState() {
        return this.properties.g;
    }

    public final boolean getShouldSkipAccountDeduplication() {
        this.properties.getClass();
        return false;
    }

    public final long getToolTipDisplayTime() {
        return this.toolTipDisplayTime;
    }

    @NotNull
    public final ToolTipMode getToolTipMode() {
        return this.toolTipMode;
    }

    @NotNull
    public final ToolTipPopup$Style getToolTipStyle() {
        return this.toolTipStyle;
    }

    public final void h(String str) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            yea yeaVar = new yea(str, this);
            ToolTipPopup$Style toolTipPopup$Style = this.toolTipStyle;
            if (!set.contains(yeaVar)) {
                try {
                    toolTipPopup$Style.getClass();
                    yeaVar.f = toolTipPopup$Style;
                } catch (Throwable th) {
                    st1.a(yeaVar, th);
                }
            }
            long j = this.toolTipDisplayTime;
            if (!st1.a.contains(yeaVar)) {
                try {
                    yeaVar.g = j;
                } catch (Throwable th2) {
                    st1.a(yeaVar, th2);
                }
            }
            yeaVar.b();
            this.r = yeaVar;
        } catch (Throwable th3) {
            st1.a(this, th3);
        }
    }

    public final int i(String str) {
        if (st1.a.contains(this)) {
            return 0;
        }
        try {
            return getCompoundPaddingLeft() + getCompoundDrawablePadding() + b(str) + getCompoundPaddingRight();
        } catch (Throwable th) {
            st1.a(this, th);
            return 0;
        }
    }

    public final void j(Context context, AttributeSet attributeSet, int i2, int i3) {
        ToolTipMode toolTipMode;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            context.getClass();
            a aVar = ToolTipMode.Companion;
            aVar.getClass();
            this.toolTipMode = ToolTipMode.DEFAULT;
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, m0.a, i2, i3);
            typedArrayObtainStyledAttributes.getClass();
            try {
                this.j = typedArrayObtainStyledAttributes.getBoolean(0, true);
                setLoginText(typedArrayObtainStyledAttributes.getString(3));
                setLogoutText(typedArrayObtainStyledAttributes.getString(4));
                aVar.getClass();
                int i4 = typedArrayObtainStyledAttributes.getInt(5, ToolTipMode.DEFAULT.getIntValue());
                aVar.getClass();
                ToolTipMode[] toolTipModeArrValues = ToolTipMode.values();
                int length = toolTipModeArrValues.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        toolTipMode = null;
                        break;
                    }
                    toolTipMode = toolTipModeArrValues[i5];
                    if (toolTipMode.getIntValue() == i4) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (toolTipMode == null) {
                    ToolTipMode.Companion.getClass();
                    toolTipMode = ToolTipMode.DEFAULT;
                }
                this.toolTipMode = toolTipMode;
                if (typedArrayObtainStyledAttributes.hasValue(1)) {
                    this.u = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
                }
                int integer = typedArrayObtainStyledAttributes.getInteger(2, 255);
                this.v = integer;
                int iMax = Math.max(0, integer);
                this.v = iMax;
                this.v = Math.min(255, iMax);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void k() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            setCompoundDrawablesWithIntrinsicBounds(jx6.p(getContext(), R.drawable.com_facebook_button_icon), (Drawable) null, (Drawable) null, (Drawable) null);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void l() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            Float f = this.u;
            if (f != null) {
                float fFloatValue = f.floatValue();
                Drawable background = getBackground();
                if (Build.VERSION.SDK_INT >= 29 && (background instanceof StateListDrawable)) {
                    int stateCount = ((StateListDrawable) background).getStateCount();
                    for (int i2 = 0; i2 < stateCount; i2++) {
                        Drawable stateDrawable = ((StateListDrawable) background).getStateDrawable(i2);
                        GradientDrawable gradientDrawable = stateDrawable instanceof GradientDrawable ? (GradientDrawable) stateDrawable : null;
                        if (gradientDrawable != null) {
                            gradientDrawable.setCornerRadius(fFloatValue);
                        }
                    }
                }
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setCornerRadius(fFloatValue);
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void m() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            Resources resources = getResources();
            if (!isInEditMode()) {
                AccessToken.Companion.getClass();
                if (e.f()) {
                    String string = this.logoutText;
                    if (string == null) {
                        string = resources.getString(R.string.com_facebook_loginview_log_out_button);
                    }
                    setText(string);
                    return;
                }
            }
            String str = this.loginText;
            if (str != null) {
                setText(str);
                return;
            }
            String string2 = resources.getString(getLoginButtonContinueLabel());
            string2.getClass();
            int width = getWidth();
            if (width != 0 && i(string2) > width) {
                string2 = resources.getString(R.string.com_facebook_loginview_log_in_button);
                string2.getClass();
            }
            setText(string2);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // com.facebook.FacebookButtonBase, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (getContext() instanceof ha) {
                Object context = getContext();
                context.getClass();
                androidx.activity.result.a activityResultRegistry = ((ha) context).getActivityResultRegistry();
                i0 i0Var = (i0) this.loginManagerLazy.getValue();
                String str = this.loggerID;
                i0Var.getClass();
                this.x = activityResultRegistry.c("facebook-login", new g0(i0Var, str), new my5(2));
            }
            h20 h20Var = this.s;
            if (h20Var == null || !(z = h20Var.a)) {
                return;
            }
            if (!z) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
                ((kc1) h20Var.c).e((au) h20Var.b, intentFilter);
                h20Var.a = true;
            }
            m();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            super.onDetachedFromWindow();
            ga gaVar = this.x;
            if (gaVar != null) {
                gaVar.c();
            }
            h20 h20Var = this.s;
            if (h20Var != null && h20Var.a) {
                ((kc1) h20Var.c).i((au) h20Var.b);
                h20Var.a = false;
            }
            yea yeaVar = this.r;
            if (yeaVar != null) {
                yeaVar.a();
            }
            this.r = null;
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // com.facebook.FacebookButtonBase, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            canvas.getClass();
            super.onDraw(canvas);
            if (this.n || isInEditMode()) {
                return;
            }
            this.n = true;
            g();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            super.onLayout(z, i2, i3, i4, i5);
            m();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            int compoundPaddingTop = getCompoundPaddingTop() + ((int) Math.ceil(Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom))) + getCompoundPaddingBottom();
            Resources resources = getResources();
            int i4 = 0;
            if (!set.contains(this)) {
                try {
                    Resources resources2 = getResources();
                    String string = this.loginText;
                    if (string == null) {
                        string = resources2.getString(R.string.com_facebook_loginview_log_in_button_continue);
                        int i5 = i(string);
                        if (View.resolveSize(i5, i2) < i5) {
                            string = resources2.getString(R.string.com_facebook_loginview_log_in_button);
                        }
                    }
                    i4 = i(string);
                } catch (Throwable th) {
                    st1.a(this, th);
                }
            }
            String string2 = this.logoutText;
            if (string2 == null) {
                string2 = resources.getString(R.string.com_facebook_loginview_log_out_button);
                string2.getClass();
            }
            setMeasuredDimension(View.resolveSize(Math.max(i4, i(string2)), i2), compoundPaddingTop);
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            view.getClass();
            super.onVisibilityChanged(view, i2);
            if (i2 != 0) {
                yea yeaVar = this.r;
                if (yeaVar != null) {
                    yeaVar.a();
                }
                this.r = null;
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void setAuthType(@NotNull String str) {
        str.getClass();
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        str.getClass();
        mz5Var.d = str;
    }

    public final void setDefaultAudience(@NotNull DefaultAudience defaultAudience) {
        defaultAudience.getClass();
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        defaultAudience.getClass();
        mz5Var.a = defaultAudience;
    }

    public final void setLoginBehavior(@NotNull LoginBehavior loginBehavior) {
        loginBehavior.getClass();
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        loginBehavior.getClass();
        mz5Var.c = loginBehavior;
    }

    public final void setLoginManagerLazy(@NotNull Lazy lazy) {
        lazy.getClass();
        this.loginManagerLazy = lazy;
    }

    public final void setLoginTargetApp(@NotNull LoginTargetApp loginTargetApp) {
        loginTargetApp.getClass();
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        loginTargetApp.getClass();
        mz5Var.e = loginTargetApp;
    }

    public final void setLoginText(@Nullable String str) {
        this.loginText = str;
        m();
    }

    public final void setLogoutText(@Nullable String str) {
        this.logoutText = str;
        m();
    }

    public final void setMessengerPageId(@Nullable String str) {
        this.properties.f = str;
    }

    public final void setPermissions(@NotNull String... permissions) {
        permissions.getClass();
        ArrayList arrayListV = oz.v(Arrays.copyOf(permissions, permissions.length));
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        mz5Var.b = arrayListV;
    }

    @ff2
    public final void setPublishPermissions(@NotNull String... permissions) {
        permissions.getClass();
        ArrayList arrayListV = oz.v(Arrays.copyOf(permissions, permissions.length));
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        mz5Var.b = arrayListV;
    }

    @ff2
    public final void setReadPermissions(@NotNull String... permissions) {
        permissions.getClass();
        ArrayList arrayListV = oz.v(Arrays.copyOf(permissions, permissions.length));
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        mz5Var.b = arrayListV;
    }

    public final void setResetMessengerState(boolean z) {
        this.properties.g = z;
    }

    public final void setToolTipDisplayTime(long j) {
        this.toolTipDisplayTime = j;
    }

    public final void setToolTipMode(@NotNull ToolTipMode toolTipMode) {
        toolTipMode.getClass();
        this.toolTipMode = toolTipMode;
    }

    public final void setToolTipStyle(@NotNull ToolTipPopup$Style toolTipPopup$Style) {
        toolTipPopup$Style.getClass();
        this.toolTipStyle = toolTipPopup$Style;
    }

    public final void setPermissions(@NotNull List<String> list) {
        list.getClass();
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        mz5Var.b = list;
    }

    @ff2
    public final void setPublishPermissions(@NotNull List<String> permissions) {
        permissions.getClass();
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        mz5Var.b = permissions;
    }

    @ff2
    public final void setReadPermissions(@NotNull List<String> permissions) {
        permissions.getClass();
        mz5 mz5Var = this.properties;
        mz5Var.getClass();
        mz5Var.b = permissions;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
        context.getClass();
    }
}
