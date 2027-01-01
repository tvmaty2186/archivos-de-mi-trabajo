package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.av;
import defpackage.ci2;
import defpackage.d7b;
import defpackage.ey4;
import defpackage.fy4;
import defpackage.hu;
import defpackage.iw6;
import defpackage.j8c;
import defpackage.ku;
import defpackage.kw3;
import defpackage.lba;
import defpackage.n53;
import defpackage.np1;
import defpackage.nt;
import defpackage.op1;
import defpackage.pba;
import defpackage.pp1;
import defpackage.pz;
import defpackage.r34;
import defpackage.rp1;
import defpackage.ue7;
import defpackage.uu;
import defpackage.yda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppCompatEditText extends EditText implements ue7 {
    public final nt a;
    public final av b;
    public final pz c;
    public final lba d;
    public final j8c e;
    public hu f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        yda.a(context);
        pba.a(getContext(), this);
        nt ntVar = new nt(this);
        this.a = ntVar;
        ntVar.d(attributeSet, i2);
        av avVar = new av(this);
        this.b = avVar;
        avVar.f(attributeSet, i2);
        avVar.b();
        pz pzVar = new pz();
        pzVar.a = this;
        this.c = pzVar;
        this.d = new lba();
        j8c j8cVar = new j8c(this);
        this.e = j8cVar;
        j8cVar.v(attributeSet, i2);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerS = j8cVar.s(keyListener);
        if (keyListenerS == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerS);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @NonNull
    private hu getSuperCaller() {
        if (this.f == null) {
            this.f = new hu(this);
        }
        return this.f;
    }

    @Override // defpackage.ue7
    public final rp1 a(rp1 rp1Var) {
        return this.d.a(this, rp1Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.a();
        }
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return r34.P(super.getCustomSelectionActionModeCallback());
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        nt ntVar = this.a;
        if (ntVar != null) {
            return ntVar.b();
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        nt ntVar = this.a;
        if (ntVar != null) {
            return ntVar.c();
        }
        return null;
    }

    @Nullable
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    @Nullable
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.widget.EditText, android.widget.TextView
    @Nullable
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        pz pzVar;
        if (Build.VERSION.SDK_INT >= 28 || (pzVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) pzVar.b;
        return textClassifier == null ? uu.a((TextView) pzVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrG;
        InputConnection fy4Var;
        int i2;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30 && inputConnectionOnCreateInputConnection != null) {
            CharSequence text = getText();
            if (i3 >= 30) {
                ci2.j(editorInfo, text);
            } else {
                text.getClass();
                if (i3 >= 30) {
                    ci2.j(editorInfo, text);
                } else {
                    int i4 = editorInfo.initialSelStart;
                    int i5 = editorInfo.initialSelEnd;
                    int i6 = i4 > i5 ? i5 : i4;
                    if (i4 <= i5) {
                        i4 = i5;
                    }
                    int length = text.length();
                    if (i6 < 0 || i4 > length || (i2 = editorInfo.inputType & 4095) == 129 || i2 == 225 || i2 == 18) {
                        n53.c(editorInfo, null, 0, 0);
                    } else if (length <= 2048) {
                        n53.c(editorInfo, text, i6, i4);
                    } else {
                        int i7 = i4 - i6;
                        int i8 = i7 > 1024 ? 0 : i7;
                        int i9 = 2048 - i8;
                        int iMin = Math.min(text.length() - i4, i9 - Math.min(i6, (int) (((double) i9) * 0.8d)));
                        int iMin2 = Math.min(i6, i9 - iMin);
                        int i10 = i6 - iMin2;
                        if (Character.isLowSurrogate(text.charAt(i10))) {
                            i10++;
                            iMin2--;
                        }
                        if (Character.isHighSurrogate(text.charAt((i4 + iMin) - 1))) {
                            iMin--;
                        }
                        int i11 = iMin2 + i8;
                        n53.c(editorInfo, i8 != i7 ? TextUtils.concat(text.subSequence(i10, i10 + iMin2), text.subSequence(i4, iMin + i4)) : text.subSequence(i10, i11 + iMin + i10), iMin2, i11);
                    }
                }
            }
        }
        iw6.M(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && i3 <= 30 && (strArrG = d7b.g(this)) != null) {
            n53.b(editorInfo, strArrG);
            kw3 kw3Var = new kw3(this, 6);
            if (i3 >= 25) {
                fy4Var = new ey4(inputConnectionOnCreateInputConnection, kw3Var);
            } else if (n53.a(editorInfo).length != 0) {
                fy4Var = new fy4(inputConnectionOnCreateInputConnection, kw3Var);
            }
            inputConnectionOnCreateInputConnection = fy4Var;
        }
        return this.e.w(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30 || i2 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && d7b.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = ku.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i2) {
        pp1 pp1Var;
        op1 op1Var;
        int i3;
        np1 np1Var;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31 || d7b.g(this) == null || !(i2 == 16908322 || i2 == 16908337)) {
            return super.onTextContextMenuItem(i2);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i4 >= 31) {
                np1Var = new np1(primaryClip, 1);
            } else {
                pp1Var = new pp1();
                pp1Var.b = primaryClip;
                pp1Var.c = 1;
            }
            if (i2 == 16908322) {
                op1Var = pp1Var;
                op1Var = np1Var;
                i3 = 0;
            } else {
                op1Var = pp1Var;
                op1Var = np1Var;
                i3 = 1;
            }
            op1Var.d(i3);
            d7b.k(this, op1Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.f(i2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(r34.S(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.G(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@Nullable KeyListener keyListener) {
        super.setKeyListener(this.e.s(keyListener));
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        av avVar = this.b;
        avVar.k(colorStateList);
        avVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        av avVar = this.b;
        avVar.l(mode);
        avVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        av avVar = this.b;
        if (avVar != null) {
            avVar.g(i2, context);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        pz pzVar;
        if (Build.VERSION.SDK_INT >= 28 || (pzVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            pzVar.b = textClassifier;
        }
    }

    public AppCompatEditText(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    public AppCompatEditText(Context context) {
        this(context, null);
    }
}
