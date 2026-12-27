package h;

import android.graphics.drawable.Animatable;

/* renamed from: h.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1774a extends e2.e {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f21527i;

    /* renamed from: j, reason: collision with root package name */
    public final Animatable f21528j;

    public /* synthetic */ C1774a(Animatable animatable, int i6) {
        this.f21527i = i6;
        this.f21528j = animatable;
    }

    @Override // e2.e
    public final void N() {
        switch (this.f21527i) {
            case 0:
                this.f21528j.start();
                return;
            default:
                ((C0.e) this.f21528j).start();
                return;
        }
    }

    @Override // e2.e
    public final void O() {
        switch (this.f21527i) {
            case 0:
                this.f21528j.stop();
                return;
            default:
                ((C0.e) this.f21528j).stop();
                return;
        }
    }
}
