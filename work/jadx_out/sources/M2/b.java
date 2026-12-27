package M2;

import android.graphics.Typeface;
import android.support.v4.media.session.i;

/* loaded from: classes.dex */
public final class b extends G.b {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f2104h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f2105i;

    public b(d dVar, i iVar) {
        this.f2105i = dVar;
        this.f2104h = iVar;
    }

    @Override // G.b
    public final void i(int i6) {
        this.f2105i.f2120m = true;
        this.f2104h.x(i6);
    }

    @Override // G.b
    public final void j(Typeface typeface) {
        d dVar = this.f2105i;
        dVar.f2121n = Typeface.create(typeface, dVar.f2112c);
        dVar.f2120m = true;
        this.f2104h.y(dVar.f2121n, false);
    }
}
