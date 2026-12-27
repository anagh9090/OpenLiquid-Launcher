package M2;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v4.media.session.i;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class c extends i {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f2106i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ TextPaint f2107j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f2108k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f2109l;

    public c(d dVar, Context context, TextPaint textPaint, i iVar) {
        this.f2109l = dVar;
        this.f2106i = context;
        this.f2107j = textPaint;
        this.f2108k = iVar;
    }

    @Override // android.support.v4.media.session.i
    public final void x(int i6) {
        this.f2108k.x(i6);
    }

    @Override // android.support.v4.media.session.i
    public final void y(Typeface typeface, boolean z5) {
        this.f2109l.g(this.f2106i, this.f2107j, typeface);
        this.f2108k.y(typeface, z5);
    }
}
