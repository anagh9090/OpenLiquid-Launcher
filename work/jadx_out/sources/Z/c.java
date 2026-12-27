package Z;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class c extends androidx.emoji2.text.f {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f4154a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f4155b;

    public c(TextView textView, d dVar) {
        this.f4154a = new WeakReference(textView);
        this.f4155b = new WeakReference(dVar);
    }

    @Override // androidx.emoji2.text.f
    public final void b() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f4154a.get();
        InputFilter inputFilter = (InputFilter) this.f4155b.get();
        if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    if (textView.isAttachedToWindow()) {
                        androidx.emoji2.text.h a6 = androidx.emoji2.text.h.a();
                        CharSequence text = textView.getText();
                        if (text == null) {
                            length = 0;
                        } else {
                            a6.getClass();
                            length = text.length();
                        }
                        CharSequence e = a6.e(text, 0, length);
                        int selectionStart = Selection.getSelectionStart(e);
                        int selectionEnd = Selection.getSelectionEnd(e);
                        textView.setText(e);
                        if (e instanceof Spannable) {
                            Spannable spannable = (Spannable) e;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }
}
