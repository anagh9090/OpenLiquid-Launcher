package T2;

import O.C0069b;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import m.P;

/* loaded from: classes.dex */
public class A extends C0069b {

    /* renamed from: n, reason: collision with root package name */
    public final TextInputLayout f3211n;

    public A(TextInputLayout textInputLayout) {
        this.f3211n = textInputLayout;
    }

    @Override // O.C0069b
    public void f(View view, P.g gVar) {
        CharSequence charSequence;
        boolean z5;
        String str;
        View.AccessibilityDelegate accessibilityDelegate = this.f2239k;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f3211n;
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            charSequence = editText.getText();
        } else {
            charSequence = null;
        }
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(hint);
        boolean z6 = textInputLayout.f16368L0;
        boolean isEmpty3 = TextUtils.isEmpty(error);
        if (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!isEmpty2) {
            str = hint.toString();
        } else {
            str = "";
        }
        y yVar = textInputLayout.f16397l;
        P p5 = yVar.f3293l;
        if (p5.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(p5);
            if (Build.VERSION.SDK_INT >= 22) {
                accessibilityNodeInfo.setTraversalAfter(p5);
            }
        } else if (Build.VERSION.SDK_INT >= 22) {
            accessibilityNodeInfo.setTraversalAfter(yVar.f3295n);
        }
        if (!isEmpty) {
            gVar.m(charSequence);
        } else if (!TextUtils.isEmpty(str)) {
            gVar.m(str);
            if (!z6 && placeholderText != null) {
                gVar.m(str + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            gVar.m(placeholderText);
        }
        if (!TextUtils.isEmpty(str)) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 26) {
                gVar.l(str);
            } else {
                if (!isEmpty) {
                    str = ((Object) charSequence) + ", " + str;
                }
                gVar.m(str);
            }
            if (i6 >= 26) {
                accessibilityNodeInfo.setShowingHintText(isEmpty);
            } else {
                gVar.h(4, isEmpty);
            }
        }
        if (charSequence == null || charSequence.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z5) {
            if (isEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        P p6 = textInputLayout.f16415u.f3280r;
        if (p6 != null) {
            accessibilityNodeInfo.setLabelFor(p6);
        }
    }
}
