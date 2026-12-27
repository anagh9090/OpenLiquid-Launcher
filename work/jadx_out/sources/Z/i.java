package Z;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class i implements TextWatcher {

    /* renamed from: k, reason: collision with root package name */
    public final EditText f4163k;

    /* renamed from: l, reason: collision with root package name */
    public h f4164l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4165m = true;

    public i(EditText editText) {
        this.f4163k = editText;
    }

    public static void a(EditText editText, int i6) {
        int length;
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.h a6 = androidx.emoji2.text.h.a();
            if (editableText == null) {
                length = 0;
            } else {
                a6.getClass();
                length = editableText.length();
            }
            a6.e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        EditText editText = this.f4163k;
        if (!editText.isInEditMode() && this.f4165m && androidx.emoji2.text.h.f5959j != null && i7 <= i8 && (charSequence instanceof Spannable)) {
            int b2 = androidx.emoji2.text.h.a().b();
            if (b2 != 0) {
                if (b2 != 1) {
                    if (b2 != 3) {
                        return;
                    }
                } else {
                    androidx.emoji2.text.h.a().e((Spannable) charSequence, i6, i8 + i6);
                    return;
                }
            }
            androidx.emoji2.text.h a6 = androidx.emoji2.text.h.a();
            if (this.f4164l == null) {
                this.f4164l = new h(editText);
            }
            a6.f(this.f4164l);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }
}
