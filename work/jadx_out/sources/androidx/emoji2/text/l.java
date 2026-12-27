package androidx.emoji2.text;

import android.text.TextPaint;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f5974b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f5975a;

    public l() {
        TextPaint textPaint = new TextPaint();
        this.f5975a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
