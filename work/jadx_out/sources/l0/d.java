package l0;

import P4.AbstractC0111t;
import P4.AbstractC0117z;
import android.net.Uri;
import android.view.InputEvent;
import com.bumptech.glide.e;
import n0.AbstractC1968a;
import n0.AbstractC1970c;
import n0.C1969b;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final C1969b f22267a;

    public d(C1969b c1969b) {
        this.f22267a = c1969b;
    }

    public W2.a a(AbstractC1968a abstractC1968a) {
        I4.d.e(abstractC1968a, "deletionRequest");
        throw null;
    }

    public W2.a b() {
        return e.a(AbstractC0111t.b(AbstractC0111t.a(AbstractC0117z.f2657a), new C1886a(this, null)));
    }

    public W2.a c(Uri uri, InputEvent inputEvent) {
        I4.d.e(uri, "attributionSource");
        return e.a(AbstractC0111t.b(AbstractC0111t.a(AbstractC0117z.f2657a), new C1887b(this, uri, inputEvent, null)));
    }

    public W2.a d(Uri uri) {
        I4.d.e(uri, "trigger");
        return e.a(AbstractC0111t.b(AbstractC0111t.a(AbstractC0117z.f2657a), new c(this, uri, null)));
    }

    public W2.a e(AbstractC1970c abstractC1970c) {
        I4.d.e(abstractC1970c, "request");
        throw null;
    }

    public W2.a f(n0.d dVar) {
        I4.d.e(dVar, "request");
        throw null;
    }
}
