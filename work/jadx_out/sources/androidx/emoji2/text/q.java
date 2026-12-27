package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class q implements TextWatcher, SpanWatcher {

    /* renamed from: k, reason: collision with root package name */
    public final Object f5992k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f5993l = new AtomicInteger(0);

    public q(Object obj) {
        this.f5992k = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f5992k).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        ((TextWatcher) this.f5992k).beforeTextChanged(charSequence, i6, i7, i8);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i6, int i7) {
        if (this.f5993l.get() > 0 && (obj instanceof s)) {
            return;
        }
        ((SpanWatcher) this.f5992k).onSpanAdded(spannable, obj, i6, i7);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i6, int i7, int i8, int i9) {
        if (this.f5993l.get() > 0 && (obj instanceof s)) {
            return;
        }
        ((SpanWatcher) this.f5992k).onSpanChanged(spannable, obj, i6, i7, i8, i9);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i6, int i7) {
        if (this.f5993l.get() > 0 && (obj instanceof s)) {
            return;
        }
        ((SpanWatcher) this.f5992k).onSpanRemoved(spannable, obj, i6, i7);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        ((TextWatcher) this.f5992k).onTextChanged(charSequence, i6, i7, i8);
    }
}
