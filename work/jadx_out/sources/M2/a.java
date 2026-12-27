package M2;

import I0.j;
import I2.C0059c;
import android.graphics.Typeface;
import android.support.v4.media.session.i;

/* loaded from: classes.dex */
public final class a extends i {

    /* renamed from: i, reason: collision with root package name */
    public final Typeface f2101i;

    /* renamed from: j, reason: collision with root package name */
    public final j f2102j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2103k;

    public a(j jVar, Typeface typeface) {
        this.f2101i = typeface;
        this.f2102j = jVar;
    }

    @Override // android.support.v4.media.session.i
    public final void x(int i6) {
        if (!this.f2103k) {
            C0059c c0059c = (C0059c) this.f2102j.f1536l;
            if (c0059c.k(this.f2101i)) {
                c0059c.i(false);
            }
        }
    }

    @Override // android.support.v4.media.session.i
    public final void y(Typeface typeface, boolean z5) {
        if (!this.f2103k) {
            C0059c c0059c = (C0059c) this.f2102j.f1536l;
            if (c0059c.k(typeface)) {
                c0059c.i(false);
            }
        }
    }
}
