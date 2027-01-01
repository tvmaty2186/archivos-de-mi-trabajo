package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatEditText;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.iw9;
import defpackage.k1b;
import defpackage.qe8;
import defpackage.sz9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R0\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/view/VerifyCodeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getCode", "()Ljava/lang/String;", "", "error", "", "setErrorState", "(Z)V", "Lkotlin/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "getInputCompleteCallback", "()Lkotlin/jvm/functions/Function1;", "setInputCompleteCallback", "(Lkotlin/jvm/functions/Function1;)V", "inputCompleteCallback", "e", "getOnInputChanged", "setOnInputChanged", "onInputChanged", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VerifyCodeView extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public final AppCompatEditText a;
    public final CodeBoxView b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function1 inputCompleteCallback;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1 onInputChanged;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = new AppCompatEditText(context);
        this.c = 4;
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.p, i2, 0);
                this.c = typedArrayObtainStyledAttributes.getInt(9, 4);
            } catch (Exception e) {
                e.printStackTrace();
                if (typedArrayObtainStyledAttributes != null) {
                }
                CodeBoxView codeBoxView = new CodeBoxView(context, attributeSet);
                this.b = codeBoxView;
                AppCompatEditText appCompatEditText = this.a;
                appCompatEditText.setBackgroundColor(0);
                appCompatEditText.setTextColor(0);
                appCompatEditText.setCursorVisible(false);
                appCompatEditText.setInputType(2);
                appCompatEditText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.c)});
                appCompatEditText.postDelayed(new iw9(18, appCompatEditText, context), 200L);
                addView(codeBoxView);
                addView(this.a, new FrameLayout.LayoutParams(-1, -1));
                setOnClickListener(new sz9(this, 7));
                this.a.addTextChangedListener(new k1b(this));
            }
            typedArrayObtainStyledAttributes.recycle();
            CodeBoxView codeBoxView2 = new CodeBoxView(context, attributeSet);
            this.b = codeBoxView2;
            AppCompatEditText appCompatEditText2 = this.a;
            appCompatEditText2.setBackgroundColor(0);
            appCompatEditText2.setTextColor(0);
            appCompatEditText2.setCursorVisible(false);
            appCompatEditText2.setInputType(2);
            appCompatEditText2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(this.c)});
            appCompatEditText2.postDelayed(new iw9(18, appCompatEditText2, context), 200L);
            addView(codeBoxView2);
            addView(this.a, new FrameLayout.LayoutParams(-1, -1));
            setOnClickListener(new sz9(this, 7));
            this.a.addTextChangedListener(new k1b(this));
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    @NotNull
    public final String getCode() {
        Editable text = this.a.getText();
        String string = text != null ? text.toString() : null;
        return string == null ? "" : string;
    }

    @Nullable
    public final Function1<String, Unit> getInputCompleteCallback() {
        return this.inputCompleteCallback;
    }

    @Nullable
    public final Function1<String, Unit> getOnInputChanged() {
        return this.onInputChanged;
    }

    public final void setErrorState(boolean error) {
        this.f = error;
        this.b.setError(error);
    }

    public final void setInputCompleteCallback(@Nullable Function1<? super String, Unit> function1) {
        this.inputCompleteCallback = function1;
    }

    public final void setOnInputChanged(@Nullable Function1<? super String, Unit> function1) {
        this.onInputChanged = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VerifyCodeView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
