package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import m3.C1956d;

/* loaded from: classes.dex */
public final class s extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    public final k f5997b;

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f5996a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    public float f5998c = 1.0f;

    public s(k kVar) {
        com.bumptech.glide.d.j(kVar, "metadata cannot be null");
        this.f5997b = kVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f6, int i8, int i9, int i10, Paint paint) {
        h.a().getClass();
        k kVar = this.f5997b;
        C1956d c1956d = kVar.f5972b;
        Typeface typeface = (Typeface) c1956d.f22835o;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) c1956d.f22833m, kVar.f5971a * 2, 2, f6, i9, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        short s4;
        Paint.FontMetricsInt fontMetricsInt2 = this.f5996a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        k kVar = this.f5997b;
        Y.a b2 = kVar.b();
        int a6 = b2.a(14);
        short s5 = 0;
        if (a6 != 0) {
            s4 = ((ByteBuffer) b2.f2205n).getShort(a6 + b2.f2202k);
        } else {
            s4 = 0;
        }
        this.f5998c = abs / s4;
        Y.a b6 = kVar.b();
        int a7 = b6.a(14);
        if (a7 != 0) {
            ((ByteBuffer) b6.f2205n).getShort(a7 + b6.f2202k);
        }
        Y.a b7 = kVar.b();
        int a8 = b7.a(12);
        if (a8 != 0) {
            s5 = ((ByteBuffer) b7.f2205n).getShort(a8 + b7.f2202k);
        }
        short s6 = (short) (s5 * this.f5998c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s6;
    }
}
